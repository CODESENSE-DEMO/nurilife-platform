package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpKpiCrctService;
import kr.co.nurilife.dws.kp.service.KpKpiCrctVO;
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
 * @Class Name : KpKpiCrctController.java
 * @Description : 핵심지표 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     황보람         최초생성
 * @ 2020.09.15     한승우         CSR-2020-0138 금감원 지적사항 반영
 * @ 2022.02.06     김성훈         CSR-2022-0389 컬럼 추가에 따른 수정
 * @ 2022.06.27     한승우         CSR-2022-0075 컬럼 추가에 따른 수정
 * @ 2024.04.09     이정민         CSR-2024-0045 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpKpiCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiCrctController.class);

	/** KpKpiCrctService */
	@Resource(name = "kpKpiCrctService")
	private KpKpiCrctService kpKpiCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 핵심지표 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpKpiCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpKpiCrct/list.do")
	public String retrieveKpKpiCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpKpiCrctService.retrieveKpKpiCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpKpiCrctService.retrieveKpKpiCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpKpiCrct/list";
	}

	/**
	 * 핵심지표 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpKpiCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiCrct/form.do")
	public String addKpKpiCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpKpiCrctVO", new KpKpiCrctVO());
		return "kp/kpKpiCrct/form";
	}

	/**
	 * 핵심지표 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpKpiCrct/regist.do", method = RequestMethod.POST)
	public String addKpKpiCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpKpiCrctVO kpKpiCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpKpiCrctVO", kpKpiCrctVO);
			return "kp/kpKpiCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpKpiCrctVO.setRegId(loginVO.getUserId());
		kpKpiCrctVO.setUpdId(loginVO.getUserId());

		kpKpiCrctService.registKpKpiCrct(kpKpiCrctVO);
		status.setComplete();
		return "forward:/kp/kpKpiCrct/list.do";
	}

	/**
	 * 핵심지표 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpKpiCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiCrct/detail.do")
	public String updateKpKpiCrctView(@RequestParam("sel_kpiNo") String kpiNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpKpiCrctVO vo = new KpKpiCrctVO();
		vo.setKpiNo(kpiNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 kpKpiCrctVO
		model.addAttribute(retrieveKpKpiCrct(vo, searchVO));
		return "kp/kpKpiCrct/form";
	}

	/**
	 * 핵심지표 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpKpiCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpKpiCrctVO retrieveKpKpiCrct(KpKpiCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpKpiCrctService.retrieveKpKpiCrct(vo);
	}

	/**
	 * 핵심지표 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiCrct/modify.do")
	public String updateKpKpiCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpKpiCrctVO kpKpiCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpKpiCrctVO", kpKpiCrctVO);
			return "kp/kpKpiCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpKpiCrctVO.setUpdId(loginVO.getUserId());

		kpKpiCrctService.modifyKpKpiCrct(kpKpiCrctVO);
		status.setComplete();
		return "forward:/kp/kpKpiCrct/list.do";
	}

	/**
	 * 핵심지표 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiCrct/remove.do")
	public String deleteKpKpiCrct(KpKpiCrctVO kpKpiCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpKpiCrct : " + kpKpiCrctVO.getKpiNo());
		kpKpiCrctService.removeKpKpiCrct(kpKpiCrctVO);
		status.setComplete();
		return "forward:/kp/kpKpiCrct/list.do";
	}

}
