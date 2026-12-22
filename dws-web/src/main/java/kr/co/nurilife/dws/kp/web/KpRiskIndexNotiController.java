package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpRiskIndexNotiService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexNotiVO;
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
 * @Class Name : KpRiskIndexNotiController.java
 * @Description : 리스크지표 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     이정민         최초생성
 * @ 2019.06.19     박지영         CSR-2019-0805 페이징 오류 수정
 * @ 2022.08.21     서준호         CSR-2022-0016 성능 개선(인덱스 힌트 추가)
 * @ 2024.07.03     오지은         CSR-2024-0417 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpRiskIndexNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexNotiController.class);

	/** KpRiskIndexNotiService */
	@Resource(name = "kpRiskIndexNotiService")
	private KpRiskIndexNotiService kpRiskIndexNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 리스크지표 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpRiskIndexNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpRiskIndexNoti/list.do")
	public String retrieveKpRiskIndexNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpRiskIndexNotiService.retrieveKpRiskIndexNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpRiskIndexNotiService.retrieveKpRiskIndexNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpRiskIndexNoti/list";
	}

	/**
	 * 리스크지표 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpRiskIndexNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexNoti/form.do")
	public String addKpRiskIndexNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpRiskIndexNotiVO", new KpRiskIndexNotiVO());
		return "kp/kpRiskIndexNoti/form";
	}

	/**
	 * 리스크지표 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpRiskIndexNoti/regist.do", method = RequestMethod.POST)
	public String addKpRiskIndexNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpRiskIndexNotiVO kpRiskIndexNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpRiskIndexNotiVO", kpRiskIndexNotiVO);
			return "kp/kpRiskIndexNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpRiskIndexNotiVO.setRegId(loginVO.getUserId());
		kpRiskIndexNotiVO.setUpdId(loginVO.getUserId());

		kpRiskIndexNotiService.registKpRiskIndexNoti(kpRiskIndexNotiVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexNoti/list.do";
	}

	/**
	 * 리스크지표 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpRiskIndexNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexNoti/detail.do")
	public String updateKpRiskIndexNotiView(@RequestParam("sel_riskNo") String riskNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpRiskIndexNotiVO vo = new KpRiskIndexNotiVO();
		vo.setRiskNo(riskNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 kpRiskIndexNotiVO
		model.addAttribute(retrieveKpRiskIndexNoti(vo, searchVO));
		return "kp/kpRiskIndexNoti/form";
	}

	/**
	 * 리스크지표 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpRiskIndexNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpRiskIndexNotiVO retrieveKpRiskIndexNoti(KpRiskIndexNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpRiskIndexNotiService.retrieveKpRiskIndexNoti(vo);
	}

	/**
	 * 리스크지표 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexNoti/modify.do")
	public String updateKpRiskIndexNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpRiskIndexNotiVO kpRiskIndexNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpRiskIndexNotiVO", kpRiskIndexNotiVO);
			return "kp/kpRiskIndexNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpRiskIndexNotiVO.setUpdId(loginVO.getUserId());

		kpRiskIndexNotiService.modifyKpRiskIndexNoti(kpRiskIndexNotiVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexNoti/list.do";
	}

	/**
	 * 리스크지표 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexNoti/remove.do")
	public String deleteKpRiskIndexNoti(KpRiskIndexNotiVO kpRiskIndexNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpRiskIndexNoti : " + kpRiskIndexNotiVO.getRiskNo());
		kpRiskIndexNotiService.removeKpRiskIndexNoti(kpRiskIndexNotiVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexNoti/list.do";
	}

}
