package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpSubscriptionNotiService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionNotiVO;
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
 * @Class Name : RpSubscriptionNotiController.java
 * @Description : 보고서구독 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     김성훈         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpSubscriptionNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionNotiController.class);

	/** RpSubscriptionNotiService */
	@Resource(name = "rpSubscriptionNotiService")
	private RpSubscriptionNotiService rpSubscriptionNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보고서구독 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpSubscriptionNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpSubscriptionNoti/list.do")
	public String retrieveRpSubscriptionNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpSubscriptionNotiService.retrieveRpSubscriptionNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpSubscriptionNotiService.retrieveRpSubscriptionNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpSubscriptionNoti/list";
	}

	/**
	 * 보고서구독 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpSubscriptionNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionNoti/form.do")
	public String addRpSubscriptionNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpSubscriptionNotiVO", new RpSubscriptionNotiVO());
		return "rp/rpSubscriptionNoti/form";
	}

	/**
	 * 보고서구독 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpSubscriptionNoti/regist.do", method = RequestMethod.POST)
	public String addRpSubscriptionNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpSubscriptionNotiVO rpSubscriptionNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpSubscriptionNotiVO", rpSubscriptionNotiVO);
			return "rp/rpSubscriptionNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpSubscriptionNotiVO.setRegId(loginVO.getUserId());
		rpSubscriptionNotiVO.setUpdId(loginVO.getUserId());

		rpSubscriptionNotiService.registRpSubscriptionNoti(rpSubscriptionNotiVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionNoti/list.do";
	}

	/**
	 * 보고서구독 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpSubscriptionNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionNoti/detail.do")
	public String updateRpSubscriptionNotiView(@RequestParam("sel_subscNo") String subscNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpSubscriptionNotiVO vo = new RpSubscriptionNotiVO();
		vo.setSubscNo(subscNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 rpSubscriptionNotiVO
		model.addAttribute(retrieveRpSubscriptionNoti(vo, searchVO));
		return "rp/rpSubscriptionNoti/form";
	}

	/**
	 * 보고서구독 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpSubscriptionNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpSubscriptionNotiVO retrieveRpSubscriptionNoti(RpSubscriptionNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpSubscriptionNotiService.retrieveRpSubscriptionNoti(vo);
	}

	/**
	 * 보고서구독 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionNoti/modify.do")
	public String updateRpSubscriptionNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpSubscriptionNotiVO rpSubscriptionNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpSubscriptionNotiVO", rpSubscriptionNotiVO);
			return "rp/rpSubscriptionNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpSubscriptionNotiVO.setUpdId(loginVO.getUserId());

		rpSubscriptionNotiService.modifyRpSubscriptionNoti(rpSubscriptionNotiVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionNoti/list.do";
	}

	/**
	 * 보고서구독 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionNoti/remove.do")
	public String deleteRpSubscriptionNoti(RpSubscriptionNotiVO rpSubscriptionNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpSubscriptionNoti : " + rpSubscriptionNotiVO.getSubscNo());
		rpSubscriptionNotiService.removeRpSubscriptionNoti(rpSubscriptionNotiVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionNoti/list.do";
	}

}
