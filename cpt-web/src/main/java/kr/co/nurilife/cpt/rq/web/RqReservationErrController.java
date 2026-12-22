package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqReservationErrService;
import kr.co.nurilife.cpt.rq.service.RqReservationErrVO;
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
 * @Class Name : RqReservationErrController.java
 * @Description : 상담예약 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     조은비         최초생성
 * @ 2020.01.28     장혜린         CSR-2020-0408 금감원 지적사항 반영
 * @ 2020.04.28     이정민         CSR-2020-0545 권한 체크 추가
 * @ 2023.02.04     김성훈         CSR-2023-0662 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqReservationErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationErrController.class);

	/** RqReservationErrService */
	@Resource(name = "rqReservationErrService")
	private RqReservationErrService rqReservationErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담예약 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqReservationErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqReservationErr/list.do")
	public String retrieveRqReservationErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqReservationErrService.retrieveRqReservationErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqReservationErrService.retrieveRqReservationErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqReservationErr/list";
	}

	/**
	 * 상담예약 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqReservationErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationErr/form.do")
	public String addRqReservationErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqReservationErrVO", new RqReservationErrVO());
		return "rq/rqReservationErr/form";
	}

	/**
	 * 상담예약 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqReservationErr/regist.do", method = RequestMethod.POST)
	public String addRqReservationErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqReservationErrVO rqReservationErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqReservationErrVO", rqReservationErrVO);
			return "rq/rqReservationErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqReservationErrVO.setRegId(loginVO.getUserId());
		rqReservationErrVO.setUpdId(loginVO.getUserId());

		rqReservationErrService.registRqReservationErr(rqReservationErrVO);
		status.setComplete();
		return "forward:/rq/rqReservationErr/list.do";
	}

	/**
	 * 상담예약 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqReservationErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationErr/detail.do")
	public String updateRqReservationErrView(@RequestParam("sel_reserveNo") String reserveNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqReservationErrVO vo = new RqReservationErrVO();
		vo.setReserveNo(reserveNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 rqReservationErrVO
		model.addAttribute(retrieveRqReservationErr(vo, searchVO));
		return "rq/rqReservationErr/form";
	}

	/**
	 * 상담예약 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqReservationErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqReservationErrVO retrieveRqReservationErr(RqReservationErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqReservationErrService.retrieveRqReservationErr(vo);
	}

	/**
	 * 상담예약 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationErr/modify.do")
	public String updateRqReservationErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqReservationErrVO rqReservationErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqReservationErrVO", rqReservationErrVO);
			return "rq/rqReservationErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqReservationErrVO.setUpdId(loginVO.getUserId());

		rqReservationErrService.modifyRqReservationErr(rqReservationErrVO);
		status.setComplete();
		return "forward:/rq/rqReservationErr/list.do";
	}

	/**
	 * 상담예약 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationErr/remove.do")
	public String deleteRqReservationErr(RqReservationErrVO rqReservationErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqReservationErr : " + rqReservationErrVO.getReserveNo());
		rqReservationErrService.removeRqReservationErr(rqReservationErrVO);
		status.setComplete();
		return "forward:/rq/rqReservationErr/list.do";
	}

}
