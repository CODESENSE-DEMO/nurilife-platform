package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupDtlService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupDtlVO;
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
 * @Class Name : WsSkillGroupDtlController.java
 * @Description : 스킬그룹 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     김성훈         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsSkillGroupDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsSkillGroupDtlController.class);

	/** WsSkillGroupDtlService */
	@Resource(name = "wsSkillGroupDtlService")
	private WsSkillGroupDtlService wsSkillGroupDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 스킬그룹 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsSkillGroupDtlList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsSkillGroupDtlList.do")
	public String selectWsSkillGroupDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsSkillGroupDtlService.selectWsSkillGroupDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsSkillGroupDtlService.selectWsSkillGroupDtlListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsSkillGroupDtlList";
	}

	/**
	 * 스킬그룹 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsSkillGroupDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsSkillGroupDtlView.do")
	public String addWsSkillGroupDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsSkillGroupDtlVO", new WsSkillGroupDtlVO());
		return "ws/wsSkillGroupDtlRegister";
	}

	/**
	 * 스킬그룹 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsSkillGroupDtl.do", method = RequestMethod.POST)
	public String addWsSkillGroupDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsSkillGroupDtlVO wsSkillGroupDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsSkillGroupDtlVO", wsSkillGroupDtlVO);
			return "ws/wsSkillGroupDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsSkillGroupDtlVO.setRegId(loginVO.getUserId());
		wsSkillGroupDtlVO.setUpdId(loginVO.getUserId());

		wsSkillGroupDtlService.insertWsSkillGroupDtl(wsSkillGroupDtlVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupDtlList.do";
	}

	/**
	 * 스킬그룹 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsSkillGroupDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsSkillGroupDtlView.do")
	public String updateWsSkillGroupDtlView(@RequestParam("sel_skillNo") String skillNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsSkillGroupDtlVO vo = new WsSkillGroupDtlVO();
		vo.setSkillNo(skillNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 wsSkillGroupDtlVO
		model.addAttribute(selectWsSkillGroupDtl(vo, searchVO));
		return "ws/wsSkillGroupDtlRegister";
	}

	/**
	 * 스킬그룹 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsSkillGroupDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsSkillGroupDtlVO selectWsSkillGroupDtl(WsSkillGroupDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsSkillGroupDtlService.selectWsSkillGroupDtl(vo);
	}

	/**
	 * 스킬그룹 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsSkillGroupDtl.do")
	public String updateWsSkillGroupDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsSkillGroupDtlVO wsSkillGroupDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsSkillGroupDtlVO", wsSkillGroupDtlVO);
			return "ws/wsSkillGroupDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsSkillGroupDtlVO.setUpdId(loginVO.getUserId());

		wsSkillGroupDtlService.updateWsSkillGroupDtl(wsSkillGroupDtlVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupDtlList.do";
	}

	/**
	 * 스킬그룹 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsSkillGroupDtl.do")
	public String deleteWsSkillGroupDtl(WsSkillGroupDtlVO wsSkillGroupDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsSkillGroupDtl : " + wsSkillGroupDtlVO.getSkillNo());
		wsSkillGroupDtlService.deleteWsSkillGroupDtl(wsSkillGroupDtlVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupDtlList.do";
	}

}
