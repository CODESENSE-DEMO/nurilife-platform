package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmContTransferErrService;
import kr.co.nurilife.sfa.rm.service.RmContTransferErrVO;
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
 * @Class Name : RmContTransferErrController.java
 * @Description : 계약이관 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     이정민         최초생성
 * @ 2016.07.17     최동욱         CSR-2016-0787 신규 상품 대응
 * @ 2016.08.12     김성훈         CSR-2016-0611 컬럼 추가에 따른 수정
 * @ 2018.03.28     권혁진         CSR-2018-0148 권한 체크 추가
 * @ 2023.06.24     오지은         CSR-2023-0736 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmContTransferErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferErrController.class);

	/** RmContTransferErrService */
	@Resource(name = "rmContTransferErrService")
	private RmContTransferErrService rmContTransferErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약이관 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmContTransferErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmContTransferErr/list.do")
	public String retrieveRmContTransferErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmContTransferErrService.retrieveRmContTransferErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmContTransferErrService.retrieveRmContTransferErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmContTransferErr/list";
	}

	/**
	 * 계약이관 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmContTransferErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferErr/form.do")
	public String addRmContTransferErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmContTransferErrVO", new RmContTransferErrVO());
		return "rm/rmContTransferErr/form";
	}

	/**
	 * 계약이관 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmContTransferErr/regist.do", method = RequestMethod.POST)
	public String addRmContTransferErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmContTransferErrVO rmContTransferErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmContTransferErrVO", rmContTransferErrVO);
			return "rm/rmContTransferErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmContTransferErrVO.setRegId(loginVO.getUserId());
		rmContTransferErrVO.setUpdId(loginVO.getUserId());

		rmContTransferErrService.registRmContTransferErr(rmContTransferErrVO);
		status.setComplete();
		return "forward:/rm/rmContTransferErr/list.do";
	}

	/**
	 * 계약이관 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmContTransferErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferErr/detail.do")
	public String updateRmContTransferErrView(@RequestParam("sel_contTransferNo") String contTransferNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmContTransferErrVO vo = new RmContTransferErrVO();
		vo.setContTransferNo(contTransferNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 rmContTransferErrVO
		model.addAttribute(retrieveRmContTransferErr(vo, searchVO));
		return "rm/rmContTransferErr/form";
	}

	/**
	 * 계약이관 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmContTransferErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmContTransferErrVO retrieveRmContTransferErr(RmContTransferErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmContTransferErrService.retrieveRmContTransferErr(vo);
	}

	/**
	 * 계약이관 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferErr/modify.do")
	public String updateRmContTransferErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmContTransferErrVO rmContTransferErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmContTransferErrVO", rmContTransferErrVO);
			return "rm/rmContTransferErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmContTransferErrVO.setUpdId(loginVO.getUserId());

		rmContTransferErrService.modifyRmContTransferErr(rmContTransferErrVO);
		status.setComplete();
		return "forward:/rm/rmContTransferErr/list.do";
	}

	/**
	 * 계약이관 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferErr/remove.do")
	public String deleteRmContTransferErr(RmContTransferErrVO rmContTransferErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmContTransferErr : " + rmContTransferErrVO.getContTransferNo());
		rmContTransferErrService.removeRmContTransferErr(rmContTransferErrVO);
		status.setComplete();
		return "forward:/rm/rmContTransferErr/list.do";
	}

}
