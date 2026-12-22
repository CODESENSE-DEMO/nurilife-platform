package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeVO;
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
 * @Class Name : MbTermsAgreeController.java
 * @Description : 약관동의 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     오지은         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbTermsAgreeController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeController.class);

	/** MbTermsAgreeService */
	@Resource(name = "mbTermsAgreeService")
	private MbTermsAgreeService mbTermsAgreeService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 약관동의 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbTermsAgree/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbTermsAgree/list.do")
	public String retrieveMbTermsAgreeList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbTermsAgreeService.retrieveMbTermsAgreeList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbTermsAgreeService.retrieveMbTermsAgreeListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbTermsAgree/list";
	}

	/**
	 * 약관동의 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbTermsAgree/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgree/form.do")
	public String addMbTermsAgreeView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbTermsAgreeVO", new MbTermsAgreeVO());
		return "mb/mbTermsAgree/form";
	}

	/**
	 * 약관동의을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgree/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbTermsAgree/regist.do", method = RequestMethod.POST)
	public String addMbTermsAgree(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbTermsAgreeVO mbTermsAgreeVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbTermsAgreeVO", mbTermsAgreeVO);
			return "mb/mbTermsAgree/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbTermsAgreeVO.setRegId(loginVO.getUserId());
		mbTermsAgreeVO.setUpdId(loginVO.getUserId());

		mbTermsAgreeService.registMbTermsAgree(mbTermsAgreeVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgree/list.do";
	}

	/**
	 * 약관동의 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbTermsAgree/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgree/detail.do")
	public String updateMbTermsAgreeView(@RequestParam("sel_agreeNo") String agreeNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbTermsAgreeVO vo = new MbTermsAgreeVO();
		vo.setAgreeNo(agreeNo);
		// 변수명은 CoC 에 따라 mbTermsAgreeVO
		model.addAttribute(retrieveMbTermsAgree(vo, searchVO));
		return "mb/mbTermsAgree/form";
	}

	/**
	 * 약관동의을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbTermsAgreeVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbTermsAgreeVO retrieveMbTermsAgree(MbTermsAgreeVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbTermsAgreeService.retrieveMbTermsAgree(vo);
	}

	/**
	 * 약관동의을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgree/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgree/modify.do")
	public String updateMbTermsAgree(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbTermsAgreeVO mbTermsAgreeVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbTermsAgreeVO", mbTermsAgreeVO);
			return "mb/mbTermsAgree/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbTermsAgreeVO.setUpdId(loginVO.getUserId());

		mbTermsAgreeService.modifyMbTermsAgree(mbTermsAgreeVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgree/list.do";
	}

	/**
	 * 약관동의을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgree/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgree/remove.do")
	public String deleteMbTermsAgree(MbTermsAgreeVO mbTermsAgreeVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbTermsAgree : " + mbTermsAgreeVO.getAgreeNo());
		mbTermsAgreeService.removeMbTermsAgree(mbTermsAgreeVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgree/list.do";
	}

}
