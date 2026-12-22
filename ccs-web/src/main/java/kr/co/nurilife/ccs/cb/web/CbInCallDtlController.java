package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbInCallDtlService;
import kr.co.nurilife.ccs.cb.service.CbInCallDtlVO;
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
 * @Class Name : CbInCallDtlController.java
 * @Description : 인바운드콜 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     강민호         최초생성
 * @ 2019.07.02     서준호         CSR-2019-0809 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbInCallDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbInCallDtlController.class);

	/** CbInCallDtlService */
	@Resource(name = "cbInCallDtlService")
	private CbInCallDtlService cbInCallDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 인바운드콜 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbInCallDtlList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbInCallDtlList.do")
	public String selectCbInCallDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbInCallDtlService.selectCbInCallDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbInCallDtlService.selectCbInCallDtlListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbInCallDtlList";
	}

	/**
	 * 인바운드콜 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbInCallDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbInCallDtlView.do")
	public String addCbInCallDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbInCallDtlVO", new CbInCallDtlVO());
		return "cb/cbInCallDtlRegister";
	}

	/**
	 * 인바운드콜 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbInCallDtl.do", method = RequestMethod.POST)
	public String addCbInCallDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbInCallDtlVO cbInCallDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbInCallDtlVO", cbInCallDtlVO);
			return "cb/cbInCallDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbInCallDtlVO.setRegId(loginVO.getUserId());
		cbInCallDtlVO.setUpdId(loginVO.getUserId());

		cbInCallDtlService.insertCbInCallDtl(cbInCallDtlVO);
		status.setComplete();
		return "forward:/cb/cbInCallDtlList.do";
	}

	/**
	 * 인바운드콜 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbInCallDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbInCallDtlView.do")
	public String updateCbInCallDtlView(@RequestParam("sel_callNo") String callNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbInCallDtlVO vo = new CbInCallDtlVO();
		vo.setCallNo(callNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 cbInCallDtlVO
		model.addAttribute(selectCbInCallDtl(vo, searchVO));
		return "cb/cbInCallDtlRegister";
	}

	/**
	 * 인바운드콜 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbInCallDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbInCallDtlVO selectCbInCallDtl(CbInCallDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbInCallDtlService.selectCbInCallDtl(vo);
	}

	/**
	 * 인바운드콜 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbInCallDtl.do")
	public String updateCbInCallDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbInCallDtlVO cbInCallDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbInCallDtlVO", cbInCallDtlVO);
			return "cb/cbInCallDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbInCallDtlVO.setUpdId(loginVO.getUserId());

		cbInCallDtlService.updateCbInCallDtl(cbInCallDtlVO);
		status.setComplete();
		return "forward:/cb/cbInCallDtlList.do";
	}

	/**
	 * 인바운드콜 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbInCallDtl.do")
	public String deleteCbInCallDtl(CbInCallDtlVO cbInCallDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbInCallDtl : " + cbInCallDtlVO.getCallNo());
		cbInCallDtlService.deleteCbInCallDtl(cbInCallDtlVO);
		status.setComplete();
		return "forward:/cb/cbInCallDtlList.do";
	}

}
