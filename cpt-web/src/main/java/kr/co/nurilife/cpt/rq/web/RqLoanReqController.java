package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqLoanReqService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqVO;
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
 * @Class Name : RqLoanReqController.java
 * @Description : 보험계약대출신청 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     강민호         최초생성
 * @ 2023.01.01     강민호         CSR-2023-0601 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqLoanReqController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqLoanReqController.class);

	/** RqLoanReqService */
	@Resource(name = "rqLoanReqService")
	private RqLoanReqService rqLoanReqService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험계약대출신청 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqLoanReq/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqLoanReq/list.do")
	public String retrieveRqLoanReqList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqLoanReqService.retrieveRqLoanReqList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqLoanReqService.retrieveRqLoanReqListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqLoanReq/list";
	}

	/**
	 * 보험계약대출신청 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqLoanReq/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReq/form.do")
	public String addRqLoanReqView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqLoanReqVO", new RqLoanReqVO());
		return "rq/rqLoanReq/form";
	}

	/**
	 * 보험계약대출신청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReq/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqLoanReq/regist.do", method = RequestMethod.POST)
	public String addRqLoanReq(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqLoanReqVO rqLoanReqVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqLoanReqVO", rqLoanReqVO);
			return "rq/rqLoanReq/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqLoanReqVO.setRegId(loginVO.getUserId());
		rqLoanReqVO.setUpdId(loginVO.getUserId());

		rqLoanReqService.registRqLoanReq(rqLoanReqVO);
		status.setComplete();
		return "forward:/rq/rqLoanReq/list.do";
	}

	/**
	 * 보험계약대출신청 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqLoanReq/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReq/detail.do")
	public String updateRqLoanReqView(@RequestParam("sel_loanReqNo") String loanReqNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqLoanReqVO vo = new RqLoanReqVO();
		vo.setLoanReqNo(loanReqNo);
		// 변수명은 CoC 에 따라 rqLoanReqVO
		model.addAttribute(retrieveRqLoanReq(vo, searchVO));
		return "rq/rqLoanReq/form";
	}

	/**
	 * 보험계약대출신청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqLoanReqVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqLoanReqVO retrieveRqLoanReq(RqLoanReqVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqLoanReqService.retrieveRqLoanReq(vo);
	}

	/**
	 * 보험계약대출신청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReq/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReq/modify.do")
	public String updateRqLoanReq(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqLoanReqVO rqLoanReqVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqLoanReqVO", rqLoanReqVO);
			return "rq/rqLoanReq/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqLoanReqVO.setUpdId(loginVO.getUserId());

		rqLoanReqService.modifyRqLoanReq(rqLoanReqVO);
		status.setComplete();
		return "forward:/rq/rqLoanReq/list.do";
	}

	/**
	 * 보험계약대출신청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReq/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReq/remove.do")
	public String deleteRqLoanReq(RqLoanReqVO rqLoanReqVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqLoanReq : " + rqLoanReqVO.getLoanReqNo());
		rqLoanReqService.removeRqLoanReq(rqLoanReqVO);
		status.setComplete();
		return "forward:/rq/rqLoanReq/list.do";
	}

}
