package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfCommissionDtlService;
import kr.co.nurilife.sfa.pf.service.PfCommissionDtlVO;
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
 * @Class Name : PfCommissionDtlController.java
 * @Description : 모집수수료 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     장혜린         최초생성
 * @ 2016.09.23     박지영         CSR-2016-0188 금감원 지적사항 반영
 * @ 2020.02.16     김성훈         CSR-2020-0895 컬럼 추가에 따른 수정
 * @ 2024.04.10     강민호         CSR-2024-0892 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfCommissionDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionDtlController.class);

	/** PfCommissionDtlService */
	@Resource(name = "pfCommissionDtlService")
	private PfCommissionDtlService pfCommissionDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 모집수수료 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfCommissionDtl/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfCommissionDtl/list.do")
	public String retrievePfCommissionDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfCommissionDtlService.retrievePfCommissionDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfCommissionDtlService.retrievePfCommissionDtlListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfCommissionDtl/list";
	}

	/**
	 * 모집수수료 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfCommissionDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionDtl/form.do")
	public String addPfCommissionDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfCommissionDtlVO", new PfCommissionDtlVO());
		return "pf/pfCommissionDtl/form";
	}

	/**
	 * 모집수수료 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfCommissionDtl/regist.do", method = RequestMethod.POST)
	public String addPfCommissionDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfCommissionDtlVO pfCommissionDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfCommissionDtlVO", pfCommissionDtlVO);
			return "pf/pfCommissionDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfCommissionDtlVO.setRegId(loginVO.getUserId());
		pfCommissionDtlVO.setUpdId(loginVO.getUserId());

		pfCommissionDtlService.registPfCommissionDtl(pfCommissionDtlVO);
		status.setComplete();
		return "forward:/pf/pfCommissionDtl/list.do";
	}

	/**
	 * 모집수수료 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfCommissionDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionDtl/detail.do")
	public String updatePfCommissionDtlView(@RequestParam("sel_commNo") String commNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfCommissionDtlVO vo = new PfCommissionDtlVO();
		vo.setCommNo(commNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 pfCommissionDtlVO
		model.addAttribute(retrievePfCommissionDtl(vo, searchVO));
		return "pf/pfCommissionDtl/form";
	}

	/**
	 * 모집수수료 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfCommissionDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfCommissionDtlVO retrievePfCommissionDtl(PfCommissionDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfCommissionDtlService.retrievePfCommissionDtl(vo);
	}

	/**
	 * 모집수수료 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionDtl/modify.do")
	public String updatePfCommissionDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfCommissionDtlVO pfCommissionDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfCommissionDtlVO", pfCommissionDtlVO);
			return "pf/pfCommissionDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfCommissionDtlVO.setUpdId(loginVO.getUserId());

		pfCommissionDtlService.modifyPfCommissionDtl(pfCommissionDtlVO);
		status.setComplete();
		return "forward:/pf/pfCommissionDtl/list.do";
	}

	/**
	 * 모집수수료 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionDtl/remove.do")
	public String deletePfCommissionDtl(PfCommissionDtlVO pfCommissionDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfCommissionDtl : " + pfCommissionDtlVO.getCommNo());
		pfCommissionDtlService.removePfCommissionDtl(pfCommissionDtlVO);
		status.setComplete();
		return "forward:/pf/pfCommissionDtl/list.do";
	}

}
