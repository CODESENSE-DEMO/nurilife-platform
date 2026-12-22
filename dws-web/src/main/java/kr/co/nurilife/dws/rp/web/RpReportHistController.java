package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpReportHistService;
import kr.co.nurilife.dws.rp.service.RpReportHistVO;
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
 * @Class Name : RpReportHistController.java
 * @Description : 정형보고서 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     황보람         최초생성
 * @ 2018.03.17     한승우         CSR-2018-0445 정렬순서 변경
 * @ 2021.02.10     윤태식         CSR-2021-0272 불필요 로그 정리
 * @ 2022.06.09     최동욱         CSR-2022-0251 금감원 지적사항 반영
 * @ 2023.02.09     정수진         CSR-2023-0708 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpReportHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportHistController.class);

	/** RpReportHistService */
	@Resource(name = "rpReportHistService")
	private RpReportHistService rpReportHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 정형보고서 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpReportHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpReportHist/list.do")
	public String retrieveRpReportHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpReportHistService.retrieveRpReportHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpReportHistService.retrieveRpReportHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpReportHist/list";
	}

	/**
	 * 정형보고서 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpReportHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportHist/form.do")
	public String addRpReportHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpReportHistVO", new RpReportHistVO());
		return "rp/rpReportHist/form";
	}

	/**
	 * 정형보고서 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpReportHist/regist.do", method = RequestMethod.POST)
	public String addRpReportHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpReportHistVO rpReportHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpReportHistVO", rpReportHistVO);
			return "rp/rpReportHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpReportHistVO.setRegId(loginVO.getUserId());
		rpReportHistVO.setUpdId(loginVO.getUserId());

		rpReportHistService.registRpReportHist(rpReportHistVO);
		status.setComplete();
		return "forward:/rp/rpReportHist/list.do";
	}

	/**
	 * 정형보고서 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpReportHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportHist/detail.do")
	public String updateRpReportHistView(@RequestParam("sel_reportNo") String reportNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpReportHistVO vo = new RpReportHistVO();
		vo.setReportNo(reportNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rpReportHistVO
		model.addAttribute(retrieveRpReportHist(vo, searchVO));
		return "rp/rpReportHist/form";
	}

	/**
	 * 정형보고서 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpReportHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpReportHistVO retrieveRpReportHist(RpReportHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpReportHistService.retrieveRpReportHist(vo);
	}

	/**
	 * 정형보고서 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportHist/modify.do")
	public String updateRpReportHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpReportHistVO rpReportHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpReportHistVO", rpReportHistVO);
			return "rp/rpReportHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpReportHistVO.setUpdId(loginVO.getUserId());

		rpReportHistService.modifyRpReportHist(rpReportHistVO);
		status.setComplete();
		return "forward:/rp/rpReportHist/list.do";
	}

	/**
	 * 정형보고서 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReportHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReportHist/remove.do")
	public String deleteRpReportHist(RpReportHistVO rpReportHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpReportHist : " + rpReportHistVO.getReportNo());
		rpReportHistService.removeRpReportHist(rpReportHistVO);
		status.setComplete();
		return "forward:/rp/rpReportHist/list.do";
	}

}
