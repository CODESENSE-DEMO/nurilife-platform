package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactAgentDaySumService;
import kr.co.nurilife.dws.ft.service.FtFactAgentDaySumVO;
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
 * @Class Name : FtFactAgentDaySumController.java
 * @Description : 설계사실적팩트 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     오지은         최초생성
 * @ 2023.08.03     윤태식         CSR-2023-0083 컬럼 추가에 따른 수정
 * @ 2024.07.24     강민호         CSR-2024-0682 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactAgentDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactAgentDaySumController.class);

	/** FtFactAgentDaySumService */
	@Resource(name = "ftFactAgentDaySumService")
	private FtFactAgentDaySumService ftFactAgentDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 설계사실적팩트 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactAgentDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactAgentDaySum/list.do")
	public String retrieveFtFactAgentDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactAgentDaySumService.retrieveFtFactAgentDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactAgentDaySumService.retrieveFtFactAgentDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactAgentDaySum/list";
	}

	/**
	 * 설계사실적팩트 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactAgentDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentDaySum/form.do")
	public String addFtFactAgentDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactAgentDaySumVO", new FtFactAgentDaySumVO());
		return "ft/ftFactAgentDaySum/form";
	}

	/**
	 * 설계사실적팩트 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactAgentDaySum/regist.do", method = RequestMethod.POST)
	public String addFtFactAgentDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactAgentDaySumVO ftFactAgentDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactAgentDaySumVO", ftFactAgentDaySumVO);
			return "ft/ftFactAgentDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactAgentDaySumVO.setRegId(loginVO.getUserId());
		ftFactAgentDaySumVO.setUpdId(loginVO.getUserId());

		ftFactAgentDaySumService.registFtFactAgentDaySum(ftFactAgentDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentDaySum/list.do";
	}

	/**
	 * 설계사실적팩트 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactAgentDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentDaySum/detail.do")
	public String updateFtFactAgentDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactAgentDaySumVO vo = new FtFactAgentDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 ftFactAgentDaySumVO
		model.addAttribute(retrieveFtFactAgentDaySum(vo, searchVO));
		return "ft/ftFactAgentDaySum/form";
	}

	/**
	 * 설계사실적팩트 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactAgentDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactAgentDaySumVO retrieveFtFactAgentDaySum(FtFactAgentDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactAgentDaySumService.retrieveFtFactAgentDaySum(vo);
	}

	/**
	 * 설계사실적팩트 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentDaySum/modify.do")
	public String updateFtFactAgentDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactAgentDaySumVO ftFactAgentDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactAgentDaySumVO", ftFactAgentDaySumVO);
			return "ft/ftFactAgentDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactAgentDaySumVO.setUpdId(loginVO.getUserId());

		ftFactAgentDaySumService.modifyFtFactAgentDaySum(ftFactAgentDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentDaySum/list.do";
	}

	/**
	 * 설계사실적팩트 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentDaySum/remove.do")
	public String deleteFtFactAgentDaySum(FtFactAgentDaySumVO ftFactAgentDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactAgentDaySum : " + ftFactAgentDaySumVO.getSumDt());
		ftFactAgentDaySumService.removeFtFactAgentDaySum(ftFactAgentDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentDaySum/list.do";
	}

}
