package kr.co.nurilife.nbs.cl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cl.service.ClInvestigationService;
import kr.co.nurilife.nbs.cl.service.ClInvestigationVO;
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
 * @Class Name : ClInvestigationController.java
 * @Description : 보험금조사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.02     강민호         최초생성
 * @ 2018.11.09     권혁진         CSR-2018-0468 컬럼 추가에 따른 수정
 * @ 2022.08.16     신미경         CSR-2022-0244 신규 상품 대응
 * @ 2023.08.03     박지영         CSR-2023-0512 차세대 전환 대응
 * @ 2024.10.28     정수진         CSR-2024-0480 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ClInvestigationController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ClInvestigationController.class);

	/** ClInvestigationService */
	@Resource(name = "clInvestigationService")
	private ClInvestigationService clInvestigationService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험금조사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cl/clInvestigation/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clInvestigation/list.do")
	public String retrieveClInvestigationList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = clInvestigationService.retrieveClInvestigationList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = clInvestigationService.retrieveClInvestigationListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cl/clInvestigation/list";
	}

	/**
	 * 보험금조사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cl/clInvestigation/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clInvestigation/form.do", method = RequestMethod.GET)
	public String addClInvestigationView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("clInvestigationVO", new ClInvestigationVO());
		return "cl/clInvestigation/form";
	}

	/**
	 * 보험금조사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clInvestigation/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clInvestigation/regist.do", method = RequestMethod.POST)
	public String addClInvestigation(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ClInvestigationVO clInvestigationVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("clInvestigationVO", clInvestigationVO);
			return "cl/clInvestigation/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		clInvestigationVO.setRegId(loginVO.getUserId());
		clInvestigationVO.setUpdId(loginVO.getUserId());

		clInvestigationService.registClInvestigation(clInvestigationVO);
		status.setComplete();
		return "forward:/cl/clInvestigation/list.do";
	}

	/**
	 * 보험금조사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cl/clInvestigation/form"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clInvestigation/detail.do")
	public String updateClInvestigationView(@RequestParam("sel_claimNo") String claimNo, @RequestParam("sel_investSeq") String investSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ClInvestigationVO vo = new ClInvestigationVO();
		vo.setClaimNo(claimNo);
		vo.setInvestSeq(investSeq);
		// 변수명은 CoC 에 따라 clInvestigationVO
		model.addAttribute(retrieveClInvestigation(vo, searchVO));
		return "cl/clInvestigation/form";
	}

	/**
	 * 보험금조사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClInvestigationVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("clInvestigationVO") - 조회한 정보
	 * @exception Exception
	 */
	public ClInvestigationVO retrieveClInvestigation(ClInvestigationVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return clInvestigationService.retrieveClInvestigation(vo);
	}

	/**
	 * 보험금조사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clInvestigation/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clInvestigation/modify.do")
	public String updateClInvestigation(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ClInvestigationVO clInvestigationVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("clInvestigationVO", clInvestigationVO);
			return "cl/clInvestigation/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		clInvestigationVO.setUpdId(loginVO.getUserId());

		clInvestigationService.modifyClInvestigation(clInvestigationVO);
		status.setComplete();
		return "forward:/cl/clInvestigation/list.do";
	}

	/**
	 * 보험금조사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clInvestigation/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clInvestigation/remove.do")
	public String deleteClInvestigation(ClInvestigationVO clInvestigationVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ClInvestigation : " + clInvestigationVO.getClaimNo());
		clInvestigationService.removeClInvestigation(clInvestigationVO);
		status.setComplete();
		return "forward:/cl/clInvestigation/list.do";
	}

}
