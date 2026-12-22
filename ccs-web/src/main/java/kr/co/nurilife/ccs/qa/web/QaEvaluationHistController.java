package kr.co.nurilife.ccs.qa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaEvaluationHistService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationHistVO;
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
 * @Class Name : QaEvaluationHistController.java
 * @Description : 상담품질평가 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     서준호         최초생성
 * @ 2014.01.01     신미경         CSR-2014-0111 금감원 지적사항 반영
 * @ 2016.12.06     정수진         CSR-2016-0612 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaEvaluationHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationHistController.class);

	/** QaEvaluationHistService */
	@Resource(name = "qaEvaluationHistService")
	private QaEvaluationHistService qaEvaluationHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담품질평가 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "qa/qaEvaluationHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/qaEvaluationHistList.do")
	public String selectQaEvaluationHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = qaEvaluationHistService.selectQaEvaluationHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = qaEvaluationHistService.selectQaEvaluationHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "qa/qaEvaluationHistList";
	}

	/**
	 * 상담품질평가 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaEvaluationHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/addQaEvaluationHistView.do")
	public String addQaEvaluationHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("qaEvaluationHistVO", new QaEvaluationHistVO());
		return "qa/qaEvaluationHistRegister";
	}

	/**
	 * 상담품질평가 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/addQaEvaluationHist.do", method = RequestMethod.POST)
	public String addQaEvaluationHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaEvaluationHistVO qaEvaluationHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaEvaluationHistVO", qaEvaluationHistVO);
			return "qa/qaEvaluationHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaEvaluationHistVO.setRegId(loginVO.getUserId());
		qaEvaluationHistVO.setUpdId(loginVO.getUserId());

		qaEvaluationHistService.insertQaEvaluationHist(qaEvaluationHistVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationHistList.do";
	}

	/**
	 * 상담품질평가 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaEvaluationHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaEvaluationHistView.do")
	public String updateQaEvaluationHistView(@RequestParam("sel_evalNo") String evalNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		QaEvaluationHistVO vo = new QaEvaluationHistVO();
		vo.setEvalNo(evalNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 qaEvaluationHistVO
		model.addAttribute(selectQaEvaluationHist(vo, searchVO));
		return "qa/qaEvaluationHistRegister";
	}

	/**
	 * 상담품질평가 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("qaEvaluationHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public QaEvaluationHistVO selectQaEvaluationHist(QaEvaluationHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return qaEvaluationHistService.selectQaEvaluationHist(vo);
	}

	/**
	 * 상담품질평가 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaEvaluationHist.do")
	public String updateQaEvaluationHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaEvaluationHistVO qaEvaluationHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaEvaluationHistVO", qaEvaluationHistVO);
			return "qa/qaEvaluationHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaEvaluationHistVO.setUpdId(loginVO.getUserId());

		qaEvaluationHistService.updateQaEvaluationHist(qaEvaluationHistVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationHistList.do";
	}

	/**
	 * 상담품질평가 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/deleteQaEvaluationHist.do")
	public String deleteQaEvaluationHist(QaEvaluationHistVO qaEvaluationHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete QaEvaluationHist : " + qaEvaluationHistVO.getEvalNo());
		qaEvaluationHistService.deleteQaEvaluationHist(qaEvaluationHistVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationHistList.do";
	}

}
