package kr.co.nurilife.dws.dq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityRuleService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleVO;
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
 * @Class Name : DqQualityRuleController.java
 * @Description : 품질규칙 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     서준호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityRuleController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityRuleController.class);

	/** DqQualityRuleService */
	@Resource(name = "dqQualityRuleService")
	private DqQualityRuleService dqQualityRuleService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 품질규칙 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dq/dqQualityRule/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityRule/list.do")
	public String retrieveDqQualityRuleList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dqQualityRuleService.retrieveDqQualityRuleList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dqQualityRuleService.retrieveDqQualityRuleListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dq/dqQualityRule/list";
	}

	/**
	 * 품질규칙 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityRule/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRule/form.do")
	public String addDqQualityRuleView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dqQualityRuleVO", new DqQualityRuleVO());
		return "dq/dqQualityRule/form";
	}

	/**
	 * 품질규칙을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRule/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityRule/regist.do", method = RequestMethod.POST)
	public String addDqQualityRule(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityRuleVO dqQualityRuleVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityRuleVO", dqQualityRuleVO);
			return "dq/dqQualityRule/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityRuleVO.setRegId(loginVO.getUserId());
		dqQualityRuleVO.setUpdId(loginVO.getUserId());

		dqQualityRuleService.registDqQualityRule(dqQualityRuleVO);
		status.setComplete();
		return "forward:/dq/dqQualityRule/list.do";
	}

	/**
	 * 품질규칙 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityRule/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRule/detail.do")
	public String updateDqQualityRuleView(@RequestParam("sel_dqRuleNo") String dqRuleNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DqQualityRuleVO vo = new DqQualityRuleVO();
		vo.setDqRuleNo(dqRuleNo);
		// 변수명은 CoC 에 따라 dqQualityRuleVO
		model.addAttribute(retrieveDqQualityRule(vo, searchVO));
		return "dq/dqQualityRule/form";
	}

	/**
	 * 품질규칙을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dqQualityRuleVO") - 조회한 정보
	 * @exception Exception
	 */
	public DqQualityRuleVO retrieveDqQualityRule(DqQualityRuleVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dqQualityRuleService.retrieveDqQualityRule(vo);
	}

	/**
	 * 품질규칙을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRule/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRule/modify.do")
	public String updateDqQualityRule(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityRuleVO dqQualityRuleVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityRuleVO", dqQualityRuleVO);
			return "dq/dqQualityRule/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityRuleVO.setUpdId(loginVO.getUserId());

		dqQualityRuleService.modifyDqQualityRule(dqQualityRuleVO);
		status.setComplete();
		return "forward:/dq/dqQualityRule/list.do";
	}

	/**
	 * 품질규칙을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRule/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRule/remove.do")
	public String deleteDqQualityRule(DqQualityRuleVO dqQualityRuleVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DqQualityRule : " + dqQualityRuleVO.getDqRuleNo());
		dqQualityRuleService.removeDqQualityRule(dqQualityRuleVO);
		status.setComplete();
		return "forward:/dq/dqQualityRule/list.do";
	}

}
