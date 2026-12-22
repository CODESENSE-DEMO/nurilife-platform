package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfClawbackNotiService;
import kr.co.nurilife.sfa.pf.service.PfClawbackNotiVO;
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
 * @Class Name : PfClawbackNotiController.java
 * @Description : 환수 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     신미경         최초생성
 * @ 2019.08.04     오지은         CSR-2019-0533 검색조건 기본값 변경
 * @ 2023.10.16     한승우         CSR-2023-0787 컬럼 추가에 따른 수정
 * @ 2024.05.14     윤태식         CSR-2024-0216 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfClawbackNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackNotiController.class);

	/** PfClawbackNotiService */
	@Resource(name = "pfClawbackNotiService")
	private PfClawbackNotiService pfClawbackNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 환수 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfClawbackNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfClawbackNoti/list.do")
	public String retrievePfClawbackNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfClawbackNotiService.retrievePfClawbackNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfClawbackNotiService.retrievePfClawbackNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfClawbackNoti/list";
	}

	/**
	 * 환수 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfClawbackNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackNoti/form.do")
	public String addPfClawbackNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfClawbackNotiVO", new PfClawbackNotiVO());
		return "pf/pfClawbackNoti/form";
	}

	/**
	 * 환수 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfClawbackNoti/regist.do", method = RequestMethod.POST)
	public String addPfClawbackNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfClawbackNotiVO pfClawbackNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfClawbackNotiVO", pfClawbackNotiVO);
			return "pf/pfClawbackNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfClawbackNotiVO.setRegId(loginVO.getUserId());
		pfClawbackNotiVO.setUpdId(loginVO.getUserId());

		pfClawbackNotiService.registPfClawbackNoti(pfClawbackNotiVO);
		status.setComplete();
		return "forward:/pf/pfClawbackNoti/list.do";
	}

	/**
	 * 환수 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfClawbackNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackNoti/detail.do")
	public String updatePfClawbackNotiView(@RequestParam("sel_clawbackNo") String clawbackNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfClawbackNotiVO vo = new PfClawbackNotiVO();
		vo.setClawbackNo(clawbackNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 pfClawbackNotiVO
		model.addAttribute(retrievePfClawbackNoti(vo, searchVO));
		return "pf/pfClawbackNoti/form";
	}

	/**
	 * 환수 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfClawbackNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfClawbackNotiVO retrievePfClawbackNoti(PfClawbackNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfClawbackNotiService.retrievePfClawbackNoti(vo);
	}

	/**
	 * 환수 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackNoti/modify.do")
	public String updatePfClawbackNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfClawbackNotiVO pfClawbackNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfClawbackNotiVO", pfClawbackNotiVO);
			return "pf/pfClawbackNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfClawbackNotiVO.setUpdId(loginVO.getUserId());

		pfClawbackNotiService.modifyPfClawbackNoti(pfClawbackNotiVO);
		status.setComplete();
		return "forward:/pf/pfClawbackNoti/list.do";
	}

	/**
	 * 환수 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackNoti/remove.do")
	public String deletePfClawbackNoti(PfClawbackNotiVO pfClawbackNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfClawbackNoti : " + pfClawbackNotiVO.getClawbackNo());
		pfClawbackNotiService.removePfClawbackNoti(pfClawbackNotiVO);
		status.setComplete();
		return "forward:/pf/pfClawbackNoti/list.do";
	}

}
