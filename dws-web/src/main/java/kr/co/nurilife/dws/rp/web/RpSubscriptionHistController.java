package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpSubscriptionHistService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionHistVO;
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
 * @Class Name : RpSubscriptionHistController.java
 * @Description : 보고서구독 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     강민호         최초생성
 * @ 2019.04.16     조은비         CSR-2019-0389 개인정보 마스킹 적용
 * @ 2020.05.02     강민호         CSR-2020-0352 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpSubscriptionHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionHistController.class);

	/** RpSubscriptionHistService */
	@Resource(name = "rpSubscriptionHistService")
	private RpSubscriptionHistService rpSubscriptionHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보고서구독 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpSubscriptionHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpSubscriptionHist/list.do")
	public String retrieveRpSubscriptionHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpSubscriptionHistService.retrieveRpSubscriptionHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpSubscriptionHistService.retrieveRpSubscriptionHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpSubscriptionHist/list";
	}

	/**
	 * 보고서구독 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpSubscriptionHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionHist/form.do")
	public String addRpSubscriptionHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpSubscriptionHistVO", new RpSubscriptionHistVO());
		return "rp/rpSubscriptionHist/form";
	}

	/**
	 * 보고서구독 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpSubscriptionHist/regist.do", method = RequestMethod.POST)
	public String addRpSubscriptionHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpSubscriptionHistVO rpSubscriptionHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpSubscriptionHistVO", rpSubscriptionHistVO);
			return "rp/rpSubscriptionHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpSubscriptionHistVO.setRegId(loginVO.getUserId());
		rpSubscriptionHistVO.setUpdId(loginVO.getUserId());

		rpSubscriptionHistService.registRpSubscriptionHist(rpSubscriptionHistVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionHist/list.do";
	}

	/**
	 * 보고서구독 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpSubscriptionHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionHist/detail.do")
	public String updateRpSubscriptionHistView(@RequestParam("sel_subscNo") String subscNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpSubscriptionHistVO vo = new RpSubscriptionHistVO();
		vo.setSubscNo(subscNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rpSubscriptionHistVO
		model.addAttribute(retrieveRpSubscriptionHist(vo, searchVO));
		return "rp/rpSubscriptionHist/form";
	}

	/**
	 * 보고서구독 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpSubscriptionHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpSubscriptionHistVO retrieveRpSubscriptionHist(RpSubscriptionHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpSubscriptionHistService.retrieveRpSubscriptionHist(vo);
	}

	/**
	 * 보고서구독 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionHist/modify.do")
	public String updateRpSubscriptionHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpSubscriptionHistVO rpSubscriptionHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpSubscriptionHistVO", rpSubscriptionHistVO);
			return "rp/rpSubscriptionHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpSubscriptionHistVO.setUpdId(loginVO.getUserId());

		rpSubscriptionHistService.modifyRpSubscriptionHist(rpSubscriptionHistVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionHist/list.do";
	}

	/**
	 * 보고서구독 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionHist/remove.do")
	public String deleteRpSubscriptionHist(RpSubscriptionHistVO rpSubscriptionHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpSubscriptionHist : " + rpSubscriptionHistVO.getSubscNo());
		rpSubscriptionHistService.removeRpSubscriptionHist(rpSubscriptionHistVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionHist/list.do";
	}

}
