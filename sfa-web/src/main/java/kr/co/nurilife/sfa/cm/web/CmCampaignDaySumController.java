package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmCampaignDaySumService;
import kr.co.nurilife.sfa.cm.service.CmCampaignDaySumVO;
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
 * @Class Name : CmCampaignDaySumController.java
 * @Description : 캠페인 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.27     임재현         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmCampaignDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignDaySumController.class);

	/** CmCampaignDaySumService */
	@Resource(name = "cmCampaignDaySumService")
	private CmCampaignDaySumService cmCampaignDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 캠페인 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmCampaignDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmCampaignDaySum/list.do")
	public String retrieveCmCampaignDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmCampaignDaySumService.retrieveCmCampaignDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmCampaignDaySumService.retrieveCmCampaignDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmCampaignDaySum/list";
	}

	/**
	 * 캠페인 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmCampaignDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignDaySum/form.do")
	public String addCmCampaignDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmCampaignDaySumVO", new CmCampaignDaySumVO());
		return "cm/cmCampaignDaySum/form";
	}

	/**
	 * 캠페인 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmCampaignDaySum/regist.do", method = RequestMethod.POST)
	public String addCmCampaignDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmCampaignDaySumVO cmCampaignDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmCampaignDaySumVO", cmCampaignDaySumVO);
			return "cm/cmCampaignDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmCampaignDaySumVO.setRegId(loginVO.getUserId());
		cmCampaignDaySumVO.setUpdId(loginVO.getUserId());

		cmCampaignDaySumService.registCmCampaignDaySum(cmCampaignDaySumVO);
		status.setComplete();
		return "forward:/cm/cmCampaignDaySum/list.do";
	}

	/**
	 * 캠페인 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmCampaignDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignDaySum/detail.do")
	public String updateCmCampaignDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_campTypeCd") String campTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmCampaignDaySumVO vo = new CmCampaignDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setCampTypeCd(campTypeCd);
		// 변수명은 CoC 에 따라 cmCampaignDaySumVO
		model.addAttribute(retrieveCmCampaignDaySum(vo, searchVO));
		return "cm/cmCampaignDaySum/form";
	}

	/**
	 * 캠페인 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmCampaignDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmCampaignDaySumVO retrieveCmCampaignDaySum(CmCampaignDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmCampaignDaySumService.retrieveCmCampaignDaySum(vo);
	}

	/**
	 * 캠페인 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignDaySum/modify.do")
	public String updateCmCampaignDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmCampaignDaySumVO cmCampaignDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmCampaignDaySumVO", cmCampaignDaySumVO);
			return "cm/cmCampaignDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmCampaignDaySumVO.setUpdId(loginVO.getUserId());

		cmCampaignDaySumService.modifyCmCampaignDaySum(cmCampaignDaySumVO);
		status.setComplete();
		return "forward:/cm/cmCampaignDaySum/list.do";
	}

	/**
	 * 캠페인 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignDaySum/remove.do")
	public String deleteCmCampaignDaySum(CmCampaignDaySumVO cmCampaignDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmCampaignDaySum : " + cmCampaignDaySumVO.getSumDt());
		cmCampaignDaySumService.removeCmCampaignDaySum(cmCampaignDaySumVO);
		status.setComplete();
		return "forward:/cm/cmCampaignDaySum/list.do";
	}

}
