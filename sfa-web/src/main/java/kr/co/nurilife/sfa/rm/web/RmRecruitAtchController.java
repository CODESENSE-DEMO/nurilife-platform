package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmRecruitAtchService;
import kr.co.nurilife.sfa.rm.service.RmRecruitAtchVO;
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
 * @Class Name : RmRecruitAtchController.java
 * @Description : 위촉 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     권혁진         최초생성
 * @ 2017.06.12     조은비         CSR-2017-0206 개인정보 마스킹 적용
 * @ 2022.11.25     이정민         CSR-2022-0167 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmRecruitAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitAtchController.class);

	/** RmRecruitAtchService */
	@Resource(name = "rmRecruitAtchService")
	private RmRecruitAtchService rmRecruitAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 위촉 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmRecruitAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmRecruitAtch/list.do")
	public String retrieveRmRecruitAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmRecruitAtchService.retrieveRmRecruitAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmRecruitAtchService.retrieveRmRecruitAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmRecruitAtch/list";
	}

	/**
	 * 위촉 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmRecruitAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitAtch/form.do")
	public String addRmRecruitAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmRecruitAtchVO", new RmRecruitAtchVO());
		return "rm/rmRecruitAtch/form";
	}

	/**
	 * 위촉 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmRecruitAtch/regist.do", method = RequestMethod.POST)
	public String addRmRecruitAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmRecruitAtchVO rmRecruitAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmRecruitAtchVO", rmRecruitAtchVO);
			return "rm/rmRecruitAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmRecruitAtchVO.setRegId(loginVO.getUserId());
		rmRecruitAtchVO.setUpdId(loginVO.getUserId());

		rmRecruitAtchService.registRmRecruitAtch(rmRecruitAtchVO);
		status.setComplete();
		return "forward:/rm/rmRecruitAtch/list.do";
	}

	/**
	 * 위촉 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmRecruitAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitAtch/detail.do")
	public String updateRmRecruitAtchView(@RequestParam("sel_recruitNo") String recruitNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmRecruitAtchVO vo = new RmRecruitAtchVO();
		vo.setRecruitNo(recruitNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 rmRecruitAtchVO
		model.addAttribute(retrieveRmRecruitAtch(vo, searchVO));
		return "rm/rmRecruitAtch/form";
	}

	/**
	 * 위촉 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmRecruitAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmRecruitAtchVO retrieveRmRecruitAtch(RmRecruitAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmRecruitAtchService.retrieveRmRecruitAtch(vo);
	}

	/**
	 * 위촉 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitAtch/modify.do")
	public String updateRmRecruitAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmRecruitAtchVO rmRecruitAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmRecruitAtchVO", rmRecruitAtchVO);
			return "rm/rmRecruitAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmRecruitAtchVO.setUpdId(loginVO.getUserId());

		rmRecruitAtchService.modifyRmRecruitAtch(rmRecruitAtchVO);
		status.setComplete();
		return "forward:/rm/rmRecruitAtch/list.do";
	}

	/**
	 * 위촉 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitAtch/remove.do")
	public String deleteRmRecruitAtch(RmRecruitAtchVO rmRecruitAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmRecruitAtch : " + rmRecruitAtchVO.getRecruitNo());
		rmRecruitAtchService.removeRmRecruitAtch(rmRecruitAtchVO);
		status.setComplete();
		return "forward:/rm/rmRecruitAtch/list.do";
	}

}
