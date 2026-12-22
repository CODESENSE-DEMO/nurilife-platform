package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyOnlinePayHistService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayHistVO;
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
 * @Class Name : PyOnlinePayHistController.java
 * @Description : 온라인납입 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     권혁진         최초생성
 * @ 2021.10.25     윤태식         CSR-2021-0818 성능 개선(인덱스 힌트 추가)
 * @ 2022.12.12     조은비         CSR-2022-0326 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyOnlinePayHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyOnlinePayHistController.class);

	/** PyOnlinePayHistService */
	@Resource(name = "pyOnlinePayHistService")
	private PyOnlinePayHistService pyOnlinePayHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 온라인납입 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyOnlinePayHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyOnlinePayHist/list.do")
	public String retrievePyOnlinePayHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyOnlinePayHistService.retrievePyOnlinePayHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyOnlinePayHistService.retrievePyOnlinePayHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyOnlinePayHist/list";
	}

	/**
	 * 온라인납입 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyOnlinePayHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayHist/form.do")
	public String addPyOnlinePayHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyOnlinePayHistVO", new PyOnlinePayHistVO());
		return "py/pyOnlinePayHist/form";
	}

	/**
	 * 온라인납입 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyOnlinePayHist/regist.do", method = RequestMethod.POST)
	public String addPyOnlinePayHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyOnlinePayHistVO pyOnlinePayHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyOnlinePayHistVO", pyOnlinePayHistVO);
			return "py/pyOnlinePayHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyOnlinePayHistVO.setRegId(loginVO.getUserId());
		pyOnlinePayHistVO.setUpdId(loginVO.getUserId());

		pyOnlinePayHistService.registPyOnlinePayHist(pyOnlinePayHistVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayHist/list.do";
	}

	/**
	 * 온라인납입 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyOnlinePayHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayHist/detail.do")
	public String updatePyOnlinePayHistView(@RequestParam("sel_onlinePayNo") String onlinePayNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyOnlinePayHistVO vo = new PyOnlinePayHistVO();
		vo.setOnlinePayNo(onlinePayNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 pyOnlinePayHistVO
		model.addAttribute(retrievePyOnlinePayHist(vo, searchVO));
		return "py/pyOnlinePayHist/form";
	}

	/**
	 * 온라인납입 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyOnlinePayHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyOnlinePayHistVO retrievePyOnlinePayHist(PyOnlinePayHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyOnlinePayHistService.retrievePyOnlinePayHist(vo);
	}

	/**
	 * 온라인납입 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayHist/modify.do")
	public String updatePyOnlinePayHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyOnlinePayHistVO pyOnlinePayHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyOnlinePayHistVO", pyOnlinePayHistVO);
			return "py/pyOnlinePayHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyOnlinePayHistVO.setUpdId(loginVO.getUserId());

		pyOnlinePayHistService.modifyPyOnlinePayHist(pyOnlinePayHistVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayHist/list.do";
	}

	/**
	 * 온라인납입 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayHist/remove.do")
	public String deletePyOnlinePayHist(PyOnlinePayHistVO pyOnlinePayHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyOnlinePayHist : " + pyOnlinePayHistVO.getOnlinePayNo());
		pyOnlinePayHistService.removePyOnlinePayHist(pyOnlinePayHistVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayHist/list.do";
	}

}
