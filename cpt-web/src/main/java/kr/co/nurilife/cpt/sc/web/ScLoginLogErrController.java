package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScLoginLogErrService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogErrVO;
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
 * @Class Name : ScLoginLogErrController.java
 * @Description : 로그인기록 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     박지영         최초생성
 * @ 2020.08.28     최동욱         CSR-2020-0200 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScLoginLogErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogErrController.class);

	/** ScLoginLogErrService */
	@Resource(name = "scLoginLogErrService")
	private ScLoginLogErrService scLoginLogErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 로그인기록 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scLoginLogErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scLoginLogErr/list.do")
	public String retrieveScLoginLogErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scLoginLogErrService.retrieveScLoginLogErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scLoginLogErrService.retrieveScLoginLogErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scLoginLogErr/list";
	}

	/**
	 * 로그인기록 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scLoginLogErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogErr/form.do")
	public String addScLoginLogErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scLoginLogErrVO", new ScLoginLogErrVO());
		return "sc/scLoginLogErr/form";
	}

	/**
	 * 로그인기록 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scLoginLogErr/regist.do", method = RequestMethod.POST)
	public String addScLoginLogErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScLoginLogErrVO scLoginLogErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scLoginLogErrVO", scLoginLogErrVO);
			return "sc/scLoginLogErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scLoginLogErrVO.setRegId(loginVO.getUserId());
		scLoginLogErrVO.setUpdId(loginVO.getUserId());

		scLoginLogErrService.registScLoginLogErr(scLoginLogErrVO);
		status.setComplete();
		return "forward:/sc/scLoginLogErr/list.do";
	}

	/**
	 * 로그인기록 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scLoginLogErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogErr/detail.do")
	public String updateScLoginLogErrView(@RequestParam("sel_loginLogNo") String loginLogNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScLoginLogErrVO vo = new ScLoginLogErrVO();
		vo.setLoginLogNo(loginLogNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 scLoginLogErrVO
		model.addAttribute(retrieveScLoginLogErr(vo, searchVO));
		return "sc/scLoginLogErr/form";
	}

	/**
	 * 로그인기록 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scLoginLogErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScLoginLogErrVO retrieveScLoginLogErr(ScLoginLogErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scLoginLogErrService.retrieveScLoginLogErr(vo);
	}

	/**
	 * 로그인기록 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogErr/modify.do")
	public String updateScLoginLogErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScLoginLogErrVO scLoginLogErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scLoginLogErrVO", scLoginLogErrVO);
			return "sc/scLoginLogErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scLoginLogErrVO.setUpdId(loginVO.getUserId());

		scLoginLogErrService.modifyScLoginLogErr(scLoginLogErrVO);
		status.setComplete();
		return "forward:/sc/scLoginLogErr/list.do";
	}

	/**
	 * 로그인기록 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogErr/remove.do")
	public String deleteScLoginLogErr(ScLoginLogErrVO scLoginLogErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScLoginLogErr : " + scLoginLogErrVO.getLoginLogNo());
		scLoginLogErrService.removeScLoginLogErr(scLoginLogErrVO);
		status.setComplete();
		return "forward:/sc/scLoginLogErr/list.do";
	}

}
