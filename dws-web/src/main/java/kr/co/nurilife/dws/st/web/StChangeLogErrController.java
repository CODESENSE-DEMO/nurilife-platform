package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StChangeLogErrService;
import kr.co.nurilife.dws.st.service.StChangeLogErrVO;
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
 * @Class Name : StChangeLogErrController.java
 * @Description : 변경분수집 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     박지영         최초생성
 * @ 2018.01.17     장혜린         CSR-2018-0532 조회조건 추가
 * @ 2020.05.20     김성훈         CSR-2020-0561 불필요 로그 정리
 * @ 2022.05.23     강민호         CSR-2022-0112 차세대 전환 대응
 * @ 2024.01.02     강민호         CSR-2024-0608 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StChangeLogErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StChangeLogErrController.class);

	/** StChangeLogErrService */
	@Resource(name = "stChangeLogErrService")
	private StChangeLogErrService stChangeLogErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 변경분수집 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stChangeLogErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stChangeLogErr/list.do")
	public String retrieveStChangeLogErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stChangeLogErrService.retrieveStChangeLogErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stChangeLogErrService.retrieveStChangeLogErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stChangeLogErr/list";
	}

	/**
	 * 변경분수집 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stChangeLogErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogErr/form.do")
	public String addStChangeLogErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stChangeLogErrVO", new StChangeLogErrVO());
		return "st/stChangeLogErr/form";
	}

	/**
	 * 변경분수집 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stChangeLogErr/regist.do", method = RequestMethod.POST)
	public String addStChangeLogErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StChangeLogErrVO stChangeLogErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stChangeLogErrVO", stChangeLogErrVO);
			return "st/stChangeLogErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stChangeLogErrVO.setRegId(loginVO.getUserId());
		stChangeLogErrVO.setUpdId(loginVO.getUserId());

		stChangeLogErrService.registStChangeLogErr(stChangeLogErrVO);
		status.setComplete();
		return "forward:/st/stChangeLogErr/list.do";
	}

	/**
	 * 변경분수집 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stChangeLogErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogErr/detail.do")
	public String updateStChangeLogErrView(@RequestParam("sel_changeLogNo") String changeLogNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StChangeLogErrVO vo = new StChangeLogErrVO();
		vo.setChangeLogNo(changeLogNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 stChangeLogErrVO
		model.addAttribute(retrieveStChangeLogErr(vo, searchVO));
		return "st/stChangeLogErr/form";
	}

	/**
	 * 변경분수집 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stChangeLogErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public StChangeLogErrVO retrieveStChangeLogErr(StChangeLogErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stChangeLogErrService.retrieveStChangeLogErr(vo);
	}

	/**
	 * 변경분수집 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogErr/modify.do")
	public String updateStChangeLogErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StChangeLogErrVO stChangeLogErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stChangeLogErrVO", stChangeLogErrVO);
			return "st/stChangeLogErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stChangeLogErrVO.setUpdId(loginVO.getUserId());

		stChangeLogErrService.modifyStChangeLogErr(stChangeLogErrVO);
		status.setComplete();
		return "forward:/st/stChangeLogErr/list.do";
	}

	/**
	 * 변경분수집 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogErr/remove.do")
	public String deleteStChangeLogErr(StChangeLogErrVO stChangeLogErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StChangeLogErr : " + stChangeLogErrVO.getChangeLogNo());
		stChangeLogErrService.removeStChangeLogErr(stChangeLogErrVO);
		status.setComplete();
		return "forward:/st/stChangeLogErr/list.do";
	}

}
