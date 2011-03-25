package kr.co.nurilife.nbs.uw.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.uw.service.UwExtraPremService;
import kr.co.nurilife.nbs.uw.service.UwExtraPremVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : UwExtraPremController.java
 * @Description : 할증 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.12     임재현         최초생성
 * @ 2020.05.24     오지은         CSR-2020-0126 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2011.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class UwExtraPremController {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwExtraPremController.class);

	/** UwExtraPremService */
	@Resource(name = "uwExtraPremService")
	private UwExtraPremService uwExtraPremService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 할증 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "uw/uwExtraPremList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/uwExtraPremList.do")
	public String selectUwExtraPremList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = uwExtraPremService.selectUwExtraPremList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = uwExtraPremService.selectUwExtraPremListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "uw/uwExtraPremList";
	}

	/**
	 * 할증 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwExtraPremRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwExtraPremView.do", method = RequestMethod.GET)
	public String addUwExtraPremView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("uwExtraPremVO", new UwExtraPremVO());
		return "uw/uwExtraPremRegister";
	}

	/**
	 * 할증을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwExtraPremList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwExtraPrem.do", method = RequestMethod.POST)
	public String addUwExtraPrem(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwExtraPremVO uwExtraPremVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwExtraPremVO", uwExtraPremVO);
			return "uw/uwExtraPremRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwExtraPremVO.setRegId(loginVO.getUserId());
		uwExtraPremVO.setUpdId(loginVO.getUserId());

		uwExtraPremService.insertUwExtraPrem(uwExtraPremVO);
		status.setComplete();
		return "forward:/uw/uwExtraPremList.do";
	}

	/**
	 * 할증 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwExtraPremRegister"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwExtraPremView.do")
	public String updateUwExtraPremView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_extraSeq") String extraSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		UwExtraPremVO vo = new UwExtraPremVO();
		vo.setContNo(contNo);
		vo.setExtraSeq(extraSeq);
		// 변수명은 CoC 에 따라 uwExtraPremVO
		model.addAttribute(selectUwExtraPrem(vo, searchVO));
		return "uw/uwExtraPremRegister";
	}

	/**
	 * 할증을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwExtraPremVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("uwExtraPremVO") - 조회한 정보
	 * @exception Exception
	 */
	public UwExtraPremVO selectUwExtraPrem(UwExtraPremVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return uwExtraPremService.selectUwExtraPrem(vo);
	}

	/**
	 * 할증을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwExtraPremList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwExtraPrem.do")
	public String updateUwExtraPrem(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwExtraPremVO uwExtraPremVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwExtraPremVO", uwExtraPremVO);
			return "uw/uwExtraPremRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwExtraPremVO.setUpdId(loginVO.getUserId());

		uwExtraPremService.updateUwExtraPrem(uwExtraPremVO);
		status.setComplete();
		return "forward:/uw/uwExtraPremList.do";
	}

	/**
	 * 할증을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwExtraPremList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/deleteUwExtraPrem.do")
	public String deleteUwExtraPrem(UwExtraPremVO uwExtraPremVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete UwExtraPrem : " + uwExtraPremVO.getContNo());
		uwExtraPremService.deleteUwExtraPrem(uwExtraPremVO);
		status.setComplete();
		return "forward:/uw/uwExtraPremList.do";
	}

}
