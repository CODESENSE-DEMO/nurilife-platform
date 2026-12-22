package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmPromotionAprvService;
import kr.co.nurilife.sfa.cm.service.CmPromotionAprvVO;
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
 * @Class Name : CmPromotionAprvController.java
 * @Description : 시책 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     한승우         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmPromotionAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionAprvController.class);

	/** CmPromotionAprvService */
	@Resource(name = "cmPromotionAprvService")
	private CmPromotionAprvService cmPromotionAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 시책 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmPromotionAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmPromotionAprv/list.do")
	public String retrieveCmPromotionAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmPromotionAprvService.retrieveCmPromotionAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmPromotionAprvService.retrieveCmPromotionAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmPromotionAprv/list";
	}

	/**
	 * 시책 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmPromotionAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionAprv/form.do")
	public String addCmPromotionAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmPromotionAprvVO", new CmPromotionAprvVO());
		return "cm/cmPromotionAprv/form";
	}

	/**
	 * 시책 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmPromotionAprv/regist.do", method = RequestMethod.POST)
	public String addCmPromotionAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmPromotionAprvVO cmPromotionAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmPromotionAprvVO", cmPromotionAprvVO);
			return "cm/cmPromotionAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmPromotionAprvVO.setRegId(loginVO.getUserId());
		cmPromotionAprvVO.setUpdId(loginVO.getUserId());

		cmPromotionAprvService.registCmPromotionAprv(cmPromotionAprvVO);
		status.setComplete();
		return "forward:/cm/cmPromotionAprv/list.do";
	}

	/**
	 * 시책 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmPromotionAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionAprv/detail.do")
	public String updateCmPromotionAprvView(@RequestParam("sel_promoNo") String promoNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmPromotionAprvVO vo = new CmPromotionAprvVO();
		vo.setPromoNo(promoNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 cmPromotionAprvVO
		model.addAttribute(retrieveCmPromotionAprv(vo, searchVO));
		return "cm/cmPromotionAprv/form";
	}

	/**
	 * 시책 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmPromotionAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmPromotionAprvVO retrieveCmPromotionAprv(CmPromotionAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmPromotionAprvService.retrieveCmPromotionAprv(vo);
	}

	/**
	 * 시책 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionAprv/modify.do")
	public String updateCmPromotionAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmPromotionAprvVO cmPromotionAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmPromotionAprvVO", cmPromotionAprvVO);
			return "cm/cmPromotionAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmPromotionAprvVO.setUpdId(loginVO.getUserId());

		cmPromotionAprvService.modifyCmPromotionAprv(cmPromotionAprvVO);
		status.setComplete();
		return "forward:/cm/cmPromotionAprv/list.do";
	}

	/**
	 * 시책 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionAprv/remove.do")
	public String deleteCmPromotionAprv(CmPromotionAprvVO cmPromotionAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmPromotionAprv : " + cmPromotionAprvVO.getPromoNo());
		cmPromotionAprvService.removeCmPromotionAprv(cmPromotionAprvVO);
		status.setComplete();
		return "forward:/cm/cmPromotionAprv/list.do";
	}

}
