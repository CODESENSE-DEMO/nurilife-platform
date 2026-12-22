package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyRefundService;
import kr.co.nurilife.cpt.py.service.PyRefundVO;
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
 * @Class Name : PyRefundController.java
 * @Description : 환급금지급 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.16     최동욱         최초생성
 * @ 2019.11.01     박지영         CSR-2019-0645 차세대 전환 대응
 * @ 2021.04.17     최동욱         CSR-2021-0869 금감원 지적사항 반영
 * @ 2021.07.02     강민호         CSR-2021-0008 상품 개정 반영
 * @ 2023.02.25     김성훈         CSR-2023-0479 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyRefundController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyRefundController.class);

	/** PyRefundService */
	@Resource(name = "pyRefundService")
	private PyRefundService pyRefundService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 환급금지급 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyRefund/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyRefund/list.do")
	public String retrievePyRefundList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyRefundService.retrievePyRefundList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyRefundService.retrievePyRefundListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyRefund/list";
	}

	/**
	 * 환급금지급 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyRefund/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefund/form.do")
	public String addPyRefundView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyRefundVO", new PyRefundVO());
		return "py/pyRefund/form";
	}

	/**
	 * 환급금지급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefund/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyRefund/regist.do", method = RequestMethod.POST)
	public String addPyRefund(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyRefundVO pyRefundVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyRefundVO", pyRefundVO);
			return "py/pyRefund/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyRefundVO.setRegId(loginVO.getUserId());
		pyRefundVO.setUpdId(loginVO.getUserId());

		pyRefundService.registPyRefund(pyRefundVO);
		status.setComplete();
		return "forward:/py/pyRefund/list.do";
	}

	/**
	 * 환급금지급 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyRefund/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefund/detail.do")
	public String updatePyRefundView(@RequestParam("sel_refundNo") String refundNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyRefundVO vo = new PyRefundVO();
		vo.setRefundNo(refundNo);
		// 변수명은 CoC 에 따라 pyRefundVO
		model.addAttribute(retrievePyRefund(vo, searchVO));
		return "py/pyRefund/form";
	}

	/**
	 * 환급금지급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyRefundVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyRefundVO retrievePyRefund(PyRefundVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyRefundService.retrievePyRefund(vo);
	}

	/**
	 * 환급금지급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefund/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefund/modify.do")
	public String updatePyRefund(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyRefundVO pyRefundVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyRefundVO", pyRefundVO);
			return "py/pyRefund/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyRefundVO.setUpdId(loginVO.getUserId());

		pyRefundService.modifyPyRefund(pyRefundVO);
		status.setComplete();
		return "forward:/py/pyRefund/list.do";
	}

	/**
	 * 환급금지급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefund/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefund/remove.do")
	public String deletePyRefund(PyRefundVO pyRefundVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyRefund : " + pyRefundVO.getRefundNo());
		pyRefundService.removePyRefund(pyRefundVO);
		status.setComplete();
		return "forward:/py/pyRefund/list.do";
	}

}
