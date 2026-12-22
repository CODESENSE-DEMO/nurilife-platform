package kr.co.nurilife.fis.ar.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ar.service.ArReceivableMonClsService;
import kr.co.nurilife.fis.ar.service.ArReceivableMonClsVO;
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
 * @Class Name : ArReceivableMonClsController.java
 * @Description : 미수채권 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     강민호         최초생성
 * @ 2019.03.21     서준호         CSR-2019-0410 불필요 로그 정리
 * @ 2021.04.09     정수진         CSR-2021-0689 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ArReceivableMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableMonClsController.class);

	/** ArReceivableMonClsService */
	@Resource(name = "arReceivableMonClsService")
	private ArReceivableMonClsService arReceivableMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 미수채권 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ar/arReceivableMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/arReceivableMonClsList.do")
	public String selectArReceivableMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = arReceivableMonClsService.selectArReceivableMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = arReceivableMonClsService.selectArReceivableMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ar/arReceivableMonClsList";
	}

	/**
	 * 미수채권 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arReceivableMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/addArReceivableMonClsView.do")
	public String addArReceivableMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("arReceivableMonClsVO", new ArReceivableMonClsVO());
		return "ar/arReceivableMonClsRegister";
	}

	/**
	 * 미수채권 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/addArReceivableMonCls.do", method = RequestMethod.POST)
	public String addArReceivableMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArReceivableMonClsVO arReceivableMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arReceivableMonClsVO", arReceivableMonClsVO);
			return "ar/arReceivableMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arReceivableMonClsVO.setRegId(loginVO.getUserId());
		arReceivableMonClsVO.setUpdId(loginVO.getUserId());

		arReceivableMonClsService.insertArReceivableMonCls(arReceivableMonClsVO);
		status.setComplete();
		return "forward:/ar/arReceivableMonClsList.do";
	}

	/**
	 * 미수채권 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arReceivableMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArReceivableMonClsView.do")
	public String updateArReceivableMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_recvTypeCd") String recvTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ArReceivableMonClsVO vo = new ArReceivableMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setRecvTypeCd(recvTypeCd);
		// 변수명은 CoC 에 따라 arReceivableMonClsVO
		model.addAttribute(selectArReceivableMonCls(vo, searchVO));
		return "ar/arReceivableMonClsRegister";
	}

	/**
	 * 미수채권 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("arReceivableMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public ArReceivableMonClsVO selectArReceivableMonCls(ArReceivableMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return arReceivableMonClsService.selectArReceivableMonCls(vo);
	}

	/**
	 * 미수채권 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArReceivableMonCls.do")
	public String updateArReceivableMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArReceivableMonClsVO arReceivableMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arReceivableMonClsVO", arReceivableMonClsVO);
			return "ar/arReceivableMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arReceivableMonClsVO.setUpdId(loginVO.getUserId());

		arReceivableMonClsService.updateArReceivableMonCls(arReceivableMonClsVO);
		status.setComplete();
		return "forward:/ar/arReceivableMonClsList.do";
	}

	/**
	 * 미수채권 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/deleteArReceivableMonCls.do")
	public String deleteArReceivableMonCls(ArReceivableMonClsVO arReceivableMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ArReceivableMonCls : " + arReceivableMonClsVO.getCloseYm());
		arReceivableMonClsService.deleteArReceivableMonCls(arReceivableMonClsVO);
		status.setComplete();
		return "forward:/ar/arReceivableMonClsList.do";
	}

}
