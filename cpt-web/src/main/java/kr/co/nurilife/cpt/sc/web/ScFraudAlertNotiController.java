package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertNotiService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertNotiVO;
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
 * @Class Name : ScFraudAlertNotiController.java
 * @Description : 이상거래탐지 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     오지은         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScFraudAlertNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertNotiController.class);

	/** ScFraudAlertNotiService */
	@Resource(name = "scFraudAlertNotiService")
	private ScFraudAlertNotiService scFraudAlertNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이상거래탐지 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scFraudAlertNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scFraudAlertNoti/list.do")
	public String retrieveScFraudAlertNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scFraudAlertNotiService.retrieveScFraudAlertNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scFraudAlertNotiService.retrieveScFraudAlertNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scFraudAlertNoti/list";
	}

	/**
	 * 이상거래탐지 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scFraudAlertNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertNoti/form.do")
	public String addScFraudAlertNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scFraudAlertNotiVO", new ScFraudAlertNotiVO());
		return "sc/scFraudAlertNoti/form";
	}

	/**
	 * 이상거래탐지 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scFraudAlertNoti/regist.do", method = RequestMethod.POST)
	public String addScFraudAlertNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScFraudAlertNotiVO scFraudAlertNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scFraudAlertNotiVO", scFraudAlertNotiVO);
			return "sc/scFraudAlertNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scFraudAlertNotiVO.setRegId(loginVO.getUserId());
		scFraudAlertNotiVO.setUpdId(loginVO.getUserId());

		scFraudAlertNotiService.registScFraudAlertNoti(scFraudAlertNotiVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertNoti/list.do";
	}

	/**
	 * 이상거래탐지 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scFraudAlertNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertNoti/detail.do")
	public String updateScFraudAlertNotiView(@RequestParam("sel_alertNo") String alertNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScFraudAlertNotiVO vo = new ScFraudAlertNotiVO();
		vo.setAlertNo(alertNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 scFraudAlertNotiVO
		model.addAttribute(retrieveScFraudAlertNoti(vo, searchVO));
		return "sc/scFraudAlertNoti/form";
	}

	/**
	 * 이상거래탐지 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scFraudAlertNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScFraudAlertNotiVO retrieveScFraudAlertNoti(ScFraudAlertNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scFraudAlertNotiService.retrieveScFraudAlertNoti(vo);
	}

	/**
	 * 이상거래탐지 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertNoti/modify.do")
	public String updateScFraudAlertNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScFraudAlertNotiVO scFraudAlertNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scFraudAlertNotiVO", scFraudAlertNotiVO);
			return "sc/scFraudAlertNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scFraudAlertNotiVO.setUpdId(loginVO.getUserId());

		scFraudAlertNotiService.modifyScFraudAlertNoti(scFraudAlertNotiVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertNoti/list.do";
	}

	/**
	 * 이상거래탐지 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertNoti/remove.do")
	public String deleteScFraudAlertNoti(ScFraudAlertNotiVO scFraudAlertNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScFraudAlertNoti : " + scFraudAlertNotiVO.getAlertNo());
		scFraudAlertNotiService.removeScFraudAlertNoti(scFraudAlertNotiVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertNoti/list.do";
	}

}
