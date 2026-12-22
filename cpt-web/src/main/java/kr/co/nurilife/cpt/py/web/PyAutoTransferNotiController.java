package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyAutoTransferNotiService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferNotiVO;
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
 * @Class Name : PyAutoTransferNotiController.java
 * @Description : 자동이체신청 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     박지영         최초생성
 * @ 2019.01.19     정수진         CSR-2019-0216 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyAutoTransferNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyAutoTransferNotiController.class);

	/** PyAutoTransferNotiService */
	@Resource(name = "pyAutoTransferNotiService")
	private PyAutoTransferNotiService pyAutoTransferNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자동이체신청 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyAutoTransferNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyAutoTransferNoti/list.do")
	public String retrievePyAutoTransferNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyAutoTransferNotiService.retrievePyAutoTransferNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyAutoTransferNotiService.retrievePyAutoTransferNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyAutoTransferNoti/list";
	}

	/**
	 * 자동이체신청 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyAutoTransferNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferNoti/form.do")
	public String addPyAutoTransferNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyAutoTransferNotiVO", new PyAutoTransferNotiVO());
		return "py/pyAutoTransferNoti/form";
	}

	/**
	 * 자동이체신청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyAutoTransferNoti/regist.do", method = RequestMethod.POST)
	public String addPyAutoTransferNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyAutoTransferNotiVO pyAutoTransferNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyAutoTransferNotiVO", pyAutoTransferNotiVO);
			return "py/pyAutoTransferNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyAutoTransferNotiVO.setRegId(loginVO.getUserId());
		pyAutoTransferNotiVO.setUpdId(loginVO.getUserId());

		pyAutoTransferNotiService.registPyAutoTransferNoti(pyAutoTransferNotiVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferNoti/list.do";
	}

	/**
	 * 자동이체신청 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyAutoTransferNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferNoti/detail.do")
	public String updatePyAutoTransferNotiView(@RequestParam("sel_autoTransferNo") String autoTransferNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyAutoTransferNotiVO vo = new PyAutoTransferNotiVO();
		vo.setAutoTransferNo(autoTransferNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 pyAutoTransferNotiVO
		model.addAttribute(retrievePyAutoTransferNoti(vo, searchVO));
		return "py/pyAutoTransferNoti/form";
	}

	/**
	 * 자동이체신청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyAutoTransferNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyAutoTransferNotiVO retrievePyAutoTransferNoti(PyAutoTransferNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyAutoTransferNotiService.retrievePyAutoTransferNoti(vo);
	}

	/**
	 * 자동이체신청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferNoti/modify.do")
	public String updatePyAutoTransferNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyAutoTransferNotiVO pyAutoTransferNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyAutoTransferNotiVO", pyAutoTransferNotiVO);
			return "py/pyAutoTransferNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyAutoTransferNotiVO.setUpdId(loginVO.getUserId());

		pyAutoTransferNotiService.modifyPyAutoTransferNoti(pyAutoTransferNotiVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferNoti/list.do";
	}

	/**
	 * 자동이체신청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferNoti/remove.do")
	public String deletePyAutoTransferNoti(PyAutoTransferNotiVO pyAutoTransferNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyAutoTransferNoti : " + pyAutoTransferNotiVO.getAutoTransferNo());
		pyAutoTransferNotiService.removePyAutoTransferNoti(pyAutoTransferNotiVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferNoti/list.do";
	}

}
