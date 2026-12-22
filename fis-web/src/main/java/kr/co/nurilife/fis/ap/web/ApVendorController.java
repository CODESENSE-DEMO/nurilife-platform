package kr.co.nurilife.fis.ap.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApVendorService;
import kr.co.nurilife.fis.ap.service.ApVendorVO;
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
 * @Class Name : ApVendorController.java
 * @Description : 거래처 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     조은비         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApVendorController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApVendorController.class);

	/** ApVendorService */
	@Resource(name = "apVendorService")
	private ApVendorService apVendorService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 거래처 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ap/apVendorList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/apVendorList.do")
	public String selectApVendorList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = apVendorService.selectApVendorList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = apVendorService.selectApVendorListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ap/apVendorList";
	}

	/**
	 * 거래처 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apVendorRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/addApVendorView.do")
	public String addApVendorView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("apVendorVO", new ApVendorVO());
		return "ap/apVendorRegister";
	}

	/**
	 * 거래처을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/addApVendor.do", method = RequestMethod.POST)
	public String addApVendor(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApVendorVO apVendorVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apVendorVO", apVendorVO);
			return "ap/apVendorRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apVendorVO.setRegId(loginVO.getUserId());
		apVendorVO.setUpdId(loginVO.getUserId());

		apVendorService.insertApVendor(apVendorVO);
		status.setComplete();
		return "forward:/ap/apVendorList.do";
	}

	/**
	 * 거래처 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apVendorRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApVendorView.do")
	public String updateApVendorView(@RequestParam("sel_vendorCd") String vendorCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ApVendorVO vo = new ApVendorVO();
		vo.setVendorCd(vendorCd);
		// 변수명은 CoC 에 따라 apVendorVO
		model.addAttribute(selectApVendor(vo, searchVO));
		return "ap/apVendorRegister";
	}

	/**
	 * 거래처을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("apVendorVO") - 조회한 정보
	 * @exception Exception
	 */
	public ApVendorVO selectApVendor(ApVendorVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return apVendorService.selectApVendor(vo);
	}

	/**
	 * 거래처을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApVendor.do")
	public String updateApVendor(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApVendorVO apVendorVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apVendorVO", apVendorVO);
			return "ap/apVendorRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apVendorVO.setUpdId(loginVO.getUserId());

		apVendorService.updateApVendor(apVendorVO);
		status.setComplete();
		return "forward:/ap/apVendorList.do";
	}

	/**
	 * 거래처을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/deleteApVendor.do")
	public String deleteApVendor(ApVendorVO apVendorVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ApVendor : " + apVendorVO.getVendorCd());
		apVendorService.deleteApVendor(apVendorVO);
		status.setComplete();
		return "forward:/ap/apVendorList.do";
	}

}
