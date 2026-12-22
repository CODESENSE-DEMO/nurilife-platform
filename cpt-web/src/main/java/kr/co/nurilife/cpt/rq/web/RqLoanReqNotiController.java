package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqLoanReqNotiService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqNotiVO;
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
 * @Class Name : RqLoanReqNotiController.java
 * @Description : 보험계약대출신청 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     박지영         최초생성
 * @ 2020.04.04     정수진         CSR-2020-0461 상품 개정 반영
 * @ 2022.09.16     정수진         CSR-2022-0791 검색조건 기본값 변경
 * @ 2024.07.26     서준호         CSR-2024-0631 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqLoanReqNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqLoanReqNotiController.class);

	/** RqLoanReqNotiService */
	@Resource(name = "rqLoanReqNotiService")
	private RqLoanReqNotiService rqLoanReqNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험계약대출신청 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqLoanReqNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqLoanReqNoti/list.do")
	public String retrieveRqLoanReqNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqLoanReqNotiService.retrieveRqLoanReqNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqLoanReqNotiService.retrieveRqLoanReqNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqLoanReqNoti/list";
	}

	/**
	 * 보험계약대출신청 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqLoanReqNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqNoti/form.do")
	public String addRqLoanReqNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqLoanReqNotiVO", new RqLoanReqNotiVO());
		return "rq/rqLoanReqNoti/form";
	}

	/**
	 * 보험계약대출신청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReqNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqLoanReqNoti/regist.do", method = RequestMethod.POST)
	public String addRqLoanReqNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqLoanReqNotiVO rqLoanReqNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqLoanReqNotiVO", rqLoanReqNotiVO);
			return "rq/rqLoanReqNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqLoanReqNotiVO.setRegId(loginVO.getUserId());
		rqLoanReqNotiVO.setUpdId(loginVO.getUserId());

		rqLoanReqNotiService.registRqLoanReqNoti(rqLoanReqNotiVO);
		status.setComplete();
		return "forward:/rq/rqLoanReqNoti/list.do";
	}

	/**
	 * 보험계약대출신청 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqLoanReqNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqNoti/detail.do")
	public String updateRqLoanReqNotiView(@RequestParam("sel_loanReqNo") String loanReqNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqLoanReqNotiVO vo = new RqLoanReqNotiVO();
		vo.setLoanReqNo(loanReqNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 rqLoanReqNotiVO
		model.addAttribute(retrieveRqLoanReqNoti(vo, searchVO));
		return "rq/rqLoanReqNoti/form";
	}

	/**
	 * 보험계약대출신청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqLoanReqNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqLoanReqNotiVO retrieveRqLoanReqNoti(RqLoanReqNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqLoanReqNotiService.retrieveRqLoanReqNoti(vo);
	}

	/**
	 * 보험계약대출신청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReqNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqNoti/modify.do")
	public String updateRqLoanReqNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqLoanReqNotiVO rqLoanReqNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqLoanReqNotiVO", rqLoanReqNotiVO);
			return "rq/rqLoanReqNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqLoanReqNotiVO.setUpdId(loginVO.getUserId());

		rqLoanReqNotiService.modifyRqLoanReqNoti(rqLoanReqNotiVO);
		status.setComplete();
		return "forward:/rq/rqLoanReqNoti/list.do";
	}

	/**
	 * 보험계약대출신청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReqNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqNoti/remove.do")
	public String deleteRqLoanReqNoti(RqLoanReqNotiVO rqLoanReqNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqLoanReqNoti : " + rqLoanReqNotiVO.getLoanReqNo());
		rqLoanReqNotiService.removeRqLoanReqNoti(rqLoanReqNotiVO);
		status.setComplete();
		return "forward:/rq/rqLoanReqNoti/list.do";
	}

}
