package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpSubscriptionService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionVO;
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
 * @Class Name : RpSubscriptionController.java
 * @Description : 보고서구독 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     강민호         최초생성
 * @ 2018.07.08     한승우         CSR-2018-0228 신규 상품 대응
 * @ 2018.12.06     이정민         CSR-2018-0846 상품 개정 반영
 * @ 2019.05.07     권혁진         CSR-2019-0277 컬럼 추가에 따른 수정
 * @ 2020.04.02     권혁진         CSR-2020-0155 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpSubscriptionController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionController.class);

	/** RpSubscriptionService */
	@Resource(name = "rpSubscriptionService")
	private RpSubscriptionService rpSubscriptionService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보고서구독 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpSubscription/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpSubscription/list.do")
	public String retrieveRpSubscriptionList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpSubscriptionService.retrieveRpSubscriptionList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpSubscriptionService.retrieveRpSubscriptionListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpSubscription/list";
	}

	/**
	 * 보고서구독 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpSubscription/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscription/form.do")
	public String addRpSubscriptionView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpSubscriptionVO", new RpSubscriptionVO());
		return "rp/rpSubscription/form";
	}

	/**
	 * 보고서구독을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscription/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpSubscription/regist.do", method = RequestMethod.POST)
	public String addRpSubscription(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpSubscriptionVO rpSubscriptionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpSubscriptionVO", rpSubscriptionVO);
			return "rp/rpSubscription/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpSubscriptionVO.setRegId(loginVO.getUserId());
		rpSubscriptionVO.setUpdId(loginVO.getUserId());

		rpSubscriptionService.registRpSubscription(rpSubscriptionVO);
		status.setComplete();
		return "forward:/rp/rpSubscription/list.do";
	}

	/**
	 * 보고서구독 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpSubscription/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscription/detail.do")
	public String updateRpSubscriptionView(@RequestParam("sel_subscNo") String subscNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpSubscriptionVO vo = new RpSubscriptionVO();
		vo.setSubscNo(subscNo);
		// 변수명은 CoC 에 따라 rpSubscriptionVO
		model.addAttribute(retrieveRpSubscription(vo, searchVO));
		return "rp/rpSubscription/form";
	}

	/**
	 * 보고서구독을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpSubscriptionVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpSubscriptionVO retrieveRpSubscription(RpSubscriptionVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpSubscriptionService.retrieveRpSubscription(vo);
	}

	/**
	 * 보고서구독을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscription/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscription/modify.do")
	public String updateRpSubscription(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpSubscriptionVO rpSubscriptionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpSubscriptionVO", rpSubscriptionVO);
			return "rp/rpSubscription/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpSubscriptionVO.setUpdId(loginVO.getUserId());

		rpSubscriptionService.modifyRpSubscription(rpSubscriptionVO);
		status.setComplete();
		return "forward:/rp/rpSubscription/list.do";
	}

	/**
	 * 보고서구독을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscription/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscription/remove.do")
	public String deleteRpSubscription(RpSubscriptionVO rpSubscriptionVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpSubscription : " + rpSubscriptionVO.getSubscNo());
		rpSubscriptionService.removeRpSubscription(rpSubscriptionVO);
		status.setComplete();
		return "forward:/rp/rpSubscription/list.do";
	}

}
