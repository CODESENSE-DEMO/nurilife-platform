package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsReserveService;
import kr.co.nurilife.fis.rs.service.RsReserveVO;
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
 * @Class Name : RsReserveController.java
 * @Description : 책임준비금 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     이정민         최초생성
 * @ 2015.02.19     오지은         CSR-2015-0324 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsReserveController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsReserveController.class);

	/** RsReserveService */
	@Resource(name = "rsReserveService")
	private RsReserveService rsReserveService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 책임준비금 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsReserveList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsReserveList.do")
	public String selectRsReserveList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsReserveService.selectRsReserveList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsReserveService.selectRsReserveListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsReserveList";
	}

	/**
	 * 책임준비금 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsReserveRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsReserveView.do")
	public String addRsReserveView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsReserveVO", new RsReserveVO());
		return "rs/rsReserveRegister";
	}

	/**
	 * 책임준비금을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsReserve.do", method = RequestMethod.POST)
	public String addRsReserve(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsReserveVO rsReserveVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsReserveVO", rsReserveVO);
			return "rs/rsReserveRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsReserveVO.setRegId(loginVO.getUserId());
		rsReserveVO.setUpdId(loginVO.getUserId());

		rsReserveService.insertRsReserve(rsReserveVO);
		status.setComplete();
		return "forward:/rs/rsReserveList.do";
	}

	/**
	 * 책임준비금 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsReserveRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsReserveView.do")
	public String updateRsReserveView(@RequestParam("sel_reserveNo") String reserveNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsReserveVO vo = new RsReserveVO();
		vo.setReserveNo(reserveNo);
		// 변수명은 CoC 에 따라 rsReserveVO
		model.addAttribute(selectRsReserve(vo, searchVO));
		return "rs/rsReserveRegister";
	}

	/**
	 * 책임준비금을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsReserveVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsReserveVO selectRsReserve(RsReserveVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsReserveService.selectRsReserve(vo);
	}

	/**
	 * 책임준비금을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsReserve.do")
	public String updateRsReserve(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsReserveVO rsReserveVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsReserveVO", rsReserveVO);
			return "rs/rsReserveRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsReserveVO.setUpdId(loginVO.getUserId());

		rsReserveService.updateRsReserve(rsReserveVO);
		status.setComplete();
		return "forward:/rs/rsReserveList.do";
	}

	/**
	 * 책임준비금을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsReserve.do")
	public String deleteRsReserve(RsReserveVO rsReserveVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsReserve : " + rsReserveVO.getReserveNo());
		rsReserveService.deleteRsReserve(rsReserveVO);
		status.setComplete();
		return "forward:/rs/rsReserveList.do";
	}

}
