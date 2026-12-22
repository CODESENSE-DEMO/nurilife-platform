package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StSourceFileAtchService;
import kr.co.nurilife.dws.st.service.StSourceFileAtchVO;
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
 * @Class Name : StSourceFileAtchController.java
 * @Description : 원천파일 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     서준호         최초생성
 * @ 2024.05.05     이정민         CSR-2024-0680 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StSourceFileAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileAtchController.class);

	/** StSourceFileAtchService */
	@Resource(name = "stSourceFileAtchService")
	private StSourceFileAtchService stSourceFileAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 원천파일 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stSourceFileAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stSourceFileAtch/list.do")
	public String retrieveStSourceFileAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stSourceFileAtchService.retrieveStSourceFileAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stSourceFileAtchService.retrieveStSourceFileAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stSourceFileAtch/list";
	}

	/**
	 * 원천파일 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stSourceFileAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileAtch/form.do")
	public String addStSourceFileAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stSourceFileAtchVO", new StSourceFileAtchVO());
		return "st/stSourceFileAtch/form";
	}

	/**
	 * 원천파일 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stSourceFileAtch/regist.do", method = RequestMethod.POST)
	public String addStSourceFileAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StSourceFileAtchVO stSourceFileAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stSourceFileAtchVO", stSourceFileAtchVO);
			return "st/stSourceFileAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stSourceFileAtchVO.setRegId(loginVO.getUserId());
		stSourceFileAtchVO.setUpdId(loginVO.getUserId());

		stSourceFileAtchService.registStSourceFileAtch(stSourceFileAtchVO);
		status.setComplete();
		return "forward:/st/stSourceFileAtch/list.do";
	}

	/**
	 * 원천파일 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stSourceFileAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileAtch/detail.do")
	public String updateStSourceFileAtchView(@RequestParam("sel_srcFileNo") String srcFileNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StSourceFileAtchVO vo = new StSourceFileAtchVO();
		vo.setSrcFileNo(srcFileNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 stSourceFileAtchVO
		model.addAttribute(retrieveStSourceFileAtch(vo, searchVO));
		return "st/stSourceFileAtch/form";
	}

	/**
	 * 원천파일 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stSourceFileAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public StSourceFileAtchVO retrieveStSourceFileAtch(StSourceFileAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stSourceFileAtchService.retrieveStSourceFileAtch(vo);
	}

	/**
	 * 원천파일 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileAtch/modify.do")
	public String updateStSourceFileAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StSourceFileAtchVO stSourceFileAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stSourceFileAtchVO", stSourceFileAtchVO);
			return "st/stSourceFileAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stSourceFileAtchVO.setUpdId(loginVO.getUserId());

		stSourceFileAtchService.modifyStSourceFileAtch(stSourceFileAtchVO);
		status.setComplete();
		return "forward:/st/stSourceFileAtch/list.do";
	}

	/**
	 * 원천파일 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileAtch/remove.do")
	public String deleteStSourceFileAtch(StSourceFileAtchVO stSourceFileAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StSourceFileAtch : " + stSourceFileAtchVO.getSrcFileNo());
		stSourceFileAtchService.removeStSourceFileAtch(stSourceFileAtchVO);
		status.setComplete();
		return "forward:/st/stSourceFileAtch/list.do";
	}

}
