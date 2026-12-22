package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtJobRequestTrgtService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestTrgtVO;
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
 * @Class Name : CtJobRequestTrgtController.java
 * @Description : 업무의뢰 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     황보람         최초생성
 * @ 2020.09.26     조은비         CSR-2020-0373 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtJobRequestTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestTrgtController.class);

	/** CtJobRequestTrgtService */
	@Resource(name = "ctJobRequestTrgtService")
	private CtJobRequestTrgtService ctJobRequestTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 업무의뢰 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctJobRequestTrgtList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctJobRequestTrgtList.do")
	public String selectCtJobRequestTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctJobRequestTrgtService.selectCtJobRequestTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctJobRequestTrgtService.selectCtJobRequestTrgtListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctJobRequestTrgtList";
	}

	/**
	 * 업무의뢰 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctJobRequestTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtJobRequestTrgtView.do")
	public String addCtJobRequestTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctJobRequestTrgtVO", new CtJobRequestTrgtVO());
		return "ct/ctJobRequestTrgtRegister";
	}

	/**
	 * 업무의뢰 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtJobRequestTrgt.do", method = RequestMethod.POST)
	public String addCtJobRequestTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtJobRequestTrgtVO ctJobRequestTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctJobRequestTrgtVO", ctJobRequestTrgtVO);
			return "ct/ctJobRequestTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctJobRequestTrgtVO.setRegId(loginVO.getUserId());
		ctJobRequestTrgtVO.setUpdId(loginVO.getUserId());

		ctJobRequestTrgtService.insertCtJobRequestTrgt(ctJobRequestTrgtVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestTrgtList.do";
	}

	/**
	 * 업무의뢰 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctJobRequestTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtJobRequestTrgtView.do")
	public String updateCtJobRequestTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtJobRequestTrgtVO vo = new CtJobRequestTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 ctJobRequestTrgtVO
		model.addAttribute(selectCtJobRequestTrgt(vo, searchVO));
		return "ct/ctJobRequestTrgtRegister";
	}

	/**
	 * 업무의뢰 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctJobRequestTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtJobRequestTrgtVO selectCtJobRequestTrgt(CtJobRequestTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctJobRequestTrgtService.selectCtJobRequestTrgt(vo);
	}

	/**
	 * 업무의뢰 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtJobRequestTrgt.do")
	public String updateCtJobRequestTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtJobRequestTrgtVO ctJobRequestTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctJobRequestTrgtVO", ctJobRequestTrgtVO);
			return "ct/ctJobRequestTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctJobRequestTrgtVO.setUpdId(loginVO.getUserId());

		ctJobRequestTrgtService.updateCtJobRequestTrgt(ctJobRequestTrgtVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestTrgtList.do";
	}

	/**
	 * 업무의뢰 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtJobRequestTrgt.do")
	public String deleteCtJobRequestTrgt(CtJobRequestTrgtVO ctJobRequestTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtJobRequestTrgt : " + ctJobRequestTrgtVO.getExtrDt());
		ctJobRequestTrgtService.deleteCtJobRequestTrgt(ctJobRequestTrgtVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestTrgtList.do";
	}

}
