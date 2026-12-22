package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcProposalHistService;
import kr.co.nurilife.sfa.ac.service.AcProposalHistVO;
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
 * @Class Name : AcProposalHistController.java
 * @Description : 가입설계 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     윤태식         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcProposalHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalHistController.class);

	/** AcProposalHistService */
	@Resource(name = "acProposalHistService")
	private AcProposalHistService acProposalHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가입설계 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acProposalHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acProposalHist/list.do")
	public String retrieveAcProposalHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acProposalHistService.retrieveAcProposalHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acProposalHistService.retrieveAcProposalHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acProposalHist/list";
	}

	/**
	 * 가입설계 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acProposalHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalHist/form.do")
	public String addAcProposalHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acProposalHistVO", new AcProposalHistVO());
		return "ac/acProposalHist/form";
	}

	/**
	 * 가입설계 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acProposalHist/regist.do", method = RequestMethod.POST)
	public String addAcProposalHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcProposalHistVO acProposalHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acProposalHistVO", acProposalHistVO);
			return "ac/acProposalHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acProposalHistVO.setRegId(loginVO.getUserId());
		acProposalHistVO.setUpdId(loginVO.getUserId());

		acProposalHistService.registAcProposalHist(acProposalHistVO);
		status.setComplete();
		return "forward:/ac/acProposalHist/list.do";
	}

	/**
	 * 가입설계 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acProposalHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalHist/detail.do")
	public String updateAcProposalHistView(@RequestParam("sel_proposalNo") String proposalNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcProposalHistVO vo = new AcProposalHistVO();
		vo.setProposalNo(proposalNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 acProposalHistVO
		model.addAttribute(retrieveAcProposalHist(vo, searchVO));
		return "ac/acProposalHist/form";
	}

	/**
	 * 가입설계 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acProposalHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcProposalHistVO retrieveAcProposalHist(AcProposalHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acProposalHistService.retrieveAcProposalHist(vo);
	}

	/**
	 * 가입설계 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalHist/modify.do")
	public String updateAcProposalHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcProposalHistVO acProposalHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acProposalHistVO", acProposalHistVO);
			return "ac/acProposalHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acProposalHistVO.setUpdId(loginVO.getUserId());

		acProposalHistService.modifyAcProposalHist(acProposalHistVO);
		status.setComplete();
		return "forward:/ac/acProposalHist/list.do";
	}

	/**
	 * 가입설계 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalHist/remove.do")
	public String deleteAcProposalHist(AcProposalHistVO acProposalHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcProposalHist : " + acProposalHistVO.getProposalNo());
		acProposalHistService.removeAcProposalHist(acProposalHistVO);
		status.setComplete();
		return "forward:/ac/acProposalHist/list.do";
	}

}
