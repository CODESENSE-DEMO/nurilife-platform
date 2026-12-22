package kr.co.nurilife.fis.ap.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApVendorAtchService;
import kr.co.nurilife.fis.ap.service.ApVendorAtchVO;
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
 * @Class Name : ApVendorAtchController.java
 * @Description : 거래처 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     임재현         최초생성
 * @ 2014.05.07     윤태식         CSR-2014-0578 개인정보 마스킹 적용
 * @ 2022.04.27     박지영         CSR-2022-0280 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApVendorAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApVendorAtchController.class);

	/** ApVendorAtchService */
	@Resource(name = "apVendorAtchService")
	private ApVendorAtchService apVendorAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 거래처 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ap/apVendorAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/apVendorAtchList.do")
	public String selectApVendorAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = apVendorAtchService.selectApVendorAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = apVendorAtchService.selectApVendorAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ap/apVendorAtchList";
	}

	/**
	 * 거래처 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apVendorAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/addApVendorAtchView.do")
	public String addApVendorAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("apVendorAtchVO", new ApVendorAtchVO());
		return "ap/apVendorAtchRegister";
	}

	/**
	 * 거래처 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/addApVendorAtch.do", method = RequestMethod.POST)
	public String addApVendorAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApVendorAtchVO apVendorAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apVendorAtchVO", apVendorAtchVO);
			return "ap/apVendorAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apVendorAtchVO.setRegId(loginVO.getUserId());
		apVendorAtchVO.setUpdId(loginVO.getUserId());

		apVendorAtchService.insertApVendorAtch(apVendorAtchVO);
		status.setComplete();
		return "forward:/ap/apVendorAtchList.do";
	}

	/**
	 * 거래처 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apVendorAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApVendorAtchView.do")
	public String updateApVendorAtchView(@RequestParam("sel_vendorCd") String vendorCd, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ApVendorAtchVO vo = new ApVendorAtchVO();
		vo.setVendorCd(vendorCd);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 apVendorAtchVO
		model.addAttribute(selectApVendorAtch(vo, searchVO));
		return "ap/apVendorAtchRegister";
	}

	/**
	 * 거래처 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("apVendorAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public ApVendorAtchVO selectApVendorAtch(ApVendorAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return apVendorAtchService.selectApVendorAtch(vo);
	}

	/**
	 * 거래처 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApVendorAtch.do")
	public String updateApVendorAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApVendorAtchVO apVendorAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apVendorAtchVO", apVendorAtchVO);
			return "ap/apVendorAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apVendorAtchVO.setUpdId(loginVO.getUserId());

		apVendorAtchService.updateApVendorAtch(apVendorAtchVO);
		status.setComplete();
		return "forward:/ap/apVendorAtchList.do";
	}

	/**
	 * 거래처 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/deleteApVendorAtch.do")
	public String deleteApVendorAtch(ApVendorAtchVO apVendorAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ApVendorAtch : " + apVendorAtchVO.getVendorCd());
		apVendorAtchService.deleteApVendorAtch(apVendorAtchVO);
		status.setComplete();
		return "forward:/ap/apVendorAtchList.do";
	}

}
