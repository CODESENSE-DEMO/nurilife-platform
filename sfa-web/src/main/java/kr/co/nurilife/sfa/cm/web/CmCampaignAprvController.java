package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmCampaignAprvService;
import kr.co.nurilife.sfa.cm.service.CmCampaignAprvVO;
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
 * @Class Name : CmCampaignAprvController.java
 * @Description : 캠페인 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     정수진         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmCampaignAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignAprvController.class);

	/** CmCampaignAprvService */
	@Resource(name = "cmCampaignAprvService")
	private CmCampaignAprvService cmCampaignAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 캠페인 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmCampaignAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmCampaignAprv/list.do")
	public String retrieveCmCampaignAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmCampaignAprvService.retrieveCmCampaignAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmCampaignAprvService.retrieveCmCampaignAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmCampaignAprv/list";
	}

	/**
	 * 캠페인 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmCampaignAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignAprv/form.do")
	public String addCmCampaignAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmCampaignAprvVO", new CmCampaignAprvVO());
		return "cm/cmCampaignAprv/form";
	}

	/**
	 * 캠페인 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmCampaignAprv/regist.do", method = RequestMethod.POST)
	public String addCmCampaignAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmCampaignAprvVO cmCampaignAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmCampaignAprvVO", cmCampaignAprvVO);
			return "cm/cmCampaignAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmCampaignAprvVO.setRegId(loginVO.getUserId());
		cmCampaignAprvVO.setUpdId(loginVO.getUserId());

		cmCampaignAprvService.registCmCampaignAprv(cmCampaignAprvVO);
		status.setComplete();
		return "forward:/cm/cmCampaignAprv/list.do";
	}

	/**
	 * 캠페인 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmCampaignAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignAprv/detail.do")
	public String updateCmCampaignAprvView(@RequestParam("sel_campNo") String campNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmCampaignAprvVO vo = new CmCampaignAprvVO();
		vo.setCampNo(campNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 cmCampaignAprvVO
		model.addAttribute(retrieveCmCampaignAprv(vo, searchVO));
		return "cm/cmCampaignAprv/form";
	}

	/**
	 * 캠페인 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmCampaignAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmCampaignAprvVO retrieveCmCampaignAprv(CmCampaignAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmCampaignAprvService.retrieveCmCampaignAprv(vo);
	}

	/**
	 * 캠페인 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignAprv/modify.do")
	public String updateCmCampaignAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmCampaignAprvVO cmCampaignAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmCampaignAprvVO", cmCampaignAprvVO);
			return "cm/cmCampaignAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmCampaignAprvVO.setUpdId(loginVO.getUserId());

		cmCampaignAprvService.modifyCmCampaignAprv(cmCampaignAprvVO);
		status.setComplete();
		return "forward:/cm/cmCampaignAprv/list.do";
	}

	/**
	 * 캠페인 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignAprv/remove.do")
	public String deleteCmCampaignAprv(CmCampaignAprvVO cmCampaignAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmCampaignAprv : " + cmCampaignAprvVO.getCampNo());
		cmCampaignAprvService.removeCmCampaignAprv(cmCampaignAprvVO);
		status.setComplete();
		return "forward:/cm/cmCampaignAprv/list.do";
	}

}
