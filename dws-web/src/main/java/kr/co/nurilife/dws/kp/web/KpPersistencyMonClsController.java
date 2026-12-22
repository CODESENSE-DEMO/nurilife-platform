package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpPersistencyMonClsService;
import kr.co.nurilife.dws.kp.service.KpPersistencyMonClsVO;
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
 * @Class Name : KpPersistencyMonClsController.java
 * @Description : 유지율지표 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     이정민         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpPersistencyMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyMonClsController.class);

	/** KpPersistencyMonClsService */
	@Resource(name = "kpPersistencyMonClsService")
	private KpPersistencyMonClsService kpPersistencyMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 유지율지표 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpPersistencyMonCls/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpPersistencyMonCls/list.do")
	public String retrieveKpPersistencyMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpPersistencyMonClsService.retrieveKpPersistencyMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpPersistencyMonClsService.retrieveKpPersistencyMonClsListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpPersistencyMonCls/list";
	}

	/**
	 * 유지율지표 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpPersistencyMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyMonCls/form.do")
	public String addKpPersistencyMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpPersistencyMonClsVO", new KpPersistencyMonClsVO());
		return "kp/kpPersistencyMonCls/form";
	}

	/**
	 * 유지율지표 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpPersistencyMonCls/regist.do", method = RequestMethod.POST)
	public String addKpPersistencyMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpPersistencyMonClsVO kpPersistencyMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpPersistencyMonClsVO", kpPersistencyMonClsVO);
			return "kp/kpPersistencyMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpPersistencyMonClsVO.setRegId(loginVO.getUserId());
		kpPersistencyMonClsVO.setUpdId(loginVO.getUserId());

		kpPersistencyMonClsService.registKpPersistencyMonCls(kpPersistencyMonClsVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyMonCls/list.do";
	}

	/**
	 * 유지율지표 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpPersistencyMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyMonCls/detail.do")
	public String updateKpPersistencyMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpPersistencyMonClsVO vo = new KpPersistencyMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 kpPersistencyMonClsVO
		model.addAttribute(retrieveKpPersistencyMonCls(vo, searchVO));
		return "kp/kpPersistencyMonCls/form";
	}

	/**
	 * 유지율지표 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpPersistencyMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpPersistencyMonClsVO retrieveKpPersistencyMonCls(KpPersistencyMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpPersistencyMonClsService.retrieveKpPersistencyMonCls(vo);
	}

	/**
	 * 유지율지표 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyMonCls/modify.do")
	public String updateKpPersistencyMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpPersistencyMonClsVO kpPersistencyMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpPersistencyMonClsVO", kpPersistencyMonClsVO);
			return "kp/kpPersistencyMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpPersistencyMonClsVO.setUpdId(loginVO.getUserId());

		kpPersistencyMonClsService.modifyKpPersistencyMonCls(kpPersistencyMonClsVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyMonCls/list.do";
	}

	/**
	 * 유지율지표 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyMonCls/remove.do")
	public String deleteKpPersistencyMonCls(KpPersistencyMonClsVO kpPersistencyMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpPersistencyMonCls : " + kpPersistencyMonClsVO.getCloseYm());
		kpPersistencyMonClsService.removeKpPersistencyMonCls(kpPersistencyMonClsVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyMonCls/list.do";
	}

}
