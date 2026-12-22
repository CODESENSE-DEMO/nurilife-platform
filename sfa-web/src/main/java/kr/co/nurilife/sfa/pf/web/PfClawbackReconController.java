package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfClawbackReconService;
import kr.co.nurilife.sfa.pf.service.PfClawbackReconVO;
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
 * @Class Name : PfClawbackReconController.java
 * @Description : 환수 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     장혜린         최초생성
 * @ 2018.09.26     이정민         CSR-2018-0143 차세대 전환 대응
 * @ 2018.12.22     황보람         CSR-2018-0809 개인정보 마스킹 적용
 * @ 2023.07.23     박지영         CSR-2023-0264 정렬순서 변경
 * @ 2023.12.20     최동욱         CSR-2023-0722 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfClawbackReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackReconController.class);

	/** PfClawbackReconService */
	@Resource(name = "pfClawbackReconService")
	private PfClawbackReconService pfClawbackReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 환수 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfClawbackRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfClawbackRecon/list.do")
	public String retrievePfClawbackReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfClawbackReconService.retrievePfClawbackReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfClawbackReconService.retrievePfClawbackReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfClawbackRecon/list";
	}

	/**
	 * 환수 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfClawbackRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackRecon/form.do")
	public String addPfClawbackReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfClawbackReconVO", new PfClawbackReconVO());
		return "pf/pfClawbackRecon/form";
	}

	/**
	 * 환수 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfClawbackRecon/regist.do", method = RequestMethod.POST)
	public String addPfClawbackRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfClawbackReconVO pfClawbackReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfClawbackReconVO", pfClawbackReconVO);
			return "pf/pfClawbackRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfClawbackReconVO.setRegId(loginVO.getUserId());
		pfClawbackReconVO.setUpdId(loginVO.getUserId());

		pfClawbackReconService.registPfClawbackRecon(pfClawbackReconVO);
		status.setComplete();
		return "forward:/pf/pfClawbackRecon/list.do";
	}

	/**
	 * 환수 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfClawbackRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackRecon/detail.do")
	public String updatePfClawbackReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfClawbackReconVO vo = new PfClawbackReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 pfClawbackReconVO
		model.addAttribute(retrievePfClawbackRecon(vo, searchVO));
		return "pf/pfClawbackRecon/form";
	}

	/**
	 * 환수 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfClawbackReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfClawbackReconVO retrievePfClawbackRecon(PfClawbackReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfClawbackReconService.retrievePfClawbackRecon(vo);
	}

	/**
	 * 환수 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackRecon/modify.do")
	public String updatePfClawbackRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfClawbackReconVO pfClawbackReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfClawbackReconVO", pfClawbackReconVO);
			return "pf/pfClawbackRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfClawbackReconVO.setUpdId(loginVO.getUserId());

		pfClawbackReconService.modifyPfClawbackRecon(pfClawbackReconVO);
		status.setComplete();
		return "forward:/pf/pfClawbackRecon/list.do";
	}

	/**
	 * 환수 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackRecon/remove.do")
	public String deletePfClawbackRecon(PfClawbackReconVO pfClawbackReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfClawbackRecon : " + pfClawbackReconVO.getReconDt());
		pfClawbackReconService.removePfClawbackRecon(pfClawbackReconVO);
		status.setComplete();
		return "forward:/pf/pfClawbackRecon/list.do";
	}

}
