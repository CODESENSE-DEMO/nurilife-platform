package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcProposalAtchService;
import kr.co.nurilife.sfa.ac.service.AcProposalAtchVO;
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
 * @Class Name : AcProposalAtchController.java
 * @Description : 가입설계 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     한승우         최초생성
 * @ 2018.04.04     신미경         CSR-2018-0779 검색조건 기본값 변경
 * @ 2019.09.09     윤태식         CSR-2019-0170 금감원 지적사항 반영
 * @ 2022.05.20     이정민         CSR-2022-0850 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcProposalAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalAtchController.class);

	/** AcProposalAtchService */
	@Resource(name = "acProposalAtchService")
	private AcProposalAtchService acProposalAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가입설계 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acProposalAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acProposalAtch/list.do")
	public String retrieveAcProposalAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acProposalAtchService.retrieveAcProposalAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acProposalAtchService.retrieveAcProposalAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acProposalAtch/list";
	}

	/**
	 * 가입설계 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acProposalAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalAtch/form.do")
	public String addAcProposalAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acProposalAtchVO", new AcProposalAtchVO());
		return "ac/acProposalAtch/form";
	}

	/**
	 * 가입설계 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acProposalAtch/regist.do", method = RequestMethod.POST)
	public String addAcProposalAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcProposalAtchVO acProposalAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acProposalAtchVO", acProposalAtchVO);
			return "ac/acProposalAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acProposalAtchVO.setRegId(loginVO.getUserId());
		acProposalAtchVO.setUpdId(loginVO.getUserId());

		acProposalAtchService.registAcProposalAtch(acProposalAtchVO);
		status.setComplete();
		return "forward:/ac/acProposalAtch/list.do";
	}

	/**
	 * 가입설계 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acProposalAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalAtch/detail.do")
	public String updateAcProposalAtchView(@RequestParam("sel_proposalNo") String proposalNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcProposalAtchVO vo = new AcProposalAtchVO();
		vo.setProposalNo(proposalNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 acProposalAtchVO
		model.addAttribute(retrieveAcProposalAtch(vo, searchVO));
		return "ac/acProposalAtch/form";
	}

	/**
	 * 가입설계 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acProposalAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcProposalAtchVO retrieveAcProposalAtch(AcProposalAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acProposalAtchService.retrieveAcProposalAtch(vo);
	}

	/**
	 * 가입설계 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalAtch/modify.do")
	public String updateAcProposalAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcProposalAtchVO acProposalAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acProposalAtchVO", acProposalAtchVO);
			return "ac/acProposalAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acProposalAtchVO.setUpdId(loginVO.getUserId());

		acProposalAtchService.modifyAcProposalAtch(acProposalAtchVO);
		status.setComplete();
		return "forward:/ac/acProposalAtch/list.do";
	}

	/**
	 * 가입설계 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acProposalAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acProposalAtch/remove.do")
	public String deleteAcProposalAtch(AcProposalAtchVO acProposalAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcProposalAtch : " + acProposalAtchVO.getProposalNo());
		acProposalAtchService.removeAcProposalAtch(acProposalAtchVO);
		status.setComplete();
		return "forward:/ac/acProposalAtch/list.do";
	}

}
