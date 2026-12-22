package kr.co.nurilife.ccs.qa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaEvaluationMonClsService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationMonClsVO;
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
 * @Class Name : QaEvaluationMonClsController.java
 * @Description : 상담품질평가 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     박지영         최초생성
 * @ 2017.01.03     조은비         CSR-2017-0021 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaEvaluationMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationMonClsController.class);

	/** QaEvaluationMonClsService */
	@Resource(name = "qaEvaluationMonClsService")
	private QaEvaluationMonClsService qaEvaluationMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담품질평가 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "qa/qaEvaluationMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/qaEvaluationMonClsList.do")
	public String selectQaEvaluationMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = qaEvaluationMonClsService.selectQaEvaluationMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = qaEvaluationMonClsService.selectQaEvaluationMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "qa/qaEvaluationMonClsList";
	}

	/**
	 * 상담품질평가 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaEvaluationMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/addQaEvaluationMonClsView.do")
	public String addQaEvaluationMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("qaEvaluationMonClsVO", new QaEvaluationMonClsVO());
		return "qa/qaEvaluationMonClsRegister";
	}

	/**
	 * 상담품질평가 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/addQaEvaluationMonCls.do", method = RequestMethod.POST)
	public String addQaEvaluationMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaEvaluationMonClsVO qaEvaluationMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaEvaluationMonClsVO", qaEvaluationMonClsVO);
			return "qa/qaEvaluationMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaEvaluationMonClsVO.setRegId(loginVO.getUserId());
		qaEvaluationMonClsVO.setUpdId(loginVO.getUserId());

		qaEvaluationMonClsService.insertQaEvaluationMonCls(qaEvaluationMonClsVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationMonClsList.do";
	}

	/**
	 * 상담품질평가 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaEvaluationMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaEvaluationMonClsView.do")
	public String updateQaEvaluationMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		QaEvaluationMonClsVO vo = new QaEvaluationMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 qaEvaluationMonClsVO
		model.addAttribute(selectQaEvaluationMonCls(vo, searchVO));
		return "qa/qaEvaluationMonClsRegister";
	}

	/**
	 * 상담품질평가 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("qaEvaluationMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public QaEvaluationMonClsVO selectQaEvaluationMonCls(QaEvaluationMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return qaEvaluationMonClsService.selectQaEvaluationMonCls(vo);
	}

	/**
	 * 상담품질평가 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaEvaluationMonCls.do")
	public String updateQaEvaluationMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaEvaluationMonClsVO qaEvaluationMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaEvaluationMonClsVO", qaEvaluationMonClsVO);
			return "qa/qaEvaluationMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaEvaluationMonClsVO.setUpdId(loginVO.getUserId());

		qaEvaluationMonClsService.updateQaEvaluationMonCls(qaEvaluationMonClsVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationMonClsList.do";
	}

	/**
	 * 상담품질평가 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaEvaluationMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/deleteQaEvaluationMonCls.do")
	public String deleteQaEvaluationMonCls(QaEvaluationMonClsVO qaEvaluationMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete QaEvaluationMonCls : " + qaEvaluationMonClsVO.getCloseYm());
		qaEvaluationMonClsService.deleteQaEvaluationMonCls(qaEvaluationMonClsVO);
		status.setComplete();
		return "forward:/qa/qaEvaluationMonClsList.do";
	}

}
