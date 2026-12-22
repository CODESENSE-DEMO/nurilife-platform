package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfTargetAprvService;
import kr.co.nurilife.sfa.pf.service.PfTargetAprvVO;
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
 * @Class Name : PfTargetAprvController.java
 * @Description : 영업목표 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     한승우         최초생성
 * @ 2019.07.19     강민호         CSR-2019-0067 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfTargetAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetAprvController.class);

	/** PfTargetAprvService */
	@Resource(name = "pfTargetAprvService")
	private PfTargetAprvService pfTargetAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 영업목표 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfTargetAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfTargetAprv/list.do")
	public String retrievePfTargetAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfTargetAprvService.retrievePfTargetAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfTargetAprvService.retrievePfTargetAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfTargetAprv/list";
	}

	/**
	 * 영업목표 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfTargetAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetAprv/form.do")
	public String addPfTargetAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfTargetAprvVO", new PfTargetAprvVO());
		return "pf/pfTargetAprv/form";
	}

	/**
	 * 영업목표 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfTargetAprv/regist.do", method = RequestMethod.POST)
	public String addPfTargetAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfTargetAprvVO pfTargetAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfTargetAprvVO", pfTargetAprvVO);
			return "pf/pfTargetAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfTargetAprvVO.setRegId(loginVO.getUserId());
		pfTargetAprvVO.setUpdId(loginVO.getUserId());

		pfTargetAprvService.registPfTargetAprv(pfTargetAprvVO);
		status.setComplete();
		return "forward:/pf/pfTargetAprv/list.do";
	}

	/**
	 * 영업목표 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfTargetAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetAprv/detail.do")
	public String updatePfTargetAprvView(@RequestParam("sel_targetNo") String targetNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfTargetAprvVO vo = new PfTargetAprvVO();
		vo.setTargetNo(targetNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 pfTargetAprvVO
		model.addAttribute(retrievePfTargetAprv(vo, searchVO));
		return "pf/pfTargetAprv/form";
	}

	/**
	 * 영업목표 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfTargetAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfTargetAprvVO retrievePfTargetAprv(PfTargetAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfTargetAprvService.retrievePfTargetAprv(vo);
	}

	/**
	 * 영업목표 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetAprv/modify.do")
	public String updatePfTargetAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfTargetAprvVO pfTargetAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfTargetAprvVO", pfTargetAprvVO);
			return "pf/pfTargetAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfTargetAprvVO.setUpdId(loginVO.getUserId());

		pfTargetAprvService.modifyPfTargetAprv(pfTargetAprvVO);
		status.setComplete();
		return "forward:/pf/pfTargetAprv/list.do";
	}

	/**
	 * 영업목표 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetAprv/remove.do")
	public String deletePfTargetAprv(PfTargetAprvVO pfTargetAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfTargetAprv : " + pfTargetAprvVO.getTargetNo());
		pfTargetAprvService.removePfTargetAprv(pfTargetAprvVO);
		status.setComplete();
		return "forward:/pf/pfTargetAprv/list.do";
	}

}
