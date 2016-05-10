package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaComplaintService;
import kr.co.nurilife.nbs.pa.service.PaComplaintVO;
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
 * @Class Name : PaComplaintController.java
 * @Description : 민원 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.04     서준호         최초생성
 * @ 2020.07.25     박지영         CSR-2020-0090 개인정보 마스킹 적용
 * @ 2023.01.06     권혁진         CSR-2023-0401 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2016.05.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaComplaintController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaComplaintController.class);

	/** PaComplaintService */
	@Resource(name = "paComplaintService")
	private PaComplaintService paComplaintService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 민원 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paComplaint/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paComplaint/list.do")
	public String retrievePaComplaintList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paComplaintService.retrievePaComplaintList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paComplaintService.retrievePaComplaintListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paComplaint/list";
	}

	/**
	 * 민원 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paComplaint/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paComplaint/form.do", method = RequestMethod.GET)
	public String addPaComplaintView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paComplaintVO", new PaComplaintVO());
		return "pa/paComplaint/form";
	}

	/**
	 * 민원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paComplaint/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paComplaint/regist.do", method = RequestMethod.POST)
	public String addPaComplaint(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaComplaintVO paComplaintVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paComplaintVO", paComplaintVO);
			return "pa/paComplaint/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paComplaintVO.setRegId(loginVO.getUserId());
		paComplaintVO.setUpdId(loginVO.getUserId());

		paComplaintService.registPaComplaint(paComplaintVO);
		status.setComplete();
		return "forward:/pa/paComplaint/list.do";
	}

	/**
	 * 민원 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paComplaint/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paComplaint/detail.do")
	public String updatePaComplaintView(@RequestParam("sel_complaintNo") String complaintNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaComplaintVO vo = new PaComplaintVO();
		vo.setComplaintNo(complaintNo);
		// 변수명은 CoC 에 따라 paComplaintVO
		model.addAttribute(retrievePaComplaint(vo, searchVO));
		return "pa/paComplaint/form";
	}

	/**
	 * 민원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaComplaintVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paComplaintVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaComplaintVO retrievePaComplaint(PaComplaintVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paComplaintService.retrievePaComplaint(vo);
	}

	/**
	 * 민원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paComplaint/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paComplaint/modify.do")
	public String updatePaComplaint(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaComplaintVO paComplaintVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paComplaintVO", paComplaintVO);
			return "pa/paComplaint/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paComplaintVO.setUpdId(loginVO.getUserId());

		paComplaintService.modifyPaComplaint(paComplaintVO);
		status.setComplete();
		return "forward:/pa/paComplaint/list.do";
	}

	/**
	 * 민원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paComplaint/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paComplaint/remove.do")
	public String deletePaComplaint(PaComplaintVO paComplaintVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaComplaint : " + paComplaintVO.getComplaintNo());
		paComplaintService.removePaComplaint(paComplaintVO);
		status.setComplete();
		return "forward:/pa/paComplaint/list.do";
	}

}
