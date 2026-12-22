package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvLoanService;
import kr.co.nurilife.fis.iv.service.IvLoanVO;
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
 * @Class Name : IvLoanController.java
 * @Description : 대출자산 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     강민호         최초생성
 * @ 2014.08.27     신미경         CSR-2014-0799 상품 개정 반영
 * @ 2019.08.09     김성훈         CSR-2019-0072 페이징 오류 수정
 * @ 2023.08.04     강민호         CSR-2023-0639 성능 개선(인덱스 힌트 추가)
 * @ 2024.09.11     임재현         CSR-2024-0773 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvLoanController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanController.class);

	/** IvLoanService */
	@Resource(name = "ivLoanService")
	private IvLoanService ivLoanService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 대출자산 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivLoanList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivLoanList.do")
	public String selectIvLoanList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivLoanService.selectIvLoanList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivLoanService.selectIvLoanListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivLoanList";
	}

	/**
	 * 대출자산 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivLoanRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvLoanView.do")
	public String addIvLoanView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivLoanVO", new IvLoanVO());
		return "iv/ivLoanRegister";
	}

	/**
	 * 대출자산을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvLoan.do", method = RequestMethod.POST)
	public String addIvLoan(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvLoanVO ivLoanVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivLoanVO", ivLoanVO);
			return "iv/ivLoanRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivLoanVO.setRegId(loginVO.getUserId());
		ivLoanVO.setUpdId(loginVO.getUserId());

		ivLoanService.insertIvLoan(ivLoanVO);
		status.setComplete();
		return "forward:/iv/ivLoanList.do";
	}

	/**
	 * 대출자산 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivLoanRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvLoanView.do")
	public String updateIvLoanView(@RequestParam("sel_loanNo") String loanNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvLoanVO vo = new IvLoanVO();
		vo.setLoanNo(loanNo);
		// 변수명은 CoC 에 따라 ivLoanVO
		model.addAttribute(selectIvLoan(vo, searchVO));
		return "iv/ivLoanRegister";
	}

	/**
	 * 대출자산을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivLoanVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvLoanVO selectIvLoan(IvLoanVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivLoanService.selectIvLoan(vo);
	}

	/**
	 * 대출자산을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvLoan.do")
	public String updateIvLoan(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvLoanVO ivLoanVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivLoanVO", ivLoanVO);
			return "iv/ivLoanRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivLoanVO.setUpdId(loginVO.getUserId());

		ivLoanService.updateIvLoan(ivLoanVO);
		status.setComplete();
		return "forward:/iv/ivLoanList.do";
	}

	/**
	 * 대출자산을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvLoan.do")
	public String deleteIvLoan(IvLoanVO ivLoanVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvLoan : " + ivLoanVO.getLoanNo());
		ivLoanService.deleteIvLoan(ivLoanVO);
		status.setComplete();
		return "forward:/iv/ivLoanList.do";
	}

}
