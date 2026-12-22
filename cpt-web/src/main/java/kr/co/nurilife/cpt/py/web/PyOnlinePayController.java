package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyOnlinePayService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayVO;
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
 * @Class Name : PyOnlinePayController.java
 * @Description : 온라인납입 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     김성훈         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyOnlinePayController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyOnlinePayController.class);

	/** PyOnlinePayService */
	@Resource(name = "pyOnlinePayService")
	private PyOnlinePayService pyOnlinePayService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 온라인납입 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyOnlinePay/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyOnlinePay/list.do")
	public String retrievePyOnlinePayList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyOnlinePayService.retrievePyOnlinePayList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyOnlinePayService.retrievePyOnlinePayListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyOnlinePay/list";
	}

	/**
	 * 온라인납입 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyOnlinePay/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePay/form.do")
	public String addPyOnlinePayView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyOnlinePayVO", new PyOnlinePayVO());
		return "py/pyOnlinePay/form";
	}

	/**
	 * 온라인납입을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePay/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyOnlinePay/regist.do", method = RequestMethod.POST)
	public String addPyOnlinePay(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyOnlinePayVO pyOnlinePayVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyOnlinePayVO", pyOnlinePayVO);
			return "py/pyOnlinePay/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyOnlinePayVO.setRegId(loginVO.getUserId());
		pyOnlinePayVO.setUpdId(loginVO.getUserId());

		pyOnlinePayService.registPyOnlinePay(pyOnlinePayVO);
		status.setComplete();
		return "forward:/py/pyOnlinePay/list.do";
	}

	/**
	 * 온라인납입 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyOnlinePay/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePay/detail.do")
	public String updatePyOnlinePayView(@RequestParam("sel_onlinePayNo") String onlinePayNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyOnlinePayVO vo = new PyOnlinePayVO();
		vo.setOnlinePayNo(onlinePayNo);
		// 변수명은 CoC 에 따라 pyOnlinePayVO
		model.addAttribute(retrievePyOnlinePay(vo, searchVO));
		return "py/pyOnlinePay/form";
	}

	/**
	 * 온라인납입을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyOnlinePayVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyOnlinePayVO retrievePyOnlinePay(PyOnlinePayVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyOnlinePayService.retrievePyOnlinePay(vo);
	}

	/**
	 * 온라인납입을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePay/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePay/modify.do")
	public String updatePyOnlinePay(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyOnlinePayVO pyOnlinePayVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyOnlinePayVO", pyOnlinePayVO);
			return "py/pyOnlinePay/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyOnlinePayVO.setUpdId(loginVO.getUserId());

		pyOnlinePayService.modifyPyOnlinePay(pyOnlinePayVO);
		status.setComplete();
		return "forward:/py/pyOnlinePay/list.do";
	}

	/**
	 * 온라인납입을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePay/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePay/remove.do")
	public String deletePyOnlinePay(PyOnlinePayVO pyOnlinePayVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyOnlinePay : " + pyOnlinePayVO.getOnlinePayNo());
		pyOnlinePayService.removePyOnlinePay(pyOnlinePayVO);
		status.setComplete();
		return "forward:/py/pyOnlinePay/list.do";
	}

}
