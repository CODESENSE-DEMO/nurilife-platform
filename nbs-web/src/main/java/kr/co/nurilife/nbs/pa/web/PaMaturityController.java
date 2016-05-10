package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaMaturityService;
import kr.co.nurilife.nbs.pa.service.PaMaturityVO;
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
 * @Class Name : PaMaturityController.java
 * @Description : 만기 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.08     조은비         최초생성
 * @ 2020.05.07     김성훈         CSR-2020-0694 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2016.05.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaMaturityController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaMaturityController.class);

	/** PaMaturityService */
	@Resource(name = "paMaturityService")
	private PaMaturityService paMaturityService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 만기 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paMaturity/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paMaturity/list.do")
	public String retrievePaMaturityList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paMaturityService.retrievePaMaturityList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paMaturityService.retrievePaMaturityListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paMaturity/list";
	}

	/**
	 * 만기 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paMaturity/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paMaturity/form.do", method = RequestMethod.GET)
	public String addPaMaturityView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paMaturityVO", new PaMaturityVO());
		return "pa/paMaturity/form";
	}

	/**
	 * 만기을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paMaturity/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paMaturity/regist.do", method = RequestMethod.POST)
	public String addPaMaturity(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaMaturityVO paMaturityVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paMaturityVO", paMaturityVO);
			return "pa/paMaturity/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paMaturityVO.setRegId(loginVO.getUserId());
		paMaturityVO.setUpdId(loginVO.getUserId());

		paMaturityService.registPaMaturity(paMaturityVO);
		status.setComplete();
		return "forward:/pa/paMaturity/list.do";
	}

	/**
	 * 만기 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paMaturity/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paMaturity/detail.do")
	public String updatePaMaturityView(@RequestParam("sel_contNo") String contNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaMaturityVO vo = new PaMaturityVO();
		vo.setContNo(contNo);
		// 변수명은 CoC 에 따라 paMaturityVO
		model.addAttribute(retrievePaMaturity(vo, searchVO));
		return "pa/paMaturity/form";
	}

	/**
	 * 만기을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaMaturityVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paMaturityVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaMaturityVO retrievePaMaturity(PaMaturityVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paMaturityService.retrievePaMaturity(vo);
	}

	/**
	 * 만기을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paMaturity/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paMaturity/modify.do")
	public String updatePaMaturity(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaMaturityVO paMaturityVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paMaturityVO", paMaturityVO);
			return "pa/paMaturity/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paMaturityVO.setUpdId(loginVO.getUserId());

		paMaturityService.modifyPaMaturity(paMaturityVO);
		status.setComplete();
		return "forward:/pa/paMaturity/list.do";
	}

	/**
	 * 만기을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paMaturity/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paMaturity/remove.do")
	public String deletePaMaturity(PaMaturityVO paMaturityVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaMaturity : " + paMaturityVO.getContNo());
		paMaturityService.removePaMaturity(paMaturityVO);
		status.setComplete();
		return "forward:/pa/paMaturity/list.do";
	}

}
