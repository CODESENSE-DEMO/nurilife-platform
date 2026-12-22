package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpRiskIndexErrService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexErrVO;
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
 * @Class Name : KpRiskIndexErrController.java
 * @Description : 리스크지표 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     권혁진         최초생성
 * @ 2018.04.22     정수진         CSR-2018-0235 정렬순서 변경
 * @ 2021.02.04     박지영         CSR-2021-0797 차세대 전환 대응
 * @ 2024.01.02     강민호         CSR-2024-0812 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpRiskIndexErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexErrController.class);

	/** KpRiskIndexErrService */
	@Resource(name = "kpRiskIndexErrService")
	private KpRiskIndexErrService kpRiskIndexErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 리스크지표 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpRiskIndexErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpRiskIndexErr/list.do")
	public String retrieveKpRiskIndexErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpRiskIndexErrService.retrieveKpRiskIndexErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpRiskIndexErrService.retrieveKpRiskIndexErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpRiskIndexErr/list";
	}

	/**
	 * 리스크지표 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpRiskIndexErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexErr/form.do")
	public String addKpRiskIndexErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpRiskIndexErrVO", new KpRiskIndexErrVO());
		return "kp/kpRiskIndexErr/form";
	}

	/**
	 * 리스크지표 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpRiskIndexErr/regist.do", method = RequestMethod.POST)
	public String addKpRiskIndexErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpRiskIndexErrVO kpRiskIndexErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpRiskIndexErrVO", kpRiskIndexErrVO);
			return "kp/kpRiskIndexErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpRiskIndexErrVO.setRegId(loginVO.getUserId());
		kpRiskIndexErrVO.setUpdId(loginVO.getUserId());

		kpRiskIndexErrService.registKpRiskIndexErr(kpRiskIndexErrVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexErr/list.do";
	}

	/**
	 * 리스크지표 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpRiskIndexErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexErr/detail.do")
	public String updateKpRiskIndexErrView(@RequestParam("sel_riskNo") String riskNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpRiskIndexErrVO vo = new KpRiskIndexErrVO();
		vo.setRiskNo(riskNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 kpRiskIndexErrVO
		model.addAttribute(retrieveKpRiskIndexErr(vo, searchVO));
		return "kp/kpRiskIndexErr/form";
	}

	/**
	 * 리스크지표 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpRiskIndexErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpRiskIndexErrVO retrieveKpRiskIndexErr(KpRiskIndexErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpRiskIndexErrService.retrieveKpRiskIndexErr(vo);
	}

	/**
	 * 리스크지표 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexErr/modify.do")
	public String updateKpRiskIndexErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpRiskIndexErrVO kpRiskIndexErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpRiskIndexErrVO", kpRiskIndexErrVO);
			return "kp/kpRiskIndexErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpRiskIndexErrVO.setUpdId(loginVO.getUserId());

		kpRiskIndexErrService.modifyKpRiskIndexErr(kpRiskIndexErrVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexErr/list.do";
	}

	/**
	 * 리스크지표 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexErr/remove.do")
	public String deleteKpRiskIndexErr(KpRiskIndexErrVO kpRiskIndexErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpRiskIndexErr : " + kpRiskIndexErrVO.getRiskNo());
		kpRiskIndexErrService.removeKpRiskIndexErr(kpRiskIndexErrVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexErr/list.do";
	}

}
