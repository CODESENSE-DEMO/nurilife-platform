package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowAprvService;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowAprvVO;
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
 * @Class Name : CbIvrFlowAprvController.java
 * @Description : ARS시나리오 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     윤태식         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbIvrFlowAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbIvrFlowAprvController.class);

	/** CbIvrFlowAprvService */
	@Resource(name = "cbIvrFlowAprvService")
	private CbIvrFlowAprvService cbIvrFlowAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * ARS시나리오 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbIvrFlowAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbIvrFlowAprvList.do")
	public String selectCbIvrFlowAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbIvrFlowAprvService.selectCbIvrFlowAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbIvrFlowAprvService.selectCbIvrFlowAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbIvrFlowAprvList";
	}

	/**
	 * ARS시나리오 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbIvrFlowAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbIvrFlowAprvView.do")
	public String addCbIvrFlowAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbIvrFlowAprvVO", new CbIvrFlowAprvVO());
		return "cb/cbIvrFlowAprvRegister";
	}

	/**
	 * ARS시나리오 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbIvrFlowAprv.do", method = RequestMethod.POST)
	public String addCbIvrFlowAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbIvrFlowAprvVO cbIvrFlowAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbIvrFlowAprvVO", cbIvrFlowAprvVO);
			return "cb/cbIvrFlowAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbIvrFlowAprvVO.setRegId(loginVO.getUserId());
		cbIvrFlowAprvVO.setUpdId(loginVO.getUserId());

		cbIvrFlowAprvService.insertCbIvrFlowAprv(cbIvrFlowAprvVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowAprvList.do";
	}

	/**
	 * ARS시나리오 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbIvrFlowAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbIvrFlowAprvView.do")
	public String updateCbIvrFlowAprvView(@RequestParam("sel_ivrFlowNo") String ivrFlowNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbIvrFlowAprvVO vo = new CbIvrFlowAprvVO();
		vo.setIvrFlowNo(ivrFlowNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 cbIvrFlowAprvVO
		model.addAttribute(selectCbIvrFlowAprv(vo, searchVO));
		return "cb/cbIvrFlowAprvRegister";
	}

	/**
	 * ARS시나리오 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbIvrFlowAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbIvrFlowAprvVO selectCbIvrFlowAprv(CbIvrFlowAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbIvrFlowAprvService.selectCbIvrFlowAprv(vo);
	}

	/**
	 * ARS시나리오 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbIvrFlowAprv.do")
	public String updateCbIvrFlowAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbIvrFlowAprvVO cbIvrFlowAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbIvrFlowAprvVO", cbIvrFlowAprvVO);
			return "cb/cbIvrFlowAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbIvrFlowAprvVO.setUpdId(loginVO.getUserId());

		cbIvrFlowAprvService.updateCbIvrFlowAprv(cbIvrFlowAprvVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowAprvList.do";
	}

	/**
	 * ARS시나리오 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbIvrFlowAprv.do")
	public String deleteCbIvrFlowAprv(CbIvrFlowAprvVO cbIvrFlowAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbIvrFlowAprv : " + cbIvrFlowAprvVO.getIvrFlowNo());
		cbIvrFlowAprvService.deleteCbIvrFlowAprv(cbIvrFlowAprvVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowAprvList.do";
	}

}
