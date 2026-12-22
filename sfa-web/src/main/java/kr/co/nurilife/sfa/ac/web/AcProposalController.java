package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcProposalService;
import kr.co.nurilife.sfa.ac.service.AcProposalVO;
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
 * @Class Name : AcProposalController.java
 * @Description : 가입설계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     정수진         최초생성
 * @ 2017.07.23     최동욱         CSR-2017-0661 페이징 오류 수정
 * @ 2018.02.13     박지영         CSR-2018-0660 성능 개선(인덱스 힌트 추가)
 * @ 2020.12.23     오지은         CSR-2020-0758 성능 개선(인덱스 힌트 추가)
 * @ 2021.08.14     정수진         CSR-2021-0546 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcProposalController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalController.class);

	/** AcProposalService */
	@Resource(name = "acProposalService")
	private AcProposalService acProposalService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가입설계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acProposal/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acProposal/list.do")
	public String retrieveAcProposalList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acProposalService.retrieveAcProposalList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acProposalService.retrieveAcProposalListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acProposal/list";
	}

	/**
	 * 가입설계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acProposal/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposal/form.do")
	public String addAcProposalView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acProposalVO", new AcProposalVO());
		return "ac/acProposal/form";
	}

	/**
	 * 가입설계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposal/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acProposal/regist.do", method = RequestMethod.POST)
	public String addAcProposal(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcProposalVO acProposalVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acProposalVO", acProposalVO);
			return "ac/acProposal/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acProposalVO.setRegId(loginVO.getUserId());
		acProposalVO.setUpdId(loginVO.getUserId());

		acProposalService.registAcProposal(acProposalVO);
		status.setComplete();
		return "forward:/ac/acProposal/list.do";
	}

	/**
	 * 가입설계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acProposal/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposal/detail.do")
	public String updateAcProposalView(@RequestParam("sel_proposalNo") String proposalNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcProposalVO vo = new AcProposalVO();
		vo.setProposalNo(proposalNo);
		// 변수명은 CoC 에 따라 acProposalVO
		model.addAttribute(retrieveAcProposal(vo, searchVO));
		return "ac/acProposal/form";
	}

	/**
	 * 가입설계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acProposalVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcProposalVO retrieveAcProposal(AcProposalVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acProposalService.retrieveAcProposal(vo);
	}

	/**
	 * 가입설계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposal/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposal/modify.do")
	public String updateAcProposal(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcProposalVO acProposalVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acProposalVO", acProposalVO);
			return "ac/acProposal/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acProposalVO.setUpdId(loginVO.getUserId());

		acProposalService.modifyAcProposal(acProposalVO);
		status.setComplete();
		return "forward:/ac/acProposal/list.do";
	}

	/**
	 * 가입설계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposal/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposal/remove.do")
	public String deleteAcProposal(AcProposalVO acProposalVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcProposal : " + acProposalVO.getProposalNo());
		acProposalService.removeAcProposal(acProposalVO);
		status.setComplete();
		return "forward:/ac/acProposal/list.do";
	}

}
