package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpRiskIndexService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexVO;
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
 * @Class Name : KpRiskIndexController.java
 * @Description : 리스크지표 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     권혁진         최초생성
 * @ 2020.01.28     임재현         CSR-2020-0288 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpRiskIndexController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexController.class);

	/** KpRiskIndexService */
	@Resource(name = "kpRiskIndexService")
	private KpRiskIndexService kpRiskIndexService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 리스크지표 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpRiskIndex/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpRiskIndex/list.do")
	public String retrieveKpRiskIndexList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpRiskIndexService.retrieveKpRiskIndexList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpRiskIndexService.retrieveKpRiskIndexListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpRiskIndex/list";
	}

	/**
	 * 리스크지표 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpRiskIndex/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndex/form.do")
	public String addKpRiskIndexView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpRiskIndexVO", new KpRiskIndexVO());
		return "kp/kpRiskIndex/form";
	}

	/**
	 * 리스크지표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndex/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpRiskIndex/regist.do", method = RequestMethod.POST)
	public String addKpRiskIndex(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpRiskIndexVO kpRiskIndexVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpRiskIndexVO", kpRiskIndexVO);
			return "kp/kpRiskIndex/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpRiskIndexVO.setRegId(loginVO.getUserId());
		kpRiskIndexVO.setUpdId(loginVO.getUserId());

		kpRiskIndexService.registKpRiskIndex(kpRiskIndexVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndex/list.do";
	}

	/**
	 * 리스크지표 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpRiskIndex/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndex/detail.do")
	public String updateKpRiskIndexView(@RequestParam("sel_riskNo") String riskNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpRiskIndexVO vo = new KpRiskIndexVO();
		vo.setRiskNo(riskNo);
		// 변수명은 CoC 에 따라 kpRiskIndexVO
		model.addAttribute(retrieveKpRiskIndex(vo, searchVO));
		return "kp/kpRiskIndex/form";
	}

	/**
	 * 리스크지표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpRiskIndexVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpRiskIndexVO retrieveKpRiskIndex(KpRiskIndexVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpRiskIndexService.retrieveKpRiskIndex(vo);
	}

	/**
	 * 리스크지표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndex/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndex/modify.do")
	public String updateKpRiskIndex(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpRiskIndexVO kpRiskIndexVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpRiskIndexVO", kpRiskIndexVO);
			return "kp/kpRiskIndex/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpRiskIndexVO.setUpdId(loginVO.getUserId());

		kpRiskIndexService.modifyKpRiskIndex(kpRiskIndexVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndex/list.do";
	}

	/**
	 * 리스크지표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndex/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndex/remove.do")
	public String deleteKpRiskIndex(KpRiskIndexVO kpRiskIndexVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpRiskIndex : " + kpRiskIndexVO.getRiskNo());
		kpRiskIndexService.removeKpRiskIndex(kpRiskIndexVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndex/list.do";
	}

}
