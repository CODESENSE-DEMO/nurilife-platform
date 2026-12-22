package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyAutoTransferHistService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferHistVO;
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
 * @Class Name : PyAutoTransferHistController.java
 * @Description : 자동이체신청 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     임재현         최초생성
 * @ 2023.11.15     김성훈         CSR-2023-0298 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyAutoTransferHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyAutoTransferHistController.class);

	/** PyAutoTransferHistService */
	@Resource(name = "pyAutoTransferHistService")
	private PyAutoTransferHistService pyAutoTransferHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자동이체신청 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyAutoTransferHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyAutoTransferHist/list.do")
	public String retrievePyAutoTransferHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyAutoTransferHistService.retrievePyAutoTransferHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyAutoTransferHistService.retrievePyAutoTransferHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyAutoTransferHist/list";
	}

	/**
	 * 자동이체신청 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyAutoTransferHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferHist/form.do")
	public String addPyAutoTransferHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyAutoTransferHistVO", new PyAutoTransferHistVO());
		return "py/pyAutoTransferHist/form";
	}

	/**
	 * 자동이체신청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyAutoTransferHist/regist.do", method = RequestMethod.POST)
	public String addPyAutoTransferHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyAutoTransferHistVO pyAutoTransferHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyAutoTransferHistVO", pyAutoTransferHistVO);
			return "py/pyAutoTransferHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyAutoTransferHistVO.setRegId(loginVO.getUserId());
		pyAutoTransferHistVO.setUpdId(loginVO.getUserId());

		pyAutoTransferHistService.registPyAutoTransferHist(pyAutoTransferHistVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferHist/list.do";
	}

	/**
	 * 자동이체신청 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyAutoTransferHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferHist/detail.do")
	public String updatePyAutoTransferHistView(@RequestParam("sel_autoTransferNo") String autoTransferNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyAutoTransferHistVO vo = new PyAutoTransferHistVO();
		vo.setAutoTransferNo(autoTransferNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 pyAutoTransferHistVO
		model.addAttribute(retrievePyAutoTransferHist(vo, searchVO));
		return "py/pyAutoTransferHist/form";
	}

	/**
	 * 자동이체신청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyAutoTransferHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyAutoTransferHistVO retrievePyAutoTransferHist(PyAutoTransferHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyAutoTransferHistService.retrievePyAutoTransferHist(vo);
	}

	/**
	 * 자동이체신청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferHist/modify.do")
	public String updatePyAutoTransferHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyAutoTransferHistVO pyAutoTransferHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyAutoTransferHistVO", pyAutoTransferHistVO);
			return "py/pyAutoTransferHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyAutoTransferHistVO.setUpdId(loginVO.getUserId());

		pyAutoTransferHistService.modifyPyAutoTransferHist(pyAutoTransferHistVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferHist/list.do";
	}

	/**
	 * 자동이체신청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferHist/remove.do")
	public String deletePyAutoTransferHist(PyAutoTransferHistVO pyAutoTransferHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyAutoTransferHist : " + pyAutoTransferHistVO.getAutoTransferNo());
		pyAutoTransferHistService.removePyAutoTransferHist(pyAutoTransferHistVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferHist/list.do";
	}

}
