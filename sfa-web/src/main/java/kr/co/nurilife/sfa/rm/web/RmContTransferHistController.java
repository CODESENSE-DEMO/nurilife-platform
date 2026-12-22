package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmContTransferHistService;
import kr.co.nurilife.sfa.rm.service.RmContTransferHistVO;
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
 * @Class Name : RmContTransferHistController.java
 * @Description : 계약이관 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     이정민         최초생성
 * @ 2017.08.18     이정민         CSR-2017-0553 불필요 로그 정리
 * @ 2017.10.05     한승우         CSR-2017-0146 개인정보 마스킹 적용
 * @ 2022.04.14     장혜린         CSR-2022-0622 차세대 전환 대응
 * @ 2024.08.21     한승우         CSR-2024-0589 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmContTransferHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferHistController.class);

	/** RmContTransferHistService */
	@Resource(name = "rmContTransferHistService")
	private RmContTransferHistService rmContTransferHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약이관 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmContTransferHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmContTransferHist/list.do")
	public String retrieveRmContTransferHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmContTransferHistService.retrieveRmContTransferHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmContTransferHistService.retrieveRmContTransferHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmContTransferHist/list";
	}

	/**
	 * 계약이관 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmContTransferHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferHist/form.do")
	public String addRmContTransferHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmContTransferHistVO", new RmContTransferHistVO());
		return "rm/rmContTransferHist/form";
	}

	/**
	 * 계약이관 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmContTransferHist/regist.do", method = RequestMethod.POST)
	public String addRmContTransferHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmContTransferHistVO rmContTransferHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmContTransferHistVO", rmContTransferHistVO);
			return "rm/rmContTransferHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmContTransferHistVO.setRegId(loginVO.getUserId());
		rmContTransferHistVO.setUpdId(loginVO.getUserId());

		rmContTransferHistService.registRmContTransferHist(rmContTransferHistVO);
		status.setComplete();
		return "forward:/rm/rmContTransferHist/list.do";
	}

	/**
	 * 계약이관 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmContTransferHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferHist/detail.do")
	public String updateRmContTransferHistView(@RequestParam("sel_contTransferNo") String contTransferNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmContTransferHistVO vo = new RmContTransferHistVO();
		vo.setContTransferNo(contTransferNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rmContTransferHistVO
		model.addAttribute(retrieveRmContTransferHist(vo, searchVO));
		return "rm/rmContTransferHist/form";
	}

	/**
	 * 계약이관 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmContTransferHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmContTransferHistVO retrieveRmContTransferHist(RmContTransferHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmContTransferHistService.retrieveRmContTransferHist(vo);
	}

	/**
	 * 계약이관 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferHist/modify.do")
	public String updateRmContTransferHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmContTransferHistVO rmContTransferHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmContTransferHistVO", rmContTransferHistVO);
			return "rm/rmContTransferHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmContTransferHistVO.setUpdId(loginVO.getUserId());

		rmContTransferHistService.modifyRmContTransferHist(rmContTransferHistVO);
		status.setComplete();
		return "forward:/rm/rmContTransferHist/list.do";
	}

	/**
	 * 계약이관 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferHist/remove.do")
	public String deleteRmContTransferHist(RmContTransferHistVO rmContTransferHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmContTransferHist : " + rmContTransferHistVO.getContTransferNo());
		rmContTransferHistService.removeRmContTransferHist(rmContTransferHistVO);
		status.setComplete();
		return "forward:/rm/rmContTransferHist/list.do";
	}

}
