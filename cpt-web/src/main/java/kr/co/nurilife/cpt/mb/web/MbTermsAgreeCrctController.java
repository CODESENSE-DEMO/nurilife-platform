package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeCrctService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeCrctVO;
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
 * @Class Name : MbTermsAgreeCrctController.java
 * @Description : 약관동의 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     한승우         최초생성
 * @ 2023.09.10     서준호         CSR-2023-0138 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbTermsAgreeCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeCrctController.class);

	/** MbTermsAgreeCrctService */
	@Resource(name = "mbTermsAgreeCrctService")
	private MbTermsAgreeCrctService mbTermsAgreeCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 약관동의 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbTermsAgreeCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbTermsAgreeCrct/list.do")
	public String retrieveMbTermsAgreeCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbTermsAgreeCrctService.retrieveMbTermsAgreeCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbTermsAgreeCrctService.retrieveMbTermsAgreeCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbTermsAgreeCrct/list";
	}

	/**
	 * 약관동의 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbTermsAgreeCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeCrct/form.do")
	public String addMbTermsAgreeCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbTermsAgreeCrctVO", new MbTermsAgreeCrctVO());
		return "mb/mbTermsAgreeCrct/form";
	}

	/**
	 * 약관동의 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbTermsAgreeCrct/regist.do", method = RequestMethod.POST)
	public String addMbTermsAgreeCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbTermsAgreeCrctVO mbTermsAgreeCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbTermsAgreeCrctVO", mbTermsAgreeCrctVO);
			return "mb/mbTermsAgreeCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbTermsAgreeCrctVO.setRegId(loginVO.getUserId());
		mbTermsAgreeCrctVO.setUpdId(loginVO.getUserId());

		mbTermsAgreeCrctService.registMbTermsAgreeCrct(mbTermsAgreeCrctVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeCrct/list.do";
	}

	/**
	 * 약관동의 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbTermsAgreeCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeCrct/detail.do")
	public String updateMbTermsAgreeCrctView(@RequestParam("sel_agreeNo") String agreeNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbTermsAgreeCrctVO vo = new MbTermsAgreeCrctVO();
		vo.setAgreeNo(agreeNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 mbTermsAgreeCrctVO
		model.addAttribute(retrieveMbTermsAgreeCrct(vo, searchVO));
		return "mb/mbTermsAgreeCrct/form";
	}

	/**
	 * 약관동의 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbTermsAgreeCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbTermsAgreeCrctVO retrieveMbTermsAgreeCrct(MbTermsAgreeCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbTermsAgreeCrctService.retrieveMbTermsAgreeCrct(vo);
	}

	/**
	 * 약관동의 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeCrct/modify.do")
	public String updateMbTermsAgreeCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbTermsAgreeCrctVO mbTermsAgreeCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbTermsAgreeCrctVO", mbTermsAgreeCrctVO);
			return "mb/mbTermsAgreeCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbTermsAgreeCrctVO.setUpdId(loginVO.getUserId());

		mbTermsAgreeCrctService.modifyMbTermsAgreeCrct(mbTermsAgreeCrctVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeCrct/list.do";
	}

	/**
	 * 약관동의 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeCrct/remove.do")
	public String deleteMbTermsAgreeCrct(MbTermsAgreeCrctVO mbTermsAgreeCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbTermsAgreeCrct : " + mbTermsAgreeCrctVO.getAgreeNo());
		mbTermsAgreeCrctService.removeMbTermsAgreeCrct(mbTermsAgreeCrctVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeCrct/list.do";
	}

}
