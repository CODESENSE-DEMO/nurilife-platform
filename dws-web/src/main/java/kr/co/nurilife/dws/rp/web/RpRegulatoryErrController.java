package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpRegulatoryErrService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryErrVO;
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
 * @Class Name : RpRegulatoryErrController.java
 * @Description : 감독보고 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     신미경         최초생성
 * @ 2020.05.27     박지영         CSR-2020-0394 상품 개정 반영
 * @ 2022.07.08     임재현         CSR-2022-0502 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpRegulatoryErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryErrController.class);

	/** RpRegulatoryErrService */
	@Resource(name = "rpRegulatoryErrService")
	private RpRegulatoryErrService rpRegulatoryErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 감독보고 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpRegulatoryErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpRegulatoryErr/list.do")
	public String retrieveRpRegulatoryErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpRegulatoryErrService.retrieveRpRegulatoryErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpRegulatoryErrService.retrieveRpRegulatoryErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpRegulatoryErr/list";
	}

	/**
	 * 감독보고 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpRegulatoryErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryErr/form.do")
	public String addRpRegulatoryErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpRegulatoryErrVO", new RpRegulatoryErrVO());
		return "rp/rpRegulatoryErr/form";
	}

	/**
	 * 감독보고 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpRegulatoryErr/regist.do", method = RequestMethod.POST)
	public String addRpRegulatoryErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpRegulatoryErrVO rpRegulatoryErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpRegulatoryErrVO", rpRegulatoryErrVO);
			return "rp/rpRegulatoryErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpRegulatoryErrVO.setRegId(loginVO.getUserId());
		rpRegulatoryErrVO.setUpdId(loginVO.getUserId());

		rpRegulatoryErrService.registRpRegulatoryErr(rpRegulatoryErrVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryErr/list.do";
	}

	/**
	 * 감독보고 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpRegulatoryErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryErr/detail.do")
	public String updateRpRegulatoryErrView(@RequestParam("sel_regReportNo") String regReportNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpRegulatoryErrVO vo = new RpRegulatoryErrVO();
		vo.setRegReportNo(regReportNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 rpRegulatoryErrVO
		model.addAttribute(retrieveRpRegulatoryErr(vo, searchVO));
		return "rp/rpRegulatoryErr/form";
	}

	/**
	 * 감독보고 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpRegulatoryErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpRegulatoryErrVO retrieveRpRegulatoryErr(RpRegulatoryErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpRegulatoryErrService.retrieveRpRegulatoryErr(vo);
	}

	/**
	 * 감독보고 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryErr/modify.do")
	public String updateRpRegulatoryErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpRegulatoryErrVO rpRegulatoryErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpRegulatoryErrVO", rpRegulatoryErrVO);
			return "rp/rpRegulatoryErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpRegulatoryErrVO.setUpdId(loginVO.getUserId());

		rpRegulatoryErrService.modifyRpRegulatoryErr(rpRegulatoryErrVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryErr/list.do";
	}

	/**
	 * 감독보고 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryErr/remove.do")
	public String deleteRpRegulatoryErr(RpRegulatoryErrVO rpRegulatoryErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpRegulatoryErr : " + rpRegulatoryErrVO.getRegReportNo());
		rpRegulatoryErrService.removeRpRegulatoryErr(rpRegulatoryErrVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryErr/list.do";
	}

}
