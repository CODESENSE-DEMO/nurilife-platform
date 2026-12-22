package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyRefundErrService;
import kr.co.nurilife.cpt.py.service.PyRefundErrVO;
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
 * @Class Name : PyRefundErrController.java
 * @Description : 환급금지급 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     오지은         최초생성
 * @ 2024.02.26     조은비         CSR-2024-0588 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyRefundErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyRefundErrController.class);

	/** PyRefundErrService */
	@Resource(name = "pyRefundErrService")
	private PyRefundErrService pyRefundErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 환급금지급 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyRefundErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyRefundErr/list.do")
	public String retrievePyRefundErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyRefundErrService.retrievePyRefundErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyRefundErrService.retrievePyRefundErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyRefundErr/list";
	}

	/**
	 * 환급금지급 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyRefundErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundErr/form.do")
	public String addPyRefundErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyRefundErrVO", new PyRefundErrVO());
		return "py/pyRefundErr/form";
	}

	/**
	 * 환급금지급 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyRefundErr/regist.do", method = RequestMethod.POST)
	public String addPyRefundErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyRefundErrVO pyRefundErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyRefundErrVO", pyRefundErrVO);
			return "py/pyRefundErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyRefundErrVO.setRegId(loginVO.getUserId());
		pyRefundErrVO.setUpdId(loginVO.getUserId());

		pyRefundErrService.registPyRefundErr(pyRefundErrVO);
		status.setComplete();
		return "forward:/py/pyRefundErr/list.do";
	}

	/**
	 * 환급금지급 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyRefundErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundErr/detail.do")
	public String updatePyRefundErrView(@RequestParam("sel_refundNo") String refundNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyRefundErrVO vo = new PyRefundErrVO();
		vo.setRefundNo(refundNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 pyRefundErrVO
		model.addAttribute(retrievePyRefundErr(vo, searchVO));
		return "py/pyRefundErr/form";
	}

	/**
	 * 환급금지급 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyRefundErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyRefundErrVO retrievePyRefundErr(PyRefundErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyRefundErrService.retrievePyRefundErr(vo);
	}

	/**
	 * 환급금지급 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundErr/modify.do")
	public String updatePyRefundErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyRefundErrVO pyRefundErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyRefundErrVO", pyRefundErrVO);
			return "py/pyRefundErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyRefundErrVO.setUpdId(loginVO.getUserId());

		pyRefundErrService.modifyPyRefundErr(pyRefundErrVO);
		status.setComplete();
		return "forward:/py/pyRefundErr/list.do";
	}

	/**
	 * 환급금지급 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundErr/remove.do")
	public String deletePyRefundErr(PyRefundErrVO pyRefundErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyRefundErr : " + pyRefundErrVO.getRefundNo());
		pyRefundErrService.removePyRefundErr(pyRefundErrVO);
		status.setComplete();
		return "forward:/py/pyRefundErr/list.do";
	}

}
