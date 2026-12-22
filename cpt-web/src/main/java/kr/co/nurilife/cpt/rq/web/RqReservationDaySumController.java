package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqReservationDaySumService;
import kr.co.nurilife.cpt.rq.service.RqReservationDaySumVO;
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
 * @Class Name : RqReservationDaySumController.java
 * @Description : 상담예약 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     한승우         최초생성
 * @ 2019.10.02     윤태식         CSR-2019-0278 화면 항목 변경
 * @ 2022.09.24     김성훈         CSR-2022-0591 신규 상품 대응
 * @ 2023.05.02     강민호         CSR-2023-0054 상품 개정 반영
 * @ 2024.10.05     김성훈         CSR-2024-0171 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqReservationDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationDaySumController.class);

	/** RqReservationDaySumService */
	@Resource(name = "rqReservationDaySumService")
	private RqReservationDaySumService rqReservationDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담예약 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqReservationDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqReservationDaySum/list.do")
	public String retrieveRqReservationDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqReservationDaySumService.retrieveRqReservationDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqReservationDaySumService.retrieveRqReservationDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqReservationDaySum/list";
	}

	/**
	 * 상담예약 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqReservationDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationDaySum/form.do")
	public String addRqReservationDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqReservationDaySumVO", new RqReservationDaySumVO());
		return "rq/rqReservationDaySum/form";
	}

	/**
	 * 상담예약 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqReservationDaySum/regist.do", method = RequestMethod.POST)
	public String addRqReservationDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqReservationDaySumVO rqReservationDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqReservationDaySumVO", rqReservationDaySumVO);
			return "rq/rqReservationDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqReservationDaySumVO.setRegId(loginVO.getUserId());
		rqReservationDaySumVO.setUpdId(loginVO.getUserId());

		rqReservationDaySumService.registRqReservationDaySum(rqReservationDaySumVO);
		status.setComplete();
		return "forward:/rq/rqReservationDaySum/list.do";
	}

	/**
	 * 상담예약 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqReservationDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationDaySum/detail.do")
	public String updateRqReservationDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_consultTypeCd") String consultTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqReservationDaySumVO vo = new RqReservationDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setConsultTypeCd(consultTypeCd);
		// 변수명은 CoC 에 따라 rqReservationDaySumVO
		model.addAttribute(retrieveRqReservationDaySum(vo, searchVO));
		return "rq/rqReservationDaySum/form";
	}

	/**
	 * 상담예약 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqReservationDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqReservationDaySumVO retrieveRqReservationDaySum(RqReservationDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqReservationDaySumService.retrieveRqReservationDaySum(vo);
	}

	/**
	 * 상담예약 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationDaySum/modify.do")
	public String updateRqReservationDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqReservationDaySumVO rqReservationDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqReservationDaySumVO", rqReservationDaySumVO);
			return "rq/rqReservationDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqReservationDaySumVO.setUpdId(loginVO.getUserId());

		rqReservationDaySumService.modifyRqReservationDaySum(rqReservationDaySumVO);
		status.setComplete();
		return "forward:/rq/rqReservationDaySum/list.do";
	}

	/**
	 * 상담예약 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqReservationDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqReservationDaySum/remove.do")
	public String deleteRqReservationDaySum(RqReservationDaySumVO rqReservationDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqReservationDaySum : " + rqReservationDaySumVO.getSumDt());
		rqReservationDaySumService.removeRqReservationDaySum(rqReservationDaySumVO);
		status.setComplete();
		return "forward:/rq/rqReservationDaySum/list.do";
	}

}
