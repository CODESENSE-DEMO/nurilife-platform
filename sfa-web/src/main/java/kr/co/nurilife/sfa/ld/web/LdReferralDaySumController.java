package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdReferralDaySumService;
import kr.co.nurilife.sfa.ld.service.LdReferralDaySumVO;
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
 * @Class Name : LdReferralDaySumController.java
 * @Description : 소개 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     김성훈         최초생성
 * @ 2019.08.11     한승우         CSR-2019-0259 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdReferralDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralDaySumController.class);

	/** LdReferralDaySumService */
	@Resource(name = "ldReferralDaySumService")
	private LdReferralDaySumService ldReferralDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 소개 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldReferralDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldReferralDaySum/list.do")
	public String retrieveLdReferralDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldReferralDaySumService.retrieveLdReferralDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldReferralDaySumService.retrieveLdReferralDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldReferralDaySum/list";
	}

	/**
	 * 소개 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldReferralDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralDaySum/form.do")
	public String addLdReferralDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldReferralDaySumVO", new LdReferralDaySumVO());
		return "ld/ldReferralDaySum/form";
	}

	/**
	 * 소개 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldReferralDaySum/regist.do", method = RequestMethod.POST)
	public String addLdReferralDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdReferralDaySumVO ldReferralDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldReferralDaySumVO", ldReferralDaySumVO);
			return "ld/ldReferralDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldReferralDaySumVO.setRegId(loginVO.getUserId());
		ldReferralDaySumVO.setUpdId(loginVO.getUserId());

		ldReferralDaySumService.registLdReferralDaySum(ldReferralDaySumVO);
		status.setComplete();
		return "forward:/ld/ldReferralDaySum/list.do";
	}

	/**
	 * 소개 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldReferralDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralDaySum/detail.do")
	public String updateLdReferralDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_relCd") String relCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdReferralDaySumVO vo = new LdReferralDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setRelCd(relCd);
		// 변수명은 CoC 에 따라 ldReferralDaySumVO
		model.addAttribute(retrieveLdReferralDaySum(vo, searchVO));
		return "ld/ldReferralDaySum/form";
	}

	/**
	 * 소개 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldReferralDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdReferralDaySumVO retrieveLdReferralDaySum(LdReferralDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldReferralDaySumService.retrieveLdReferralDaySum(vo);
	}

	/**
	 * 소개 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralDaySum/modify.do")
	public String updateLdReferralDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdReferralDaySumVO ldReferralDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldReferralDaySumVO", ldReferralDaySumVO);
			return "ld/ldReferralDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldReferralDaySumVO.setUpdId(loginVO.getUserId());

		ldReferralDaySumService.modifyLdReferralDaySum(ldReferralDaySumVO);
		status.setComplete();
		return "forward:/ld/ldReferralDaySum/list.do";
	}

	/**
	 * 소개 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralDaySum/remove.do")
	public String deleteLdReferralDaySum(LdReferralDaySumVO ldReferralDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdReferralDaySum : " + ldReferralDaySumVO.getSumDt());
		ldReferralDaySumService.removeLdReferralDaySum(ldReferralDaySumVO);
		status.setComplete();
		return "forward:/ld/ldReferralDaySum/list.do";
	}

}
