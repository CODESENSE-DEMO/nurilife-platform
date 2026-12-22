package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmCampaignService;
import kr.co.nurilife.sfa.cm.service.CmCampaignVO;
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
 * @Class Name : CmCampaignController.java
 * @Description : 캠페인 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.27     신미경         최초생성
 * @ 2018.09.02     김성훈         CSR-2018-0191 예외처리 보완
 * @ 2019.02.05     김성훈         CSR-2019-0597 차세대 전환 대응
 * @ 2020.07.17     강민호         CSR-2020-0349 화면 항목 변경
 * @ 2023.06.11     임재현         CSR-2023-0493 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmCampaignController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignController.class);

	/** CmCampaignService */
	@Resource(name = "cmCampaignService")
	private CmCampaignService cmCampaignService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 캠페인 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmCampaign/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmCampaign/list.do")
	public String retrieveCmCampaignList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmCampaignService.retrieveCmCampaignList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmCampaignService.retrieveCmCampaignListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmCampaign/list";
	}

	/**
	 * 캠페인 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmCampaign/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaign/form.do")
	public String addCmCampaignView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmCampaignVO", new CmCampaignVO());
		return "cm/cmCampaign/form";
	}

	/**
	 * 캠페인을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaign/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmCampaign/regist.do", method = RequestMethod.POST)
	public String addCmCampaign(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmCampaignVO cmCampaignVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmCampaignVO", cmCampaignVO);
			return "cm/cmCampaign/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmCampaignVO.setRegId(loginVO.getUserId());
		cmCampaignVO.setUpdId(loginVO.getUserId());

		cmCampaignService.registCmCampaign(cmCampaignVO);
		status.setComplete();
		return "forward:/cm/cmCampaign/list.do";
	}

	/**
	 * 캠페인 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmCampaign/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaign/detail.do")
	public String updateCmCampaignView(@RequestParam("sel_campNo") String campNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmCampaignVO vo = new CmCampaignVO();
		vo.setCampNo(campNo);
		// 변수명은 CoC 에 따라 cmCampaignVO
		model.addAttribute(retrieveCmCampaign(vo, searchVO));
		return "cm/cmCampaign/form";
	}

	/**
	 * 캠페인을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmCampaignVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmCampaignVO retrieveCmCampaign(CmCampaignVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmCampaignService.retrieveCmCampaign(vo);
	}

	/**
	 * 캠페인을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaign/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaign/modify.do")
	public String updateCmCampaign(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmCampaignVO cmCampaignVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmCampaignVO", cmCampaignVO);
			return "cm/cmCampaign/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmCampaignVO.setUpdId(loginVO.getUserId());

		cmCampaignService.modifyCmCampaign(cmCampaignVO);
		status.setComplete();
		return "forward:/cm/cmCampaign/list.do";
	}

	/**
	 * 캠페인을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaign/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaign/remove.do")
	public String deleteCmCampaign(CmCampaignVO cmCampaignVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmCampaign : " + cmCampaignVO.getCampNo());
		cmCampaignService.removeCmCampaign(cmCampaignVO);
		status.setComplete();
		return "forward:/cm/cmCampaign/list.do";
	}

}
