package kr.co.nurilife.ccs.qa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaEvaluationService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationVO;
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
 * @Class Name : QaEvaluationController.java
 * @Description : 상담품질평가 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     권혁진         최초생성
 * @ 2017.05.27     정수진         CSR-2017-0317 권한 체크 추가
 * @ 2018.08.14     윤태식         CSR-2018-0825 불필요 로그 정리
 * @ 2022.02.17     조은비         CSR-2022-0182 금감원 지적사항 반영
 * @ 2024.04.12     오지은         CSR-2024-0036 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaEvaluationController {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationController.class);

	/** QaEvaluationService */
	@Resource(name = "qaEvaluationService")
	private QaEvaluationService qaEvaluationService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담품질평가 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "qa/qaEvaluationList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/qaEvaluationList.do")
	public String selectQaEvaluationList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = qaEvaluationService.selectQaEvaluationList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = qaEvaluationService.selectQaEvaluationListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "qa/qaEvaluationList";
	}

	/**
	 * 상담품질평가 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaEvaluationRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/addQaEvaluationView.do")
	public String addQaEvaluationView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("qaEvaluationVO", new QaEvaluationVO());
		return "qa/qaEvaluationRegister";
	}

	/**
	 * 상담품질평가을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/addQaEvaluation.do", method = RequestMethod.POST)
	public String addQaEvaluation(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaEvaluationVO qaEvaluationVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaEvaluationVO", qaEvaluationVO);
			return "qa/qaEvaluationRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaEvaluationVO.setRegId(loginVO.getUserId());
		qaEvaluationVO.setUpdId(loginVO.getUserId());

		qaEvaluationService.insertQaEvaluation(qaEvaluationVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationList.do";
	}

	/**
	 * 상담품질평가 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaEvaluationRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaEvaluationView.do")
	public String updateQaEvaluationView(@RequestParam("sel_evalNo") String evalNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		QaEvaluationVO vo = new QaEvaluationVO();
		vo.setEvalNo(evalNo);
		// 변수명은 CoC 에 따라 qaEvaluationVO
		model.addAttribute(selectQaEvaluation(vo, searchVO));
		return "qa/qaEvaluationRegister";
	}

	/**
	 * 상담품질평가을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("qaEvaluationVO") - 조회한 정보
	 * @exception Exception
	 */
	public QaEvaluationVO selectQaEvaluation(QaEvaluationVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return qaEvaluationService.selectQaEvaluation(vo);
	}

	/**
	 * 상담품질평가을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaEvaluation.do")
	public String updateQaEvaluation(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaEvaluationVO qaEvaluationVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaEvaluationVO", qaEvaluationVO);
			return "qa/qaEvaluationRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaEvaluationVO.setUpdId(loginVO.getUserId());

		qaEvaluationService.updateQaEvaluation(qaEvaluationVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationList.do";
	}

	/**
	 * 상담품질평가을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/deleteQaEvaluation.do")
	public String deleteQaEvaluation(QaEvaluationVO qaEvaluationVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete QaEvaluation : " + qaEvaluationVO.getEvalNo());
		qaEvaluationService.deleteQaEvaluation(qaEvaluationVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationList.do";
	}

}
