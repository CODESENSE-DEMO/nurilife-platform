package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbCallbackNotiService;
import kr.co.nurilife.ccs.cb.service.CbCallbackNotiVO;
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
 * @Class Name : CbCallbackNotiController.java
 * @Description : 콜백 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     임재현         최초생성
 * @ 2022.01.26     이정민         CSR-2022-0050 페이징 오류 수정
 * @ 2022.04.02     임재현         CSR-2022-0114 조회조건 추가
 * @ 2023.10.23     서준호         CSR-2023-0336 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbCallbackNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbCallbackNotiController.class);

	/** CbCallbackNotiService */
	@Resource(name = "cbCallbackNotiService")
	private CbCallbackNotiService cbCallbackNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 콜백 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbCallbackNotiList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbCallbackNotiList.do")
	public String selectCbCallbackNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbCallbackNotiService.selectCbCallbackNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbCallbackNotiService.selectCbCallbackNotiListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbCallbackNotiList";
	}

	/**
	 * 콜백 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbCallbackNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbCallbackNotiView.do")
	public String addCbCallbackNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbCallbackNotiVO", new CbCallbackNotiVO());
		return "cb/cbCallbackNotiRegister";
	}

	/**
	 * 콜백 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbCallbackNoti.do", method = RequestMethod.POST)
	public String addCbCallbackNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbCallbackNotiVO cbCallbackNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbCallbackNotiVO", cbCallbackNotiVO);
			return "cb/cbCallbackNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbCallbackNotiVO.setRegId(loginVO.getUserId());
		cbCallbackNotiVO.setUpdId(loginVO.getUserId());

		cbCallbackNotiService.insertCbCallbackNoti(cbCallbackNotiVO);
		status.setComplete();
		return "forward:/cb/cbCallbackNotiList.do";
	}

	/**
	 * 콜백 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbCallbackNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbCallbackNotiView.do")
	public String updateCbCallbackNotiView(@RequestParam("sel_callbackNo") String callbackNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbCallbackNotiVO vo = new CbCallbackNotiVO();
		vo.setCallbackNo(callbackNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 cbCallbackNotiVO
		model.addAttribute(selectCbCallbackNoti(vo, searchVO));
		return "cb/cbCallbackNotiRegister";
	}

	/**
	 * 콜백 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbCallbackNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbCallbackNotiVO selectCbCallbackNoti(CbCallbackNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbCallbackNotiService.selectCbCallbackNoti(vo);
	}

	/**
	 * 콜백 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbCallbackNoti.do")
	public String updateCbCallbackNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbCallbackNotiVO cbCallbackNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbCallbackNotiVO", cbCallbackNotiVO);
			return "cb/cbCallbackNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbCallbackNotiVO.setUpdId(loginVO.getUserId());

		cbCallbackNotiService.updateCbCallbackNoti(cbCallbackNotiVO);
		status.setComplete();
		return "forward:/cb/cbCallbackNotiList.do";
	}

	/**
	 * 콜백 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbCallbackNoti.do")
	public String deleteCbCallbackNoti(CbCallbackNotiVO cbCallbackNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbCallbackNoti : " + cbCallbackNotiVO.getCallbackNo());
		cbCallbackNotiService.deleteCbCallbackNoti(cbCallbackNotiVO);
		status.setComplete();
		return "forward:/cb/cbCallbackNotiList.do";
	}

}
