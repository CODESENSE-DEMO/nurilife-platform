package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScLoginLogService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogVO;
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
 * @Class Name : ScLoginLogController.java
 * @Description : 로그인기록 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     한승우         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScLoginLogController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogController.class);

	/** ScLoginLogService */
	@Resource(name = "scLoginLogService")
	private ScLoginLogService scLoginLogService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 로그인기록 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scLoginLog/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scLoginLog/list.do")
	public String retrieveScLoginLogList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scLoginLogService.retrieveScLoginLogList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scLoginLogService.retrieveScLoginLogListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scLoginLog/list";
	}

	/**
	 * 로그인기록 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scLoginLog/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLog/form.do")
	public String addScLoginLogView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scLoginLogVO", new ScLoginLogVO());
		return "sc/scLoginLog/form";
	}

	/**
	 * 로그인기록을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLog/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scLoginLog/regist.do", method = RequestMethod.POST)
	public String addScLoginLog(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScLoginLogVO scLoginLogVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scLoginLogVO", scLoginLogVO);
			return "sc/scLoginLog/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scLoginLogVO.setRegId(loginVO.getUserId());
		scLoginLogVO.setUpdId(loginVO.getUserId());

		scLoginLogService.registScLoginLog(scLoginLogVO);
		status.setComplete();
		return "forward:/sc/scLoginLog/list.do";
	}

	/**
	 * 로그인기록 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scLoginLog/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLog/detail.do")
	public String updateScLoginLogView(@RequestParam("sel_loginLogNo") String loginLogNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScLoginLogVO vo = new ScLoginLogVO();
		vo.setLoginLogNo(loginLogNo);
		// 변수명은 CoC 에 따라 scLoginLogVO
		model.addAttribute(retrieveScLoginLog(vo, searchVO));
		return "sc/scLoginLog/form";
	}

	/**
	 * 로그인기록을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scLoginLogVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScLoginLogVO retrieveScLoginLog(ScLoginLogVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scLoginLogService.retrieveScLoginLog(vo);
	}

	/**
	 * 로그인기록을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLog/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLog/modify.do")
	public String updateScLoginLog(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScLoginLogVO scLoginLogVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scLoginLogVO", scLoginLogVO);
			return "sc/scLoginLog/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scLoginLogVO.setUpdId(loginVO.getUserId());

		scLoginLogService.modifyScLoginLog(scLoginLogVO);
		status.setComplete();
		return "forward:/sc/scLoginLog/list.do";
	}

	/**
	 * 로그인기록을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLog/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLog/remove.do")
	public String deleteScLoginLog(ScLoginLogVO scLoginLogVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScLoginLog : " + scLoginLogVO.getLoginLogNo());
		scLoginLogService.removeScLoginLog(scLoginLogVO);
		status.setComplete();
		return "forward:/sc/scLoginLog/list.do";
	}

}
