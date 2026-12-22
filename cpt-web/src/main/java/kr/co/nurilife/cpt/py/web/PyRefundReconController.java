package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyRefundReconService;
import kr.co.nurilife.cpt.py.service.PyRefundReconVO;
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
 * @Class Name : PyRefundReconController.java
 * @Description : 환급금지급 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     서준호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyRefundReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyRefundReconController.class);

	/** PyRefundReconService */
	@Resource(name = "pyRefundReconService")
	private PyRefundReconService pyRefundReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 환급금지급 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyRefundRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyRefundRecon/list.do")
	public String retrievePyRefundReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyRefundReconService.retrievePyRefundReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyRefundReconService.retrievePyRefundReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyRefundRecon/list";
	}

	/**
	 * 환급금지급 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyRefundRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundRecon/form.do")
	public String addPyRefundReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyRefundReconVO", new PyRefundReconVO());
		return "py/pyRefundRecon/form";
	}

	/**
	 * 환급금지급 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyRefundRecon/regist.do", method = RequestMethod.POST)
	public String addPyRefundRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyRefundReconVO pyRefundReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyRefundReconVO", pyRefundReconVO);
			return "py/pyRefundRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyRefundReconVO.setRegId(loginVO.getUserId());
		pyRefundReconVO.setUpdId(loginVO.getUserId());

		pyRefundReconService.registPyRefundRecon(pyRefundReconVO);
		status.setComplete();
		return "forward:/py/pyRefundRecon/list.do";
	}

	/**
	 * 환급금지급 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyRefundRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundRecon/detail.do")
	public String updatePyRefundReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyRefundReconVO vo = new PyRefundReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 pyRefundReconVO
		model.addAttribute(retrievePyRefundRecon(vo, searchVO));
		return "py/pyRefundRecon/form";
	}

	/**
	 * 환급금지급 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyRefundReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyRefundReconVO retrievePyRefundRecon(PyRefundReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyRefundReconService.retrievePyRefundRecon(vo);
	}

	/**
	 * 환급금지급 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundRecon/modify.do")
	public String updatePyRefundRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyRefundReconVO pyRefundReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyRefundReconVO", pyRefundReconVO);
			return "py/pyRefundRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyRefundReconVO.setUpdId(loginVO.getUserId());

		pyRefundReconService.modifyPyRefundRecon(pyRefundReconVO);
		status.setComplete();
		return "forward:/py/pyRefundRecon/list.do";
	}

	/**
	 * 환급금지급 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyRefundRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyRefundRecon/remove.do")
	public String deletePyRefundRecon(PyRefundReconVO pyRefundReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyRefundRecon : " + pyRefundReconVO.getReconDt());
		pyRefundReconService.removePyRefundRecon(pyRefundReconVO);
		status.setComplete();
		return "forward:/py/pyRefundRecon/list.do";
	}

}
