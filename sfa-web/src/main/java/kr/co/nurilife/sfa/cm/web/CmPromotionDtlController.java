package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmPromotionDtlService;
import kr.co.nurilife.sfa.cm.service.CmPromotionDtlVO;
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
 * @Class Name : CmPromotionDtlController.java
 * @Description : 시책 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     임재현         최초생성
 * @ 2019.05.09     한승우         CSR-2019-0400 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmPromotionDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionDtlController.class);

	/** CmPromotionDtlService */
	@Resource(name = "cmPromotionDtlService")
	private CmPromotionDtlService cmPromotionDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 시책 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmPromotionDtl/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmPromotionDtl/list.do")
	public String retrieveCmPromotionDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmPromotionDtlService.retrieveCmPromotionDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmPromotionDtlService.retrieveCmPromotionDtlListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmPromotionDtl/list";
	}

	/**
	 * 시책 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmPromotionDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionDtl/form.do")
	public String addCmPromotionDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmPromotionDtlVO", new CmPromotionDtlVO());
		return "cm/cmPromotionDtl/form";
	}

	/**
	 * 시책 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmPromotionDtl/regist.do", method = RequestMethod.POST)
	public String addCmPromotionDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmPromotionDtlVO cmPromotionDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmPromotionDtlVO", cmPromotionDtlVO);
			return "cm/cmPromotionDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmPromotionDtlVO.setRegId(loginVO.getUserId());
		cmPromotionDtlVO.setUpdId(loginVO.getUserId());

		cmPromotionDtlService.registCmPromotionDtl(cmPromotionDtlVO);
		status.setComplete();
		return "forward:/cm/cmPromotionDtl/list.do";
	}

	/**
	 * 시책 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmPromotionDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionDtl/detail.do")
	public String updateCmPromotionDtlView(@RequestParam("sel_promoNo") String promoNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmPromotionDtlVO vo = new CmPromotionDtlVO();
		vo.setPromoNo(promoNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 cmPromotionDtlVO
		model.addAttribute(retrieveCmPromotionDtl(vo, searchVO));
		return "cm/cmPromotionDtl/form";
	}

	/**
	 * 시책 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmPromotionDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmPromotionDtlVO retrieveCmPromotionDtl(CmPromotionDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmPromotionDtlService.retrieveCmPromotionDtl(vo);
	}

	/**
	 * 시책 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionDtl/modify.do")
	public String updateCmPromotionDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmPromotionDtlVO cmPromotionDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmPromotionDtlVO", cmPromotionDtlVO);
			return "cm/cmPromotionDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmPromotionDtlVO.setUpdId(loginVO.getUserId());

		cmPromotionDtlService.modifyCmPromotionDtl(cmPromotionDtlVO);
		status.setComplete();
		return "forward:/cm/cmPromotionDtl/list.do";
	}

	/**
	 * 시책 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionDtl/remove.do")
	public String deleteCmPromotionDtl(CmPromotionDtlVO cmPromotionDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmPromotionDtl : " + cmPromotionDtlVO.getPromoNo());
		cmPromotionDtlService.removeCmPromotionDtl(cmPromotionDtlVO);
		status.setComplete();
		return "forward:/cm/cmPromotionDtl/list.do";
	}

}
