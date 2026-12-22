package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbInCallErrService;
import kr.co.nurilife.ccs.cb.service.CbInCallErrVO;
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
 * @Class Name : CbInCallErrController.java
 * @Description : 인바운드콜 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     서준호         최초생성
 * @ 2017.06.18     정수진         CSR-2017-0709 상품 개정 반영
 * @ 2022.06.15     윤태식         CSR-2022-0113 개인정보 마스킹 적용
 * @ 2022.08.10     한승우         CSR-2022-0860 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbInCallErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbInCallErrController.class);

	/** CbInCallErrService */
	@Resource(name = "cbInCallErrService")
	private CbInCallErrService cbInCallErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 인바운드콜 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbInCallErrList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbInCallErrList.do")
	public String selectCbInCallErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbInCallErrService.selectCbInCallErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbInCallErrService.selectCbInCallErrListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbInCallErrList";
	}

	/**
	 * 인바운드콜 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbInCallErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbInCallErrView.do")
	public String addCbInCallErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbInCallErrVO", new CbInCallErrVO());
		return "cb/cbInCallErrRegister";
	}

	/**
	 * 인바운드콜 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallErrList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbInCallErr.do", method = RequestMethod.POST)
	public String addCbInCallErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbInCallErrVO cbInCallErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbInCallErrVO", cbInCallErrVO);
			return "cb/cbInCallErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbInCallErrVO.setRegId(loginVO.getUserId());
		cbInCallErrVO.setUpdId(loginVO.getUserId());

		cbInCallErrService.insertCbInCallErr(cbInCallErrVO);
		status.setComplete();
		return "forward:/cb/cbInCallErrList.do";
	}

	/**
	 * 인바운드콜 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbInCallErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbInCallErrView.do")
	public String updateCbInCallErrView(@RequestParam("sel_callNo") String callNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbInCallErrVO vo = new CbInCallErrVO();
		vo.setCallNo(callNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 cbInCallErrVO
		model.addAttribute(selectCbInCallErr(vo, searchVO));
		return "cb/cbInCallErrRegister";
	}

	/**
	 * 인바운드콜 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbInCallErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbInCallErrVO selectCbInCallErr(CbInCallErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbInCallErrService.selectCbInCallErr(vo);
	}

	/**
	 * 인바운드콜 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbInCallErr.do")
	public String updateCbInCallErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbInCallErrVO cbInCallErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbInCallErrVO", cbInCallErrVO);
			return "cb/cbInCallErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbInCallErrVO.setUpdId(loginVO.getUserId());

		cbInCallErrService.updateCbInCallErr(cbInCallErrVO);
		status.setComplete();
		return "forward:/cb/cbInCallErrList.do";
	}

	/**
	 * 인바운드콜 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbInCallErr.do")
	public String deleteCbInCallErr(CbInCallErrVO cbInCallErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbInCallErr : " + cbInCallErrVO.getCallNo());
		cbInCallErrService.deleteCbInCallErr(cbInCallErrVO);
		status.setComplete();
		return "forward:/cb/cbInCallErrList.do";
	}

}
