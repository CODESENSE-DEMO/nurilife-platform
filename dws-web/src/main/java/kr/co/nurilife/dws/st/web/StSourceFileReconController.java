package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StSourceFileReconService;
import kr.co.nurilife.dws.st.service.StSourceFileReconVO;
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
 * @Class Name : StSourceFileReconController.java
 * @Description : 원천파일 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     조은비         최초생성
 * @ 2021.10.24     이정민         CSR-2021-0886 예외처리 보완
 * @ 2022.11.27     오지은         CSR-2022-0005 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StSourceFileReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileReconController.class);

	/** StSourceFileReconService */
	@Resource(name = "stSourceFileReconService")
	private StSourceFileReconService stSourceFileReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 원천파일 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stSourceFileRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stSourceFileRecon/list.do")
	public String retrieveStSourceFileReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stSourceFileReconService.retrieveStSourceFileReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stSourceFileReconService.retrieveStSourceFileReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stSourceFileRecon/list";
	}

	/**
	 * 원천파일 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stSourceFileRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileRecon/form.do")
	public String addStSourceFileReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stSourceFileReconVO", new StSourceFileReconVO());
		return "st/stSourceFileRecon/form";
	}

	/**
	 * 원천파일 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stSourceFileRecon/regist.do", method = RequestMethod.POST)
	public String addStSourceFileRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StSourceFileReconVO stSourceFileReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stSourceFileReconVO", stSourceFileReconVO);
			return "st/stSourceFileRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stSourceFileReconVO.setRegId(loginVO.getUserId());
		stSourceFileReconVO.setUpdId(loginVO.getUserId());

		stSourceFileReconService.registStSourceFileRecon(stSourceFileReconVO);
		status.setComplete();
		return "forward:/st/stSourceFileRecon/list.do";
	}

	/**
	 * 원천파일 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stSourceFileRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileRecon/detail.do")
	public String updateStSourceFileReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StSourceFileReconVO vo = new StSourceFileReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 stSourceFileReconVO
		model.addAttribute(retrieveStSourceFileRecon(vo, searchVO));
		return "st/stSourceFileRecon/form";
	}

	/**
	 * 원천파일 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stSourceFileReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public StSourceFileReconVO retrieveStSourceFileRecon(StSourceFileReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stSourceFileReconService.retrieveStSourceFileRecon(vo);
	}

	/**
	 * 원천파일 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileRecon/modify.do")
	public String updateStSourceFileRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StSourceFileReconVO stSourceFileReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stSourceFileReconVO", stSourceFileReconVO);
			return "st/stSourceFileRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stSourceFileReconVO.setUpdId(loginVO.getUserId());

		stSourceFileReconService.modifyStSourceFileRecon(stSourceFileReconVO);
		status.setComplete();
		return "forward:/st/stSourceFileRecon/list.do";
	}

	/**
	 * 원천파일 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileRecon/remove.do")
	public String deleteStSourceFileRecon(StSourceFileReconVO stSourceFileReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StSourceFileRecon : " + stSourceFileReconVO.getReconDt());
		stSourceFileReconService.removeStSourceFileRecon(stSourceFileReconVO);
		status.setComplete();
		return "forward:/st/stSourceFileRecon/list.do";
	}

}
