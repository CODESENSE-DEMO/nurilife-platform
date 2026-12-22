package kr.co.nurilife.fis.ar.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ar.service.ArReceivableService;
import kr.co.nurilife.fis.ar.service.ArReceivableVO;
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
 * @Class Name : ArReceivableController.java
 * @Description : 미수채권 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     윤태식         최초생성
 * @ 2021.09.11     서준호         CSR-2021-0011 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ArReceivableController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableController.class);

	/** ArReceivableService */
	@Resource(name = "arReceivableService")
	private ArReceivableService arReceivableService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 미수채권 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ar/arReceivableList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/arReceivableList.do")
	public String selectArReceivableList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = arReceivableService.selectArReceivableList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = arReceivableService.selectArReceivableListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ar/arReceivableList";
	}

	/**
	 * 미수채권 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arReceivableRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/addArReceivableView.do")
	public String addArReceivableView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("arReceivableVO", new ArReceivableVO());
		return "ar/arReceivableRegister";
	}

	/**
	 * 미수채권을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/addArReceivable.do", method = RequestMethod.POST)
	public String addArReceivable(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArReceivableVO arReceivableVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arReceivableVO", arReceivableVO);
			return "ar/arReceivableRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arReceivableVO.setRegId(loginVO.getUserId());
		arReceivableVO.setUpdId(loginVO.getUserId());

		arReceivableService.insertArReceivable(arReceivableVO);
		status.setComplete();
		return "forward:/ar/arReceivableList.do";
	}

	/**
	 * 미수채권 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arReceivableRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArReceivableView.do")
	public String updateArReceivableView(@RequestParam("sel_recvNo") String recvNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ArReceivableVO vo = new ArReceivableVO();
		vo.setRecvNo(recvNo);
		// 변수명은 CoC 에 따라 arReceivableVO
		model.addAttribute(selectArReceivable(vo, searchVO));
		return "ar/arReceivableRegister";
	}

	/**
	 * 미수채권을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("arReceivableVO") - 조회한 정보
	 * @exception Exception
	 */
	public ArReceivableVO selectArReceivable(ArReceivableVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return arReceivableService.selectArReceivable(vo);
	}

	/**
	 * 미수채권을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArReceivable.do")
	public String updateArReceivable(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArReceivableVO arReceivableVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arReceivableVO", arReceivableVO);
			return "ar/arReceivableRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arReceivableVO.setUpdId(loginVO.getUserId());

		arReceivableService.updateArReceivable(arReceivableVO);
		status.setComplete();
		return "forward:/ar/arReceivableList.do";
	}

	/**
	 * 미수채권을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/deleteArReceivable.do")
	public String deleteArReceivable(ArReceivableVO arReceivableVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ArReceivable : " + arReceivableVO.getRecvNo());
		arReceivableService.deleteArReceivable(arReceivableVO);
		status.setComplete();
		return "forward:/ar/arReceivableList.do";
	}

}
