package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StChangeLogTrgtService;
import kr.co.nurilife.dws.st.service.StChangeLogTrgtVO;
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
 * @Class Name : StChangeLogTrgtController.java
 * @Description : 변경분수집 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     강민호         최초생성
 * @ 2018.07.03     권혁진         CSR-2018-0603 화면 항목 변경
 * @ 2020.06.13     임재현         CSR-2020-0129 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StChangeLogTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StChangeLogTrgtController.class);

	/** StChangeLogTrgtService */
	@Resource(name = "stChangeLogTrgtService")
	private StChangeLogTrgtService stChangeLogTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 변경분수집 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stChangeLogTrgt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stChangeLogTrgt/list.do")
	public String retrieveStChangeLogTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stChangeLogTrgtService.retrieveStChangeLogTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stChangeLogTrgtService.retrieveStChangeLogTrgtListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stChangeLogTrgt/list";
	}

	/**
	 * 변경분수집 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stChangeLogTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogTrgt/form.do")
	public String addStChangeLogTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stChangeLogTrgtVO", new StChangeLogTrgtVO());
		return "st/stChangeLogTrgt/form";
	}

	/**
	 * 변경분수집 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stChangeLogTrgt/regist.do", method = RequestMethod.POST)
	public String addStChangeLogTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StChangeLogTrgtVO stChangeLogTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stChangeLogTrgtVO", stChangeLogTrgtVO);
			return "st/stChangeLogTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stChangeLogTrgtVO.setRegId(loginVO.getUserId());
		stChangeLogTrgtVO.setUpdId(loginVO.getUserId());

		stChangeLogTrgtService.registStChangeLogTrgt(stChangeLogTrgtVO);
		status.setComplete();
		return "forward:/st/stChangeLogTrgt/list.do";
	}

	/**
	 * 변경분수집 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stChangeLogTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogTrgt/detail.do")
	public String updateStChangeLogTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StChangeLogTrgtVO vo = new StChangeLogTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 stChangeLogTrgtVO
		model.addAttribute(retrieveStChangeLogTrgt(vo, searchVO));
		return "st/stChangeLogTrgt/form";
	}

	/**
	 * 변경분수집 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stChangeLogTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public StChangeLogTrgtVO retrieveStChangeLogTrgt(StChangeLogTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stChangeLogTrgtService.retrieveStChangeLogTrgt(vo);
	}

	/**
	 * 변경분수집 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogTrgt/modify.do")
	public String updateStChangeLogTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StChangeLogTrgtVO stChangeLogTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stChangeLogTrgtVO", stChangeLogTrgtVO);
			return "st/stChangeLogTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stChangeLogTrgtVO.setUpdId(loginVO.getUserId());

		stChangeLogTrgtService.modifyStChangeLogTrgt(stChangeLogTrgtVO);
		status.setComplete();
		return "forward:/st/stChangeLogTrgt/list.do";
	}

	/**
	 * 변경분수집 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogTrgt/remove.do")
	public String deleteStChangeLogTrgt(StChangeLogTrgtVO stChangeLogTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StChangeLogTrgt : " + stChangeLogTrgtVO.getExtrDt());
		stChangeLogTrgtService.removeStChangeLogTrgt(stChangeLogTrgtVO);
		status.setComplete();
		return "forward:/st/stChangeLogTrgt/list.do";
	}

}
