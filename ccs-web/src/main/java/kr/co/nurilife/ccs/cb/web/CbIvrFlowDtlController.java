package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowDtlService;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowDtlVO;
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
 * @Class Name : CbIvrFlowDtlController.java
 * @Description : ARS시나리오 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     정수진         최초생성
 * @ 2014.02.03     황보람         CSR-2014-0327 페이징 오류 수정
 * @ 2016.02.21     최동욱         CSR-2016-0698 개인정보 마스킹 적용
 * @ 2019.05.11     황보람         CSR-2019-0479 권한 체크 추가
 * @ 2021.07.22     이정민         CSR-2021-0219 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbIvrFlowDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbIvrFlowDtlController.class);

	/** CbIvrFlowDtlService */
	@Resource(name = "cbIvrFlowDtlService")
	private CbIvrFlowDtlService cbIvrFlowDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * ARS시나리오 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbIvrFlowDtlList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbIvrFlowDtlList.do")
	public String selectCbIvrFlowDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbIvrFlowDtlService.selectCbIvrFlowDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbIvrFlowDtlService.selectCbIvrFlowDtlListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbIvrFlowDtlList";
	}

	/**
	 * ARS시나리오 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbIvrFlowDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbIvrFlowDtlView.do")
	public String addCbIvrFlowDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbIvrFlowDtlVO", new CbIvrFlowDtlVO());
		return "cb/cbIvrFlowDtlRegister";
	}

	/**
	 * ARS시나리오 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbIvrFlowDtl.do", method = RequestMethod.POST)
	public String addCbIvrFlowDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbIvrFlowDtlVO cbIvrFlowDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbIvrFlowDtlVO", cbIvrFlowDtlVO);
			return "cb/cbIvrFlowDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbIvrFlowDtlVO.setRegId(loginVO.getUserId());
		cbIvrFlowDtlVO.setUpdId(loginVO.getUserId());

		cbIvrFlowDtlService.insertCbIvrFlowDtl(cbIvrFlowDtlVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowDtlList.do";
	}

	/**
	 * ARS시나리오 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbIvrFlowDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbIvrFlowDtlView.do")
	public String updateCbIvrFlowDtlView(@RequestParam("sel_ivrFlowNo") String ivrFlowNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbIvrFlowDtlVO vo = new CbIvrFlowDtlVO();
		vo.setIvrFlowNo(ivrFlowNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 cbIvrFlowDtlVO
		model.addAttribute(selectCbIvrFlowDtl(vo, searchVO));
		return "cb/cbIvrFlowDtlRegister";
	}

	/**
	 * ARS시나리오 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbIvrFlowDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbIvrFlowDtlVO selectCbIvrFlowDtl(CbIvrFlowDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbIvrFlowDtlService.selectCbIvrFlowDtl(vo);
	}

	/**
	 * ARS시나리오 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbIvrFlowDtl.do")
	public String updateCbIvrFlowDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbIvrFlowDtlVO cbIvrFlowDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbIvrFlowDtlVO", cbIvrFlowDtlVO);
			return "cb/cbIvrFlowDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbIvrFlowDtlVO.setUpdId(loginVO.getUserId());

		cbIvrFlowDtlService.updateCbIvrFlowDtl(cbIvrFlowDtlVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowDtlList.do";
	}

	/**
	 * ARS시나리오 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbIvrFlowDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbIvrFlowDtl.do")
	public String deleteCbIvrFlowDtl(CbIvrFlowDtlVO cbIvrFlowDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbIvrFlowDtl : " + cbIvrFlowDtlVO.getIvrFlowNo());
		cbIvrFlowDtlService.deleteCbIvrFlowDtl(cbIvrFlowDtlVO);
		status.setComplete();
		return "forward:/cb/cbIvrFlowDtlList.do";
	}

}
