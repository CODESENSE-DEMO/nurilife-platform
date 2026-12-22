package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScLoginLogDaySumService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogDaySumVO;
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
 * @Class Name : ScLoginLogDaySumController.java
 * @Description : 로그인기록 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     신미경         최초생성
 * @ 2021.09.26     이정민         CSR-2021-0596 권한 체크 추가
 * @ 2023.05.10     서준호         CSR-2023-0028 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScLoginLogDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogDaySumController.class);

	/** ScLoginLogDaySumService */
	@Resource(name = "scLoginLogDaySumService")
	private ScLoginLogDaySumService scLoginLogDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 로그인기록 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scLoginLogDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scLoginLogDaySum/list.do")
	public String retrieveScLoginLogDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scLoginLogDaySumService.retrieveScLoginLogDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scLoginLogDaySumService.retrieveScLoginLogDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scLoginLogDaySum/list";
	}

	/**
	 * 로그인기록 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scLoginLogDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogDaySum/form.do")
	public String addScLoginLogDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scLoginLogDaySumVO", new ScLoginLogDaySumVO());
		return "sc/scLoginLogDaySum/form";
	}

	/**
	 * 로그인기록 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scLoginLogDaySum/regist.do", method = RequestMethod.POST)
	public String addScLoginLogDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScLoginLogDaySumVO scLoginLogDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scLoginLogDaySumVO", scLoginLogDaySumVO);
			return "sc/scLoginLogDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scLoginLogDaySumVO.setRegId(loginVO.getUserId());
		scLoginLogDaySumVO.setUpdId(loginVO.getUserId());

		scLoginLogDaySumService.registScLoginLogDaySum(scLoginLogDaySumVO);
		status.setComplete();
		return "forward:/sc/scLoginLogDaySum/list.do";
	}

	/**
	 * 로그인기록 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scLoginLogDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogDaySum/detail.do")
	public String updateScLoginLogDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_authTypeCd") String authTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScLoginLogDaySumVO vo = new ScLoginLogDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setAuthTypeCd(authTypeCd);
		// 변수명은 CoC 에 따라 scLoginLogDaySumVO
		model.addAttribute(retrieveScLoginLogDaySum(vo, searchVO));
		return "sc/scLoginLogDaySum/form";
	}

	/**
	 * 로그인기록 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scLoginLogDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScLoginLogDaySumVO retrieveScLoginLogDaySum(ScLoginLogDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scLoginLogDaySumService.retrieveScLoginLogDaySum(vo);
	}

	/**
	 * 로그인기록 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogDaySum/modify.do")
	public String updateScLoginLogDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScLoginLogDaySumVO scLoginLogDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scLoginLogDaySumVO", scLoginLogDaySumVO);
			return "sc/scLoginLogDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scLoginLogDaySumVO.setUpdId(loginVO.getUserId());

		scLoginLogDaySumService.modifyScLoginLogDaySum(scLoginLogDaySumVO);
		status.setComplete();
		return "forward:/sc/scLoginLogDaySum/list.do";
	}

	/**
	 * 로그인기록 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogDaySum/remove.do")
	public String deleteScLoginLogDaySum(ScLoginLogDaySumVO scLoginLogDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScLoginLogDaySum : " + scLoginLogDaySumVO.getSumDt());
		scLoginLogDaySumService.removeScLoginLogDaySum(scLoginLogDaySumVO);
		status.setComplete();
		return "forward:/sc/scLoginLogDaySum/list.do";
	}

}
