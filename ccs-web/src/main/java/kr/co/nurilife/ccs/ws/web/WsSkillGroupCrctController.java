package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupCrctService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupCrctVO;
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
 * @Class Name : WsSkillGroupCrctController.java
 * @Description : 스킬그룹 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     권혁진         최초생성
 * @ 2015.09.01     황보람         CSR-2015-0886 예외처리 보완
 * @ 2023.01.18     한승우         CSR-2023-0025 금감원 지적사항 반영
 * @ 2024.11.09     황보람         CSR-2024-0135 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsSkillGroupCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsSkillGroupCrctController.class);

	/** WsSkillGroupCrctService */
	@Resource(name = "wsSkillGroupCrctService")
	private WsSkillGroupCrctService wsSkillGroupCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 스킬그룹 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsSkillGroupCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsSkillGroupCrctList.do")
	public String selectWsSkillGroupCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsSkillGroupCrctService.selectWsSkillGroupCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsSkillGroupCrctService.selectWsSkillGroupCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsSkillGroupCrctList";
	}

	/**
	 * 스킬그룹 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsSkillGroupCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsSkillGroupCrctView.do")
	public String addWsSkillGroupCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsSkillGroupCrctVO", new WsSkillGroupCrctVO());
		return "ws/wsSkillGroupCrctRegister";
	}

	/**
	 * 스킬그룹 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsSkillGroupCrct.do", method = RequestMethod.POST)
	public String addWsSkillGroupCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsSkillGroupCrctVO wsSkillGroupCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsSkillGroupCrctVO", wsSkillGroupCrctVO);
			return "ws/wsSkillGroupCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsSkillGroupCrctVO.setRegId(loginVO.getUserId());
		wsSkillGroupCrctVO.setUpdId(loginVO.getUserId());

		wsSkillGroupCrctService.insertWsSkillGroupCrct(wsSkillGroupCrctVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupCrctList.do";
	}

	/**
	 * 스킬그룹 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsSkillGroupCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsSkillGroupCrctView.do")
	public String updateWsSkillGroupCrctView(@RequestParam("sel_skillNo") String skillNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsSkillGroupCrctVO vo = new WsSkillGroupCrctVO();
		vo.setSkillNo(skillNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 wsSkillGroupCrctVO
		model.addAttribute(selectWsSkillGroupCrct(vo, searchVO));
		return "ws/wsSkillGroupCrctRegister";
	}

	/**
	 * 스킬그룹 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsSkillGroupCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsSkillGroupCrctVO selectWsSkillGroupCrct(WsSkillGroupCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsSkillGroupCrctService.selectWsSkillGroupCrct(vo);
	}

	/**
	 * 스킬그룹 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsSkillGroupCrct.do")
	public String updateWsSkillGroupCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsSkillGroupCrctVO wsSkillGroupCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsSkillGroupCrctVO", wsSkillGroupCrctVO);
			return "ws/wsSkillGroupCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsSkillGroupCrctVO.setUpdId(loginVO.getUserId());

		wsSkillGroupCrctService.updateWsSkillGroupCrct(wsSkillGroupCrctVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupCrctList.do";
	}

	/**
	 * 스킬그룹 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsSkillGroupCrct.do")
	public String deleteWsSkillGroupCrct(WsSkillGroupCrctVO wsSkillGroupCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsSkillGroupCrct : " + wsSkillGroupCrctVO.getSkillNo());
		wsSkillGroupCrctService.deleteWsSkillGroupCrct(wsSkillGroupCrctVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupCrctList.do";
	}

}
