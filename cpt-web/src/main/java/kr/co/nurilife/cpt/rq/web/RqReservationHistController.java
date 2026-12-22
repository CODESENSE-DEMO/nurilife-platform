package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqReservationHistService;
import kr.co.nurilife.cpt.rq.service.RqReservationHistVO;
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
 * @Class Name : RqReservationHistController.java
 * @Description : 상담예약 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     임재현         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqReservationHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationHistController.class);

	/** RqReservationHistService */
	@Resource(name = "rqReservationHistService")
	private RqReservationHistService rqReservationHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담예약 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqReservationHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqReservationHist/list.do")
	public String retrieveRqReservationHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqReservationHistService.retrieveRqReservationHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqReservationHistService.retrieveRqReservationHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqReservationHist/list";
	}

	/**
	 * 상담예약 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqReservationHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationHist/form.do")
	public String addRqReservationHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqReservationHistVO", new RqReservationHistVO());
		return "rq/rqReservationHist/form";
	}

	/**
	 * 상담예약 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqReservationHist/regist.do", method = RequestMethod.POST)
	public String addRqReservationHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqReservationHistVO rqReservationHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqReservationHistVO", rqReservationHistVO);
			return "rq/rqReservationHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqReservationHistVO.setRegId(loginVO.getUserId());
		rqReservationHistVO.setUpdId(loginVO.getUserId());

		rqReservationHistService.registRqReservationHist(rqReservationHistVO);
		status.setComplete();
		return "forward:/rq/rqReservationHist/list.do";
	}

	/**
	 * 상담예약 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqReservationHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationHist/detail.do")
	public String updateRqReservationHistView(@RequestParam("sel_reserveNo") String reserveNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqReservationHistVO vo = new RqReservationHistVO();
		vo.setReserveNo(reserveNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rqReservationHistVO
		model.addAttribute(retrieveRqReservationHist(vo, searchVO));
		return "rq/rqReservationHist/form";
	}

	/**
	 * 상담예약 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqReservationHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqReservationHistVO retrieveRqReservationHist(RqReservationHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqReservationHistService.retrieveRqReservationHist(vo);
	}

	/**
	 * 상담예약 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationHist/modify.do")
	public String updateRqReservationHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqReservationHistVO rqReservationHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqReservationHistVO", rqReservationHistVO);
			return "rq/rqReservationHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqReservationHistVO.setUpdId(loginVO.getUserId());

		rqReservationHistService.modifyRqReservationHist(rqReservationHistVO);
		status.setComplete();
		return "forward:/rq/rqReservationHist/list.do";
	}

	/**
	 * 상담예약 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationHist/remove.do")
	public String deleteRqReservationHist(RqReservationHistVO rqReservationHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqReservationHist : " + rqReservationHistVO.getReserveNo());
		rqReservationHistService.removeRqReservationHist(rqReservationHistVO);
		status.setComplete();
		return "forward:/rq/rqReservationHist/list.do";
	}

}
