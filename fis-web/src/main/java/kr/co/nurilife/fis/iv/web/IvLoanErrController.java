package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvLoanErrService;
import kr.co.nurilife.fis.iv.service.IvLoanErrVO;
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
 * @Class Name : IvLoanErrController.java
 * @Description : 대출자산 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     윤태식         최초생성
 * @ 2021.02.23     최동욱         CSR-2021-0894 권한 체크 추가
 * @ 2022.05.16     한승우         CSR-2022-0100 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvLoanErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanErrController.class);

	/** IvLoanErrService */
	@Resource(name = "ivLoanErrService")
	private IvLoanErrService ivLoanErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 대출자산 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivLoanErrList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivLoanErrList.do")
	public String selectIvLoanErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivLoanErrService.selectIvLoanErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivLoanErrService.selectIvLoanErrListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivLoanErrList";
	}

	/**
	 * 대출자산 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivLoanErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvLoanErrView.do")
	public String addIvLoanErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivLoanErrVO", new IvLoanErrVO());
		return "iv/ivLoanErrRegister";
	}

	/**
	 * 대출자산 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanErrList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvLoanErr.do", method = RequestMethod.POST)
	public String addIvLoanErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvLoanErrVO ivLoanErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivLoanErrVO", ivLoanErrVO);
			return "iv/ivLoanErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivLoanErrVO.setRegId(loginVO.getUserId());
		ivLoanErrVO.setUpdId(loginVO.getUserId());

		ivLoanErrService.insertIvLoanErr(ivLoanErrVO);
		status.setComplete();
		return "forward:/iv/ivLoanErrList.do";
	}

	/**
	 * 대출자산 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivLoanErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvLoanErrView.do")
	public String updateIvLoanErrView(@RequestParam("sel_loanNo") String loanNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvLoanErrVO vo = new IvLoanErrVO();
		vo.setLoanNo(loanNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 ivLoanErrVO
		model.addAttribute(selectIvLoanErr(vo, searchVO));
		return "iv/ivLoanErrRegister";
	}

	/**
	 * 대출자산 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivLoanErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvLoanErrVO selectIvLoanErr(IvLoanErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivLoanErrService.selectIvLoanErr(vo);
	}

	/**
	 * 대출자산 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvLoanErr.do")
	public String updateIvLoanErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvLoanErrVO ivLoanErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivLoanErrVO", ivLoanErrVO);
			return "iv/ivLoanErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivLoanErrVO.setUpdId(loginVO.getUserId());

		ivLoanErrService.updateIvLoanErr(ivLoanErrVO);
		status.setComplete();
		return "forward:/iv/ivLoanErrList.do";
	}

	/**
	 * 대출자산 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvLoanErr.do")
	public String deleteIvLoanErr(IvLoanErrVO ivLoanErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvLoanErr : " + ivLoanErrVO.getLoanNo());
		ivLoanErrService.deleteIvLoanErr(ivLoanErrVO);
		status.setComplete();
		return "forward:/iv/ivLoanErrList.do";
	}

}
