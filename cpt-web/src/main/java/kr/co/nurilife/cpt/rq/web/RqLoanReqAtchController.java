package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqLoanReqAtchService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqAtchVO;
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
 * @Class Name : RqLoanReqAtchController.java
 * @Description : 보험계약대출신청 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     오지은         최초생성
 * @ 2024.01.13     신미경         CSR-2024-0462 페이징 오류 수정
 * @ 2024.10.26     강민호         CSR-2024-0604 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqLoanReqAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqLoanReqAtchController.class);

	/** RqLoanReqAtchService */
	@Resource(name = "rqLoanReqAtchService")
	private RqLoanReqAtchService rqLoanReqAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험계약대출신청 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqLoanReqAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqLoanReqAtch/list.do")
	public String retrieveRqLoanReqAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqLoanReqAtchService.retrieveRqLoanReqAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqLoanReqAtchService.retrieveRqLoanReqAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqLoanReqAtch/list";
	}

	/**
	 * 보험계약대출신청 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqLoanReqAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqAtch/form.do")
	public String addRqLoanReqAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqLoanReqAtchVO", new RqLoanReqAtchVO());
		return "rq/rqLoanReqAtch/form";
	}

	/**
	 * 보험계약대출신청 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReqAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqLoanReqAtch/regist.do", method = RequestMethod.POST)
	public String addRqLoanReqAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqLoanReqAtchVO rqLoanReqAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqLoanReqAtchVO", rqLoanReqAtchVO);
			return "rq/rqLoanReqAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqLoanReqAtchVO.setRegId(loginVO.getUserId());
		rqLoanReqAtchVO.setUpdId(loginVO.getUserId());

		rqLoanReqAtchService.registRqLoanReqAtch(rqLoanReqAtchVO);
		status.setComplete();
		return "forward:/rq/rqLoanReqAtch/list.do";
	}

	/**
	 * 보험계약대출신청 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqLoanReqAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqAtch/detail.do")
	public String updateRqLoanReqAtchView(@RequestParam("sel_loanReqNo") String loanReqNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqLoanReqAtchVO vo = new RqLoanReqAtchVO();
		vo.setLoanReqNo(loanReqNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 rqLoanReqAtchVO
		model.addAttribute(retrieveRqLoanReqAtch(vo, searchVO));
		return "rq/rqLoanReqAtch/form";
	}

	/**
	 * 보험계약대출신청 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqLoanReqAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqLoanReqAtchVO retrieveRqLoanReqAtch(RqLoanReqAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqLoanReqAtchService.retrieveRqLoanReqAtch(vo);
	}

	/**
	 * 보험계약대출신청 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReqAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqAtch/modify.do")
	public String updateRqLoanReqAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqLoanReqAtchVO rqLoanReqAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqLoanReqAtchVO", rqLoanReqAtchVO);
			return "rq/rqLoanReqAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqLoanReqAtchVO.setUpdId(loginVO.getUserId());

		rqLoanReqAtchService.modifyRqLoanReqAtch(rqLoanReqAtchVO);
		status.setComplete();
		return "forward:/rq/rqLoanReqAtch/list.do";
	}

	/**
	 * 보험계약대출신청 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReqAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqAtch/remove.do")
	public String deleteRqLoanReqAtch(RqLoanReqAtchVO rqLoanReqAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqLoanReqAtch : " + rqLoanReqAtchVO.getLoanReqNo());
		rqLoanReqAtchService.removeRqLoanReqAtch(rqLoanReqAtchVO);
		status.setComplete();
		return "forward:/rq/rqLoanReqAtch/list.do";
	}

}
