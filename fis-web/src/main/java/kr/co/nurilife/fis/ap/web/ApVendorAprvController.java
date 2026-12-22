package kr.co.nurilife.fis.ap.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApVendorAprvService;
import kr.co.nurilife.fis.ap.service.ApVendorAprvVO;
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
 * @Class Name : ApVendorAprvController.java
 * @Description : 거래처 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     오지은         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApVendorAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApVendorAprvController.class);

	/** ApVendorAprvService */
	@Resource(name = "apVendorAprvService")
	private ApVendorAprvService apVendorAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 거래처 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ap/apVendorAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/apVendorAprvList.do")
	public String selectApVendorAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = apVendorAprvService.selectApVendorAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = apVendorAprvService.selectApVendorAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ap/apVendorAprvList";
	}

	/**
	 * 거래처 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apVendorAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/addApVendorAprvView.do")
	public String addApVendorAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("apVendorAprvVO", new ApVendorAprvVO());
		return "ap/apVendorAprvRegister";
	}

	/**
	 * 거래처 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/addApVendorAprv.do", method = RequestMethod.POST)
	public String addApVendorAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApVendorAprvVO apVendorAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apVendorAprvVO", apVendorAprvVO);
			return "ap/apVendorAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apVendorAprvVO.setRegId(loginVO.getUserId());
		apVendorAprvVO.setUpdId(loginVO.getUserId());

		apVendorAprvService.insertApVendorAprv(apVendorAprvVO);
		status.setComplete();
		return "forward:/ap/apVendorAprvList.do";
	}

	/**
	 * 거래처 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apVendorAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApVendorAprvView.do")
	public String updateApVendorAprvView(@RequestParam("sel_vendorCd") String vendorCd, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ApVendorAprvVO vo = new ApVendorAprvVO();
		vo.setVendorCd(vendorCd);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 apVendorAprvVO
		model.addAttribute(selectApVendorAprv(vo, searchVO));
		return "ap/apVendorAprvRegister";
	}

	/**
	 * 거래처 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("apVendorAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public ApVendorAprvVO selectApVendorAprv(ApVendorAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return apVendorAprvService.selectApVendorAprv(vo);
	}

	/**
	 * 거래처 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApVendorAprv.do")
	public String updateApVendorAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApVendorAprvVO apVendorAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apVendorAprvVO", apVendorAprvVO);
			return "ap/apVendorAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apVendorAprvVO.setUpdId(loginVO.getUserId());

		apVendorAprvService.updateApVendorAprv(apVendorAprvVO);
		status.setComplete();
		return "forward:/ap/apVendorAprvList.do";
	}

	/**
	 * 거래처 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/deleteApVendorAprv.do")
	public String deleteApVendorAprv(ApVendorAprvVO apVendorAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ApVendorAprv : " + apVendorAprvVO.getVendorCd());
		apVendorAprvService.deleteApVendorAprv(apVendorAprvVO);
		status.setComplete();
		return "forward:/ap/apVendorAprvList.do";
	}

}
