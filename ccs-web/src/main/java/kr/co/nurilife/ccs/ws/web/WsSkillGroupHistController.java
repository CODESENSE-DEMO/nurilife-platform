package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupHistService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.support.SessionStatus;

import egovframework.rte.fdl.property.EgovPropertyService;
import egovframework.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;

/**
 * @Class Name : WsSkillGroupHistController.java
 * @Description : 스킬그룹 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     강민호         최초생성
 * @ 2023.02.22     오지은         CSR-2023-0313 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsSkillGroupHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsSkillGroupHistController.class);

	/** WsSkillGroupHistService */
	@Resource(name = "wsSkillGroupHistService")
	private WsSkillGroupHistService wsSkillGroupHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 스킬그룹 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsSkillGroupHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsSkillGroupHistList.do")
	public String selectWsSkillGroupHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

		/** EgovPropertyService */
		searchVO.setPageUnit(propertiesService.getInt("pageUnit"));
		searchVO.setPageSize(propertiesService.getInt("pageSize"));

		/** pageing setting */
		PaginationInfo paginationInfo = new PaginationInfo();
		paginationInfo.setCurrentPageNo(searchVO.getPageIndex());
		paginationInfo.setRecordCountPerPage(searchVO.getPageUnit());
		paginationInfo.setPageSize(searchVO.getPageSize());

		searchVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
		searchVO.setLastIndex(paginationInfo.getLastRecordIndex());
		searchVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

		List<?> resultList = wsSkillGroupHistService.selectWsSkillGroupHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsSkillGroupHistService.selectWsSkillGroupHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsSkillGroupHistList";
	}

	/**
	 * 스킬그룹 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsSkillGroupHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsSkillGroupHistView.do")
	public String addWsSkillGroupHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsSkillGroupHistVO", new WsSkillGroupHistVO());
		return "ws/wsSkillGroupHistRegister";
	}

	/**
	 * 스킬그룹 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsSkillGroupHist.do", method = RequestMethod.POST)
	public String addWsSkillGroupHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsSkillGroupHistVO wsSkillGroupHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsSkillGroupHistVO", wsSkillGroupHistVO);
			return "ws/wsSkillGroupHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsSkillGroupHistVO.setRegId(loginVO.getUserId());
		wsSkillGroupHistVO.setUpdId(loginVO.getUserId());

		wsSkillGroupHistService.insertWsSkillGroupHist(wsSkillGroupHistVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupHistList.do";
	}

	/**
	 * 스킬그룹 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsSkillGroupHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsSkillGroupHistView.do")
	public String updateWsSkillGroupHistView(@RequestParam("sel_skillNo") String skillNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsSkillGroupHistVO vo = new WsSkillGroupHistVO();
		vo.setSkillNo(skillNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 wsSkillGroupHistVO
		model.addAttribute(selectWsSkillGroupHist(vo, searchVO));
		return "ws/wsSkillGroupHistRegister";
	}

	/**
	 * 스킬그룹 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsSkillGroupHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsSkillGroupHistVO selectWsSkillGroupHist(WsSkillGroupHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsSkillGroupHistService.selectWsSkillGroupHist(vo);
	}

	/**
	 * 스킬그룹 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsSkillGroupHist.do")
	public String updateWsSkillGroupHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsSkillGroupHistVO wsSkillGroupHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsSkillGroupHistVO", wsSkillGroupHistVO);
			return "ws/wsSkillGroupHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsSkillGroupHistVO.setUpdId(loginVO.getUserId());

		wsSkillGroupHistService.updateWsSkillGroupHist(wsSkillGroupHistVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupHistList.do";
	}

	/**
	 * 스킬그룹 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsSkillGroupHist.do")
	public String deleteWsSkillGroupHist(WsSkillGroupHistVO wsSkillGroupHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsSkillGroupHist : " + wsSkillGroupHistVO.getSkillNo());
		wsSkillGroupHistService.deleteWsSkillGroupHist(wsSkillGroupHistVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupHistList.do";
	}

}
