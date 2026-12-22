package kr.co.nurilife.ccs.qa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaEvaluationAprvService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationAprvVO;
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
 * @Class Name : QaEvaluationAprvController.java
 * @Description : 상담품질평가 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     윤태식         최초생성
 * @ 2016.01.19     강민호         CSR-2016-0439 상품 개정 반영
 * @ 2018.06.08     박지영         CSR-2018-0328 페이징 오류 수정
 * @ 2019.04.03     김성훈         CSR-2019-0321 신규 상품 대응
 * @ 2024.07.03     권혁진         CSR-2024-0094 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaEvaluationAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationAprvController.class);

	/** QaEvaluationAprvService */
	@Resource(name = "qaEvaluationAprvService")
	private QaEvaluationAprvService qaEvaluationAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담품질평가 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "qa/qaEvaluationAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/qaEvaluationAprvList.do")
	public String selectQaEvaluationAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = qaEvaluationAprvService.selectQaEvaluationAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = qaEvaluationAprvService.selectQaEvaluationAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "qa/qaEvaluationAprvList";
	}

	/**
	 * 상담품질평가 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaEvaluationAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/addQaEvaluationAprvView.do")
	public String addQaEvaluationAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("qaEvaluationAprvVO", new QaEvaluationAprvVO());
		return "qa/qaEvaluationAprvRegister";
	}

	/**
	 * 상담품질평가 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/addQaEvaluationAprv.do", method = RequestMethod.POST)
	public String addQaEvaluationAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaEvaluationAprvVO qaEvaluationAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaEvaluationAprvVO", qaEvaluationAprvVO);
			return "qa/qaEvaluationAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaEvaluationAprvVO.setRegId(loginVO.getUserId());
		qaEvaluationAprvVO.setUpdId(loginVO.getUserId());

		qaEvaluationAprvService.insertQaEvaluationAprv(qaEvaluationAprvVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationAprvList.do";
	}

	/**
	 * 상담품질평가 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaEvaluationAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaEvaluationAprvView.do")
	public String updateQaEvaluationAprvView(@RequestParam("sel_evalNo") String evalNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		QaEvaluationAprvVO vo = new QaEvaluationAprvVO();
		vo.setEvalNo(evalNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 qaEvaluationAprvVO
		model.addAttribute(selectQaEvaluationAprv(vo, searchVO));
		return "qa/qaEvaluationAprvRegister";
	}

	/**
	 * 상담품질평가 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("qaEvaluationAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public QaEvaluationAprvVO selectQaEvaluationAprv(QaEvaluationAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return qaEvaluationAprvService.selectQaEvaluationAprv(vo);
	}

	/**
	 * 상담품질평가 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaEvaluationAprv.do")
	public String updateQaEvaluationAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaEvaluationAprvVO qaEvaluationAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaEvaluationAprvVO", qaEvaluationAprvVO);
			return "qa/qaEvaluationAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaEvaluationAprvVO.setUpdId(loginVO.getUserId());

		qaEvaluationAprvService.updateQaEvaluationAprv(qaEvaluationAprvVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationAprvList.do";
	}

	/**
	 * 상담품질평가 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/deleteQaEvaluationAprv.do")
	public String deleteQaEvaluationAprv(QaEvaluationAprvVO qaEvaluationAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete QaEvaluationAprv : " + qaEvaluationAprvVO.getEvalNo());
		qaEvaluationAprvService.deleteQaEvaluationAprv(qaEvaluationAprvVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationAprvList.do";
	}

}
