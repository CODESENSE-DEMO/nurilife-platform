package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpReportAprvService;
import kr.co.nurilife.dws.rp.service.RpReportAprvVO;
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
 * @Class Name : RpReportAprvController.java
 * @Description : 정형보고서 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     한승우         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpReportAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportAprvController.class);

	/** RpReportAprvService */
	@Resource(name = "rpReportAprvService")
	private RpReportAprvService rpReportAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 정형보고서 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpReportAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpReportAprv/list.do")
	public String retrieveRpReportAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpReportAprvService.retrieveRpReportAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpReportAprvService.retrieveRpReportAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpReportAprv/list";
	}

	/**
	 * 정형보고서 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpReportAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportAprv/form.do")
	public String addRpReportAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpReportAprvVO", new RpReportAprvVO());
		return "rp/rpReportAprv/form";
	}

	/**
	 * 정형보고서 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpReportAprv/regist.do", method = RequestMethod.POST)
	public String addRpReportAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpReportAprvVO rpReportAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpReportAprvVO", rpReportAprvVO);
			return "rp/rpReportAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpReportAprvVO.setRegId(loginVO.getUserId());
		rpReportAprvVO.setUpdId(loginVO.getUserId());

		rpReportAprvService.registRpReportAprv(rpReportAprvVO);
		status.setComplete();
		return "forward:/rp/rpReportAprv/list.do";
	}

	/**
	 * 정형보고서 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpReportAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportAprv/detail.do")
	public String updateRpReportAprvView(@RequestParam("sel_reportNo") String reportNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpReportAprvVO vo = new RpReportAprvVO();
		vo.setReportNo(reportNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 rpReportAprvVO
		model.addAttribute(retrieveRpReportAprv(vo, searchVO));
		return "rp/rpReportAprv/form";
	}

	/**
	 * 정형보고서 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpReportAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpReportAprvVO retrieveRpReportAprv(RpReportAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpReportAprvService.retrieveRpReportAprv(vo);
	}

	/**
	 * 정형보고서 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportAprv/modify.do")
	public String updateRpReportAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpReportAprvVO rpReportAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpReportAprvVO", rpReportAprvVO);
			return "rp/rpReportAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpReportAprvVO.setUpdId(loginVO.getUserId());

		rpReportAprvService.modifyRpReportAprv(rpReportAprvVO);
		status.setComplete();
		return "forward:/rp/rpReportAprv/list.do";
	}

	/**
	 * 정형보고서 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportAprv/remove.do")
	public String deleteRpReportAprv(RpReportAprvVO rpReportAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpReportAprv : " + rpReportAprvVO.getReportNo());
		rpReportAprvService.removeRpReportAprv(rpReportAprvVO);
		status.setComplete();
		return "forward:/rp/rpReportAprv/list.do";
	}

}
