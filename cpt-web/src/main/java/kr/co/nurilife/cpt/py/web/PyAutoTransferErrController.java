package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyAutoTransferErrService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferErrVO;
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
 * @Class Name : PyAutoTransferErrController.java
 * @Description : 자동이체신청 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     오지은         최초생성
 * @ 2019.12.23     이정민         CSR-2019-0089 상품 개정 반영
 * @ 2020.08.08     오지은         CSR-2020-0582 차세대 전환 대응
 * @ 2022.08.16     김성훈         CSR-2022-0513 성능 개선(인덱스 힌트 추가)
 * @ 2023.11.08     정수진         CSR-2023-0595 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyAutoTransferErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyAutoTransferErrController.class);

	/** PyAutoTransferErrService */
	@Resource(name = "pyAutoTransferErrService")
	private PyAutoTransferErrService pyAutoTransferErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자동이체신청 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyAutoTransferErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyAutoTransferErr/list.do")
	public String retrievePyAutoTransferErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyAutoTransferErrService.retrievePyAutoTransferErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyAutoTransferErrService.retrievePyAutoTransferErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyAutoTransferErr/list";
	}

	/**
	 * 자동이체신청 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyAutoTransferErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferErr/form.do")
	public String addPyAutoTransferErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyAutoTransferErrVO", new PyAutoTransferErrVO());
		return "py/pyAutoTransferErr/form";
	}

	/**
	 * 자동이체신청 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyAutoTransferErr/regist.do", method = RequestMethod.POST)
	public String addPyAutoTransferErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyAutoTransferErrVO pyAutoTransferErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyAutoTransferErrVO", pyAutoTransferErrVO);
			return "py/pyAutoTransferErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyAutoTransferErrVO.setRegId(loginVO.getUserId());
		pyAutoTransferErrVO.setUpdId(loginVO.getUserId());

		pyAutoTransferErrService.registPyAutoTransferErr(pyAutoTransferErrVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferErr/list.do";
	}

	/**
	 * 자동이체신청 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyAutoTransferErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferErr/detail.do")
	public String updatePyAutoTransferErrView(@RequestParam("sel_autoTransferNo") String autoTransferNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyAutoTransferErrVO vo = new PyAutoTransferErrVO();
		vo.setAutoTransferNo(autoTransferNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 pyAutoTransferErrVO
		model.addAttribute(retrievePyAutoTransferErr(vo, searchVO));
		return "py/pyAutoTransferErr/form";
	}

	/**
	 * 자동이체신청 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyAutoTransferErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyAutoTransferErrVO retrievePyAutoTransferErr(PyAutoTransferErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyAutoTransferErrService.retrievePyAutoTransferErr(vo);
	}

	/**
	 * 자동이체신청 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferErr/modify.do")
	public String updatePyAutoTransferErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyAutoTransferErrVO pyAutoTransferErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyAutoTransferErrVO", pyAutoTransferErrVO);
			return "py/pyAutoTransferErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyAutoTransferErrVO.setUpdId(loginVO.getUserId());

		pyAutoTransferErrService.modifyPyAutoTransferErr(pyAutoTransferErrVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferErr/list.do";
	}

	/**
	 * 자동이체신청 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferErr/remove.do")
	public String deletePyAutoTransferErr(PyAutoTransferErrVO pyAutoTransferErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyAutoTransferErr : " + pyAutoTransferErrVO.getAutoTransferNo());
		pyAutoTransferErrService.removePyAutoTransferErr(pyAutoTransferErrVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferErr/list.do";
	}

}
