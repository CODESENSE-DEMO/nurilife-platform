package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmCampaignTrgtService;
import kr.co.nurilife.sfa.cm.service.CmCampaignTrgtVO;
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
 * @Class Name : CmCampaignTrgtController.java
 * @Description : 캠페인 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     오지은         최초생성
 * @ 2018.11.21     한승우         CSR-2018-0688 예외처리 보완
 * @ 2019.02.23     이정민         CSR-2019-0260 운영 오류 수정
 * @ 2020.11.20     최동욱         CSR-2020-0139 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmCampaignTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignTrgtController.class);

	/** CmCampaignTrgtService */
	@Resource(name = "cmCampaignTrgtService")
	private CmCampaignTrgtService cmCampaignTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 캠페인 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmCampaignTrgt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmCampaignTrgt/list.do")
	public String retrieveCmCampaignTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmCampaignTrgtService.retrieveCmCampaignTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmCampaignTrgtService.retrieveCmCampaignTrgtListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmCampaignTrgt/list";
	}

	/**
	 * 캠페인 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmCampaignTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignTrgt/form.do")
	public String addCmCampaignTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmCampaignTrgtVO", new CmCampaignTrgtVO());
		return "cm/cmCampaignTrgt/form";
	}

	/**
	 * 캠페인 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmCampaignTrgt/regist.do", method = RequestMethod.POST)
	public String addCmCampaignTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmCampaignTrgtVO cmCampaignTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmCampaignTrgtVO", cmCampaignTrgtVO);
			return "cm/cmCampaignTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmCampaignTrgtVO.setRegId(loginVO.getUserId());
		cmCampaignTrgtVO.setUpdId(loginVO.getUserId());

		cmCampaignTrgtService.registCmCampaignTrgt(cmCampaignTrgtVO);
		status.setComplete();
		return "forward:/cm/cmCampaignTrgt/list.do";
	}

	/**
	 * 캠페인 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmCampaignTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignTrgt/detail.do")
	public String updateCmCampaignTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmCampaignTrgtVO vo = new CmCampaignTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 cmCampaignTrgtVO
		model.addAttribute(retrieveCmCampaignTrgt(vo, searchVO));
		return "cm/cmCampaignTrgt/form";
	}

	/**
	 * 캠페인 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmCampaignTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmCampaignTrgtVO retrieveCmCampaignTrgt(CmCampaignTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmCampaignTrgtService.retrieveCmCampaignTrgt(vo);
	}

	/**
	 * 캠페인 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignTrgt/modify.do")
	public String updateCmCampaignTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmCampaignTrgtVO cmCampaignTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmCampaignTrgtVO", cmCampaignTrgtVO);
			return "cm/cmCampaignTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmCampaignTrgtVO.setUpdId(loginVO.getUserId());

		cmCampaignTrgtService.modifyCmCampaignTrgt(cmCampaignTrgtVO);
		status.setComplete();
		return "forward:/cm/cmCampaignTrgt/list.do";
	}

	/**
	 * 캠페인 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignTrgt/remove.do")
	public String deleteCmCampaignTrgt(CmCampaignTrgtVO cmCampaignTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmCampaignTrgt : " + cmCampaignTrgtVO.getExtrDt());
		cmCampaignTrgtService.removeCmCampaignTrgt(cmCampaignTrgtVO);
		status.setComplete();
		return "forward:/cm/cmCampaignTrgt/list.do";
	}

}
