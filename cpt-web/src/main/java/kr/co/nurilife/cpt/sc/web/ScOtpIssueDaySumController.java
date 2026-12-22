package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueDaySumService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueDaySumVO;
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
 * @Class Name : ScOtpIssueDaySumController.java
 * @Description : 인증번호발급 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     임재현         최초생성
 * @ 2024.05.16     윤태식         CSR-2024-0708 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScOtpIssueDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScOtpIssueDaySumController.class);

	/** ScOtpIssueDaySumService */
	@Resource(name = "scOtpIssueDaySumService")
	private ScOtpIssueDaySumService scOtpIssueDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 인증번호발급 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scOtpIssueDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scOtpIssueDaySum/list.do")
	public String retrieveScOtpIssueDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scOtpIssueDaySumService.retrieveScOtpIssueDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scOtpIssueDaySumService.retrieveScOtpIssueDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scOtpIssueDaySum/list";
	}

	/**
	 * 인증번호발급 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scOtpIssueDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueDaySum/form.do")
	public String addScOtpIssueDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scOtpIssueDaySumVO", new ScOtpIssueDaySumVO());
		return "sc/scOtpIssueDaySum/form";
	}

	/**
	 * 인증번호발급 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssueDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scOtpIssueDaySum/regist.do", method = RequestMethod.POST)
	public String addScOtpIssueDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScOtpIssueDaySumVO scOtpIssueDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scOtpIssueDaySumVO", scOtpIssueDaySumVO);
			return "sc/scOtpIssueDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scOtpIssueDaySumVO.setRegId(loginVO.getUserId());
		scOtpIssueDaySumVO.setUpdId(loginVO.getUserId());

		scOtpIssueDaySumService.registScOtpIssueDaySum(scOtpIssueDaySumVO);
		status.setComplete();
		return "forward:/sc/scOtpIssueDaySum/list.do";
	}

	/**
	 * 인증번호발급 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scOtpIssueDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueDaySum/detail.do")
	public String updateScOtpIssueDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_purposeCd") String purposeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScOtpIssueDaySumVO vo = new ScOtpIssueDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setPurposeCd(purposeCd);
		// 변수명은 CoC 에 따라 scOtpIssueDaySumVO
		model.addAttribute(retrieveScOtpIssueDaySum(vo, searchVO));
		return "sc/scOtpIssueDaySum/form";
	}

	/**
	 * 인증번호발급 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scOtpIssueDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScOtpIssueDaySumVO retrieveScOtpIssueDaySum(ScOtpIssueDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scOtpIssueDaySumService.retrieveScOtpIssueDaySum(vo);
	}

	/**
	 * 인증번호발급 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssueDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueDaySum/modify.do")
	public String updateScOtpIssueDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScOtpIssueDaySumVO scOtpIssueDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scOtpIssueDaySumVO", scOtpIssueDaySumVO);
			return "sc/scOtpIssueDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scOtpIssueDaySumVO.setUpdId(loginVO.getUserId());

		scOtpIssueDaySumService.modifyScOtpIssueDaySum(scOtpIssueDaySumVO);
		status.setComplete();
		return "forward:/sc/scOtpIssueDaySum/list.do";
	}

	/**
	 * 인증번호발급 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssueDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueDaySum/remove.do")
	public String deleteScOtpIssueDaySum(ScOtpIssueDaySumVO scOtpIssueDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScOtpIssueDaySum : " + scOtpIssueDaySumVO.getSumDt());
		scOtpIssueDaySumService.removeScOtpIssueDaySum(scOtpIssueDaySumVO);
		status.setComplete();
		return "forward:/sc/scOtpIssueDaySum/list.do";
	}

}
