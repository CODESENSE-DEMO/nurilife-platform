package kr.co.nurilife.fis.ap.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApVendorHistService;
import kr.co.nurilife.fis.ap.service.ApVendorHistVO;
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
 * @Class Name : ApVendorHistController.java
 * @Description : 거래처 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     조은비         최초생성
 * @ 2020.09.28     김성훈         CSR-2020-0712 운영 오류 수정
 * @ 2024.11.08     강민호         CSR-2024-0452 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApVendorHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApVendorHistController.class);

	/** ApVendorHistService */
	@Resource(name = "apVendorHistService")
	private ApVendorHistService apVendorHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 거래처 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ap/apVendorHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/apVendorHistList.do")
	public String selectApVendorHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = apVendorHistService.selectApVendorHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = apVendorHistService.selectApVendorHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ap/apVendorHistList";
	}

	/**
	 * 거래처 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apVendorHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/addApVendorHistView.do")
	public String addApVendorHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("apVendorHistVO", new ApVendorHistVO());
		return "ap/apVendorHistRegister";
	}

	/**
	 * 거래처 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/addApVendorHist.do", method = RequestMethod.POST)
	public String addApVendorHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApVendorHistVO apVendorHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apVendorHistVO", apVendorHistVO);
			return "ap/apVendorHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apVendorHistVO.setRegId(loginVO.getUserId());
		apVendorHistVO.setUpdId(loginVO.getUserId());

		apVendorHistService.insertApVendorHist(apVendorHistVO);
		status.setComplete();
		return "forward:/ap/apVendorHistList.do";
	}

	/**
	 * 거래처 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apVendorHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApVendorHistView.do")
	public String updateApVendorHistView(@RequestParam("sel_vendorCd") String vendorCd, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ApVendorHistVO vo = new ApVendorHistVO();
		vo.setVendorCd(vendorCd);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 apVendorHistVO
		model.addAttribute(selectApVendorHist(vo, searchVO));
		return "ap/apVendorHistRegister";
	}

	/**
	 * 거래처 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("apVendorHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public ApVendorHistVO selectApVendorHist(ApVendorHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return apVendorHistService.selectApVendorHist(vo);
	}

	/**
	 * 거래처 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApVendorHist.do")
	public String updateApVendorHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApVendorHistVO apVendorHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apVendorHistVO", apVendorHistVO);
			return "ap/apVendorHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apVendorHistVO.setUpdId(loginVO.getUserId());

		apVendorHistService.updateApVendorHist(apVendorHistVO);
		status.setComplete();
		return "forward:/ap/apVendorHistList.do";
	}

	/**
	 * 거래처 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apVendorHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/deleteApVendorHist.do")
	public String deleteApVendorHist(ApVendorHistVO apVendorHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ApVendorHist : " + apVendorHistVO.getVendorCd());
		apVendorHistService.deleteApVendorHist(apVendorHistVO);
		status.setComplete();
		return "forward:/ap/apVendorHistList.do";
	}

}
