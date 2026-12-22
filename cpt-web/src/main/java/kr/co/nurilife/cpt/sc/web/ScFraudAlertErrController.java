package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertErrService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertErrVO;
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
 * @Class Name : ScFraudAlertErrController.java
 * @Description : 이상거래탐지 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     오지은         최초생성
 * @ 2020.03.15     한승우         CSR-2020-0517 정렬순서 변경
 * @ 2021.09.14     이정민         CSR-2021-0043 컬럼 추가에 따른 수정
 * @ 2024.09.18     조은비         CSR-2024-0653 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScFraudAlertErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertErrController.class);

	/** ScFraudAlertErrService */
	@Resource(name = "scFraudAlertErrService")
	private ScFraudAlertErrService scFraudAlertErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이상거래탐지 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scFraudAlertErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scFraudAlertErr/list.do")
	public String retrieveScFraudAlertErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scFraudAlertErrService.retrieveScFraudAlertErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scFraudAlertErrService.retrieveScFraudAlertErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scFraudAlertErr/list";
	}

	/**
	 * 이상거래탐지 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scFraudAlertErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertErr/form.do")
	public String addScFraudAlertErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scFraudAlertErrVO", new ScFraudAlertErrVO());
		return "sc/scFraudAlertErr/form";
	}

	/**
	 * 이상거래탐지 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scFraudAlertErr/regist.do", method = RequestMethod.POST)
	public String addScFraudAlertErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScFraudAlertErrVO scFraudAlertErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scFraudAlertErrVO", scFraudAlertErrVO);
			return "sc/scFraudAlertErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scFraudAlertErrVO.setRegId(loginVO.getUserId());
		scFraudAlertErrVO.setUpdId(loginVO.getUserId());

		scFraudAlertErrService.registScFraudAlertErr(scFraudAlertErrVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertErr/list.do";
	}

	/**
	 * 이상거래탐지 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scFraudAlertErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertErr/detail.do")
	public String updateScFraudAlertErrView(@RequestParam("sel_alertNo") String alertNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScFraudAlertErrVO vo = new ScFraudAlertErrVO();
		vo.setAlertNo(alertNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 scFraudAlertErrVO
		model.addAttribute(retrieveScFraudAlertErr(vo, searchVO));
		return "sc/scFraudAlertErr/form";
	}

	/**
	 * 이상거래탐지 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scFraudAlertErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScFraudAlertErrVO retrieveScFraudAlertErr(ScFraudAlertErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scFraudAlertErrService.retrieveScFraudAlertErr(vo);
	}

	/**
	 * 이상거래탐지 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertErr/modify.do")
	public String updateScFraudAlertErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScFraudAlertErrVO scFraudAlertErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scFraudAlertErrVO", scFraudAlertErrVO);
			return "sc/scFraudAlertErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scFraudAlertErrVO.setUpdId(loginVO.getUserId());

		scFraudAlertErrService.modifyScFraudAlertErr(scFraudAlertErrVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertErr/list.do";
	}

	/**
	 * 이상거래탐지 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertErr/remove.do")
	public String deleteScFraudAlertErr(ScFraudAlertErrVO scFraudAlertErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScFraudAlertErr : " + scFraudAlertErrVO.getAlertNo());
		scFraudAlertErrService.removeScFraudAlertErr(scFraudAlertErrVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertErr/list.do";
	}

}
