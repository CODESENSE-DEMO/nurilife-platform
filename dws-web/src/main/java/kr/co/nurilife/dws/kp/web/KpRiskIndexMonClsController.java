package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpRiskIndexMonClsService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexMonClsVO;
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
 * @Class Name : KpRiskIndexMonClsController.java
 * @Description : 리스크지표 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     서준호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpRiskIndexMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexMonClsController.class);

	/** KpRiskIndexMonClsService */
	@Resource(name = "kpRiskIndexMonClsService")
	private KpRiskIndexMonClsService kpRiskIndexMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 리스크지표 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpRiskIndexMonCls/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpRiskIndexMonCls/list.do")
	public String retrieveKpRiskIndexMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpRiskIndexMonClsService.retrieveKpRiskIndexMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpRiskIndexMonClsService.retrieveKpRiskIndexMonClsListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpRiskIndexMonCls/list";
	}

	/**
	 * 리스크지표 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpRiskIndexMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexMonCls/form.do")
	public String addKpRiskIndexMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpRiskIndexMonClsVO", new KpRiskIndexMonClsVO());
		return "kp/kpRiskIndexMonCls/form";
	}

	/**
	 * 리스크지표 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpRiskIndexMonCls/regist.do", method = RequestMethod.POST)
	public String addKpRiskIndexMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpRiskIndexMonClsVO kpRiskIndexMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpRiskIndexMonClsVO", kpRiskIndexMonClsVO);
			return "kp/kpRiskIndexMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpRiskIndexMonClsVO.setRegId(loginVO.getUserId());
		kpRiskIndexMonClsVO.setUpdId(loginVO.getUserId());

		kpRiskIndexMonClsService.registKpRiskIndexMonCls(kpRiskIndexMonClsVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexMonCls/list.do";
	}

	/**
	 * 리스크지표 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpRiskIndexMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexMonCls/detail.do")
	public String updateKpRiskIndexMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_riskTypeCd") String riskTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpRiskIndexMonClsVO vo = new KpRiskIndexMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setRiskTypeCd(riskTypeCd);
		// 변수명은 CoC 에 따라 kpRiskIndexMonClsVO
		model.addAttribute(retrieveKpRiskIndexMonCls(vo, searchVO));
		return "kp/kpRiskIndexMonCls/form";
	}

	/**
	 * 리스크지표 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpRiskIndexMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpRiskIndexMonClsVO retrieveKpRiskIndexMonCls(KpRiskIndexMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpRiskIndexMonClsService.retrieveKpRiskIndexMonCls(vo);
	}

	/**
	 * 리스크지표 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexMonCls/modify.do")
	public String updateKpRiskIndexMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpRiskIndexMonClsVO kpRiskIndexMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpRiskIndexMonClsVO", kpRiskIndexMonClsVO);
			return "kp/kpRiskIndexMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpRiskIndexMonClsVO.setUpdId(loginVO.getUserId());

		kpRiskIndexMonClsService.modifyKpRiskIndexMonCls(kpRiskIndexMonClsVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexMonCls/list.do";
	}

	/**
	 * 리스크지표 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexMonCls/remove.do")
	public String deleteKpRiskIndexMonCls(KpRiskIndexMonClsVO kpRiskIndexMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpRiskIndexMonCls : " + kpRiskIndexMonClsVO.getCloseYm());
		kpRiskIndexMonClsService.removeKpRiskIndexMonCls(kpRiskIndexMonClsVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexMonCls/list.do";
	}

}
