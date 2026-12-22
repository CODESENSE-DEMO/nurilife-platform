package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StEtlJobErrService;
import kr.co.nurilife.dws.st.service.StEtlJobErrVO;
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
 * @Class Name : StEtlJobErrController.java
 * @Description : 적재작업 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     정수진         최초생성
 * @ 2024.10.19     황보람         CSR-2024-0863 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StEtlJobErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StEtlJobErrController.class);

	/** StEtlJobErrService */
	@Resource(name = "stEtlJobErrService")
	private StEtlJobErrService stEtlJobErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 적재작업 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stEtlJobErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stEtlJobErr/list.do")
	public String retrieveStEtlJobErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stEtlJobErrService.retrieveStEtlJobErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stEtlJobErrService.retrieveStEtlJobErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stEtlJobErr/list";
	}

	/**
	 * 적재작업 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stEtlJobErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobErr/form.do")
	public String addStEtlJobErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stEtlJobErrVO", new StEtlJobErrVO());
		return "st/stEtlJobErr/form";
	}

	/**
	 * 적재작업 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stEtlJobErr/regist.do", method = RequestMethod.POST)
	public String addStEtlJobErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StEtlJobErrVO stEtlJobErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stEtlJobErrVO", stEtlJobErrVO);
			return "st/stEtlJobErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stEtlJobErrVO.setRegId(loginVO.getUserId());
		stEtlJobErrVO.setUpdId(loginVO.getUserId());

		stEtlJobErrService.registStEtlJobErr(stEtlJobErrVO);
		status.setComplete();
		return "forward:/st/stEtlJobErr/list.do";
	}

	/**
	 * 적재작업 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stEtlJobErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobErr/detail.do")
	public String updateStEtlJobErrView(@RequestParam("sel_etlJobNo") String etlJobNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StEtlJobErrVO vo = new StEtlJobErrVO();
		vo.setEtlJobNo(etlJobNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 stEtlJobErrVO
		model.addAttribute(retrieveStEtlJobErr(vo, searchVO));
		return "st/stEtlJobErr/form";
	}

	/**
	 * 적재작업 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stEtlJobErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public StEtlJobErrVO retrieveStEtlJobErr(StEtlJobErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stEtlJobErrService.retrieveStEtlJobErr(vo);
	}

	/**
	 * 적재작업 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobErr/modify.do")
	public String updateStEtlJobErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StEtlJobErrVO stEtlJobErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stEtlJobErrVO", stEtlJobErrVO);
			return "st/stEtlJobErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stEtlJobErrVO.setUpdId(loginVO.getUserId());

		stEtlJobErrService.modifyStEtlJobErr(stEtlJobErrVO);
		status.setComplete();
		return "forward:/st/stEtlJobErr/list.do";
	}

	/**
	 * 적재작업 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobErr/remove.do")
	public String deleteStEtlJobErr(StEtlJobErrVO stEtlJobErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StEtlJobErr : " + stEtlJobErrVO.getEtlJobNo());
		stEtlJobErrService.removeStEtlJobErr(stEtlJobErrVO);
		status.setComplete();
		return "forward:/st/stEtlJobErr/list.do";
	}

}
