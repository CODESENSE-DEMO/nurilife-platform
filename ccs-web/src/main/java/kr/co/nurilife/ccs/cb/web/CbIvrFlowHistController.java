package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowHistService;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowHistVO;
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
 * @Class Name : CbIvrFlowHistController.java
 * @Description : ARS시나리오 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     오지은         최초생성
 * @ 2015.04.18     오지은         CSR-2015-0153 화면 항목 변경
 * @ 2017.02.20     윤태식         CSR-2017-0581 성능 개선(인덱스 힌트 추가)
 * @ 2017.03.01     조은비         CSR-2017-0754 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbIvrFlowHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbIvrFlowHistController.class);

	/** CbIvrFlowHistService */
	@Resource(name = "cbIvrFlowHistService")
	private CbIvrFlowHistService cbIvrFlowHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * ARS시나리오 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbIvrFlowHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbIvrFlowHistList.do")
	public String selectCbIvrFlowHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbIvrFlowHistService.selectCbIvrFlowHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbIvrFlowHistService.selectCbIvrFlowHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbIvrFlowHistList";
	}

	/**
	 * ARS시나리오 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbIvrFlowHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbIvrFlowHistView.do")
	public String addCbIvrFlowHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbIvrFlowHistVO", new CbIvrFlowHistVO());
		return "cb/cbIvrFlowHistRegister";
	}

	/**
	 * ARS시나리오 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbIvrFlowHist.do", method = RequestMethod.POST)
	public String addCbIvrFlowHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbIvrFlowHistVO cbIvrFlowHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbIvrFlowHistVO", cbIvrFlowHistVO);
			return "cb/cbIvrFlowHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbIvrFlowHistVO.setRegId(loginVO.getUserId());
		cbIvrFlowHistVO.setUpdId(loginVO.getUserId());

		cbIvrFlowHistService.insertCbIvrFlowHist(cbIvrFlowHistVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowHistList.do";
	}

	/**
	 * ARS시나리오 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbIvrFlowHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbIvrFlowHistView.do")
	public String updateCbIvrFlowHistView(@RequestParam("sel_ivrFlowNo") String ivrFlowNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbIvrFlowHistVO vo = new CbIvrFlowHistVO();
		vo.setIvrFlowNo(ivrFlowNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 cbIvrFlowHistVO
		model.addAttribute(selectCbIvrFlowHist(vo, searchVO));
		return "cb/cbIvrFlowHistRegister";
	}

	/**
	 * ARS시나리오 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbIvrFlowHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbIvrFlowHistVO selectCbIvrFlowHist(CbIvrFlowHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbIvrFlowHistService.selectCbIvrFlowHist(vo);
	}

	/**
	 * ARS시나리오 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbIvrFlowHist.do")
	public String updateCbIvrFlowHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbIvrFlowHistVO cbIvrFlowHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbIvrFlowHistVO", cbIvrFlowHistVO);
			return "cb/cbIvrFlowHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbIvrFlowHistVO.setUpdId(loginVO.getUserId());

		cbIvrFlowHistService.updateCbIvrFlowHist(cbIvrFlowHistVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowHistList.do";
	}

	/**
	 * ARS시나리오 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbIvrFlowHist.do")
	public String deleteCbIvrFlowHist(CbIvrFlowHistVO cbIvrFlowHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbIvrFlowHist : " + cbIvrFlowHistVO.getIvrFlowNo());
		cbIvrFlowHistService.deleteCbIvrFlowHist(cbIvrFlowHistVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowHistList.do";
	}

}
