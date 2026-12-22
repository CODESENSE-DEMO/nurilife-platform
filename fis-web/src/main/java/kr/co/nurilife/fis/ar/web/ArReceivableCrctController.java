package kr.co.nurilife.fis.ar.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ar.service.ArReceivableCrctService;
import kr.co.nurilife.fis.ar.service.ArReceivableCrctVO;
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
 * @Class Name : ArReceivableCrctController.java
 * @Description : 미수채권 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     최동욱         최초생성
 * @ 2018.09.20     권혁진         CSR-2018-0645 조회조건 추가
 * @ 2020.11.04     황보람         CSR-2020-0281 검색조건 기본값 변경
 * @ 2021.09.16     강민호         CSR-2021-0392 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ArReceivableCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableCrctController.class);

	/** ArReceivableCrctService */
	@Resource(name = "arReceivableCrctService")
	private ArReceivableCrctService arReceivableCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 미수채권 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ar/arReceivableCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/arReceivableCrctList.do")
	public String selectArReceivableCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = arReceivableCrctService.selectArReceivableCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = arReceivableCrctService.selectArReceivableCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ar/arReceivableCrctList";
	}

	/**
	 * 미수채권 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arReceivableCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/addArReceivableCrctView.do")
	public String addArReceivableCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("arReceivableCrctVO", new ArReceivableCrctVO());
		return "ar/arReceivableCrctRegister";
	}

	/**
	 * 미수채권 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/addArReceivableCrct.do", method = RequestMethod.POST)
	public String addArReceivableCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArReceivableCrctVO arReceivableCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arReceivableCrctVO", arReceivableCrctVO);
			return "ar/arReceivableCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arReceivableCrctVO.setRegId(loginVO.getUserId());
		arReceivableCrctVO.setUpdId(loginVO.getUserId());

		arReceivableCrctService.insertArReceivableCrct(arReceivableCrctVO);
		status.setComplete();
		return "forward:/ar/arReceivableCrctList.do";
	}

	/**
	 * 미수채권 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arReceivableCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArReceivableCrctView.do")
	public String updateArReceivableCrctView(@RequestParam("sel_recvNo") String recvNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ArReceivableCrctVO vo = new ArReceivableCrctVO();
		vo.setRecvNo(recvNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 arReceivableCrctVO
		model.addAttribute(selectArReceivableCrct(vo, searchVO));
		return "ar/arReceivableCrctRegister";
	}

	/**
	 * 미수채권 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("arReceivableCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public ArReceivableCrctVO selectArReceivableCrct(ArReceivableCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return arReceivableCrctService.selectArReceivableCrct(vo);
	}

	/**
	 * 미수채권 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArReceivableCrct.do")
	public String updateArReceivableCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArReceivableCrctVO arReceivableCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arReceivableCrctVO", arReceivableCrctVO);
			return "ar/arReceivableCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arReceivableCrctVO.setUpdId(loginVO.getUserId());

		arReceivableCrctService.updateArReceivableCrct(arReceivableCrctVO);
		status.setComplete();
		return "forward:/ar/arReceivableCrctList.do";
	}

	/**
	 * 미수채권 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/deleteArReceivableCrct.do")
	public String deleteArReceivableCrct(ArReceivableCrctVO arReceivableCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ArReceivableCrct : " + arReceivableCrctVO.getRecvNo());
		arReceivableCrctService.deleteArReceivableCrct(arReceivableCrctVO);
		status.setComplete();
		return "forward:/ar/arReceivableCrctList.do";
	}

}
