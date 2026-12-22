package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyRefundHistService;
import kr.co.nurilife.cpt.py.service.PyRefundHistVO;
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
 * @Class Name : PyRefundHistController.java
 * @Description : 환급금지급 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     조은비         최초생성
 * @ 2019.05.12     임재현         CSR-2019-0083 페이징 오류 수정
 * @ 2023.01.24     강민호         CSR-2023-0595 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyRefundHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyRefundHistController.class);

	/** PyRefundHistService */
	@Resource(name = "pyRefundHistService")
	private PyRefundHistService pyRefundHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 환급금지급 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyRefundHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyRefundHist/list.do")
	public String retrievePyRefundHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyRefundHistService.retrievePyRefundHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyRefundHistService.retrievePyRefundHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyRefundHist/list";
	}

	/**
	 * 환급금지급 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyRefundHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundHist/form.do")
	public String addPyRefundHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyRefundHistVO", new PyRefundHistVO());
		return "py/pyRefundHist/form";
	}

	/**
	 * 환급금지급 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyRefundHist/regist.do", method = RequestMethod.POST)
	public String addPyRefundHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyRefundHistVO pyRefundHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyRefundHistVO", pyRefundHistVO);
			return "py/pyRefundHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyRefundHistVO.setRegId(loginVO.getUserId());
		pyRefundHistVO.setUpdId(loginVO.getUserId());

		pyRefundHistService.registPyRefundHist(pyRefundHistVO);
		status.setComplete();
		return "forward:/py/pyRefundHist/list.do";
	}

	/**
	 * 환급금지급 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyRefundHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundHist/detail.do")
	public String updatePyRefundHistView(@RequestParam("sel_refundNo") String refundNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyRefundHistVO vo = new PyRefundHistVO();
		vo.setRefundNo(refundNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 pyRefundHistVO
		model.addAttribute(retrievePyRefundHist(vo, searchVO));
		return "py/pyRefundHist/form";
	}

	/**
	 * 환급금지급 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyRefundHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyRefundHistVO retrievePyRefundHist(PyRefundHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyRefundHistService.retrievePyRefundHist(vo);
	}

	/**
	 * 환급금지급 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundHist/modify.do")
	public String updatePyRefundHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyRefundHistVO pyRefundHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyRefundHistVO", pyRefundHistVO);
			return "py/pyRefundHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyRefundHistVO.setUpdId(loginVO.getUserId());

		pyRefundHistService.modifyPyRefundHist(pyRefundHistVO);
		status.setComplete();
		return "forward:/py/pyRefundHist/list.do";
	}

	/**
	 * 환급금지급 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundHist/remove.do")
	public String deletePyRefundHist(PyRefundHistVO pyRefundHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyRefundHist : " + pyRefundHistVO.getRefundNo());
		pyRefundHistService.removePyRefundHist(pyRefundHistVO);
		status.setComplete();
		return "forward:/py/pyRefundHist/list.do";
	}

}
