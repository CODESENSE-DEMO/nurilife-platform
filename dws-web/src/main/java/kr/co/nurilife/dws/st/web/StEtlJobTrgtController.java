package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StEtlJobTrgtService;
import kr.co.nurilife.dws.st.service.StEtlJobTrgtVO;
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
 * @Class Name : StEtlJobTrgtController.java
 * @Description : 적재작업 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     서준호         최초생성
 * @ 2019.09.15     박지영         CSR-2019-0372 화면 항목 변경
 * @ 2021.04.12     오지은         CSR-2021-0551 차세대 전환 대응
 * @ 2021.06.09     이정민         CSR-2021-0183 정렬순서 변경
 * @ 2021.11.19     황보람         CSR-2021-0282 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StEtlJobTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StEtlJobTrgtController.class);

	/** StEtlJobTrgtService */
	@Resource(name = "stEtlJobTrgtService")
	private StEtlJobTrgtService stEtlJobTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 적재작업 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stEtlJobTrgt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stEtlJobTrgt/list.do")
	public String retrieveStEtlJobTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stEtlJobTrgtService.retrieveStEtlJobTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stEtlJobTrgtService.retrieveStEtlJobTrgtListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stEtlJobTrgt/list";
	}

	/**
	 * 적재작업 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stEtlJobTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobTrgt/form.do")
	public String addStEtlJobTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stEtlJobTrgtVO", new StEtlJobTrgtVO());
		return "st/stEtlJobTrgt/form";
	}

	/**
	 * 적재작업 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stEtlJobTrgt/regist.do", method = RequestMethod.POST)
	public String addStEtlJobTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StEtlJobTrgtVO stEtlJobTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stEtlJobTrgtVO", stEtlJobTrgtVO);
			return "st/stEtlJobTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stEtlJobTrgtVO.setRegId(loginVO.getUserId());
		stEtlJobTrgtVO.setUpdId(loginVO.getUserId());

		stEtlJobTrgtService.registStEtlJobTrgt(stEtlJobTrgtVO);
		status.setComplete();
		return "forward:/st/stEtlJobTrgt/list.do";
	}

	/**
	 * 적재작업 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stEtlJobTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobTrgt/detail.do")
	public String updateStEtlJobTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StEtlJobTrgtVO vo = new StEtlJobTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 stEtlJobTrgtVO
		model.addAttribute(retrieveStEtlJobTrgt(vo, searchVO));
		return "st/stEtlJobTrgt/form";
	}

	/**
	 * 적재작업 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stEtlJobTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public StEtlJobTrgtVO retrieveStEtlJobTrgt(StEtlJobTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stEtlJobTrgtService.retrieveStEtlJobTrgt(vo);
	}

	/**
	 * 적재작업 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobTrgt/modify.do")
	public String updateStEtlJobTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StEtlJobTrgtVO stEtlJobTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stEtlJobTrgtVO", stEtlJobTrgtVO);
			return "st/stEtlJobTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stEtlJobTrgtVO.setUpdId(loginVO.getUserId());

		stEtlJobTrgtService.modifyStEtlJobTrgt(stEtlJobTrgtVO);
		status.setComplete();
		return "forward:/st/stEtlJobTrgt/list.do";
	}

	/**
	 * 적재작업 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stEtlJobTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stEtlJobTrgt/remove.do")
	public String deleteStEtlJobTrgt(StEtlJobTrgtVO stEtlJobTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StEtlJobTrgt : " + stEtlJobTrgtVO.getExtrDt());
		stEtlJobTrgtService.removeStEtlJobTrgt(stEtlJobTrgtVO);
		status.setComplete();
		return "forward:/st/stEtlJobTrgt/list.do";
	}

}
