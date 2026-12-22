package kr.co.nurilife.fis.ar.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ar.service.ArReceivableReconService;
import kr.co.nurilife.fis.ar.service.ArReceivableReconVO;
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
 * @Class Name : ArReceivableReconController.java
 * @Description : 미수채권 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     정수진         최초생성
 * @ 2015.04.25     이정민         CSR-2015-0033 조회조건 추가
 * @ 2018.03.26     윤태식         CSR-2018-0130 신규 상품 대응
 * @ 2022.06.07     최동욱         CSR-2022-0261 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ArReceivableReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableReconController.class);

	/** ArReceivableReconService */
	@Resource(name = "arReceivableReconService")
	private ArReceivableReconService arReceivableReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 미수채권 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ar/arReceivableReconList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/arReceivableReconList.do")
	public String selectArReceivableReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = arReceivableReconService.selectArReceivableReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = arReceivableReconService.selectArReceivableReconListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ar/arReceivableReconList";
	}

	/**
	 * 미수채권 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arReceivableReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/addArReceivableReconView.do")
	public String addArReceivableReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("arReceivableReconVO", new ArReceivableReconVO());
		return "ar/arReceivableReconRegister";
	}

	/**
	 * 미수채권 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableReconList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/addArReceivableRecon.do", method = RequestMethod.POST)
	public String addArReceivableRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArReceivableReconVO arReceivableReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arReceivableReconVO", arReceivableReconVO);
			return "ar/arReceivableReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arReceivableReconVO.setRegId(loginVO.getUserId());
		arReceivableReconVO.setUpdId(loginVO.getUserId());

		arReceivableReconService.insertArReceivableRecon(arReceivableReconVO);
		status.setComplete();
		return "forward:/ar/arReceivableReconList.do";
	}

	/**
	 * 미수채권 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arReceivableReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArReceivableReconView.do")
	public String updateArReceivableReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ArReceivableReconVO vo = new ArReceivableReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 arReceivableReconVO
		model.addAttribute(selectArReceivableRecon(vo, searchVO));
		return "ar/arReceivableReconRegister";
	}

	/**
	 * 미수채권 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("arReceivableReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public ArReceivableReconVO selectArReceivableRecon(ArReceivableReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return arReceivableReconService.selectArReceivableRecon(vo);
	}

	/**
	 * 미수채권 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArReceivableRecon.do")
	public String updateArReceivableRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArReceivableReconVO arReceivableReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arReceivableReconVO", arReceivableReconVO);
			return "ar/arReceivableReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arReceivableReconVO.setUpdId(loginVO.getUserId());

		arReceivableReconService.updateArReceivableRecon(arReceivableReconVO);
		status.setComplete();
		return "forward:/ar/arReceivableReconList.do";
	}

	/**
	 * 미수채권 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/deleteArReceivableRecon.do")
	public String deleteArReceivableRecon(ArReceivableReconVO arReceivableReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ArReceivableRecon : " + arReceivableReconVO.getReconDt());
		arReceivableReconService.deleteArReceivableRecon(arReceivableReconVO);
		status.setComplete();
		return "forward:/ar/arReceivableReconList.do";
	}

}
