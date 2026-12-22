package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvLoanCrctService;
import kr.co.nurilife.fis.iv.service.IvLoanCrctVO;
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
 * @Class Name : IvLoanCrctController.java
 * @Description : 대출자산 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     윤태식         최초생성
 * @ 2013.06.18     신미경         CSR-2013-0867 페이징 오류 수정
 * @ 2017.08.21     오지은         CSR-2017-0352 정렬순서 변경
 * @ 2020.12.05     서준호         CSR-2020-0716 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvLoanCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanCrctController.class);

	/** IvLoanCrctService */
	@Resource(name = "ivLoanCrctService")
	private IvLoanCrctService ivLoanCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 대출자산 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivLoanCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivLoanCrctList.do")
	public String selectIvLoanCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivLoanCrctService.selectIvLoanCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivLoanCrctService.selectIvLoanCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivLoanCrctList";
	}

	/**
	 * 대출자산 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivLoanCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvLoanCrctView.do")
	public String addIvLoanCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivLoanCrctVO", new IvLoanCrctVO());
		return "iv/ivLoanCrctRegister";
	}

	/**
	 * 대출자산 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvLoanCrct.do", method = RequestMethod.POST)
	public String addIvLoanCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvLoanCrctVO ivLoanCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivLoanCrctVO", ivLoanCrctVO);
			return "iv/ivLoanCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivLoanCrctVO.setRegId(loginVO.getUserId());
		ivLoanCrctVO.setUpdId(loginVO.getUserId());

		ivLoanCrctService.insertIvLoanCrct(ivLoanCrctVO);
		status.setComplete();
		return "forward:/iv/ivLoanCrctList.do";
	}

	/**
	 * 대출자산 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivLoanCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvLoanCrctView.do")
	public String updateIvLoanCrctView(@RequestParam("sel_loanNo") String loanNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvLoanCrctVO vo = new IvLoanCrctVO();
		vo.setLoanNo(loanNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 ivLoanCrctVO
		model.addAttribute(selectIvLoanCrct(vo, searchVO));
		return "iv/ivLoanCrctRegister";
	}

	/**
	 * 대출자산 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivLoanCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvLoanCrctVO selectIvLoanCrct(IvLoanCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivLoanCrctService.selectIvLoanCrct(vo);
	}

	/**
	 * 대출자산 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvLoanCrct.do")
	public String updateIvLoanCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvLoanCrctVO ivLoanCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivLoanCrctVO", ivLoanCrctVO);
			return "iv/ivLoanCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivLoanCrctVO.setUpdId(loginVO.getUserId());

		ivLoanCrctService.updateIvLoanCrct(ivLoanCrctVO);
		status.setComplete();
		return "forward:/iv/ivLoanCrctList.do";
	}

	/**
	 * 대출자산 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvLoanCrct.do")
	public String deleteIvLoanCrct(IvLoanCrctVO ivLoanCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvLoanCrct : " + ivLoanCrctVO.getLoanNo());
		ivLoanCrctService.deleteIvLoanCrct(ivLoanCrctVO);
		status.setComplete();
		return "forward:/iv/ivLoanCrctList.do";
	}

}
