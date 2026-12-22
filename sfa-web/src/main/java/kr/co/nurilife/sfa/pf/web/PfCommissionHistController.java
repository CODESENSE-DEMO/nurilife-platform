package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfCommissionHistService;
import kr.co.nurilife.sfa.pf.service.PfCommissionHistVO;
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
 * @Class Name : PfCommissionHistController.java
 * @Description : 모집수수료 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     권혁진         최초생성
 * @ 2017.12.25     조은비         CSR-2017-0127 운영 오류 수정
 * @ 2022.08.01     한승우         CSR-2022-0232 상품 개정 반영
 * @ 2024.02.06     서준호         CSR-2024-0394 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfCommissionHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionHistController.class);

	/** PfCommissionHistService */
	@Resource(name = "pfCommissionHistService")
	private PfCommissionHistService pfCommissionHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 모집수수료 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfCommissionHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfCommissionHist/list.do")
	public String retrievePfCommissionHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfCommissionHistService.retrievePfCommissionHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfCommissionHistService.retrievePfCommissionHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfCommissionHist/list";
	}

	/**
	 * 모집수수료 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfCommissionHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionHist/form.do")
	public String addPfCommissionHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfCommissionHistVO", new PfCommissionHistVO());
		return "pf/pfCommissionHist/form";
	}

	/**
	 * 모집수수료 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfCommissionHist/regist.do", method = RequestMethod.POST)
	public String addPfCommissionHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfCommissionHistVO pfCommissionHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfCommissionHistVO", pfCommissionHistVO);
			return "pf/pfCommissionHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfCommissionHistVO.setRegId(loginVO.getUserId());
		pfCommissionHistVO.setUpdId(loginVO.getUserId());

		pfCommissionHistService.registPfCommissionHist(pfCommissionHistVO);
		status.setComplete();
		return "forward:/pf/pfCommissionHist/list.do";
	}

	/**
	 * 모집수수료 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfCommissionHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionHist/detail.do")
	public String updatePfCommissionHistView(@RequestParam("sel_commNo") String commNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfCommissionHistVO vo = new PfCommissionHistVO();
		vo.setCommNo(commNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 pfCommissionHistVO
		model.addAttribute(retrievePfCommissionHist(vo, searchVO));
		return "pf/pfCommissionHist/form";
	}

	/**
	 * 모집수수료 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfCommissionHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfCommissionHistVO retrievePfCommissionHist(PfCommissionHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfCommissionHistService.retrievePfCommissionHist(vo);
	}

	/**
	 * 모집수수료 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionHist/modify.do")
	public String updatePfCommissionHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfCommissionHistVO pfCommissionHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfCommissionHistVO", pfCommissionHistVO);
			return "pf/pfCommissionHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfCommissionHistVO.setUpdId(loginVO.getUserId());

		pfCommissionHistService.modifyPfCommissionHist(pfCommissionHistVO);
		status.setComplete();
		return "forward:/pf/pfCommissionHist/list.do";
	}

	/**
	 * 모집수수료 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionHist/remove.do")
	public String deletePfCommissionHist(PfCommissionHistVO pfCommissionHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfCommissionHist : " + pfCommissionHistVO.getCommNo());
		pfCommissionHistService.removePfCommissionHist(pfCommissionHistVO);
		status.setComplete();
		return "forward:/pf/pfCommissionHist/list.do";
	}

}
