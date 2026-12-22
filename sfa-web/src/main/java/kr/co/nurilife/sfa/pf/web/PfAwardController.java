package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfAwardService;
import kr.co.nurilife.sfa.pf.service.PfAwardVO;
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
 * @Class Name : PfAwardController.java
 * @Description : 시상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     조은비         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfAwardController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardController.class);

	/** PfAwardService */
	@Resource(name = "pfAwardService")
	private PfAwardService pfAwardService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 시상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfAward/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfAward/list.do")
	public String retrievePfAwardList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfAwardService.retrievePfAwardList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfAwardService.retrievePfAwardListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfAward/list";
	}

	/**
	 * 시상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfAward/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAward/form.do")
	public String addPfAwardView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfAwardVO", new PfAwardVO());
		return "pf/pfAward/form";
	}

	/**
	 * 시상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAward/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfAward/regist.do", method = RequestMethod.POST)
	public String addPfAward(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfAwardVO pfAwardVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfAwardVO", pfAwardVO);
			return "pf/pfAward/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfAwardVO.setRegId(loginVO.getUserId());
		pfAwardVO.setUpdId(loginVO.getUserId());

		pfAwardService.registPfAward(pfAwardVO);
		status.setComplete();
		return "forward:/pf/pfAward/list.do";
	}

	/**
	 * 시상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfAward/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAward/detail.do")
	public String updatePfAwardView(@RequestParam("sel_awardNo") String awardNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfAwardVO vo = new PfAwardVO();
		vo.setAwardNo(awardNo);
		// 변수명은 CoC 에 따라 pfAwardVO
		model.addAttribute(retrievePfAward(vo, searchVO));
		return "pf/pfAward/form";
	}

	/**
	 * 시상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfAwardVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfAwardVO retrievePfAward(PfAwardVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfAwardService.retrievePfAward(vo);
	}

	/**
	 * 시상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAward/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAward/modify.do")
	public String updatePfAward(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfAwardVO pfAwardVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfAwardVO", pfAwardVO);
			return "pf/pfAward/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfAwardVO.setUpdId(loginVO.getUserId());

		pfAwardService.modifyPfAward(pfAwardVO);
		status.setComplete();
		return "forward:/pf/pfAward/list.do";
	}

	/**
	 * 시상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAward/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAward/remove.do")
	public String deletePfAward(PfAwardVO pfAwardVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfAward : " + pfAwardVO.getAwardNo());
		pfAwardService.removePfAward(pfAwardVO);
		status.setComplete();
		return "forward:/pf/pfAward/list.do";
	}

}
