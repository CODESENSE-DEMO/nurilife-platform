package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbMemberDaySumService;
import kr.co.nurilife.cpt.mb.service.MbMemberDaySumVO;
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
 * @Class Name : MbMemberDaySumController.java
 * @Description : 포털회원 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     이정민         최초생성
 * @ 2023.12.21     조은비         CSR-2023-0429 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbMemberDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbMemberDaySumController.class);

	/** MbMemberDaySumService */
	@Resource(name = "mbMemberDaySumService")
	private MbMemberDaySumService mbMemberDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 포털회원 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbMemberDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbMemberDaySum/list.do")
	public String retrieveMbMemberDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbMemberDaySumService.retrieveMbMemberDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbMemberDaySumService.retrieveMbMemberDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbMemberDaySum/list";
	}

	/**
	 * 포털회원 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbMemberDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberDaySum/form.do")
	public String addMbMemberDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbMemberDaySumVO", new MbMemberDaySumVO());
		return "mb/mbMemberDaySum/form";
	}

	/**
	 * 포털회원 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbMemberDaySum/regist.do", method = RequestMethod.POST)
	public String addMbMemberDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbMemberDaySumVO mbMemberDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbMemberDaySumVO", mbMemberDaySumVO);
			return "mb/mbMemberDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbMemberDaySumVO.setRegId(loginVO.getUserId());
		mbMemberDaySumVO.setUpdId(loginVO.getUserId());

		mbMemberDaySumService.registMbMemberDaySum(mbMemberDaySumVO);
		status.setComplete();
		return "forward:/mb/mbMemberDaySum/list.do";
	}

	/**
	 * 포털회원 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbMemberDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberDaySum/detail.do")
	public String updateMbMemberDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbMemberDaySumVO vo = new MbMemberDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 mbMemberDaySumVO
		model.addAttribute(retrieveMbMemberDaySum(vo, searchVO));
		return "mb/mbMemberDaySum/form";
	}

	/**
	 * 포털회원 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbMemberDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbMemberDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbMemberDaySumVO retrieveMbMemberDaySum(MbMemberDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbMemberDaySumService.retrieveMbMemberDaySum(vo);
	}

	/**
	 * 포털회원 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberDaySum/modify.do")
	public String updateMbMemberDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbMemberDaySumVO mbMemberDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbMemberDaySumVO", mbMemberDaySumVO);
			return "mb/mbMemberDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbMemberDaySumVO.setUpdId(loginVO.getUserId());

		mbMemberDaySumService.modifyMbMemberDaySum(mbMemberDaySumVO);
		status.setComplete();
		return "forward:/mb/mbMemberDaySum/list.do";
	}

	/**
	 * 포털회원 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberDaySum/remove.do")
	public String deleteMbMemberDaySum(MbMemberDaySumVO mbMemberDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbMemberDaySum : " + mbMemberDaySumVO.getSumDt());
		mbMemberDaySumService.removeMbMemberDaySum(mbMemberDaySumVO);
		status.setComplete();
		return "forward:/mb/mbMemberDaySum/list.do";
	}

}
