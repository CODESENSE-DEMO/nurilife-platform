package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyOnlinePayErrService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayErrVO;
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
 * @Class Name : PyOnlinePayErrController.java
 * @Description : 온라인납입 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     신미경         최초생성
 * @ 2021.09.26     한승우         CSR-2021-0155 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyOnlinePayErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyOnlinePayErrController.class);

	/** PyOnlinePayErrService */
	@Resource(name = "pyOnlinePayErrService")
	private PyOnlinePayErrService pyOnlinePayErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 온라인납입 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyOnlinePayErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyOnlinePayErr/list.do")
	public String retrievePyOnlinePayErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyOnlinePayErrService.retrievePyOnlinePayErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyOnlinePayErrService.retrievePyOnlinePayErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyOnlinePayErr/list";
	}

	/**
	 * 온라인납입 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyOnlinePayErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayErr/form.do")
	public String addPyOnlinePayErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyOnlinePayErrVO", new PyOnlinePayErrVO());
		return "py/pyOnlinePayErr/form";
	}

	/**
	 * 온라인납입 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyOnlinePayErr/regist.do", method = RequestMethod.POST)
	public String addPyOnlinePayErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyOnlinePayErrVO pyOnlinePayErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyOnlinePayErrVO", pyOnlinePayErrVO);
			return "py/pyOnlinePayErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyOnlinePayErrVO.setRegId(loginVO.getUserId());
		pyOnlinePayErrVO.setUpdId(loginVO.getUserId());

		pyOnlinePayErrService.registPyOnlinePayErr(pyOnlinePayErrVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayErr/list.do";
	}

	/**
	 * 온라인납입 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyOnlinePayErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayErr/detail.do")
	public String updatePyOnlinePayErrView(@RequestParam("sel_onlinePayNo") String onlinePayNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyOnlinePayErrVO vo = new PyOnlinePayErrVO();
		vo.setOnlinePayNo(onlinePayNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 pyOnlinePayErrVO
		model.addAttribute(retrievePyOnlinePayErr(vo, searchVO));
		return "py/pyOnlinePayErr/form";
	}

	/**
	 * 온라인납입 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyOnlinePayErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyOnlinePayErrVO retrievePyOnlinePayErr(PyOnlinePayErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyOnlinePayErrService.retrievePyOnlinePayErr(vo);
	}

	/**
	 * 온라인납입 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayErr/modify.do")
	public String updatePyOnlinePayErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyOnlinePayErrVO pyOnlinePayErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyOnlinePayErrVO", pyOnlinePayErrVO);
			return "py/pyOnlinePayErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyOnlinePayErrVO.setUpdId(loginVO.getUserId());

		pyOnlinePayErrService.modifyPyOnlinePayErr(pyOnlinePayErrVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayErr/list.do";
	}

	/**
	 * 온라인납입 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayErr/remove.do")
	public String deletePyOnlinePayErr(PyOnlinePayErrVO pyOnlinePayErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyOnlinePayErr : " + pyOnlinePayErrVO.getOnlinePayNo());
		pyOnlinePayErrService.removePyOnlinePayErr(pyOnlinePayErrVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayErr/list.do";
	}

}
