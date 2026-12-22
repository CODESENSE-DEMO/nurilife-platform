package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpReportDtlService;
import kr.co.nurilife.dws.rp.service.RpReportDtlVO;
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
 * @Class Name : RpReportDtlController.java
 * @Description : 정형보고서 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     박지영         최초생성
 * @ 2019.05.05     장혜린         CSR-2019-0552 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpReportDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportDtlController.class);

	/** RpReportDtlService */
	@Resource(name = "rpReportDtlService")
	private RpReportDtlService rpReportDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 정형보고서 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpReportDtl/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpReportDtl/list.do")
	public String retrieveRpReportDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpReportDtlService.retrieveRpReportDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpReportDtlService.retrieveRpReportDtlListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpReportDtl/list";
	}

	/**
	 * 정형보고서 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpReportDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportDtl/form.do")
	public String addRpReportDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpReportDtlVO", new RpReportDtlVO());
		return "rp/rpReportDtl/form";
	}

	/**
	 * 정형보고서 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpReportDtl/regist.do", method = RequestMethod.POST)
	public String addRpReportDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpReportDtlVO rpReportDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpReportDtlVO", rpReportDtlVO);
			return "rp/rpReportDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpReportDtlVO.setRegId(loginVO.getUserId());
		rpReportDtlVO.setUpdId(loginVO.getUserId());

		rpReportDtlService.registRpReportDtl(rpReportDtlVO);
		status.setComplete();
		return "forward:/rp/rpReportDtl/list.do";
	}

	/**
	 * 정형보고서 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpReportDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportDtl/detail.do")
	public String updateRpReportDtlView(@RequestParam("sel_reportNo") String reportNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpReportDtlVO vo = new RpReportDtlVO();
		vo.setReportNo(reportNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 rpReportDtlVO
		model.addAttribute(retrieveRpReportDtl(vo, searchVO));
		return "rp/rpReportDtl/form";
	}

	/**
	 * 정형보고서 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpReportDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpReportDtlVO retrieveRpReportDtl(RpReportDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpReportDtlService.retrieveRpReportDtl(vo);
	}

	/**
	 * 정형보고서 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportDtl/modify.do")
	public String updateRpReportDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpReportDtlVO rpReportDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpReportDtlVO", rpReportDtlVO);
			return "rp/rpReportDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpReportDtlVO.setUpdId(loginVO.getUserId());

		rpReportDtlService.modifyRpReportDtl(rpReportDtlVO);
		status.setComplete();
		return "forward:/rp/rpReportDtl/list.do";
	}

	/**
	 * 정형보고서 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportDtl/remove.do")
	public String deleteRpReportDtl(RpReportDtlVO rpReportDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpReportDtl : " + rpReportDtlVO.getReportNo());
		rpReportDtlService.removeRpReportDtl(rpReportDtlVO);
		status.setComplete();
		return "forward:/rp/rpReportDtl/list.do";
	}

}
