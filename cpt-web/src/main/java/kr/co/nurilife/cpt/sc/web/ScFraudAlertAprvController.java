package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertAprvService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertAprvVO;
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
 * @Class Name : ScFraudAlertAprvController.java
 * @Description : 이상거래탐지 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     장혜린         최초생성
 * @ 2019.01.15     최동욱         CSR-2019-0174 신규 상품 대응
 * @ 2019.09.13     박지영         CSR-2019-0767 예외처리 보완
 * @ 2020.03.11     이정민         CSR-2020-0729 컬럼 추가에 따른 수정
 * @ 2022.03.28     황보람         CSR-2022-0510 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScFraudAlertAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertAprvController.class);

	/** ScFraudAlertAprvService */
	@Resource(name = "scFraudAlertAprvService")
	private ScFraudAlertAprvService scFraudAlertAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이상거래탐지 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scFraudAlertAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scFraudAlertAprv/list.do")
	public String retrieveScFraudAlertAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scFraudAlertAprvService.retrieveScFraudAlertAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scFraudAlertAprvService.retrieveScFraudAlertAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scFraudAlertAprv/list";
	}

	/**
	 * 이상거래탐지 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scFraudAlertAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertAprv/form.do")
	public String addScFraudAlertAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scFraudAlertAprvVO", new ScFraudAlertAprvVO());
		return "sc/scFraudAlertAprv/form";
	}

	/**
	 * 이상거래탐지 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scFraudAlertAprv/regist.do", method = RequestMethod.POST)
	public String addScFraudAlertAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScFraudAlertAprvVO scFraudAlertAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scFraudAlertAprvVO", scFraudAlertAprvVO);
			return "sc/scFraudAlertAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scFraudAlertAprvVO.setRegId(loginVO.getUserId());
		scFraudAlertAprvVO.setUpdId(loginVO.getUserId());

		scFraudAlertAprvService.registScFraudAlertAprv(scFraudAlertAprvVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertAprv/list.do";
	}

	/**
	 * 이상거래탐지 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scFraudAlertAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertAprv/detail.do")
	public String updateScFraudAlertAprvView(@RequestParam("sel_alertNo") String alertNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScFraudAlertAprvVO vo = new ScFraudAlertAprvVO();
		vo.setAlertNo(alertNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 scFraudAlertAprvVO
		model.addAttribute(retrieveScFraudAlertAprv(vo, searchVO));
		return "sc/scFraudAlertAprv/form";
	}

	/**
	 * 이상거래탐지 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scFraudAlertAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScFraudAlertAprvVO retrieveScFraudAlertAprv(ScFraudAlertAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scFraudAlertAprvService.retrieveScFraudAlertAprv(vo);
	}

	/**
	 * 이상거래탐지 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertAprv/modify.do")
	public String updateScFraudAlertAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScFraudAlertAprvVO scFraudAlertAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scFraudAlertAprvVO", scFraudAlertAprvVO);
			return "sc/scFraudAlertAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scFraudAlertAprvVO.setUpdId(loginVO.getUserId());

		scFraudAlertAprvService.modifyScFraudAlertAprv(scFraudAlertAprvVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertAprv/list.do";
	}

	/**
	 * 이상거래탐지 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlertAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlertAprv/remove.do")
	public String deleteScFraudAlertAprv(ScFraudAlertAprvVO scFraudAlertAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScFraudAlertAprv : " + scFraudAlertAprvVO.getAlertNo());
		scFraudAlertAprvService.removeScFraudAlertAprv(scFraudAlertAprvVO);
		status.setComplete();
		return "forward:/sc/scFraudAlertAprv/list.do";
	}

}
