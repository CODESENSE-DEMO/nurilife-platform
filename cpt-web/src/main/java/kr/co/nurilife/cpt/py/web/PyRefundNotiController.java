package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyRefundNotiService;
import kr.co.nurilife.cpt.py.service.PyRefundNotiVO;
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
 * @Class Name : PyRefundNotiController.java
 * @Description : 환급금지급 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     정수진         최초생성
 * @ 2019.12.07     황보람         CSR-2019-0520 운영 오류 수정
 * @ 2021.08.23     오지은         CSR-2021-0346 페이징 오류 수정
 * @ 2021.10.27     박지영         CSR-2021-0122 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyRefundNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyRefundNotiController.class);

	/** PyRefundNotiService */
	@Resource(name = "pyRefundNotiService")
	private PyRefundNotiService pyRefundNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 환급금지급 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyRefundNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyRefundNoti/list.do")
	public String retrievePyRefundNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyRefundNotiService.retrievePyRefundNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyRefundNotiService.retrievePyRefundNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyRefundNoti/list";
	}

	/**
	 * 환급금지급 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyRefundNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundNoti/form.do")
	public String addPyRefundNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyRefundNotiVO", new PyRefundNotiVO());
		return "py/pyRefundNoti/form";
	}

	/**
	 * 환급금지급 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyRefundNoti/regist.do", method = RequestMethod.POST)
	public String addPyRefundNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyRefundNotiVO pyRefundNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyRefundNotiVO", pyRefundNotiVO);
			return "py/pyRefundNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyRefundNotiVO.setRegId(loginVO.getUserId());
		pyRefundNotiVO.setUpdId(loginVO.getUserId());

		pyRefundNotiService.registPyRefundNoti(pyRefundNotiVO);
		status.setComplete();
		return "forward:/py/pyRefundNoti/list.do";
	}

	/**
	 * 환급금지급 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyRefundNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundNoti/detail.do")
	public String updatePyRefundNotiView(@RequestParam("sel_refundNo") String refundNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyRefundNotiVO vo = new PyRefundNotiVO();
		vo.setRefundNo(refundNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 pyRefundNotiVO
		model.addAttribute(retrievePyRefundNoti(vo, searchVO));
		return "py/pyRefundNoti/form";
	}

	/**
	 * 환급금지급 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyRefundNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyRefundNotiVO retrievePyRefundNoti(PyRefundNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyRefundNotiService.retrievePyRefundNoti(vo);
	}

	/**
	 * 환급금지급 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundNoti/modify.do")
	public String updatePyRefundNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyRefundNotiVO pyRefundNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyRefundNotiVO", pyRefundNotiVO);
			return "py/pyRefundNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyRefundNotiVO.setUpdId(loginVO.getUserId());

		pyRefundNotiService.modifyPyRefundNoti(pyRefundNotiVO);
		status.setComplete();
		return "forward:/py/pyRefundNoti/list.do";
	}

	/**
	 * 환급금지급 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundNoti/remove.do")
	public String deletePyRefundNoti(PyRefundNotiVO pyRefundNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyRefundNoti : " + pyRefundNotiVO.getRefundNo());
		pyRefundNotiService.removePyRefundNoti(pyRefundNotiVO);
		status.setComplete();
		return "forward:/py/pyRefundNoti/list.do";
	}

}
