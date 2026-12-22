package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyAutoTransferReconService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferReconVO;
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
 * @Class Name : PyAutoTransferReconController.java
 * @Description : 자동이체신청 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     권혁진         최초생성
 * @ 2021.07.17     김성훈         CSR-2021-0697 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyAutoTransferReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyAutoTransferReconController.class);

	/** PyAutoTransferReconService */
	@Resource(name = "pyAutoTransferReconService")
	private PyAutoTransferReconService pyAutoTransferReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자동이체신청 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyAutoTransferRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyAutoTransferRecon/list.do")
	public String retrievePyAutoTransferReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyAutoTransferReconService.retrievePyAutoTransferReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyAutoTransferReconService.retrievePyAutoTransferReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyAutoTransferRecon/list";
	}

	/**
	 * 자동이체신청 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyAutoTransferRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferRecon/form.do")
	public String addPyAutoTransferReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyAutoTransferReconVO", new PyAutoTransferReconVO());
		return "py/pyAutoTransferRecon/form";
	}

	/**
	 * 자동이체신청 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyAutoTransferRecon/regist.do", method = RequestMethod.POST)
	public String addPyAutoTransferRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyAutoTransferReconVO pyAutoTransferReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyAutoTransferReconVO", pyAutoTransferReconVO);
			return "py/pyAutoTransferRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyAutoTransferReconVO.setRegId(loginVO.getUserId());
		pyAutoTransferReconVO.setUpdId(loginVO.getUserId());

		pyAutoTransferReconService.registPyAutoTransferRecon(pyAutoTransferReconVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferRecon/list.do";
	}

	/**
	 * 자동이체신청 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyAutoTransferRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferRecon/detail.do")
	public String updatePyAutoTransferReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyAutoTransferReconVO vo = new PyAutoTransferReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 pyAutoTransferReconVO
		model.addAttribute(retrievePyAutoTransferRecon(vo, searchVO));
		return "py/pyAutoTransferRecon/form";
	}

	/**
	 * 자동이체신청 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyAutoTransferReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyAutoTransferReconVO retrievePyAutoTransferRecon(PyAutoTransferReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyAutoTransferReconService.retrievePyAutoTransferRecon(vo);
	}

	/**
	 * 자동이체신청 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferRecon/modify.do")
	public String updatePyAutoTransferRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyAutoTransferReconVO pyAutoTransferReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyAutoTransferReconVO", pyAutoTransferReconVO);
			return "py/pyAutoTransferRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyAutoTransferReconVO.setUpdId(loginVO.getUserId());

		pyAutoTransferReconService.modifyPyAutoTransferRecon(pyAutoTransferReconVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferRecon/list.do";
	}

	/**
	 * 자동이체신청 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyAutoTransferRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyAutoTransferRecon/remove.do")
	public String deletePyAutoTransferRecon(PyAutoTransferReconVO pyAutoTransferReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyAutoTransferRecon : " + pyAutoTransferReconVO.getReconDt());
		pyAutoTransferReconService.removePyAutoTransferRecon(pyAutoTransferReconVO);
		status.setComplete();
		return "forward:/py/pyAutoTransferRecon/list.do";
	}

}
