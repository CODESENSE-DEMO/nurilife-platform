package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtScriptAprvService;
import kr.co.nurilife.ccs.ct.service.CtScriptAprvVO;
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
 * @Class Name : CtScriptAprvController.java
 * @Description : 상담스크립트 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     권혁진         최초생성
 * @ 2019.03.17     정수진         CSR-2019-0016 조회조건 추가
 * @ 2022.07.28     박지영         CSR-2022-0533 예외처리 보완
 * @ 2022.11.12     임재현         CSR-2022-0651 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtScriptAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtScriptAprvController.class);

	/** CtScriptAprvService */
	@Resource(name = "ctScriptAprvService")
	private CtScriptAprvService ctScriptAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담스크립트 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctScriptAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctScriptAprvList.do")
	public String selectCtScriptAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctScriptAprvService.selectCtScriptAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctScriptAprvService.selectCtScriptAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctScriptAprvList";
	}

	/**
	 * 상담스크립트 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctScriptAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtScriptAprvView.do")
	public String addCtScriptAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctScriptAprvVO", new CtScriptAprvVO());
		return "ct/ctScriptAprvRegister";
	}

	/**
	 * 상담스크립트 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtScriptAprv.do", method = RequestMethod.POST)
	public String addCtScriptAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtScriptAprvVO ctScriptAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctScriptAprvVO", ctScriptAprvVO);
			return "ct/ctScriptAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctScriptAprvVO.setRegId(loginVO.getUserId());
		ctScriptAprvVO.setUpdId(loginVO.getUserId());

		ctScriptAprvService.insertCtScriptAprv(ctScriptAprvVO);
		status.setComplete();
		return "forward:/ct/ctScriptAprvList.do";
	}

	/**
	 * 상담스크립트 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctScriptAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtScriptAprvView.do")
	public String updateCtScriptAprvView(@RequestParam("sel_scriptNo") String scriptNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtScriptAprvVO vo = new CtScriptAprvVO();
		vo.setScriptNo(scriptNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 ctScriptAprvVO
		model.addAttribute(selectCtScriptAprv(vo, searchVO));
		return "ct/ctScriptAprvRegister";
	}

	/**
	 * 상담스크립트 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctScriptAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtScriptAprvVO selectCtScriptAprv(CtScriptAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctScriptAprvService.selectCtScriptAprv(vo);
	}

	/**
	 * 상담스크립트 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtScriptAprv.do")
	public String updateCtScriptAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtScriptAprvVO ctScriptAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctScriptAprvVO", ctScriptAprvVO);
			return "ct/ctScriptAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctScriptAprvVO.setUpdId(loginVO.getUserId());

		ctScriptAprvService.updateCtScriptAprv(ctScriptAprvVO);
		status.setComplete();
		return "forward:/ct/ctScriptAprvList.do";
	}

	/**
	 * 상담스크립트 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtScriptAprv.do")
	public String deleteCtScriptAprv(CtScriptAprvVO ctScriptAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtScriptAprv : " + ctScriptAprvVO.getScriptNo());
		ctScriptAprvService.deleteCtScriptAprv(ctScriptAprvVO);
		status.setComplete();
		return "forward:/ct/ctScriptAprvList.do";
	}

}
