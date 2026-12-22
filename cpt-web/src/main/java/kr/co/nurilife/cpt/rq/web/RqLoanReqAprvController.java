package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqLoanReqAprvService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqAprvVO;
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
 * @Class Name : RqLoanReqAprvController.java
 * @Description : 보험계약대출신청 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     이정민         최초생성
 * @ 2019.07.10     이정민         CSR-2019-0452 조회조건 추가
 * @ 2022.05.23     장혜린         CSR-2022-0359 페이징 오류 수정
 * @ 2023.04.22     박지영         CSR-2023-0250 컬럼 추가에 따른 수정
 * @ 2024.09.02     서준호         CSR-2024-0624 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqLoanReqAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqLoanReqAprvController.class);

	/** RqLoanReqAprvService */
	@Resource(name = "rqLoanReqAprvService")
	private RqLoanReqAprvService rqLoanReqAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험계약대출신청 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqLoanReqAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqLoanReqAprv/list.do")
	public String retrieveRqLoanReqAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqLoanReqAprvService.retrieveRqLoanReqAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqLoanReqAprvService.retrieveRqLoanReqAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqLoanReqAprv/list";
	}

	/**
	 * 보험계약대출신청 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqLoanReqAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqAprv/form.do")
	public String addRqLoanReqAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqLoanReqAprvVO", new RqLoanReqAprvVO());
		return "rq/rqLoanReqAprv/form";
	}

	/**
	 * 보험계약대출신청 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqLoanReqAprv/regist.do", method = RequestMethod.POST)
	public String addRqLoanReqAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqLoanReqAprvVO rqLoanReqAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqLoanReqAprvVO", rqLoanReqAprvVO);
			return "rq/rqLoanReqAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqLoanReqAprvVO.setRegId(loginVO.getUserId());
		rqLoanReqAprvVO.setUpdId(loginVO.getUserId());

		rqLoanReqAprvService.registRqLoanReqAprv(rqLoanReqAprvVO);
		status.setComplete();
		return "forward:/rq/rqLoanReqAprv/list.do";
	}

	/**
	 * 보험계약대출신청 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqLoanReqAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqAprv/detail.do")
	public String updateRqLoanReqAprvView(@RequestParam("sel_loanReqNo") String loanReqNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqLoanReqAprvVO vo = new RqLoanReqAprvVO();
		vo.setLoanReqNo(loanReqNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 rqLoanReqAprvVO
		model.addAttribute(retrieveRqLoanReqAprv(vo, searchVO));
		return "rq/rqLoanReqAprv/form";
	}

	/**
	 * 보험계약대출신청 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqLoanReqAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqLoanReqAprvVO retrieveRqLoanReqAprv(RqLoanReqAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqLoanReqAprvService.retrieveRqLoanReqAprv(vo);
	}

	/**
	 * 보험계약대출신청 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqAprv/modify.do")
	public String updateRqLoanReqAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqLoanReqAprvVO rqLoanReqAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqLoanReqAprvVO", rqLoanReqAprvVO);
			return "rq/rqLoanReqAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqLoanReqAprvVO.setUpdId(loginVO.getUserId());

		rqLoanReqAprvService.modifyRqLoanReqAprv(rqLoanReqAprvVO);
		status.setComplete();
		return "forward:/rq/rqLoanReqAprv/list.do";
	}

	/**
	 * 보험계약대출신청 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqLoanReqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqLoanReqAprv/remove.do")
	public String deleteRqLoanReqAprv(RqLoanReqAprvVO rqLoanReqAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqLoanReqAprv : " + rqLoanReqAprvVO.getLoanReqNo());
		rqLoanReqAprvService.removeRqLoanReqAprv(rqLoanReqAprvVO);
		status.setComplete();
		return "forward:/rq/rqLoanReqAprv/list.do";
	}

}
