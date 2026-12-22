package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbInCallHistService;
import kr.co.nurilife.ccs.cb.service.CbInCallHistVO;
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
 * @Class Name : CbInCallHistController.java
 * @Description : 인바운드콜 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     박지영         최초생성
 * @ 2018.07.27     임재현         CSR-2018-0309 차세대 전환 대응
 * @ 2021.05.20     황보람         CSR-2021-0870 검색조건 기본값 변경
 * @ 2022.02.16     박지영         CSR-2022-0415 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbInCallHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbInCallHistController.class);

	/** CbInCallHistService */
	@Resource(name = "cbInCallHistService")
	private CbInCallHistService cbInCallHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 인바운드콜 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbInCallHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbInCallHistList.do")
	public String selectCbInCallHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbInCallHistService.selectCbInCallHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbInCallHistService.selectCbInCallHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbInCallHistList";
	}

	/**
	 * 인바운드콜 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbInCallHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbInCallHistView.do")
	public String addCbInCallHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbInCallHistVO", new CbInCallHistVO());
		return "cb/cbInCallHistRegister";
	}

	/**
	 * 인바운드콜 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbInCallHist.do", method = RequestMethod.POST)
	public String addCbInCallHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbInCallHistVO cbInCallHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbInCallHistVO", cbInCallHistVO);
			return "cb/cbInCallHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbInCallHistVO.setRegId(loginVO.getUserId());
		cbInCallHistVO.setUpdId(loginVO.getUserId());

		cbInCallHistService.insertCbInCallHist(cbInCallHistVO);
		status.setComplete();
		return "forward:/cb/cbInCallHistList.do";
	}

	/**
	 * 인바운드콜 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbInCallHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbInCallHistView.do")
	public String updateCbInCallHistView(@RequestParam("sel_callNo") String callNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbInCallHistVO vo = new CbInCallHistVO();
		vo.setCallNo(callNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 cbInCallHistVO
		model.addAttribute(selectCbInCallHist(vo, searchVO));
		return "cb/cbInCallHistRegister";
	}

	/**
	 * 인바운드콜 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbInCallHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbInCallHistVO selectCbInCallHist(CbInCallHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbInCallHistService.selectCbInCallHist(vo);
	}

	/**
	 * 인바운드콜 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbInCallHist.do")
	public String updateCbInCallHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbInCallHistVO cbInCallHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbInCallHistVO", cbInCallHistVO);
			return "cb/cbInCallHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbInCallHistVO.setUpdId(loginVO.getUserId());

		cbInCallHistService.updateCbInCallHist(cbInCallHistVO);
		status.setComplete();
		return "forward:/cb/cbInCallHistList.do";
	}

	/**
	 * 인바운드콜 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbInCallHist.do")
	public String deleteCbInCallHist(CbInCallHistVO cbInCallHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbInCallHist : " + cbInCallHistVO.getCallNo());
		cbInCallHistService.deleteCbInCallHist(cbInCallHistVO);
		status.setComplete();
		return "forward:/cb/cbInCallHistList.do";
	}

}
