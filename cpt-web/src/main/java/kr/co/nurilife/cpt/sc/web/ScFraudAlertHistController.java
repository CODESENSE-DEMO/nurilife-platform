package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertHistService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertHistVO;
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
 * @Class Name : ScFraudAlertHistController.java
 * @Description : 이상거래탐지 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     장혜린         최초생성
 * @ 2021.01.26     이정민         CSR-2021-0393 권한 체크 추가
 * @ 2022.07.01     최동욱         CSR-2022-0443 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScFraudAlertHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertHistController.class);

	/** ScFraudAlertHistService */
	@Resource(name = "scFraudAlertHistService")
	private ScFraudAlertHistService scFraudAlertHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이상거래탐지 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scFraudAlertHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scFraudAlertHist/list.do")
	public String retrieveScFraudAlertHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scFraudAlertHistService.retrieveScFraudAlertHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scFraudAlertHistService.retrieveScFraudAlertHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scFraudAlertHist/list";
	}

	/**
	 * 이상거래탐지 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scFraudAlertHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertHist/form.do")
	public String addScFraudAlertHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scFraudAlertHistVO", new ScFraudAlertHistVO());
		return "sc/scFraudAlertHist/form";
	}

	/**
	 * 이상거래탐지 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scFraudAlertHist/regist.do", method = RequestMethod.POST)
	public String addScFraudAlertHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScFraudAlertHistVO scFraudAlertHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scFraudAlertHistVO", scFraudAlertHistVO);
			return "sc/scFraudAlertHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scFraudAlertHistVO.setRegId(loginVO.getUserId());
		scFraudAlertHistVO.setUpdId(loginVO.getUserId());

		scFraudAlertHistService.registScFraudAlertHist(scFraudAlertHistVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertHist/list.do";
	}

	/**
	 * 이상거래탐지 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scFraudAlertHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertHist/detail.do")
	public String updateScFraudAlertHistView(@RequestParam("sel_alertNo") String alertNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScFraudAlertHistVO vo = new ScFraudAlertHistVO();
		vo.setAlertNo(alertNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 scFraudAlertHistVO
		model.addAttribute(retrieveScFraudAlertHist(vo, searchVO));
		return "sc/scFraudAlertHist/form";
	}

	/**
	 * 이상거래탐지 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scFraudAlertHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScFraudAlertHistVO retrieveScFraudAlertHist(ScFraudAlertHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scFraudAlertHistService.retrieveScFraudAlertHist(vo);
	}

	/**
	 * 이상거래탐지 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertHist/modify.do")
	public String updateScFraudAlertHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScFraudAlertHistVO scFraudAlertHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scFraudAlertHistVO", scFraudAlertHistVO);
			return "sc/scFraudAlertHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scFraudAlertHistVO.setUpdId(loginVO.getUserId());

		scFraudAlertHistService.modifyScFraudAlertHist(scFraudAlertHistVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertHist/list.do";
	}

	/**
	 * 이상거래탐지 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertHist/remove.do")
	public String deleteScFraudAlertHist(ScFraudAlertHistVO scFraudAlertHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScFraudAlertHist : " + scFraudAlertHistVO.getAlertNo());
		scFraudAlertHistService.removeScFraudAlertHist(scFraudAlertHistVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertHist/list.do";
	}

}
