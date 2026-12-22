package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfAwardAprvService;
import kr.co.nurilife.sfa.pf.service.PfAwardAprvVO;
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
 * @Class Name : PfAwardAprvController.java
 * @Description : 시상 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     윤태식         최초생성
 * @ 2023.08.15     권혁진         CSR-2023-0271 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfAwardAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardAprvController.class);

	/** PfAwardAprvService */
	@Resource(name = "pfAwardAprvService")
	private PfAwardAprvService pfAwardAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 시상 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfAwardAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfAwardAprv/list.do")
	public String retrievePfAwardAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfAwardAprvService.retrievePfAwardAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfAwardAprvService.retrievePfAwardAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfAwardAprv/list";
	}

	/**
	 * 시상 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfAwardAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardAprv/form.do")
	public String addPfAwardAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfAwardAprvVO", new PfAwardAprvVO());
		return "pf/pfAwardAprv/form";
	}

	/**
	 * 시상 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfAwardAprv/regist.do", method = RequestMethod.POST)
	public String addPfAwardAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfAwardAprvVO pfAwardAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfAwardAprvVO", pfAwardAprvVO);
			return "pf/pfAwardAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfAwardAprvVO.setRegId(loginVO.getUserId());
		pfAwardAprvVO.setUpdId(loginVO.getUserId());

		pfAwardAprvService.registPfAwardAprv(pfAwardAprvVO);
		status.setComplete();
		return "forward:/pf/pfAwardAprv/list.do";
	}

	/**
	 * 시상 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfAwardAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardAprv/detail.do")
	public String updatePfAwardAprvView(@RequestParam("sel_awardNo") String awardNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfAwardAprvVO vo = new PfAwardAprvVO();
		vo.setAwardNo(awardNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 pfAwardAprvVO
		model.addAttribute(retrievePfAwardAprv(vo, searchVO));
		return "pf/pfAwardAprv/form";
	}

	/**
	 * 시상 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfAwardAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfAwardAprvVO retrievePfAwardAprv(PfAwardAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfAwardAprvService.retrievePfAwardAprv(vo);
	}

	/**
	 * 시상 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardAprv/modify.do")
	public String updatePfAwardAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfAwardAprvVO pfAwardAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfAwardAprvVO", pfAwardAprvVO);
			return "pf/pfAwardAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfAwardAprvVO.setUpdId(loginVO.getUserId());

		pfAwardAprvService.modifyPfAwardAprv(pfAwardAprvVO);
		status.setComplete();
		return "forward:/pf/pfAwardAprv/list.do";
	}

	/**
	 * 시상 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardAprv/remove.do")
	public String deletePfAwardAprv(PfAwardAprvVO pfAwardAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfAwardAprv : " + pfAwardAprvVO.getAwardNo());
		pfAwardAprvService.removePfAwardAprv(pfAwardAprvVO);
		status.setComplete();
		return "forward:/pf/pfAwardAprv/list.do";
	}

}
