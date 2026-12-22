package kr.co.nurilife.ccs.qa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaEvaluationDtlService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationDtlVO;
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
 * @Class Name : QaEvaluationDtlController.java
 * @Description : 상담품질평가 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     한승우         최초생성
 * @ 2014.11.27     한승우         CSR-2014-0344 금감원 지적사항 반영
 * @ 2019.07.06     임재현         CSR-2019-0807 정렬순서 변경
 * @ 2020.07.12     신미경         CSR-2020-0817 검색조건 기본값 변경
 * @ 2023.09.13     최동욱         CSR-2023-0616 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaEvaluationDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationDtlController.class);

	/** QaEvaluationDtlService */
	@Resource(name = "qaEvaluationDtlService")
	private QaEvaluationDtlService qaEvaluationDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담품질평가 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "qa/qaEvaluationDtlList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/qaEvaluationDtlList.do")
	public String selectQaEvaluationDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = qaEvaluationDtlService.selectQaEvaluationDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = qaEvaluationDtlService.selectQaEvaluationDtlListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "qa/qaEvaluationDtlList";
	}

	/**
	 * 상담품질평가 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaEvaluationDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/addQaEvaluationDtlView.do")
	public String addQaEvaluationDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("qaEvaluationDtlVO", new QaEvaluationDtlVO());
		return "qa/qaEvaluationDtlRegister";
	}

	/**
	 * 상담품질평가 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/addQaEvaluationDtl.do", method = RequestMethod.POST)
	public String addQaEvaluationDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaEvaluationDtlVO qaEvaluationDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaEvaluationDtlVO", qaEvaluationDtlVO);
			return "qa/qaEvaluationDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaEvaluationDtlVO.setRegId(loginVO.getUserId());
		qaEvaluationDtlVO.setUpdId(loginVO.getUserId());

		qaEvaluationDtlService.insertQaEvaluationDtl(qaEvaluationDtlVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationDtlList.do";
	}

	/**
	 * 상담품질평가 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaEvaluationDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaEvaluationDtlView.do")
	public String updateQaEvaluationDtlView(@RequestParam("sel_evalNo") String evalNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		QaEvaluationDtlVO vo = new QaEvaluationDtlVO();
		vo.setEvalNo(evalNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 qaEvaluationDtlVO
		model.addAttribute(selectQaEvaluationDtl(vo, searchVO));
		return "qa/qaEvaluationDtlRegister";
	}

	/**
	 * 상담품질평가 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("qaEvaluationDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public QaEvaluationDtlVO selectQaEvaluationDtl(QaEvaluationDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return qaEvaluationDtlService.selectQaEvaluationDtl(vo);
	}

	/**
	 * 상담품질평가 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaEvaluationDtl.do")
	public String updateQaEvaluationDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaEvaluationDtlVO qaEvaluationDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaEvaluationDtlVO", qaEvaluationDtlVO);
			return "qa/qaEvaluationDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaEvaluationDtlVO.setUpdId(loginVO.getUserId());

		qaEvaluationDtlService.updateQaEvaluationDtl(qaEvaluationDtlVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationDtlList.do";
	}

	/**
	 * 상담품질평가 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/deleteQaEvaluationDtl.do")
	public String deleteQaEvaluationDtl(QaEvaluationDtlVO qaEvaluationDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete QaEvaluationDtl : " + qaEvaluationDtlVO.getEvalNo());
		qaEvaluationDtlService.deleteQaEvaluationDtl(qaEvaluationDtlVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationDtlList.do";
	}

}
