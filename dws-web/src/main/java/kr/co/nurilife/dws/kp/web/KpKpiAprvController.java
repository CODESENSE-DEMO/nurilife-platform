package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpKpiAprvService;
import kr.co.nurilife.dws.kp.service.KpKpiAprvVO;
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
 * @Class Name : KpKpiAprvController.java
 * @Description : 핵심지표 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     서준호         최초생성
 * @ 2019.04.18     신미경         CSR-2019-0323 정렬순서 변경
 * @ 2020.01.18     서준호         CSR-2020-0495 불필요 로그 정리
 * @ 2022.04.08     오지은         CSR-2022-0406 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpKpiAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiAprvController.class);

	/** KpKpiAprvService */
	@Resource(name = "kpKpiAprvService")
	private KpKpiAprvService kpKpiAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 핵심지표 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpKpiAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpKpiAprv/list.do")
	public String retrieveKpKpiAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpKpiAprvService.retrieveKpKpiAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpKpiAprvService.retrieveKpKpiAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpKpiAprv/list";
	}

	/**
	 * 핵심지표 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpKpiAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiAprv/form.do")
	public String addKpKpiAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpKpiAprvVO", new KpKpiAprvVO());
		return "kp/kpKpiAprv/form";
	}

	/**
	 * 핵심지표 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpKpiAprv/regist.do", method = RequestMethod.POST)
	public String addKpKpiAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpKpiAprvVO kpKpiAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpKpiAprvVO", kpKpiAprvVO);
			return "kp/kpKpiAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpKpiAprvVO.setRegId(loginVO.getUserId());
		kpKpiAprvVO.setUpdId(loginVO.getUserId());

		kpKpiAprvService.registKpKpiAprv(kpKpiAprvVO);
		status.setComplete();
		return "forward:/kp/kpKpiAprv/list.do";
	}

	/**
	 * 핵심지표 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpKpiAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiAprv/detail.do")
	public String updateKpKpiAprvView(@RequestParam("sel_kpiNo") String kpiNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpKpiAprvVO vo = new KpKpiAprvVO();
		vo.setKpiNo(kpiNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 kpKpiAprvVO
		model.addAttribute(retrieveKpKpiAprv(vo, searchVO));
		return "kp/kpKpiAprv/form";
	}

	/**
	 * 핵심지표 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpKpiAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpKpiAprvVO retrieveKpKpiAprv(KpKpiAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpKpiAprvService.retrieveKpKpiAprv(vo);
	}

	/**
	 * 핵심지표 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiAprv/modify.do")
	public String updateKpKpiAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpKpiAprvVO kpKpiAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpKpiAprvVO", kpKpiAprvVO);
			return "kp/kpKpiAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpKpiAprvVO.setUpdId(loginVO.getUserId());

		kpKpiAprvService.modifyKpKpiAprv(kpKpiAprvVO);
		status.setComplete();
		return "forward:/kp/kpKpiAprv/list.do";
	}

	/**
	 * 핵심지표 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiAprv/remove.do")
	public String deleteKpKpiAprv(KpKpiAprvVO kpKpiAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpKpiAprv : " + kpKpiAprvVO.getKpiNo());
		kpKpiAprvService.removeKpKpiAprv(kpKpiAprvVO);
		status.setComplete();
		return "forward:/kp/kpKpiAprv/list.do";
	}

}
