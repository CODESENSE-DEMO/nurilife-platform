package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpKpiService;
import kr.co.nurilife.dws.kp.service.KpKpiVO;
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
 * @Class Name : KpKpiController.java
 * @Description : 핵심지표 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     신미경         최초생성
 * @ 2018.06.01     신미경         CSR-2018-0006 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpKpiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiController.class);

	/** KpKpiService */
	@Resource(name = "kpKpiService")
	private KpKpiService kpKpiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 핵심지표 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpKpi/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpKpi/list.do")
	public String retrieveKpKpiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpKpiService.retrieveKpKpiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpKpiService.retrieveKpKpiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpKpi/list";
	}

	/**
	 * 핵심지표 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpKpi/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpi/form.do")
	public String addKpKpiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpKpiVO", new KpKpiVO());
		return "kp/kpKpi/form";
	}

	/**
	 * 핵심지표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpi/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpKpi/regist.do", method = RequestMethod.POST)
	public String addKpKpi(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpKpiVO kpKpiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpKpiVO", kpKpiVO);
			return "kp/kpKpi/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpKpiVO.setRegId(loginVO.getUserId());
		kpKpiVO.setUpdId(loginVO.getUserId());

		kpKpiService.registKpKpi(kpKpiVO);
		status.setComplete();
		return "forward:/kp/kpKpi/list.do";
	}

	/**
	 * 핵심지표 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpKpi/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpi/detail.do")
	public String updateKpKpiView(@RequestParam("sel_kpiNo") String kpiNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpKpiVO vo = new KpKpiVO();
		vo.setKpiNo(kpiNo);
		// 변수명은 CoC 에 따라 kpKpiVO
		model.addAttribute(retrieveKpKpi(vo, searchVO));
		return "kp/kpKpi/form";
	}

	/**
	 * 핵심지표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpKpiVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpKpiVO retrieveKpKpi(KpKpiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpKpiService.retrieveKpKpi(vo);
	}

	/**
	 * 핵심지표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpi/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpi/modify.do")
	public String updateKpKpi(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpKpiVO kpKpiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpKpiVO", kpKpiVO);
			return "kp/kpKpi/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpKpiVO.setUpdId(loginVO.getUserId());

		kpKpiService.modifyKpKpi(kpKpiVO);
		status.setComplete();
		return "forward:/kp/kpKpi/list.do";
	}

	/**
	 * 핵심지표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpi/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpi/remove.do")
	public String deleteKpKpi(KpKpiVO kpKpiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpKpi : " + kpKpiVO.getKpiNo());
		kpKpiService.removeKpKpi(kpKpiVO);
		status.setComplete();
		return "forward:/kp/kpKpi/list.do";
	}

}
