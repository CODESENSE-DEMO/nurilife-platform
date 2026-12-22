package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqReservationNotiService;
import kr.co.nurilife.cpt.rq.service.RqReservationNotiVO;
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
 * @Class Name : RqReservationNotiController.java
 * @Description : 상담예약 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     윤태식         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqReservationNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationNotiController.class);

	/** RqReservationNotiService */
	@Resource(name = "rqReservationNotiService")
	private RqReservationNotiService rqReservationNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담예약 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqReservationNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqReservationNoti/list.do")
	public String retrieveRqReservationNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqReservationNotiService.retrieveRqReservationNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqReservationNotiService.retrieveRqReservationNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqReservationNoti/list";
	}

	/**
	 * 상담예약 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqReservationNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationNoti/form.do")
	public String addRqReservationNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqReservationNotiVO", new RqReservationNotiVO());
		return "rq/rqReservationNoti/form";
	}

	/**
	 * 상담예약 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqReservationNoti/regist.do", method = RequestMethod.POST)
	public String addRqReservationNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqReservationNotiVO rqReservationNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqReservationNotiVO", rqReservationNotiVO);
			return "rq/rqReservationNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqReservationNotiVO.setRegId(loginVO.getUserId());
		rqReservationNotiVO.setUpdId(loginVO.getUserId());

		rqReservationNotiService.registRqReservationNoti(rqReservationNotiVO);
		status.setComplete();
		return "forward:/rq/rqReservationNoti/list.do";
	}

	/**
	 * 상담예약 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqReservationNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationNoti/detail.do")
	public String updateRqReservationNotiView(@RequestParam("sel_reserveNo") String reserveNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqReservationNotiVO vo = new RqReservationNotiVO();
		vo.setReserveNo(reserveNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 rqReservationNotiVO
		model.addAttribute(retrieveRqReservationNoti(vo, searchVO));
		return "rq/rqReservationNoti/form";
	}

	/**
	 * 상담예약 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqReservationNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqReservationNotiVO retrieveRqReservationNoti(RqReservationNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqReservationNotiService.retrieveRqReservationNoti(vo);
	}

	/**
	 * 상담예약 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationNoti/modify.do")
	public String updateRqReservationNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqReservationNotiVO rqReservationNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqReservationNotiVO", rqReservationNotiVO);
			return "rq/rqReservationNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqReservationNotiVO.setUpdId(loginVO.getUserId());

		rqReservationNotiService.modifyRqReservationNoti(rqReservationNotiVO);
		status.setComplete();
		return "forward:/rq/rqReservationNoti/list.do";
	}

	/**
	 * 상담예약 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationNoti/remove.do")
	public String deleteRqReservationNoti(RqReservationNotiVO rqReservationNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqReservationNoti : " + rqReservationNotiVO.getReserveNo());
		rqReservationNotiService.removeRqReservationNoti(rqReservationNotiVO);
		status.setComplete();
		return "forward:/rq/rqReservationNoti/list.do";
	}

}
