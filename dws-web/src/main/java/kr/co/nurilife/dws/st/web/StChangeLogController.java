package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StChangeLogService;
import kr.co.nurilife.dws.st.service.StChangeLogVO;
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
 * @Class Name : StChangeLogController.java
 * @Description : 변경분수집 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     권혁진         최초생성
 * @ 2021.08.13     한승우         CSR-2021-0524 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StChangeLogController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StChangeLogController.class);

	/** StChangeLogService */
	@Resource(name = "stChangeLogService")
	private StChangeLogService stChangeLogService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 변경분수집 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stChangeLog/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stChangeLog/list.do")
	public String retrieveStChangeLogList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stChangeLogService.retrieveStChangeLogList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stChangeLogService.retrieveStChangeLogListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stChangeLog/list";
	}

	/**
	 * 변경분수집 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stChangeLog/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLog/form.do")
	public String addStChangeLogView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stChangeLogVO", new StChangeLogVO());
		return "st/stChangeLog/form";
	}

	/**
	 * 변경분수집을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLog/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stChangeLog/regist.do", method = RequestMethod.POST)
	public String addStChangeLog(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StChangeLogVO stChangeLogVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stChangeLogVO", stChangeLogVO);
			return "st/stChangeLog/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stChangeLogVO.setRegId(loginVO.getUserId());
		stChangeLogVO.setUpdId(loginVO.getUserId());

		stChangeLogService.registStChangeLog(stChangeLogVO);
		status.setComplete();
		return "forward:/st/stChangeLog/list.do";
	}

	/**
	 * 변경분수집 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stChangeLog/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLog/detail.do")
	public String updateStChangeLogView(@RequestParam("sel_changeLogNo") String changeLogNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StChangeLogVO vo = new StChangeLogVO();
		vo.setChangeLogNo(changeLogNo);
		// 변수명은 CoC 에 따라 stChangeLogVO
		model.addAttribute(retrieveStChangeLog(vo, searchVO));
		return "st/stChangeLog/form";
	}

	/**
	 * 변경분수집을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stChangeLogVO") - 조회한 정보
	 * @exception Exception
	 */
	public StChangeLogVO retrieveStChangeLog(StChangeLogVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stChangeLogService.retrieveStChangeLog(vo);
	}

	/**
	 * 변경분수집을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLog/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLog/modify.do")
	public String updateStChangeLog(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StChangeLogVO stChangeLogVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stChangeLogVO", stChangeLogVO);
			return "st/stChangeLog/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stChangeLogVO.setUpdId(loginVO.getUserId());

		stChangeLogService.modifyStChangeLog(stChangeLogVO);
		status.setComplete();
		return "forward:/st/stChangeLog/list.do";
	}

	/**
	 * 변경분수집을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLog/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLog/remove.do")
	public String deleteStChangeLog(StChangeLogVO stChangeLogVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StChangeLog : " + stChangeLogVO.getChangeLogNo());
		stChangeLogService.removeStChangeLog(stChangeLogVO);
		status.setComplete();
		return "forward:/st/stChangeLog/list.do";
	}

}
