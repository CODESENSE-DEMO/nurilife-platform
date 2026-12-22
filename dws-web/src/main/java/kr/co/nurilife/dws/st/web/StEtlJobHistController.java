package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StEtlJobHistService;
import kr.co.nurilife.dws.st.service.StEtlJobHistVO;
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
 * @Class Name : StEtlJobHistController.java
 * @Description : 적재작업 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     정수진         최초생성
 * @ 2018.02.09     오지은         CSR-2018-0294 운영 오류 수정
 * @ 2018.12.21     임재현         CSR-2018-0527 페이징 오류 수정
 * @ 2023.10.19     윤태식         CSR-2023-0509 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StEtlJobHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StEtlJobHistController.class);

	/** StEtlJobHistService */
	@Resource(name = "stEtlJobHistService")
	private StEtlJobHistService stEtlJobHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 적재작업 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stEtlJobHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stEtlJobHist/list.do")
	public String retrieveStEtlJobHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stEtlJobHistService.retrieveStEtlJobHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stEtlJobHistService.retrieveStEtlJobHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stEtlJobHist/list";
	}

	/**
	 * 적재작업 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stEtlJobHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobHist/form.do")
	public String addStEtlJobHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stEtlJobHistVO", new StEtlJobHistVO());
		return "st/stEtlJobHist/form";
	}

	/**
	 * 적재작업 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stEtlJobHist/regist.do", method = RequestMethod.POST)
	public String addStEtlJobHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StEtlJobHistVO stEtlJobHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stEtlJobHistVO", stEtlJobHistVO);
			return "st/stEtlJobHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stEtlJobHistVO.setRegId(loginVO.getUserId());
		stEtlJobHistVO.setUpdId(loginVO.getUserId());

		stEtlJobHistService.registStEtlJobHist(stEtlJobHistVO);
		status.setComplete();
		return "forward:/st/stEtlJobHist/list.do";
	}

	/**
	 * 적재작업 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stEtlJobHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobHist/detail.do")
	public String updateStEtlJobHistView(@RequestParam("sel_etlJobNo") String etlJobNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StEtlJobHistVO vo = new StEtlJobHistVO();
		vo.setEtlJobNo(etlJobNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 stEtlJobHistVO
		model.addAttribute(retrieveStEtlJobHist(vo, searchVO));
		return "st/stEtlJobHist/form";
	}

	/**
	 * 적재작업 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stEtlJobHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public StEtlJobHistVO retrieveStEtlJobHist(StEtlJobHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stEtlJobHistService.retrieveStEtlJobHist(vo);
	}

	/**
	 * 적재작업 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobHist/modify.do")
	public String updateStEtlJobHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StEtlJobHistVO stEtlJobHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stEtlJobHistVO", stEtlJobHistVO);
			return "st/stEtlJobHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stEtlJobHistVO.setUpdId(loginVO.getUserId());

		stEtlJobHistService.modifyStEtlJobHist(stEtlJobHistVO);
		status.setComplete();
		return "forward:/st/stEtlJobHist/list.do";
	}

	/**
	 * 적재작업 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobHist/remove.do")
	public String deleteStEtlJobHist(StEtlJobHistVO stEtlJobHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StEtlJobHist : " + stEtlJobHistVO.getEtlJobNo());
		stEtlJobHistService.removeStEtlJobHist(stEtlJobHistVO);
		status.setComplete();
		return "forward:/st/stEtlJobHist/list.do";
	}

}
