package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyOnlinePayReconService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayReconVO;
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
 * @Class Name : PyOnlinePayReconController.java
 * @Description : 온라인납입 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.02     조은비         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyOnlinePayReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyOnlinePayReconController.class);

	/** PyOnlinePayReconService */
	@Resource(name = "pyOnlinePayReconService")
	private PyOnlinePayReconService pyOnlinePayReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 온라인납입 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyOnlinePayRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyOnlinePayRecon/list.do")
	public String retrievePyOnlinePayReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyOnlinePayReconService.retrievePyOnlinePayReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyOnlinePayReconService.retrievePyOnlinePayReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyOnlinePayRecon/list";
	}

	/**
	 * 온라인납입 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyOnlinePayRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayRecon/form.do")
	public String addPyOnlinePayReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyOnlinePayReconVO", new PyOnlinePayReconVO());
		return "py/pyOnlinePayRecon/form";
	}

	/**
	 * 온라인납입 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyOnlinePayRecon/regist.do", method = RequestMethod.POST)
	public String addPyOnlinePayRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyOnlinePayReconVO pyOnlinePayReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyOnlinePayReconVO", pyOnlinePayReconVO);
			return "py/pyOnlinePayRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyOnlinePayReconVO.setRegId(loginVO.getUserId());
		pyOnlinePayReconVO.setUpdId(loginVO.getUserId());

		pyOnlinePayReconService.registPyOnlinePayRecon(pyOnlinePayReconVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayRecon/list.do";
	}

	/**
	 * 온라인납입 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyOnlinePayRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayRecon/detail.do")
	public String updatePyOnlinePayReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyOnlinePayReconVO vo = new PyOnlinePayReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 pyOnlinePayReconVO
		model.addAttribute(retrievePyOnlinePayRecon(vo, searchVO));
		return "py/pyOnlinePayRecon/form";
	}

	/**
	 * 온라인납입 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyOnlinePayReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyOnlinePayReconVO retrievePyOnlinePayRecon(PyOnlinePayReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyOnlinePayReconService.retrievePyOnlinePayRecon(vo);
	}

	/**
	 * 온라인납입 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayRecon/modify.do")
	public String updatePyOnlinePayRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyOnlinePayReconVO pyOnlinePayReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyOnlinePayReconVO", pyOnlinePayReconVO);
			return "py/pyOnlinePayRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyOnlinePayReconVO.setUpdId(loginVO.getUserId());

		pyOnlinePayReconService.modifyPyOnlinePayRecon(pyOnlinePayReconVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayRecon/list.do";
	}

	/**
	 * 온라인납입 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayRecon/remove.do")
	public String deletePyOnlinePayRecon(PyOnlinePayReconVO pyOnlinePayReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyOnlinePayRecon : " + pyOnlinePayReconVO.getReconDt());
		pyOnlinePayReconService.removePyOnlinePayRecon(pyOnlinePayReconVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayRecon/list.do";
	}

}
