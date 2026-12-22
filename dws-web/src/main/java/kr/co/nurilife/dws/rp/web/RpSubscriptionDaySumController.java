package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpSubscriptionDaySumService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionDaySumVO;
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
 * @Class Name : RpSubscriptionDaySumController.java
 * @Description : 보고서구독 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     윤태식         최초생성
 * @ 2020.01.14     최동욱         CSR-2020-0587 금감원 지적사항 반영
 * @ 2022.02.17     한승우         CSR-2022-0423 컬럼 추가에 따른 수정
 * @ 2022.06.11     이정민         CSR-2022-0363 페이징 오류 수정
 * @ 2024.09.28     권혁진         CSR-2024-0080 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpSubscriptionDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionDaySumController.class);

	/** RpSubscriptionDaySumService */
	@Resource(name = "rpSubscriptionDaySumService")
	private RpSubscriptionDaySumService rpSubscriptionDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보고서구독 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpSubscriptionDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpSubscriptionDaySum/list.do")
	public String retrieveRpSubscriptionDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpSubscriptionDaySumService.retrieveRpSubscriptionDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpSubscriptionDaySumService.retrieveRpSubscriptionDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpSubscriptionDaySum/list";
	}

	/**
	 * 보고서구독 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpSubscriptionDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionDaySum/form.do")
	public String addRpSubscriptionDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpSubscriptionDaySumVO", new RpSubscriptionDaySumVO());
		return "rp/rpSubscriptionDaySum/form";
	}

	/**
	 * 보고서구독 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpSubscriptionDaySum/regist.do", method = RequestMethod.POST)
	public String addRpSubscriptionDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpSubscriptionDaySumVO rpSubscriptionDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpSubscriptionDaySumVO", rpSubscriptionDaySumVO);
			return "rp/rpSubscriptionDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpSubscriptionDaySumVO.setRegId(loginVO.getUserId());
		rpSubscriptionDaySumVO.setUpdId(loginVO.getUserId());

		rpSubscriptionDaySumService.registRpSubscriptionDaySum(rpSubscriptionDaySumVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionDaySum/list.do";
	}

	/**
	 * 보고서구독 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpSubscriptionDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionDaySum/detail.do")
	public String updateRpSubscriptionDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_channelCd") String channelCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpSubscriptionDaySumVO vo = new RpSubscriptionDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setChannelCd(channelCd);
		// 변수명은 CoC 에 따라 rpSubscriptionDaySumVO
		model.addAttribute(retrieveRpSubscriptionDaySum(vo, searchVO));
		return "rp/rpSubscriptionDaySum/form";
	}

	/**
	 * 보고서구독 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpSubscriptionDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpSubscriptionDaySumVO retrieveRpSubscriptionDaySum(RpSubscriptionDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpSubscriptionDaySumService.retrieveRpSubscriptionDaySum(vo);
	}

	/**
	 * 보고서구독 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionDaySum/modify.do")
	public String updateRpSubscriptionDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpSubscriptionDaySumVO rpSubscriptionDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpSubscriptionDaySumVO", rpSubscriptionDaySumVO);
			return "rp/rpSubscriptionDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpSubscriptionDaySumVO.setUpdId(loginVO.getUserId());

		rpSubscriptionDaySumService.modifyRpSubscriptionDaySum(rpSubscriptionDaySumVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionDaySum/list.do";
	}

	/**
	 * 보고서구독 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpSubscriptionDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpSubscriptionDaySum/remove.do")
	public String deleteRpSubscriptionDaySum(RpSubscriptionDaySumVO rpSubscriptionDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpSubscriptionDaySum : " + rpSubscriptionDaySumVO.getSumDt());
		rpSubscriptionDaySumService.removeRpSubscriptionDaySum(rpSubscriptionDaySumVO);
		status.setComplete();
		return "forward:/rp/rpSubscriptionDaySum/list.do";
	}

}
