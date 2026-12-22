package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactClaimHistService;
import kr.co.nurilife.dws.ft.service.FtFactClaimHistVO;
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
 * @Class Name : FtFactClaimHistController.java
 * @Description : 보험금팩트 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     윤태식         최초생성
 * @ 2019.12.10     박지영         CSR-2019-0323 개인정보 마스킹 적용
 * @ 2020.04.23     조은비         CSR-2020-0375 페이징 오류 수정
 * @ 2023.09.19     김성훈         CSR-2023-0489 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactClaimHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactClaimHistController.class);

	/** FtFactClaimHistService */
	@Resource(name = "ftFactClaimHistService")
	private FtFactClaimHistService ftFactClaimHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험금팩트 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactClaimHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactClaimHist/list.do")
	public String retrieveFtFactClaimHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactClaimHistService.retrieveFtFactClaimHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactClaimHistService.retrieveFtFactClaimHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactClaimHist/list";
	}

	/**
	 * 보험금팩트 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactClaimHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimHist/form.do")
	public String addFtFactClaimHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactClaimHistVO", new FtFactClaimHistVO());
		return "ft/ftFactClaimHist/form";
	}

	/**
	 * 보험금팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactClaimHist/regist.do", method = RequestMethod.POST)
	public String addFtFactClaimHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactClaimHistVO ftFactClaimHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactClaimHistVO", ftFactClaimHistVO);
			return "ft/ftFactClaimHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactClaimHistVO.setRegId(loginVO.getUserId());
		ftFactClaimHistVO.setUpdId(loginVO.getUserId());

		ftFactClaimHistService.registFtFactClaimHist(ftFactClaimHistVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimHist/list.do";
	}

	/**
	 * 보험금팩트 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactClaimHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimHist/detail.do")
	public String updateFtFactClaimHistView(@RequestParam("sel_factClaimNo") String factClaimNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactClaimHistVO vo = new FtFactClaimHistVO();
		vo.setFactClaimNo(factClaimNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ftFactClaimHistVO
		model.addAttribute(retrieveFtFactClaimHist(vo, searchVO));
		return "ft/ftFactClaimHist/form";
	}

	/**
	 * 보험금팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactClaimHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactClaimHistVO retrieveFtFactClaimHist(FtFactClaimHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactClaimHistService.retrieveFtFactClaimHist(vo);
	}

	/**
	 * 보험금팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimHist/modify.do")
	public String updateFtFactClaimHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactClaimHistVO ftFactClaimHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactClaimHistVO", ftFactClaimHistVO);
			return "ft/ftFactClaimHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactClaimHistVO.setUpdId(loginVO.getUserId());

		ftFactClaimHistService.modifyFtFactClaimHist(ftFactClaimHistVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimHist/list.do";
	}

	/**
	 * 보험금팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimHist/remove.do")
	public String deleteFtFactClaimHist(FtFactClaimHistVO ftFactClaimHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactClaimHist : " + ftFactClaimHistVO.getFactClaimNo());
		ftFactClaimHistService.removeFtFactClaimHist(ftFactClaimHistVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimHist/list.do";
	}

}
