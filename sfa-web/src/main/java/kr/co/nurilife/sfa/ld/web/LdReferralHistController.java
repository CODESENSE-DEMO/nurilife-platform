package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdReferralHistService;
import kr.co.nurilife.sfa.ld.service.LdReferralHistVO;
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
 * @Class Name : LdReferralHistController.java
 * @Description : 소개 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     윤태식         최초생성
 * @ 2016.04.09     이정민         CSR-2016-0245 불필요 로그 정리
 * @ 2016.06.04     이정민         CSR-2016-0765 컬럼 추가에 따른 수정
 * @ 2016.06.28     박지영         CSR-2016-0268 컬럼 추가에 따른 수정
 * @ 2019.10.01     정수진         CSR-2019-0647 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdReferralHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralHistController.class);

	/** LdReferralHistService */
	@Resource(name = "ldReferralHistService")
	private LdReferralHistService ldReferralHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 소개 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldReferralHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldReferralHist/list.do")
	public String retrieveLdReferralHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldReferralHistService.retrieveLdReferralHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldReferralHistService.retrieveLdReferralHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldReferralHist/list";
	}

	/**
	 * 소개 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldReferralHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralHist/form.do")
	public String addLdReferralHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldReferralHistVO", new LdReferralHistVO());
		return "ld/ldReferralHist/form";
	}

	/**
	 * 소개 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldReferralHist/regist.do", method = RequestMethod.POST)
	public String addLdReferralHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdReferralHistVO ldReferralHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldReferralHistVO", ldReferralHistVO);
			return "ld/ldReferralHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldReferralHistVO.setRegId(loginVO.getUserId());
		ldReferralHistVO.setUpdId(loginVO.getUserId());

		ldReferralHistService.registLdReferralHist(ldReferralHistVO);
		status.setComplete();
		return "forward:/ld/ldReferralHist/list.do";
	}

	/**
	 * 소개 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldReferralHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralHist/detail.do")
	public String updateLdReferralHistView(@RequestParam("sel_referNo") String referNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdReferralHistVO vo = new LdReferralHistVO();
		vo.setReferNo(referNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ldReferralHistVO
		model.addAttribute(retrieveLdReferralHist(vo, searchVO));
		return "ld/ldReferralHist/form";
	}

	/**
	 * 소개 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldReferralHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdReferralHistVO retrieveLdReferralHist(LdReferralHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldReferralHistService.retrieveLdReferralHist(vo);
	}

	/**
	 * 소개 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralHist/modify.do")
	public String updateLdReferralHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdReferralHistVO ldReferralHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldReferralHistVO", ldReferralHistVO);
			return "ld/ldReferralHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldReferralHistVO.setUpdId(loginVO.getUserId());

		ldReferralHistService.modifyLdReferralHist(ldReferralHistVO);
		status.setComplete();
		return "forward:/ld/ldReferralHist/list.do";
	}

	/**
	 * 소개 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralHist/remove.do")
	public String deleteLdReferralHist(LdReferralHistVO ldReferralHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdReferralHist : " + ldReferralHistVO.getReferNo());
		ldReferralHistService.removeLdReferralHist(ldReferralHistVO);
		status.setComplete();
		return "forward:/ld/ldReferralHist/list.do";
	}

}
