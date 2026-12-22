package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowService;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowVO;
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
 * @Class Name : CbIvrFlowController.java
 * @Description : ARS시나리오 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     장혜린         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbIvrFlowController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbIvrFlowController.class);

	/** CbIvrFlowService */
	@Resource(name = "cbIvrFlowService")
	private CbIvrFlowService cbIvrFlowService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * ARS시나리오 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbIvrFlowList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbIvrFlowList.do")
	public String selectCbIvrFlowList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbIvrFlowService.selectCbIvrFlowList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbIvrFlowService.selectCbIvrFlowListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbIvrFlowList";
	}

	/**
	 * ARS시나리오 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbIvrFlowRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbIvrFlowView.do")
	public String addCbIvrFlowView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbIvrFlowVO", new CbIvrFlowVO());
		return "cb/cbIvrFlowRegister";
	}

	/**
	 * ARS시나리오을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbIvrFlow.do", method = RequestMethod.POST)
	public String addCbIvrFlow(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbIvrFlowVO cbIvrFlowVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbIvrFlowVO", cbIvrFlowVO);
			return "cb/cbIvrFlowRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbIvrFlowVO.setRegId(loginVO.getUserId());
		cbIvrFlowVO.setUpdId(loginVO.getUserId());

		cbIvrFlowService.insertCbIvrFlow(cbIvrFlowVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowList.do";
	}

	/**
	 * ARS시나리오 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbIvrFlowRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbIvrFlowView.do")
	public String updateCbIvrFlowView(@RequestParam("sel_ivrFlowNo") String ivrFlowNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbIvrFlowVO vo = new CbIvrFlowVO();
		vo.setIvrFlowNo(ivrFlowNo);
		// 변수명은 CoC 에 따라 cbIvrFlowVO
		model.addAttribute(selectCbIvrFlow(vo, searchVO));
		return "cb/cbIvrFlowRegister";
	}

	/**
	 * ARS시나리오을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbIvrFlowVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbIvrFlowVO selectCbIvrFlow(CbIvrFlowVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbIvrFlowService.selectCbIvrFlow(vo);
	}

	/**
	 * ARS시나리오을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbIvrFlow.do")
	public String updateCbIvrFlow(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbIvrFlowVO cbIvrFlowVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbIvrFlowVO", cbIvrFlowVO);
			return "cb/cbIvrFlowRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbIvrFlowVO.setUpdId(loginVO.getUserId());

		cbIvrFlowService.updateCbIvrFlow(cbIvrFlowVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowList.do";
	}

	/**
	 * ARS시나리오을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbIvrFlow.do")
	public String deleteCbIvrFlow(CbIvrFlowVO cbIvrFlowVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbIvrFlow : " + cbIvrFlowVO.getIvrFlowNo());
		cbIvrFlowService.deleteCbIvrFlow(cbIvrFlowVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowList.do";
	}

}
