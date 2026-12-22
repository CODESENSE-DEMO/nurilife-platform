package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbCallbackDaySumService;
import kr.co.nurilife.ccs.cb.service.CbCallbackDaySumVO;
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
 * @Class Name : CbCallbackDaySumController.java
 * @Description : 콜백 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     임재현         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbCallbackDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbCallbackDaySumController.class);

	/** CbCallbackDaySumService */
	@Resource(name = "cbCallbackDaySumService")
	private CbCallbackDaySumService cbCallbackDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 콜백 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbCallbackDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbCallbackDaySumList.do")
	public String selectCbCallbackDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbCallbackDaySumService.selectCbCallbackDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbCallbackDaySumService.selectCbCallbackDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbCallbackDaySumList";
	}

	/**
	 * 콜백 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbCallbackDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbCallbackDaySumView.do")
	public String addCbCallbackDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbCallbackDaySumVO", new CbCallbackDaySumVO());
		return "cb/cbCallbackDaySumRegister";
	}

	/**
	 * 콜백 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbCallbackDaySum.do", method = RequestMethod.POST)
	public String addCbCallbackDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbCallbackDaySumVO cbCallbackDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbCallbackDaySumVO", cbCallbackDaySumVO);
			return "cb/cbCallbackDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbCallbackDaySumVO.setRegId(loginVO.getUserId());
		cbCallbackDaySumVO.setUpdId(loginVO.getUserId());

		cbCallbackDaySumService.insertCbCallbackDaySum(cbCallbackDaySumVO);
		status.setComplete();
		return "forward:/cb/cbCallbackDaySumList.do";
	}

	/**
	 * 콜백 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbCallbackDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbCallbackDaySumView.do")
	public String updateCbCallbackDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_reasonCd") String reasonCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbCallbackDaySumVO vo = new CbCallbackDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setReasonCd(reasonCd);
		// 변수명은 CoC 에 따라 cbCallbackDaySumVO
		model.addAttribute(selectCbCallbackDaySum(vo, searchVO));
		return "cb/cbCallbackDaySumRegister";
	}

	/**
	 * 콜백 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbCallbackDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbCallbackDaySumVO selectCbCallbackDaySum(CbCallbackDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbCallbackDaySumService.selectCbCallbackDaySum(vo);
	}

	/**
	 * 콜백 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbCallbackDaySum.do")
	public String updateCbCallbackDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbCallbackDaySumVO cbCallbackDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbCallbackDaySumVO", cbCallbackDaySumVO);
			return "cb/cbCallbackDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbCallbackDaySumVO.setUpdId(loginVO.getUserId());

		cbCallbackDaySumService.updateCbCallbackDaySum(cbCallbackDaySumVO);
		status.setComplete();
		return "forward:/cb/cbCallbackDaySumList.do";
	}

	/**
	 * 콜백 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbCallbackDaySum.do")
	public String deleteCbCallbackDaySum(CbCallbackDaySumVO cbCallbackDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbCallbackDaySum : " + cbCallbackDaySumVO.getSumDt());
		cbCallbackDaySumService.deleteCbCallbackDaySum(cbCallbackDaySumVO);
		status.setComplete();
		return "forward:/cb/cbCallbackDaySumList.do";
	}

}
