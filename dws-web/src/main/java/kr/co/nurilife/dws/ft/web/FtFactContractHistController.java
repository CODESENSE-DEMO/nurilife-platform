package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactContractHistService;
import kr.co.nurilife.dws.ft.service.FtFactContractHistVO;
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
 * @Class Name : FtFactContractHistController.java
 * @Description : 계약팩트 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     황보람         최초생성
 * @ 2023.03.03     권혁진         CSR-2023-0090 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactContractHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactContractHistController.class);

	/** FtFactContractHistService */
	@Resource(name = "ftFactContractHistService")
	private FtFactContractHistService ftFactContractHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약팩트 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactContractHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactContractHist/list.do")
	public String retrieveFtFactContractHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactContractHistService.retrieveFtFactContractHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactContractHistService.retrieveFtFactContractHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactContractHist/list";
	}

	/**
	 * 계약팩트 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactContractHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractHist/form.do")
	public String addFtFactContractHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactContractHistVO", new FtFactContractHistVO());
		return "ft/ftFactContractHist/form";
	}

	/**
	 * 계약팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactContractHist/regist.do", method = RequestMethod.POST)
	public String addFtFactContractHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactContractHistVO ftFactContractHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactContractHistVO", ftFactContractHistVO);
			return "ft/ftFactContractHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactContractHistVO.setRegId(loginVO.getUserId());
		ftFactContractHistVO.setUpdId(loginVO.getUserId());

		ftFactContractHistService.registFtFactContractHist(ftFactContractHistVO);
		status.setComplete();
		return "forward:/ft/ftFactContractHist/list.do";
	}

	/**
	 * 계약팩트 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactContractHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractHist/detail.do")
	public String updateFtFactContractHistView(@RequestParam("sel_factContNo") String factContNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactContractHistVO vo = new FtFactContractHistVO();
		vo.setFactContNo(factContNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ftFactContractHistVO
		model.addAttribute(retrieveFtFactContractHist(vo, searchVO));
		return "ft/ftFactContractHist/form";
	}

	/**
	 * 계약팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactContractHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactContractHistVO retrieveFtFactContractHist(FtFactContractHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactContractHistService.retrieveFtFactContractHist(vo);
	}

	/**
	 * 계약팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractHist/modify.do")
	public String updateFtFactContractHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactContractHistVO ftFactContractHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactContractHistVO", ftFactContractHistVO);
			return "ft/ftFactContractHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactContractHistVO.setUpdId(loginVO.getUserId());

		ftFactContractHistService.modifyFtFactContractHist(ftFactContractHistVO);
		status.setComplete();
		return "forward:/ft/ftFactContractHist/list.do";
	}

	/**
	 * 계약팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractHist/remove.do")
	public String deleteFtFactContractHist(FtFactContractHistVO ftFactContractHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactContractHist : " + ftFactContractHistVO.getFactContNo());
		ftFactContractHistService.removeFtFactContractHist(ftFactContractHistVO);
		status.setComplete();
		return "forward:/ft/ftFactContractHist/list.do";
	}

}
