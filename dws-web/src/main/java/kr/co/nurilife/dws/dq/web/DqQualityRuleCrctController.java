package kr.co.nurilife.dws.dq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityRuleCrctService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleCrctVO;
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
 * @Class Name : DqQualityRuleCrctController.java
 * @Description : 품질규칙 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     정수진         최초생성
 * @ 2018.04.16     이정민         CSR-2018-0304 불필요 로그 정리
 * @ 2022.06.15     이정민         CSR-2022-0608 정렬순서 변경
 * @ 2023.01.10     장혜린         CSR-2023-0188 개인정보 마스킹 적용
 * @ 2024.10.27     장혜린         CSR-2024-0357 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityRuleCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityRuleCrctController.class);

	/** DqQualityRuleCrctService */
	@Resource(name = "dqQualityRuleCrctService")
	private DqQualityRuleCrctService dqQualityRuleCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 품질규칙 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dq/dqQualityRuleCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityRuleCrct/list.do")
	public String retrieveDqQualityRuleCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dqQualityRuleCrctService.retrieveDqQualityRuleCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dqQualityRuleCrctService.retrieveDqQualityRuleCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dq/dqQualityRuleCrct/list";
	}

	/**
	 * 품질규칙 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityRuleCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleCrct/form.do")
	public String addDqQualityRuleCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dqQualityRuleCrctVO", new DqQualityRuleCrctVO());
		return "dq/dqQualityRuleCrct/form";
	}

	/**
	 * 품질규칙 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityRuleCrct/regist.do", method = RequestMethod.POST)
	public String addDqQualityRuleCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityRuleCrctVO dqQualityRuleCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityRuleCrctVO", dqQualityRuleCrctVO);
			return "dq/dqQualityRuleCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityRuleCrctVO.setRegId(loginVO.getUserId());
		dqQualityRuleCrctVO.setUpdId(loginVO.getUserId());

		dqQualityRuleCrctService.registDqQualityRuleCrct(dqQualityRuleCrctVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleCrct/list.do";
	}

	/**
	 * 품질규칙 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityRuleCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleCrct/detail.do")
	public String updateDqQualityRuleCrctView(@RequestParam("sel_dqRuleNo") String dqRuleNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DqQualityRuleCrctVO vo = new DqQualityRuleCrctVO();
		vo.setDqRuleNo(dqRuleNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 dqQualityRuleCrctVO
		model.addAttribute(retrieveDqQualityRuleCrct(vo, searchVO));
		return "dq/dqQualityRuleCrct/form";
	}

	/**
	 * 품질규칙 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dqQualityRuleCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public DqQualityRuleCrctVO retrieveDqQualityRuleCrct(DqQualityRuleCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dqQualityRuleCrctService.retrieveDqQualityRuleCrct(vo);
	}

	/**
	 * 품질규칙 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleCrct/modify.do")
	public String updateDqQualityRuleCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityRuleCrctVO dqQualityRuleCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityRuleCrctVO", dqQualityRuleCrctVO);
			return "dq/dqQualityRuleCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityRuleCrctVO.setUpdId(loginVO.getUserId());

		dqQualityRuleCrctService.modifyDqQualityRuleCrct(dqQualityRuleCrctVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleCrct/list.do";
	}

	/**
	 * 품질규칙 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleCrct/remove.do")
	public String deleteDqQualityRuleCrct(DqQualityRuleCrctVO dqQualityRuleCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DqQualityRuleCrct : " + dqQualityRuleCrctVO.getDqRuleNo());
		dqQualityRuleCrctService.removeDqQualityRuleCrct(dqQualityRuleCrctVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleCrct/list.do";
	}

}
