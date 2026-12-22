package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpKpiMonClsService;
import kr.co.nurilife.dws.kp.service.KpKpiMonClsVO;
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
 * @Class Name : KpKpiMonClsController.java
 * @Description : 핵심지표 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     서준호         최초생성
 * @ 2021.10.01     김성훈         CSR-2021-0189 예외처리 보완
 * @ 2023.06.08     조은비         CSR-2023-0712 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpKpiMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiMonClsController.class);

	/** KpKpiMonClsService */
	@Resource(name = "kpKpiMonClsService")
	private KpKpiMonClsService kpKpiMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 핵심지표 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpKpiMonCls/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpKpiMonCls/list.do")
	public String retrieveKpKpiMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpKpiMonClsService.retrieveKpKpiMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpKpiMonClsService.retrieveKpKpiMonClsListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpKpiMonCls/list";
	}

	/**
	 * 핵심지표 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpKpiMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiMonCls/form.do")
	public String addKpKpiMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpKpiMonClsVO", new KpKpiMonClsVO());
		return "kp/kpKpiMonCls/form";
	}

	/**
	 * 핵심지표 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpKpiMonCls/regist.do", method = RequestMethod.POST)
	public String addKpKpiMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpKpiMonClsVO kpKpiMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpKpiMonClsVO", kpKpiMonClsVO);
			return "kp/kpKpiMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpKpiMonClsVO.setRegId(loginVO.getUserId());
		kpKpiMonClsVO.setUpdId(loginVO.getUserId());

		kpKpiMonClsService.registKpKpiMonCls(kpKpiMonClsVO);
		status.setComplete();
		return "forward:/kp/kpKpiMonCls/list.do";
	}

	/**
	 * 핵심지표 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpKpiMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiMonCls/detail.do")
	public String updateKpKpiMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_kpiGrpCd") String kpiGrpCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpKpiMonClsVO vo = new KpKpiMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setKpiGrpCd(kpiGrpCd);
		// 변수명은 CoC 에 따라 kpKpiMonClsVO
		model.addAttribute(retrieveKpKpiMonCls(vo, searchVO));
		return "kp/kpKpiMonCls/form";
	}

	/**
	 * 핵심지표 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpKpiMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpKpiMonClsVO retrieveKpKpiMonCls(KpKpiMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpKpiMonClsService.retrieveKpKpiMonCls(vo);
	}

	/**
	 * 핵심지표 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiMonCls/modify.do")
	public String updateKpKpiMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpKpiMonClsVO kpKpiMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpKpiMonClsVO", kpKpiMonClsVO);
			return "kp/kpKpiMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpKpiMonClsVO.setUpdId(loginVO.getUserId());

		kpKpiMonClsService.modifyKpKpiMonCls(kpKpiMonClsVO);
		status.setComplete();
		return "forward:/kp/kpKpiMonCls/list.do";
	}

	/**
	 * 핵심지표 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiMonCls/remove.do")
	public String deleteKpKpiMonCls(KpKpiMonClsVO kpKpiMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpKpiMonCls : " + kpKpiMonClsVO.getCloseYm());
		kpKpiMonClsService.removeKpKpiMonCls(kpKpiMonClsVO);
		status.setComplete();
		return "forward:/kp/kpKpiMonCls/list.do";
	}

}
