package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmContTransferDtlService;
import kr.co.nurilife.sfa.rm.service.RmContTransferDtlVO;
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
 * @Class Name : RmContTransferDtlController.java
 * @Description : 계약이관 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     강민호         최초생성
 * @ 2016.09.06     최동욱         CSR-2016-0750 컬럼 추가에 따른 수정
 * @ 2023.09.06     권혁진         CSR-2023-0420 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmContTransferDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferDtlController.class);

	/** RmContTransferDtlService */
	@Resource(name = "rmContTransferDtlService")
	private RmContTransferDtlService rmContTransferDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약이관 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmContTransferDtl/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmContTransferDtl/list.do")
	public String retrieveRmContTransferDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmContTransferDtlService.retrieveRmContTransferDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmContTransferDtlService.retrieveRmContTransferDtlListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmContTransferDtl/list";
	}

	/**
	 * 계약이관 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmContTransferDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferDtl/form.do")
	public String addRmContTransferDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmContTransferDtlVO", new RmContTransferDtlVO());
		return "rm/rmContTransferDtl/form";
	}

	/**
	 * 계약이관 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmContTransferDtl/regist.do", method = RequestMethod.POST)
	public String addRmContTransferDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmContTransferDtlVO rmContTransferDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmContTransferDtlVO", rmContTransferDtlVO);
			return "rm/rmContTransferDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmContTransferDtlVO.setRegId(loginVO.getUserId());
		rmContTransferDtlVO.setUpdId(loginVO.getUserId());

		rmContTransferDtlService.registRmContTransferDtl(rmContTransferDtlVO);
		status.setComplete();
		return "forward:/rm/rmContTransferDtl/list.do";
	}

	/**
	 * 계약이관 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmContTransferDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferDtl/detail.do")
	public String updateRmContTransferDtlView(@RequestParam("sel_contTransferNo") String contTransferNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmContTransferDtlVO vo = new RmContTransferDtlVO();
		vo.setContTransferNo(contTransferNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 rmContTransferDtlVO
		model.addAttribute(retrieveRmContTransferDtl(vo, searchVO));
		return "rm/rmContTransferDtl/form";
	}

	/**
	 * 계약이관 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmContTransferDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmContTransferDtlVO retrieveRmContTransferDtl(RmContTransferDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmContTransferDtlService.retrieveRmContTransferDtl(vo);
	}

	/**
	 * 계약이관 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferDtl/modify.do")
	public String updateRmContTransferDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmContTransferDtlVO rmContTransferDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmContTransferDtlVO", rmContTransferDtlVO);
			return "rm/rmContTransferDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmContTransferDtlVO.setUpdId(loginVO.getUserId());

		rmContTransferDtlService.modifyRmContTransferDtl(rmContTransferDtlVO);
		status.setComplete();
		return "forward:/rm/rmContTransferDtl/list.do";
	}

	/**
	 * 계약이관 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferDtl/remove.do")
	public String deleteRmContTransferDtl(RmContTransferDtlVO rmContTransferDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmContTransferDtl : " + rmContTransferDtlVO.getContTransferNo());
		rmContTransferDtlService.removeRmContTransferDtl(rmContTransferDtlVO);
		status.setComplete();
		return "forward:/rm/rmContTransferDtl/list.do";
	}

}
