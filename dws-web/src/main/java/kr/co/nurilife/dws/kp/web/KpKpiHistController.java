package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpKpiHistService;
import kr.co.nurilife.dws.kp.service.KpKpiHistVO;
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
 * @Class Name : KpKpiHistController.java
 * @Description : 핵심지표 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     권혁진         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpKpiHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiHistController.class);

	/** KpKpiHistService */
	@Resource(name = "kpKpiHistService")
	private KpKpiHistService kpKpiHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 핵심지표 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpKpiHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpKpiHist/list.do")
	public String retrieveKpKpiHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpKpiHistService.retrieveKpKpiHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpKpiHistService.retrieveKpKpiHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpKpiHist/list";
	}

	/**
	 * 핵심지표 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpKpiHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiHist/form.do")
	public String addKpKpiHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpKpiHistVO", new KpKpiHistVO());
		return "kp/kpKpiHist/form";
	}

	/**
	 * 핵심지표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpKpiHist/regist.do", method = RequestMethod.POST)
	public String addKpKpiHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpKpiHistVO kpKpiHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpKpiHistVO", kpKpiHistVO);
			return "kp/kpKpiHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpKpiHistVO.setRegId(loginVO.getUserId());
		kpKpiHistVO.setUpdId(loginVO.getUserId());

		kpKpiHistService.registKpKpiHist(kpKpiHistVO);
		status.setComplete();
		return "forward:/kp/kpKpiHist/list.do";
	}

	/**
	 * 핵심지표 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpKpiHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiHist/detail.do")
	public String updateKpKpiHistView(@RequestParam("sel_kpiNo") String kpiNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpKpiHistVO vo = new KpKpiHistVO();
		vo.setKpiNo(kpiNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 kpKpiHistVO
		model.addAttribute(retrieveKpKpiHist(vo, searchVO));
		return "kp/kpKpiHist/form";
	}

	/**
	 * 핵심지표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpKpiHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpKpiHistVO retrieveKpKpiHist(KpKpiHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpKpiHistService.retrieveKpKpiHist(vo);
	}

	/**
	 * 핵심지표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiHist/modify.do")
	public String updateKpKpiHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpKpiHistVO kpKpiHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpKpiHistVO", kpKpiHistVO);
			return "kp/kpKpiHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpKpiHistVO.setUpdId(loginVO.getUserId());

		kpKpiHistService.modifyKpKpiHist(kpKpiHistVO);
		status.setComplete();
		return "forward:/kp/kpKpiHist/list.do";
	}

	/**
	 * 핵심지표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpKpiHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpKpiHist/remove.do")
	public String deleteKpKpiHist(KpKpiHistVO kpKpiHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpKpiHist : " + kpKpiHistVO.getKpiNo());
		kpKpiHistService.removeKpKpiHist(kpKpiHistVO);
		status.setComplete();
		return "forward:/kp/kpKpiHist/list.do";
	}

}
