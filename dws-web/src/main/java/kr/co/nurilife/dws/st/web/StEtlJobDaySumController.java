package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StEtlJobDaySumService;
import kr.co.nurilife.dws.st.service.StEtlJobDaySumVO;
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
 * @Class Name : StEtlJobDaySumController.java
 * @Description : 적재작업 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     강민호         최초생성
 * @ 2018.01.23     박지영         CSR-2018-0800 예외처리 보완
 * @ 2019.04.21     정수진         CSR-2019-0023 정렬순서 변경
 * @ 2022.07.07     임재현         CSR-2022-0127 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StEtlJobDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StEtlJobDaySumController.class);

	/** StEtlJobDaySumService */
	@Resource(name = "stEtlJobDaySumService")
	private StEtlJobDaySumService stEtlJobDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 적재작업 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stEtlJobDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stEtlJobDaySum/list.do")
	public String retrieveStEtlJobDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stEtlJobDaySumService.retrieveStEtlJobDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stEtlJobDaySumService.retrieveStEtlJobDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stEtlJobDaySum/list";
	}

	/**
	 * 적재작업 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stEtlJobDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobDaySum/form.do")
	public String addStEtlJobDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stEtlJobDaySumVO", new StEtlJobDaySumVO());
		return "st/stEtlJobDaySum/form";
	}

	/**
	 * 적재작업 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stEtlJobDaySum/regist.do", method = RequestMethod.POST)
	public String addStEtlJobDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StEtlJobDaySumVO stEtlJobDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stEtlJobDaySumVO", stEtlJobDaySumVO);
			return "st/stEtlJobDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stEtlJobDaySumVO.setRegId(loginVO.getUserId());
		stEtlJobDaySumVO.setUpdId(loginVO.getUserId());

		stEtlJobDaySumService.registStEtlJobDaySum(stEtlJobDaySumVO);
		status.setComplete();
		return "forward:/st/stEtlJobDaySum/list.do";
	}

	/**
	 * 적재작업 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stEtlJobDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobDaySum/detail.do")
	public String updateStEtlJobDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_cycleCd") String cycleCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StEtlJobDaySumVO vo = new StEtlJobDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setCycleCd(cycleCd);
		// 변수명은 CoC 에 따라 stEtlJobDaySumVO
		model.addAttribute(retrieveStEtlJobDaySum(vo, searchVO));
		return "st/stEtlJobDaySum/form";
	}

	/**
	 * 적재작업 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stEtlJobDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public StEtlJobDaySumVO retrieveStEtlJobDaySum(StEtlJobDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stEtlJobDaySumService.retrieveStEtlJobDaySum(vo);
	}

	/**
	 * 적재작업 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobDaySum/modify.do")
	public String updateStEtlJobDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StEtlJobDaySumVO stEtlJobDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stEtlJobDaySumVO", stEtlJobDaySumVO);
			return "st/stEtlJobDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stEtlJobDaySumVO.setUpdId(loginVO.getUserId());

		stEtlJobDaySumService.modifyStEtlJobDaySum(stEtlJobDaySumVO);
		status.setComplete();
		return "forward:/st/stEtlJobDaySum/list.do";
	}

	/**
	 * 적재작업 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobDaySum/remove.do")
	public String deleteStEtlJobDaySum(StEtlJobDaySumVO stEtlJobDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StEtlJobDaySum : " + stEtlJobDaySumVO.getSumDt());
		stEtlJobDaySumService.removeStEtlJobDaySum(stEtlJobDaySumVO);
		status.setComplete();
		return "forward:/st/stEtlJobDaySum/list.do";
	}

}
