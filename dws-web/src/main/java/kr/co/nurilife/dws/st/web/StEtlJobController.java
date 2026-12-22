package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StEtlJobService;
import kr.co.nurilife.dws.st.service.StEtlJobVO;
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
 * @Class Name : StEtlJobController.java
 * @Description : 적재작업 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     박지영         최초생성
 * @ 2018.06.10     박지영         CSR-2018-0379 화면 항목 변경
 * @ 2020.02.28     조은비         CSR-2020-0336 불필요 로그 정리
 * @ 2022.04.20     정수진         CSR-2022-0262 페이징 오류 수정
 * @ 2024.05.24     장혜린         CSR-2024-0695 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StEtlJobController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StEtlJobController.class);

	/** StEtlJobService */
	@Resource(name = "stEtlJobService")
	private StEtlJobService stEtlJobService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 적재작업 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stEtlJob/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stEtlJob/list.do")
	public String retrieveStEtlJobList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stEtlJobService.retrieveStEtlJobList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stEtlJobService.retrieveStEtlJobListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stEtlJob/list";
	}

	/**
	 * 적재작업 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stEtlJob/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJob/form.do")
	public String addStEtlJobView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stEtlJobVO", new StEtlJobVO());
		return "st/stEtlJob/form";
	}

	/**
	 * 적재작업을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJob/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stEtlJob/regist.do", method = RequestMethod.POST)
	public String addStEtlJob(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StEtlJobVO stEtlJobVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stEtlJobVO", stEtlJobVO);
			return "st/stEtlJob/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stEtlJobVO.setRegId(loginVO.getUserId());
		stEtlJobVO.setUpdId(loginVO.getUserId());

		stEtlJobService.registStEtlJob(stEtlJobVO);
		status.setComplete();
		return "forward:/st/stEtlJob/list.do";
	}

	/**
	 * 적재작업 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stEtlJob/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJob/detail.do")
	public String updateStEtlJobView(@RequestParam("sel_etlJobNo") String etlJobNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StEtlJobVO vo = new StEtlJobVO();
		vo.setEtlJobNo(etlJobNo);
		// 변수명은 CoC 에 따라 stEtlJobVO
		model.addAttribute(retrieveStEtlJob(vo, searchVO));
		return "st/stEtlJob/form";
	}

	/**
	 * 적재작업을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stEtlJobVO") - 조회한 정보
	 * @exception Exception
	 */
	public StEtlJobVO retrieveStEtlJob(StEtlJobVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stEtlJobService.retrieveStEtlJob(vo);
	}

	/**
	 * 적재작업을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJob/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJob/modify.do")
	public String updateStEtlJob(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StEtlJobVO stEtlJobVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stEtlJobVO", stEtlJobVO);
			return "st/stEtlJob/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stEtlJobVO.setUpdId(loginVO.getUserId());

		stEtlJobService.modifyStEtlJob(stEtlJobVO);
		status.setComplete();
		return "forward:/st/stEtlJob/list.do";
	}

	/**
	 * 적재작업을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJob/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJob/remove.do")
	public String deleteStEtlJob(StEtlJobVO stEtlJobVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StEtlJob : " + stEtlJobVO.getEtlJobNo());
		stEtlJobService.removeStEtlJob(stEtlJobVO);
		status.setComplete();
		return "forward:/st/stEtlJob/list.do";
	}

}
