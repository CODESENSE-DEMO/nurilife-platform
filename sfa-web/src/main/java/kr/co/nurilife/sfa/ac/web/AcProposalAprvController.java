package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcProposalAprvService;
import kr.co.nurilife.sfa.ac.service.AcProposalAprvVO;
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
 * @Class Name : AcProposalAprvController.java
 * @Description : 가입설계 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     정수진         최초생성
 * @ 2016.08.11     신미경         CSR-2016-0492 불필요 로그 정리
 * @ 2020.05.12     조은비         CSR-2020-0634 예외처리 보완
 * @ 2022.03.12     이정민         CSR-2022-0435 권한 체크 추가
 * @ 2023.12.05     이정민         CSR-2023-0668 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcProposalAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalAprvController.class);

	/** AcProposalAprvService */
	@Resource(name = "acProposalAprvService")
	private AcProposalAprvService acProposalAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가입설계 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acProposalAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acProposalAprv/list.do")
	public String retrieveAcProposalAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acProposalAprvService.retrieveAcProposalAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acProposalAprvService.retrieveAcProposalAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acProposalAprv/list";
	}

	/**
	 * 가입설계 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acProposalAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalAprv/form.do")
	public String addAcProposalAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acProposalAprvVO", new AcProposalAprvVO());
		return "ac/acProposalAprv/form";
	}

	/**
	 * 가입설계 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acProposalAprv/regist.do", method = RequestMethod.POST)
	public String addAcProposalAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcProposalAprvVO acProposalAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acProposalAprvVO", acProposalAprvVO);
			return "ac/acProposalAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acProposalAprvVO.setRegId(loginVO.getUserId());
		acProposalAprvVO.setUpdId(loginVO.getUserId());

		acProposalAprvService.registAcProposalAprv(acProposalAprvVO);
		status.setComplete();
		return "forward:/ac/acProposalAprv/list.do";
	}

	/**
	 * 가입설계 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acProposalAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalAprv/detail.do")
	public String updateAcProposalAprvView(@RequestParam("sel_proposalNo") String proposalNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcProposalAprvVO vo = new AcProposalAprvVO();
		vo.setProposalNo(proposalNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 acProposalAprvVO
		model.addAttribute(retrieveAcProposalAprv(vo, searchVO));
		return "ac/acProposalAprv/form";
	}

	/**
	 * 가입설계 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acProposalAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcProposalAprvVO retrieveAcProposalAprv(AcProposalAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acProposalAprvService.retrieveAcProposalAprv(vo);
	}

	/**
	 * 가입설계 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalAprv/modify.do")
	public String updateAcProposalAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcProposalAprvVO acProposalAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acProposalAprvVO", acProposalAprvVO);
			return "ac/acProposalAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acProposalAprvVO.setUpdId(loginVO.getUserId());

		acProposalAprvService.modifyAcProposalAprv(acProposalAprvVO);
		status.setComplete();
		return "forward:/ac/acProposalAprv/list.do";
	}

	/**
	 * 가입설계 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalAprv/remove.do")
	public String deleteAcProposalAprv(AcProposalAprvVO acProposalAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcProposalAprv : " + acProposalAprvVO.getProposalNo());
		acProposalAprvService.removeAcProposalAprv(acProposalAprvVO);
		status.setComplete();
		return "forward:/ac/acProposalAprv/list.do";
	}

}
