package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StSourceFileErrService;
import kr.co.nurilife.dws.st.service.StSourceFileErrVO;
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
 * @Class Name : StSourceFileErrController.java
 * @Description : 원천파일 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     정수진         최초생성
 * @ 2019.09.08     윤태식         CSR-2019-0440 컬럼 추가에 따른 수정
 * @ 2020.09.21     강민호         CSR-2020-0889 상품 개정 반영
 * @ 2022.07.19     황보람         CSR-2022-0210 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StSourceFileErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileErrController.class);

	/** StSourceFileErrService */
	@Resource(name = "stSourceFileErrService")
	private StSourceFileErrService stSourceFileErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 원천파일 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stSourceFileErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stSourceFileErr/list.do")
	public String retrieveStSourceFileErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stSourceFileErrService.retrieveStSourceFileErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stSourceFileErrService.retrieveStSourceFileErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stSourceFileErr/list";
	}

	/**
	 * 원천파일 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stSourceFileErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileErr/form.do")
	public String addStSourceFileErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stSourceFileErrVO", new StSourceFileErrVO());
		return "st/stSourceFileErr/form";
	}

	/**
	 * 원천파일 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stSourceFileErr/regist.do", method = RequestMethod.POST)
	public String addStSourceFileErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StSourceFileErrVO stSourceFileErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stSourceFileErrVO", stSourceFileErrVO);
			return "st/stSourceFileErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stSourceFileErrVO.setRegId(loginVO.getUserId());
		stSourceFileErrVO.setUpdId(loginVO.getUserId());

		stSourceFileErrService.registStSourceFileErr(stSourceFileErrVO);
		status.setComplete();
		return "forward:/st/stSourceFileErr/list.do";
	}

	/**
	 * 원천파일 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stSourceFileErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileErr/detail.do")
	public String updateStSourceFileErrView(@RequestParam("sel_srcFileNo") String srcFileNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StSourceFileErrVO vo = new StSourceFileErrVO();
		vo.setSrcFileNo(srcFileNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 stSourceFileErrVO
		model.addAttribute(retrieveStSourceFileErr(vo, searchVO));
		return "st/stSourceFileErr/form";
	}

	/**
	 * 원천파일 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stSourceFileErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public StSourceFileErrVO retrieveStSourceFileErr(StSourceFileErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stSourceFileErrService.retrieveStSourceFileErr(vo);
	}

	/**
	 * 원천파일 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileErr/modify.do")
	public String updateStSourceFileErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StSourceFileErrVO stSourceFileErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stSourceFileErrVO", stSourceFileErrVO);
			return "st/stSourceFileErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stSourceFileErrVO.setUpdId(loginVO.getUserId());

		stSourceFileErrService.modifyStSourceFileErr(stSourceFileErrVO);
		status.setComplete();
		return "forward:/st/stSourceFileErr/list.do";
	}

	/**
	 * 원천파일 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileErr/remove.do")
	public String deleteStSourceFileErr(StSourceFileErrVO stSourceFileErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StSourceFileErr : " + stSourceFileErrVO.getSrcFileNo());
		stSourceFileErrService.removeStSourceFileErr(stSourceFileErrVO);
		status.setComplete();
		return "forward:/st/stSourceFileErr/list.do";
	}

}
