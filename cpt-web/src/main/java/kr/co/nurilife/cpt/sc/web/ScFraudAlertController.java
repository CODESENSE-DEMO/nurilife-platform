package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertVO;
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
 * @Class Name : ScFraudAlertController.java
 * @Description : 이상거래탐지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     신미경         최초생성
 * @ 2021.07.18     장혜린         CSR-2021-0195 금감원 지적사항 반영
 * @ 2022.09.07     임재현         CSR-2022-0837 성능 개선(인덱스 힌트 추가)
 * @ 2023.12.03     서준호         CSR-2023-0463 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScFraudAlertController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertController.class);

	/** ScFraudAlertService */
	@Resource(name = "scFraudAlertService")
	private ScFraudAlertService scFraudAlertService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이상거래탐지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scFraudAlert/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scFraudAlert/list.do")
	public String retrieveScFraudAlertList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scFraudAlertService.retrieveScFraudAlertList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scFraudAlertService.retrieveScFraudAlertListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scFraudAlert/list";
	}

	/**
	 * 이상거래탐지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scFraudAlert/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlert/form.do")
	public String addScFraudAlertView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scFraudAlertVO", new ScFraudAlertVO());
		return "sc/scFraudAlert/form";
	}

	/**
	 * 이상거래탐지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlert/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scFraudAlert/regist.do", method = RequestMethod.POST)
	public String addScFraudAlert(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScFraudAlertVO scFraudAlertVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scFraudAlertVO", scFraudAlertVO);
			return "sc/scFraudAlert/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scFraudAlertVO.setRegId(loginVO.getUserId());
		scFraudAlertVO.setUpdId(loginVO.getUserId());

		scFraudAlertService.registScFraudAlert(scFraudAlertVO);
		status.setComplete();
		return "forward:/sc/scFraudAlert/list.do";
	}

	/**
	 * 이상거래탐지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scFraudAlert/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlert/detail.do")
	public String updateScFraudAlertView(@RequestParam("sel_alertNo") String alertNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScFraudAlertVO vo = new ScFraudAlertVO();
		vo.setAlertNo(alertNo);
		// 변수명은 CoC 에 따라 scFraudAlertVO
		model.addAttribute(retrieveScFraudAlert(vo, searchVO));
		return "sc/scFraudAlert/form";
	}

	/**
	 * 이상거래탐지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scFraudAlertVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScFraudAlertVO retrieveScFraudAlert(ScFraudAlertVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scFraudAlertService.retrieveScFraudAlert(vo);
	}

	/**
	 * 이상거래탐지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlert/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlert/modify.do")
	public String updateScFraudAlert(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScFraudAlertVO scFraudAlertVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scFraudAlertVO", scFraudAlertVO);
			return "sc/scFraudAlert/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scFraudAlertVO.setUpdId(loginVO.getUserId());

		scFraudAlertService.modifyScFraudAlert(scFraudAlertVO);
		status.setComplete();
		return "forward:/sc/scFraudAlert/list.do";
	}

	/**
	 * 이상거래탐지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scFraudAlert/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scFraudAlert/remove.do")
	public String deleteScFraudAlert(ScFraudAlertVO scFraudAlertVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScFraudAlert : " + scFraudAlertVO.getAlertNo());
		scFraudAlertService.removeScFraudAlert(scFraudAlertVO);
		status.setComplete();
		return "forward:/sc/scFraudAlert/list.do";
	}

}
