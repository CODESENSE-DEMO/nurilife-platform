package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaSurrenderService;
import kr.co.nurilife.nbs.pa.service.PaSurrenderVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : PaSurrenderController.java
 * @Description : 해약 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.25     강민호         최초생성
 * @ 2017.04.25     오지은         CSR-2017-0663 신규 상품 대응
 * @ 2024.08.17     권혁진         CSR-2024-0350 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaSurrenderController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaSurrenderController.class);

	/** PaSurrenderService */
	@Resource(name = "paSurrenderService")
	private PaSurrenderService paSurrenderService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해약 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paSurrender/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paSurrender/list.do")
	public String retrievePaSurrenderList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paSurrenderService.retrievePaSurrenderList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paSurrenderService.retrievePaSurrenderListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paSurrender/list";
	}

	/**
	 * 해약 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paSurrender/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paSurrender/form.do", method = RequestMethod.GET)
	public String addPaSurrenderView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paSurrenderVO", new PaSurrenderVO());
		return "pa/paSurrender/form";
	}

	/**
	 * 해약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paSurrender/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paSurrender/regist.do", method = RequestMethod.POST)
	public String addPaSurrender(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaSurrenderVO paSurrenderVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paSurrenderVO", paSurrenderVO);
			return "pa/paSurrender/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paSurrenderVO.setRegId(loginVO.getUserId());
		paSurrenderVO.setUpdId(loginVO.getUserId());

		paSurrenderService.registPaSurrender(paSurrenderVO);
		status.setComplete();
		return "forward:/pa/paSurrender/list.do";
	}

	/**
	 * 해약 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paSurrender/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paSurrender/detail.do")
	public String updatePaSurrenderView(@RequestParam("sel_contNo") String contNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaSurrenderVO vo = new PaSurrenderVO();
		vo.setContNo(contNo);
		// 변수명은 CoC 에 따라 paSurrenderVO
		model.addAttribute(retrievePaSurrender(vo, searchVO));
		return "pa/paSurrender/form";
	}

	/**
	 * 해약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaSurrenderVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paSurrenderVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaSurrenderVO retrievePaSurrender(PaSurrenderVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paSurrenderService.retrievePaSurrender(vo);
	}

	/**
	 * 해약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paSurrender/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paSurrender/modify.do")
	public String updatePaSurrender(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaSurrenderVO paSurrenderVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paSurrenderVO", paSurrenderVO);
			return "pa/paSurrender/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paSurrenderVO.setUpdId(loginVO.getUserId());

		paSurrenderService.modifyPaSurrender(paSurrenderVO);
		status.setComplete();
		return "forward:/pa/paSurrender/list.do";
	}

	/**
	 * 해약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paSurrender/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paSurrender/remove.do")
	public String deletePaSurrender(PaSurrenderVO paSurrenderVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaSurrender : " + paSurrenderVO.getContNo());
		paSurrenderService.removePaSurrender(paSurrenderVO);
		status.setComplete();
		return "forward:/pa/paSurrender/list.do";
	}

}
