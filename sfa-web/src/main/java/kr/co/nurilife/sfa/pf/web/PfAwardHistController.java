package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfAwardHistService;
import kr.co.nurilife.sfa.pf.service.PfAwardHistVO;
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
 * @Class Name : PfAwardHistController.java
 * @Description : 시상 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     이정민         최초생성
 * @ 2018.03.18     정수진         CSR-2018-0374 성능 개선(인덱스 힌트 추가)
 * @ 2018.05.23     임재현         CSR-2018-0899 정렬순서 변경
 * @ 2021.02.14     조은비         CSR-2021-0352 운영 오류 수정
 * @ 2022.02.25     조은비         CSR-2022-0039 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfAwardHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardHistController.class);

	/** PfAwardHistService */
	@Resource(name = "pfAwardHistService")
	private PfAwardHistService pfAwardHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 시상 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfAwardHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfAwardHist/list.do")
	public String retrievePfAwardHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfAwardHistService.retrievePfAwardHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfAwardHistService.retrievePfAwardHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfAwardHist/list";
	}

	/**
	 * 시상 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfAwardHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardHist/form.do")
	public String addPfAwardHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfAwardHistVO", new PfAwardHistVO());
		return "pf/pfAwardHist/form";
	}

	/**
	 * 시상 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfAwardHist/regist.do", method = RequestMethod.POST)
	public String addPfAwardHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfAwardHistVO pfAwardHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfAwardHistVO", pfAwardHistVO);
			return "pf/pfAwardHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfAwardHistVO.setRegId(loginVO.getUserId());
		pfAwardHistVO.setUpdId(loginVO.getUserId());

		pfAwardHistService.registPfAwardHist(pfAwardHistVO);
		status.setComplete();
		return "forward:/pf/pfAwardHist/list.do";
	}

	/**
	 * 시상 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfAwardHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardHist/detail.do")
	public String updatePfAwardHistView(@RequestParam("sel_awardNo") String awardNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfAwardHistVO vo = new PfAwardHistVO();
		vo.setAwardNo(awardNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 pfAwardHistVO
		model.addAttribute(retrievePfAwardHist(vo, searchVO));
		return "pf/pfAwardHist/form";
	}

	/**
	 * 시상 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfAwardHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfAwardHistVO retrievePfAwardHist(PfAwardHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfAwardHistService.retrievePfAwardHist(vo);
	}

	/**
	 * 시상 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardHist/modify.do")
	public String updatePfAwardHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfAwardHistVO pfAwardHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfAwardHistVO", pfAwardHistVO);
			return "pf/pfAwardHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfAwardHistVO.setUpdId(loginVO.getUserId());

		pfAwardHistService.modifyPfAwardHist(pfAwardHistVO);
		status.setComplete();
		return "forward:/pf/pfAwardHist/list.do";
	}

	/**
	 * 시상 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardHist/remove.do")
	public String deletePfAwardHist(PfAwardHistVO pfAwardHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfAwardHist : " + pfAwardHistVO.getAwardNo());
		pfAwardHistService.removePfAwardHist(pfAwardHistVO);
		status.setComplete();
		return "forward:/pf/pfAwardHist/list.do";
	}

}
