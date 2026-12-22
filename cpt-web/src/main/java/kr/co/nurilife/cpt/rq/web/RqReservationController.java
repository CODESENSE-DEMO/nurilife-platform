package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqReservationService;
import kr.co.nurilife.cpt.rq.service.RqReservationVO;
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
 * @Class Name : RqReservationController.java
 * @Description : 상담예약 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     강민호         최초생성
 * @ 2023.11.04     김성훈         CSR-2023-0043 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqReservationController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationController.class);

	/** RqReservationService */
	@Resource(name = "rqReservationService")
	private RqReservationService rqReservationService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담예약 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqReservation/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqReservation/list.do")
	public String retrieveRqReservationList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqReservationService.retrieveRqReservationList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqReservationService.retrieveRqReservationListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqReservation/list";
	}

	/**
	 * 상담예약 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqReservation/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservation/form.do")
	public String addRqReservationView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqReservationVO", new RqReservationVO());
		return "rq/rqReservation/form";
	}

	/**
	 * 상담예약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservation/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqReservation/regist.do", method = RequestMethod.POST)
	public String addRqReservation(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqReservationVO rqReservationVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqReservationVO", rqReservationVO);
			return "rq/rqReservation/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqReservationVO.setRegId(loginVO.getUserId());
		rqReservationVO.setUpdId(loginVO.getUserId());

		rqReservationService.registRqReservation(rqReservationVO);
		status.setComplete();
		return "forward:/rq/rqReservation/list.do";
	}

	/**
	 * 상담예약 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqReservation/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservation/detail.do")
	public String updateRqReservationView(@RequestParam("sel_reserveNo") String reserveNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqReservationVO vo = new RqReservationVO();
		vo.setReserveNo(reserveNo);
		// 변수명은 CoC 에 따라 rqReservationVO
		model.addAttribute(retrieveRqReservation(vo, searchVO));
		return "rq/rqReservation/form";
	}

	/**
	 * 상담예약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqReservationVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqReservationVO retrieveRqReservation(RqReservationVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqReservationService.retrieveRqReservation(vo);
	}

	/**
	 * 상담예약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservation/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservation/modify.do")
	public String updateRqReservation(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqReservationVO rqReservationVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqReservationVO", rqReservationVO);
			return "rq/rqReservation/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqReservationVO.setUpdId(loginVO.getUserId());

		rqReservationService.modifyRqReservation(rqReservationVO);
		status.setComplete();
		return "forward:/rq/rqReservation/list.do";
	}

	/**
	 * 상담예약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservation/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservation/remove.do")
	public String deleteRqReservation(RqReservationVO rqReservationVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqReservation : " + rqReservationVO.getReserveNo());
		rqReservationService.removeRqReservation(rqReservationVO);
		status.setComplete();
		return "forward:/rq/rqReservation/list.do";
	}

}
