package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpReportAtchService;
import kr.co.nurilife.dws.rp.service.RpReportAtchVO;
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
 * @Class Name : RpReportAtchController.java
 * @Description : 정형보고서 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     오지은         최초생성
 * @ 2018.04.20     신미경         CSR-2018-0020 금감원 지적사항 반영
 * @ 2023.01.19     윤태식         CSR-2023-0633 성능 개선(인덱스 힌트 추가)
 * @ 2023.03.27     강민호         CSR-2023-0847 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpReportAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportAtchController.class);

	/** RpReportAtchService */
	@Resource(name = "rpReportAtchService")
	private RpReportAtchService rpReportAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 정형보고서 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpReportAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpReportAtch/list.do")
	public String retrieveRpReportAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpReportAtchService.retrieveRpReportAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpReportAtchService.retrieveRpReportAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpReportAtch/list";
	}

	/**
	 * 정형보고서 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpReportAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportAtch/form.do")
	public String addRpReportAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpReportAtchVO", new RpReportAtchVO());
		return "rp/rpReportAtch/form";
	}

	/**
	 * 정형보고서 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpReportAtch/regist.do", method = RequestMethod.POST)
	public String addRpReportAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpReportAtchVO rpReportAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpReportAtchVO", rpReportAtchVO);
			return "rp/rpReportAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpReportAtchVO.setRegId(loginVO.getUserId());
		rpReportAtchVO.setUpdId(loginVO.getUserId());

		rpReportAtchService.registRpReportAtch(rpReportAtchVO);
		status.setComplete();
		return "forward:/rp/rpReportAtch/list.do";
	}

	/**
	 * 정형보고서 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpReportAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportAtch/detail.do")
	public String updateRpReportAtchView(@RequestParam("sel_reportNo") String reportNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpReportAtchVO vo = new RpReportAtchVO();
		vo.setReportNo(reportNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 rpReportAtchVO
		model.addAttribute(retrieveRpReportAtch(vo, searchVO));
		return "rp/rpReportAtch/form";
	}

	/**
	 * 정형보고서 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpReportAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpReportAtchVO retrieveRpReportAtch(RpReportAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpReportAtchService.retrieveRpReportAtch(vo);
	}

	/**
	 * 정형보고서 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportAtch/modify.do")
	public String updateRpReportAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpReportAtchVO rpReportAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpReportAtchVO", rpReportAtchVO);
			return "rp/rpReportAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpReportAtchVO.setUpdId(loginVO.getUserId());

		rpReportAtchService.modifyRpReportAtch(rpReportAtchVO);
		status.setComplete();
		return "forward:/rp/rpReportAtch/list.do";
	}

	/**
	 * 정형보고서 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportAtch/remove.do")
	public String deleteRpReportAtch(RpReportAtchVO rpReportAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpReportAtch : " + rpReportAtchVO.getReportNo());
		rpReportAtchService.removeRpReportAtch(rpReportAtchVO);
		status.setComplete();
		return "forward:/rp/rpReportAtch/list.do";
	}

}
