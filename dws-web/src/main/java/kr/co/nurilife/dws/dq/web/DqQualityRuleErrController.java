package kr.co.nurilife.dws.dq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityRuleErrService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleErrVO;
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
 * @Class Name : DqQualityRuleErrController.java
 * @Description : 품질규칙 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     윤태식         최초생성
 * @ 2018.03.09     권혁진         CSR-2018-0760 조회조건 추가
 * @ 2019.10.17     이정민         CSR-2019-0476 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityRuleErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityRuleErrController.class);

	/** DqQualityRuleErrService */
	@Resource(name = "dqQualityRuleErrService")
	private DqQualityRuleErrService dqQualityRuleErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 품질규칙 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dq/dqQualityRuleErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityRuleErr/list.do")
	public String retrieveDqQualityRuleErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dqQualityRuleErrService.retrieveDqQualityRuleErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dqQualityRuleErrService.retrieveDqQualityRuleErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dq/dqQualityRuleErr/list";
	}

	/**
	 * 품질규칙 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityRuleErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleErr/form.do")
	public String addDqQualityRuleErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dqQualityRuleErrVO", new DqQualityRuleErrVO());
		return "dq/dqQualityRuleErr/form";
	}

	/**
	 * 품질규칙 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityRuleErr/regist.do", method = RequestMethod.POST)
	public String addDqQualityRuleErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityRuleErrVO dqQualityRuleErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityRuleErrVO", dqQualityRuleErrVO);
			return "dq/dqQualityRuleErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityRuleErrVO.setRegId(loginVO.getUserId());
		dqQualityRuleErrVO.setUpdId(loginVO.getUserId());

		dqQualityRuleErrService.registDqQualityRuleErr(dqQualityRuleErrVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleErr/list.do";
	}

	/**
	 * 품질규칙 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityRuleErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleErr/detail.do")
	public String updateDqQualityRuleErrView(@RequestParam("sel_dqRuleNo") String dqRuleNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DqQualityRuleErrVO vo = new DqQualityRuleErrVO();
		vo.setDqRuleNo(dqRuleNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 dqQualityRuleErrVO
		model.addAttribute(retrieveDqQualityRuleErr(vo, searchVO));
		return "dq/dqQualityRuleErr/form";
	}

	/**
	 * 품질규칙 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dqQualityRuleErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public DqQualityRuleErrVO retrieveDqQualityRuleErr(DqQualityRuleErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dqQualityRuleErrService.retrieveDqQualityRuleErr(vo);
	}

	/**
	 * 품질규칙 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleErr/modify.do")
	public String updateDqQualityRuleErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityRuleErrVO dqQualityRuleErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityRuleErrVO", dqQualityRuleErrVO);
			return "dq/dqQualityRuleErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityRuleErrVO.setUpdId(loginVO.getUserId());

		dqQualityRuleErrService.modifyDqQualityRuleErr(dqQualityRuleErrVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleErr/list.do";
	}

	/**
	 * 품질규칙 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleErr/remove.do")
	public String deleteDqQualityRuleErr(DqQualityRuleErrVO dqQualityRuleErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DqQualityRuleErr : " + dqQualityRuleErrVO.getDqRuleNo());
		dqQualityRuleErrService.removeDqQualityRuleErr(dqQualityRuleErrVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleErr/list.do";
	}

}
