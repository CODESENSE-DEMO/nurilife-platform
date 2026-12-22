package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactAgentCrctService;
import kr.co.nurilife.dws.ft.service.FtFactAgentCrctVO;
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
 * @Class Name : FtFactAgentCrctController.java
 * @Description : 설계사실적팩트 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     이정민         최초생성
 * @ 2020.01.14     정수진         CSR-2020-0046 차세대 전환 대응
 * @ 2021.05.25     권혁진         CSR-2021-0468 운영 오류 수정
 * @ 2024.09.26     한승우         CSR-2024-0449 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactAgentCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactAgentCrctController.class);

	/** FtFactAgentCrctService */
	@Resource(name = "ftFactAgentCrctService")
	private FtFactAgentCrctService ftFactAgentCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 설계사실적팩트 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactAgentCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactAgentCrct/list.do")
	public String retrieveFtFactAgentCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactAgentCrctService.retrieveFtFactAgentCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactAgentCrctService.retrieveFtFactAgentCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactAgentCrct/list";
	}

	/**
	 * 설계사실적팩트 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactAgentCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentCrct/form.do")
	public String addFtFactAgentCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactAgentCrctVO", new FtFactAgentCrctVO());
		return "ft/ftFactAgentCrct/form";
	}

	/**
	 * 설계사실적팩트 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactAgentCrct/regist.do", method = RequestMethod.POST)
	public String addFtFactAgentCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactAgentCrctVO ftFactAgentCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactAgentCrctVO", ftFactAgentCrctVO);
			return "ft/ftFactAgentCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactAgentCrctVO.setRegId(loginVO.getUserId());
		ftFactAgentCrctVO.setUpdId(loginVO.getUserId());

		ftFactAgentCrctService.registFtFactAgentCrct(ftFactAgentCrctVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentCrct/list.do";
	}

	/**
	 * 설계사실적팩트 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactAgentCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentCrct/detail.do")
	public String updateFtFactAgentCrctView(@RequestParam("sel_factAgentNo") String factAgentNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactAgentCrctVO vo = new FtFactAgentCrctVO();
		vo.setFactAgentNo(factAgentNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 ftFactAgentCrctVO
		model.addAttribute(retrieveFtFactAgentCrct(vo, searchVO));
		return "ft/ftFactAgentCrct/form";
	}

	/**
	 * 설계사실적팩트 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactAgentCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactAgentCrctVO retrieveFtFactAgentCrct(FtFactAgentCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactAgentCrctService.retrieveFtFactAgentCrct(vo);
	}

	/**
	 * 설계사실적팩트 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentCrct/modify.do")
	public String updateFtFactAgentCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactAgentCrctVO ftFactAgentCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactAgentCrctVO", ftFactAgentCrctVO);
			return "ft/ftFactAgentCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactAgentCrctVO.setUpdId(loginVO.getUserId());

		ftFactAgentCrctService.modifyFtFactAgentCrct(ftFactAgentCrctVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentCrct/list.do";
	}

	/**
	 * 설계사실적팩트 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentCrct/remove.do")
	public String deleteFtFactAgentCrct(FtFactAgentCrctVO ftFactAgentCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactAgentCrct : " + ftFactAgentCrctVO.getFactAgentNo());
		ftFactAgentCrctService.removeFtFactAgentCrct(ftFactAgentCrctVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentCrct/list.do";
	}

}
