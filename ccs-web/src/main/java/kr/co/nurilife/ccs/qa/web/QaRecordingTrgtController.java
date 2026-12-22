package kr.co.nurilife.ccs.qa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaRecordingTrgtService;
import kr.co.nurilife.ccs.qa.service.QaRecordingTrgtVO;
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
 * @Class Name : QaRecordingTrgtController.java
 * @Description : 녹취 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     이정민         최초생성
 * @ 2018.09.05     정수진         CSR-2018-0283 금감원 지적사항 반영
 * @ 2022.07.22     윤태식         CSR-2022-0878 권한 체크 추가
 * @ 2022.11.16     조은비         CSR-2022-0705 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaRecordingTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingTrgtController.class);

	/** QaRecordingTrgtService */
	@Resource(name = "qaRecordingTrgtService")
	private QaRecordingTrgtService qaRecordingTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 녹취 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "qa/qaRecordingTrgtList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/qaRecordingTrgtList.do")
	public String selectQaRecordingTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = qaRecordingTrgtService.selectQaRecordingTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = qaRecordingTrgtService.selectQaRecordingTrgtListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "qa/qaRecordingTrgtList";
	}

	/**
	 * 녹취 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaRecordingTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/addQaRecordingTrgtView.do")
	public String addQaRecordingTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("qaRecordingTrgtVO", new QaRecordingTrgtVO());
		return "qa/qaRecordingTrgtRegister";
	}

	/**
	 * 녹취 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/addQaRecordingTrgt.do", method = RequestMethod.POST)
	public String addQaRecordingTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaRecordingTrgtVO qaRecordingTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaRecordingTrgtVO", qaRecordingTrgtVO);
			return "qa/qaRecordingTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaRecordingTrgtVO.setRegId(loginVO.getUserId());
		qaRecordingTrgtVO.setUpdId(loginVO.getUserId());

		qaRecordingTrgtService.insertQaRecordingTrgt(qaRecordingTrgtVO);
		status.setComplete();
		return "forward:/qa/qaRecordingTrgtList.do";
	}

	/**
	 * 녹취 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaRecordingTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaRecordingTrgtView.do")
	public String updateQaRecordingTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		QaRecordingTrgtVO vo = new QaRecordingTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 qaRecordingTrgtVO
		model.addAttribute(selectQaRecordingTrgt(vo, searchVO));
		return "qa/qaRecordingTrgtRegister";
	}

	/**
	 * 녹취 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("qaRecordingTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public QaRecordingTrgtVO selectQaRecordingTrgt(QaRecordingTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return qaRecordingTrgtService.selectQaRecordingTrgt(vo);
	}

	/**
	 * 녹취 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaRecordingTrgt.do")
	public String updateQaRecordingTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaRecordingTrgtVO qaRecordingTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaRecordingTrgtVO", qaRecordingTrgtVO);
			return "qa/qaRecordingTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaRecordingTrgtVO.setUpdId(loginVO.getUserId());

		qaRecordingTrgtService.updateQaRecordingTrgt(qaRecordingTrgtVO);
		status.setComplete();
		return "forward:/qa/qaRecordingTrgtList.do";
	}

	/**
	 * 녹취 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/deleteQaRecordingTrgt.do")
	public String deleteQaRecordingTrgt(QaRecordingTrgtVO qaRecordingTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete QaRecordingTrgt : " + qaRecordingTrgtVO.getExtrDt());
		qaRecordingTrgtService.deleteQaRecordingTrgt(qaRecordingTrgtVO);
		status.setComplete();
		return "forward:/qa/qaRecordingTrgtList.do";
	}

}
