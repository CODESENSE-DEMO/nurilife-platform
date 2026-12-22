package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpSubscriptionErrService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionErrVO;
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
 * @Class Name : RpSubscriptionErrController.java
 * @Description : 보고서구독 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     장혜린         최초생성
 * @ 2021.03.26     최동욱         CSR-2021-0379 상품 개정 반영
 * @ 2021.06.21     강민호         CSR-2021-0693 차세대 전환 대응
 * @ 2023.01.18     박지영         CSR-2023-0630 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpSubscriptionErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionErrController.class);

	/** RpSubscriptionErrService */
	@Resource(name = "rpSubscriptionErrService")
	private RpSubscriptionErrService rpSubscriptionErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보고서구독 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpSubscriptionErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpSubscriptionErr/list.do")
	public String retrieveRpSubscriptionErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpSubscriptionErrService.retrieveRpSubscriptionErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpSubscriptionErrService.retrieveRpSubscriptionErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpSubscriptionErr/list";
	}

	/**
	 * 보고서구독 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpSubscriptionErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionErr/form.do")
	public String addRpSubscriptionErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpSubscriptionErrVO", new RpSubscriptionErrVO());
		return "rp/rpSubscriptionErr/form";
	}

	/**
	 * 보고서구독 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpSubscriptionErr/regist.do", method = RequestMethod.POST)
	public String addRpSubscriptionErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpSubscriptionErrVO rpSubscriptionErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpSubscriptionErrVO", rpSubscriptionErrVO);
			return "rp/rpSubscriptionErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpSubscriptionErrVO.setRegId(loginVO.getUserId());
		rpSubscriptionErrVO.setUpdId(loginVO.getUserId());

		rpSubscriptionErrService.registRpSubscriptionErr(rpSubscriptionErrVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionErr/list.do";
	}

	/**
	 * 보고서구독 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpSubscriptionErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionErr/detail.do")
	public String updateRpSubscriptionErrView(@RequestParam("sel_subscNo") String subscNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpSubscriptionErrVO vo = new RpSubscriptionErrVO();
		vo.setSubscNo(subscNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 rpSubscriptionErrVO
		model.addAttribute(retrieveRpSubscriptionErr(vo, searchVO));
		return "rp/rpSubscriptionErr/form";
	}

	/**
	 * 보고서구독 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpSubscriptionErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpSubscriptionErrVO retrieveRpSubscriptionErr(RpSubscriptionErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpSubscriptionErrService.retrieveRpSubscriptionErr(vo);
	}

	/**
	 * 보고서구독 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionErr/modify.do")
	public String updateRpSubscriptionErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpSubscriptionErrVO rpSubscriptionErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpSubscriptionErrVO", rpSubscriptionErrVO);
			return "rp/rpSubscriptionErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpSubscriptionErrVO.setUpdId(loginVO.getUserId());

		rpSubscriptionErrService.modifyRpSubscriptionErr(rpSubscriptionErrVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionErr/list.do";
	}

	/**
	 * 보고서구독 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionErr/remove.do")
	public String deleteRpSubscriptionErr(RpSubscriptionErrVO rpSubscriptionErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpSubscriptionErr : " + rpSubscriptionErrVO.getSubscNo());
		rpSubscriptionErrService.removeRpSubscriptionErr(rpSubscriptionErrVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionErr/list.do";
	}

}
