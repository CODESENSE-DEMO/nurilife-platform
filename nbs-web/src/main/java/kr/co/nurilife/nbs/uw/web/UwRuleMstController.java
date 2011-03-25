package kr.co.nurilife.nbs.uw.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.uw.service.UwRuleMstService;
import kr.co.nurilife.nbs.uw.service.UwRuleMstVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : UwRuleMstController.java
 * @Description : 심사룰마스터 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.04     이정민         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2011.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class UwRuleMstController {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwRuleMstController.class);

	/** UwRuleMstService */
	@Resource(name = "uwRuleMstService")
	private UwRuleMstService uwRuleMstService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 심사룰마스터 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "uw/uwRuleMstList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/uwRuleMstList.do")
	public String selectUwRuleMstList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = uwRuleMstService.selectUwRuleMstList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = uwRuleMstService.selectUwRuleMstListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "uw/uwRuleMstList";
	}

	/**
	 * 심사룰마스터 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwRuleMstRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwRuleMstView.do", method = RequestMethod.GET)
	public String addUwRuleMstView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("uwRuleMstVO", new UwRuleMstVO());
		return "uw/uwRuleMstRegister";
	}

	/**
	 * 심사룰마스터을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwRuleMstList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwRuleMst.do", method = RequestMethod.POST)
	public String addUwRuleMst(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwRuleMstVO uwRuleMstVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwRuleMstVO", uwRuleMstVO);
			return "uw/uwRuleMstRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwRuleMstVO.setRegId(loginVO.getUserId());
		uwRuleMstVO.setUpdId(loginVO.getUserId());

		uwRuleMstService.insertUwRuleMst(uwRuleMstVO);
		status.setComplete();
		return "forward:/uw/uwRuleMstList.do";
	}

	/**
	 * 심사룰마스터 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwRuleMstRegister"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwRuleMstView.do")
	public String updateUwRuleMstView(@RequestParam("sel_ruleVer") String ruleVer, @RequestParam("sel_ruleId") String ruleId, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		UwRuleMstVO vo = new UwRuleMstVO();
		vo.setRuleVer(ruleVer);
		vo.setRuleId(ruleId);
		// 변수명은 CoC 에 따라 uwRuleMstVO
		model.addAttribute(selectUwRuleMst(vo, searchVO));
		return "uw/uwRuleMstRegister";
	}

	/**
	 * 심사룰마스터을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwRuleMstVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("uwRuleMstVO") - 조회한 정보
	 * @exception Exception
	 */
	public UwRuleMstVO selectUwRuleMst(UwRuleMstVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return uwRuleMstService.selectUwRuleMst(vo);
	}

	/**
	 * 심사룰마스터을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwRuleMstList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwRuleMst.do")
	public String updateUwRuleMst(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwRuleMstVO uwRuleMstVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwRuleMstVO", uwRuleMstVO);
			return "uw/uwRuleMstRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwRuleMstVO.setUpdId(loginVO.getUserId());

		uwRuleMstService.updateUwRuleMst(uwRuleMstVO);
		status.setComplete();
		return "forward:/uw/uwRuleMstList.do";
	}

	/**
	 * 심사룰마스터을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwRuleMstList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/deleteUwRuleMst.do")
	public String deleteUwRuleMst(UwRuleMstVO uwRuleMstVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete UwRuleMst : " + uwRuleMstVO.getRuleVer());
		uwRuleMstService.deleteUwRuleMst(uwRuleMstVO);
		status.setComplete();
		return "forward:/uw/uwRuleMstList.do";
	}

}
