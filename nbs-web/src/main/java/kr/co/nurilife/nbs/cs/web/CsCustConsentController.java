package kr.co.nurilife.nbs.cs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cs.service.CsCustConsentService;
import kr.co.nurilife.nbs.cs.service.CsCustConsentVO;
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
 * @Class Name : CsCustConsentController.java
 * @Description : 고객동의 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.13     임재현         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2011.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CsCustConsentController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CsCustConsentController.class);

	/** CsCustConsentService */
	@Resource(name = "csCustConsentService")
	private CsCustConsentService csCustConsentService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객동의 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cs/csCustConsentList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/csCustConsentList.do")
	public String selectCsCustConsentList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = csCustConsentService.selectCsCustConsentList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = csCustConsentService.selectCsCustConsentListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cs/csCustConsentList";
	}

	/**
	 * 고객동의 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cs/csCustConsentRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/addCsCustConsentView.do", method = RequestMethod.GET)
	public String addCsCustConsentView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("csCustConsentVO", new CsCustConsentVO());
		return "cs/csCustConsentRegister";
	}

	/**
	 * 고객동의을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustConsentList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/addCsCustConsent.do", method = RequestMethod.POST)
	public String addCsCustConsent(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CsCustConsentVO csCustConsentVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("csCustConsentVO", csCustConsentVO);
			return "cs/csCustConsentRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		csCustConsentVO.setRegId(loginVO.getUserId());
		csCustConsentVO.setUpdId(loginVO.getUserId());

		csCustConsentService.insertCsCustConsent(csCustConsentVO);
		status.setComplete();
		return "forward:/cs/csCustConsentList.do";
	}

	/**
	 * 고객동의 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cs/csCustConsentRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cs/updateCsCustConsentView.do")
	public String updateCsCustConsentView(@RequestParam("sel_custNo") String custNo, @RequestParam("sel_consentTypeCd") String consentTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CsCustConsentVO vo = new CsCustConsentVO();
		vo.setCustNo(custNo);
		vo.setConsentTypeCd(consentTypeCd);
		// 변수명은 CoC 에 따라 csCustConsentVO
		model.addAttribute(selectCsCustConsent(vo, searchVO));
		return "cs/csCustConsentRegister";
	}

	/**
	 * 고객동의을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustConsentVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("csCustConsentVO") - 조회한 정보
	 * @exception Exception
	 */
	public CsCustConsentVO selectCsCustConsent(CsCustConsentVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return csCustConsentService.selectCsCustConsent(vo);
	}

	/**
	 * 고객동의을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustConsentList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cs/updateCsCustConsent.do")
	public String updateCsCustConsent(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CsCustConsentVO csCustConsentVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("csCustConsentVO", csCustConsentVO);
			return "cs/csCustConsentRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		csCustConsentVO.setUpdId(loginVO.getUserId());

		csCustConsentService.updateCsCustConsent(csCustConsentVO);
		status.setComplete();
		return "forward:/cs/csCustConsentList.do";
	}

	/**
	 * 고객동의을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustConsentList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cs/deleteCsCustConsent.do")
	public String deleteCsCustConsent(CsCustConsentVO csCustConsentVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CsCustConsent : " + csCustConsentVO.getCustNo());
		csCustConsentService.deleteCsCustConsent(csCustConsentVO);
		status.setComplete();
		return "forward:/cs/csCustConsentList.do";
	}

}
