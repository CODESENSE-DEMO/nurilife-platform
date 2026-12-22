package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcProposalDtlService;
import kr.co.nurilife.sfa.ac.service.AcProposalDtlVO;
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
 * @Class Name : AcProposalDtlController.java
 * @Description : 가입설계 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     정수진         최초생성
 * @ 2019.09.04     신미경         CSR-2019-0809 상품 개정 반영
 * @ 2023.11.22     황보람         CSR-2023-0801 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcProposalDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalDtlController.class);

	/** AcProposalDtlService */
	@Resource(name = "acProposalDtlService")
	private AcProposalDtlService acProposalDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가입설계 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acProposalDtl/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acProposalDtl/list.do")
	public String retrieveAcProposalDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acProposalDtlService.retrieveAcProposalDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acProposalDtlService.retrieveAcProposalDtlListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acProposalDtl/list";
	}

	/**
	 * 가입설계 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acProposalDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalDtl/form.do")
	public String addAcProposalDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acProposalDtlVO", new AcProposalDtlVO());
		return "ac/acProposalDtl/form";
	}

	/**
	 * 가입설계 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acProposalDtl/regist.do", method = RequestMethod.POST)
	public String addAcProposalDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcProposalDtlVO acProposalDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acProposalDtlVO", acProposalDtlVO);
			return "ac/acProposalDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acProposalDtlVO.setRegId(loginVO.getUserId());
		acProposalDtlVO.setUpdId(loginVO.getUserId());

		acProposalDtlService.registAcProposalDtl(acProposalDtlVO);
		status.setComplete();
		return "forward:/ac/acProposalDtl/list.do";
	}

	/**
	 * 가입설계 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acProposalDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalDtl/detail.do")
	public String updateAcProposalDtlView(@RequestParam("sel_proposalNo") String proposalNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcProposalDtlVO vo = new AcProposalDtlVO();
		vo.setProposalNo(proposalNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 acProposalDtlVO
		model.addAttribute(retrieveAcProposalDtl(vo, searchVO));
		return "ac/acProposalDtl/form";
	}

	/**
	 * 가입설계 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acProposalDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcProposalDtlVO retrieveAcProposalDtl(AcProposalDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acProposalDtlService.retrieveAcProposalDtl(vo);
	}

	/**
	 * 가입설계 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalDtl/modify.do")
	public String updateAcProposalDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcProposalDtlVO acProposalDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acProposalDtlVO", acProposalDtlVO);
			return "ac/acProposalDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acProposalDtlVO.setUpdId(loginVO.getUserId());

		acProposalDtlService.modifyAcProposalDtl(acProposalDtlVO);
		status.setComplete();
		return "forward:/ac/acProposalDtl/list.do";
	}

	/**
	 * 가입설계 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalDtl/remove.do")
	public String deleteAcProposalDtl(AcProposalDtlVO acProposalDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcProposalDtl : " + acProposalDtlVO.getProposalNo());
		acProposalDtlService.removeAcProposalDtl(acProposalDtlVO);
		status.setComplete();
		return "forward:/ac/acProposalDtl/list.do";
	}

}
