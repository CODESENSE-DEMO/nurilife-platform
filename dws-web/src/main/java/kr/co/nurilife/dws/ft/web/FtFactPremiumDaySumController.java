package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactPremiumDaySumService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumDaySumVO;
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
 * @Class Name : FtFactPremiumDaySumController.java
 * @Description : 수입보험료팩트 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     권혁진         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactPremiumDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumDaySumController.class);

	/** FtFactPremiumDaySumService */
	@Resource(name = "ftFactPremiumDaySumService")
	private FtFactPremiumDaySumService ftFactPremiumDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수입보험료팩트 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactPremiumDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactPremiumDaySum/list.do")
	public String retrieveFtFactPremiumDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactPremiumDaySumService.retrieveFtFactPremiumDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactPremiumDaySumService.retrieveFtFactPremiumDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactPremiumDaySum/list";
	}

	/**
	 * 수입보험료팩트 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactPremiumDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumDaySum/form.do")
	public String addFtFactPremiumDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactPremiumDaySumVO", new FtFactPremiumDaySumVO());
		return "ft/ftFactPremiumDaySum/form";
	}

	/**
	 * 수입보험료팩트 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactPremiumDaySum/regist.do", method = RequestMethod.POST)
	public String addFtFactPremiumDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactPremiumDaySumVO ftFactPremiumDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactPremiumDaySumVO", ftFactPremiumDaySumVO);
			return "ft/ftFactPremiumDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactPremiumDaySumVO.setRegId(loginVO.getUserId());
		ftFactPremiumDaySumVO.setUpdId(loginVO.getUserId());

		ftFactPremiumDaySumService.registFtFactPremiumDaySum(ftFactPremiumDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumDaySum/list.do";
	}

	/**
	 * 수입보험료팩트 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactPremiumDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumDaySum/detail.do")
	public String updateFtFactPremiumDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_channelCd") String channelCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactPremiumDaySumVO vo = new FtFactPremiumDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setChannelCd(channelCd);
		// 변수명은 CoC 에 따라 ftFactPremiumDaySumVO
		model.addAttribute(retrieveFtFactPremiumDaySum(vo, searchVO));
		return "ft/ftFactPremiumDaySum/form";
	}

	/**
	 * 수입보험료팩트 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactPremiumDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactPremiumDaySumVO retrieveFtFactPremiumDaySum(FtFactPremiumDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactPremiumDaySumService.retrieveFtFactPremiumDaySum(vo);
	}

	/**
	 * 수입보험료팩트 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumDaySum/modify.do")
	public String updateFtFactPremiumDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactPremiumDaySumVO ftFactPremiumDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactPremiumDaySumVO", ftFactPremiumDaySumVO);
			return "ft/ftFactPremiumDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactPremiumDaySumVO.setUpdId(loginVO.getUserId());

		ftFactPremiumDaySumService.modifyFtFactPremiumDaySum(ftFactPremiumDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumDaySum/list.do";
	}

	/**
	 * 수입보험료팩트 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumDaySum/remove.do")
	public String deleteFtFactPremiumDaySum(FtFactPremiumDaySumVO ftFactPremiumDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactPremiumDaySum : " + ftFactPremiumDaySumVO.getSumDt());
		ftFactPremiumDaySumService.removeFtFactPremiumDaySum(ftFactPremiumDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumDaySum/list.do";
	}

}
