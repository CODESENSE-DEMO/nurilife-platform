package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmCampaignHistService;
import kr.co.nurilife.sfa.cm.service.CmCampaignHistVO;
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
 * @Class Name : CmCampaignHistController.java
 * @Description : 캠페인 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     박지영         최초생성
 * @ 2024.04.05     김성훈         CSR-2024-0333 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmCampaignHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignHistController.class);

	/** CmCampaignHistService */
	@Resource(name = "cmCampaignHistService")
	private CmCampaignHistService cmCampaignHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 캠페인 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmCampaignHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmCampaignHist/list.do")
	public String retrieveCmCampaignHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmCampaignHistService.retrieveCmCampaignHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmCampaignHistService.retrieveCmCampaignHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmCampaignHist/list";
	}

	/**
	 * 캠페인 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmCampaignHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignHist/form.do")
	public String addCmCampaignHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmCampaignHistVO", new CmCampaignHistVO());
		return "cm/cmCampaignHist/form";
	}

	/**
	 * 캠페인 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmCampaignHist/regist.do", method = RequestMethod.POST)
	public String addCmCampaignHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmCampaignHistVO cmCampaignHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmCampaignHistVO", cmCampaignHistVO);
			return "cm/cmCampaignHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmCampaignHistVO.setRegId(loginVO.getUserId());
		cmCampaignHistVO.setUpdId(loginVO.getUserId());

		cmCampaignHistService.registCmCampaignHist(cmCampaignHistVO);
		status.setComplete();
		return "forward:/cm/cmCampaignHist/list.do";
	}

	/**
	 * 캠페인 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmCampaignHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignHist/detail.do")
	public String updateCmCampaignHistView(@RequestParam("sel_campNo") String campNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmCampaignHistVO vo = new CmCampaignHistVO();
		vo.setCampNo(campNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 cmCampaignHistVO
		model.addAttribute(retrieveCmCampaignHist(vo, searchVO));
		return "cm/cmCampaignHist/form";
	}

	/**
	 * 캠페인 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmCampaignHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmCampaignHistVO retrieveCmCampaignHist(CmCampaignHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmCampaignHistService.retrieveCmCampaignHist(vo);
	}

	/**
	 * 캠페인 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignHist/modify.do")
	public String updateCmCampaignHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmCampaignHistVO cmCampaignHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmCampaignHistVO", cmCampaignHistVO);
			return "cm/cmCampaignHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmCampaignHistVO.setUpdId(loginVO.getUserId());

		cmCampaignHistService.modifyCmCampaignHist(cmCampaignHistVO);
		status.setComplete();
		return "forward:/cm/cmCampaignHist/list.do";
	}

	/**
	 * 캠페인 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmCampaignHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmCampaignHist/remove.do")
	public String deleteCmCampaignHist(CmCampaignHistVO cmCampaignHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmCampaignHist : " + cmCampaignHistVO.getCampNo());
		cmCampaignHistService.removeCmCampaignHist(cmCampaignHistVO);
		status.setComplete();
		return "forward:/cm/cmCampaignHist/list.do";
	}

}
