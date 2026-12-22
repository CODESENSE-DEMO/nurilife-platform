package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactClaimDaySumService;
import kr.co.nurilife.dws.ft.service.FtFactClaimDaySumVO;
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
 * @Class Name : FtFactClaimDaySumController.java
 * @Description : 보험금팩트 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     권혁진         최초생성
 * @ 2020.10.22     조은비         CSR-2020-0077 정렬순서 변경
 * @ 2024.12.19     김성훈         CSR-2024-0445 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactClaimDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactClaimDaySumController.class);

	/** FtFactClaimDaySumService */
	@Resource(name = "ftFactClaimDaySumService")
	private FtFactClaimDaySumService ftFactClaimDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험금팩트 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactClaimDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactClaimDaySum/list.do")
	public String retrieveFtFactClaimDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactClaimDaySumService.retrieveFtFactClaimDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactClaimDaySumService.retrieveFtFactClaimDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactClaimDaySum/list";
	}

	/**
	 * 보험금팩트 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactClaimDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimDaySum/form.do")
	public String addFtFactClaimDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactClaimDaySumVO", new FtFactClaimDaySumVO());
		return "ft/ftFactClaimDaySum/form";
	}

	/**
	 * 보험금팩트 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactClaimDaySum/regist.do", method = RequestMethod.POST)
	public String addFtFactClaimDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactClaimDaySumVO ftFactClaimDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactClaimDaySumVO", ftFactClaimDaySumVO);
			return "ft/ftFactClaimDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactClaimDaySumVO.setRegId(loginVO.getUserId());
		ftFactClaimDaySumVO.setUpdId(loginVO.getUserId());

		ftFactClaimDaySumService.registFtFactClaimDaySum(ftFactClaimDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimDaySum/list.do";
	}

	/**
	 * 보험금팩트 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactClaimDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimDaySum/detail.do")
	public String updateFtFactClaimDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactClaimDaySumVO vo = new FtFactClaimDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 ftFactClaimDaySumVO
		model.addAttribute(retrieveFtFactClaimDaySum(vo, searchVO));
		return "ft/ftFactClaimDaySum/form";
	}

	/**
	 * 보험금팩트 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactClaimDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactClaimDaySumVO retrieveFtFactClaimDaySum(FtFactClaimDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactClaimDaySumService.retrieveFtFactClaimDaySum(vo);
	}

	/**
	 * 보험금팩트 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimDaySum/modify.do")
	public String updateFtFactClaimDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactClaimDaySumVO ftFactClaimDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactClaimDaySumVO", ftFactClaimDaySumVO);
			return "ft/ftFactClaimDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactClaimDaySumVO.setUpdId(loginVO.getUserId());

		ftFactClaimDaySumService.modifyFtFactClaimDaySum(ftFactClaimDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimDaySum/list.do";
	}

	/**
	 * 보험금팩트 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimDaySum/remove.do")
	public String deleteFtFactClaimDaySum(FtFactClaimDaySumVO ftFactClaimDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactClaimDaySum : " + ftFactClaimDaySumVO.getSumDt());
		ftFactClaimDaySumService.removeFtFactClaimDaySum(ftFactClaimDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimDaySum/list.do";
	}

}
