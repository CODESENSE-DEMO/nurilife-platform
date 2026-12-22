package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmPromotionHistService;
import kr.co.nurilife.sfa.cm.service.CmPromotionHistVO;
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
 * @Class Name : CmPromotionHistController.java
 * @Description : 시책 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     박지영         최초생성
 * @ 2023.09.03     이정민         CSR-2023-0853 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmPromotionHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionHistController.class);

	/** CmPromotionHistService */
	@Resource(name = "cmPromotionHistService")
	private CmPromotionHistService cmPromotionHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 시책 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmPromotionHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmPromotionHist/list.do")
	public String retrieveCmPromotionHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmPromotionHistService.retrieveCmPromotionHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmPromotionHistService.retrieveCmPromotionHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmPromotionHist/list";
	}

	/**
	 * 시책 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmPromotionHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionHist/form.do")
	public String addCmPromotionHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmPromotionHistVO", new CmPromotionHistVO());
		return "cm/cmPromotionHist/form";
	}

	/**
	 * 시책 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmPromotionHist/regist.do", method = RequestMethod.POST)
	public String addCmPromotionHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmPromotionHistVO cmPromotionHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmPromotionHistVO", cmPromotionHistVO);
			return "cm/cmPromotionHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmPromotionHistVO.setRegId(loginVO.getUserId());
		cmPromotionHistVO.setUpdId(loginVO.getUserId());

		cmPromotionHistService.registCmPromotionHist(cmPromotionHistVO);
		status.setComplete();
		return "forward:/cm/cmPromotionHist/list.do";
	}

	/**
	 * 시책 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmPromotionHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionHist/detail.do")
	public String updateCmPromotionHistView(@RequestParam("sel_promoNo") String promoNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmPromotionHistVO vo = new CmPromotionHistVO();
		vo.setPromoNo(promoNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 cmPromotionHistVO
		model.addAttribute(retrieveCmPromotionHist(vo, searchVO));
		return "cm/cmPromotionHist/form";
	}

	/**
	 * 시책 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmPromotionHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmPromotionHistVO retrieveCmPromotionHist(CmPromotionHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmPromotionHistService.retrieveCmPromotionHist(vo);
	}

	/**
	 * 시책 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionHist/modify.do")
	public String updateCmPromotionHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmPromotionHistVO cmPromotionHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmPromotionHistVO", cmPromotionHistVO);
			return "cm/cmPromotionHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmPromotionHistVO.setUpdId(loginVO.getUserId());

		cmPromotionHistService.modifyCmPromotionHist(cmPromotionHistVO);
		status.setComplete();
		return "forward:/cm/cmPromotionHist/list.do";
	}

	/**
	 * 시책 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionHist/remove.do")
	public String deleteCmPromotionHist(CmPromotionHistVO cmPromotionHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmPromotionHist : " + cmPromotionHistVO.getPromoNo());
		cmPromotionHistService.removeCmPromotionHist(cmPromotionHistVO);
		status.setComplete();
		return "forward:/cm/cmPromotionHist/list.do";
	}

}
