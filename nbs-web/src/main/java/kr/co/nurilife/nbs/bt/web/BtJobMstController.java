package kr.co.nurilife.nbs.bt.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.bt.service.BtJobMstService;
import kr.co.nurilife.nbs.bt.service.BtJobMstVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : BtJobMstController.java
 * @Description : 배치작업 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.19     한승우         최초생성
 * @ 2022.01.05     임재현         CSR-2022-0086 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BtJobMstController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BtJobMstController.class);

	/** BtJobMstService */
	@Resource(name = "btJobMstService")
	private BtJobMstService btJobMstService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 배치작업 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bt/btJobMst/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bt/btJobMst/list.do")
	public String retrieveBtJobMstList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = btJobMstService.retrieveBtJobMstList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = btJobMstService.retrieveBtJobMstListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bt/btJobMst/list";
	}

	/**
	 * 배치작업 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bt/btJobMst/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bt/btJobMst/form.do", method = RequestMethod.GET)
	public String addBtJobMstView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("btJobMstVO", new BtJobMstVO());
		return "bt/btJobMst/form";
	}

	/**
	 * 배치작업을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bt/btJobMst/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bt/btJobMst/regist.do", method = RequestMethod.POST)
	public String addBtJobMst(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BtJobMstVO btJobMstVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("btJobMstVO", btJobMstVO);
			return "bt/btJobMst/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		btJobMstVO.setRegId(loginVO.getUserId());
		btJobMstVO.setUpdId(loginVO.getUserId());

		btJobMstService.registBtJobMst(btJobMstVO);
		status.setComplete();
		return "forward:/bt/btJobMst/list.do";
	}

	/**
	 * 배치작업 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bt/btJobMst/form"
	 * @exception Exception
	 */
	@RequestMapping("/bt/btJobMst/detail.do")
	public String updateBtJobMstView(@RequestParam("sel_jobId") String jobId, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BtJobMstVO vo = new BtJobMstVO();
		vo.setJobId(jobId);
		// 변수명은 CoC 에 따라 btJobMstVO
		model.addAttribute(retrieveBtJobMst(vo, searchVO));
		return "bt/btJobMst/form";
	}

	/**
	 * 배치작업을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BtJobMstVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("btJobMstVO") - 조회한 정보
	 * @exception Exception
	 */
	public BtJobMstVO retrieveBtJobMst(BtJobMstVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return btJobMstService.retrieveBtJobMst(vo);
	}

	/**
	 * 배치작업을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bt/btJobMst/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bt/btJobMst/modify.do")
	public String updateBtJobMst(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BtJobMstVO btJobMstVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("btJobMstVO", btJobMstVO);
			return "bt/btJobMst/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		btJobMstVO.setUpdId(loginVO.getUserId());

		btJobMstService.modifyBtJobMst(btJobMstVO);
		status.setComplete();
		return "forward:/bt/btJobMst/list.do";
	}

	/**
	 * 배치작업을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bt/btJobMst/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bt/btJobMst/remove.do")
	public String deleteBtJobMst(BtJobMstVO btJobMstVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BtJobMst : " + btJobMstVO.getJobId());
		btJobMstService.removeBtJobMst(btJobMstVO);
		status.setComplete();
		return "forward:/bt/btJobMst/list.do";
	}

}
