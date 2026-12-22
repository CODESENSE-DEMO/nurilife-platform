package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmRecruitHistService;
import kr.co.nurilife.sfa.rm.service.RmRecruitHistVO;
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
 * @Class Name : RmRecruitHistController.java
 * @Description : 위촉 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     서준호         최초생성
 * @ 2017.05.17     강민호         CSR-2017-0844 상품 개정 반영
 * @ 2021.07.24     윤태식         CSR-2021-0574 신규 상품 대응
 * @ 2024.09.19     김성훈         CSR-2024-0628 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmRecruitHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitHistController.class);

	/** RmRecruitHistService */
	@Resource(name = "rmRecruitHistService")
	private RmRecruitHistService rmRecruitHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 위촉 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmRecruitHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmRecruitHist/list.do")
	public String retrieveRmRecruitHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmRecruitHistService.retrieveRmRecruitHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmRecruitHistService.retrieveRmRecruitHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmRecruitHist/list";
	}

	/**
	 * 위촉 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmRecruitHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitHist/form.do")
	public String addRmRecruitHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmRecruitHistVO", new RmRecruitHistVO());
		return "rm/rmRecruitHist/form";
	}

	/**
	 * 위촉 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmRecruitHist/regist.do", method = RequestMethod.POST)
	public String addRmRecruitHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmRecruitHistVO rmRecruitHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmRecruitHistVO", rmRecruitHistVO);
			return "rm/rmRecruitHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmRecruitHistVO.setRegId(loginVO.getUserId());
		rmRecruitHistVO.setUpdId(loginVO.getUserId());

		rmRecruitHistService.registRmRecruitHist(rmRecruitHistVO);
		status.setComplete();
		return "forward:/rm/rmRecruitHist/list.do";
	}

	/**
	 * 위촉 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmRecruitHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitHist/detail.do")
	public String updateRmRecruitHistView(@RequestParam("sel_recruitNo") String recruitNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmRecruitHistVO vo = new RmRecruitHistVO();
		vo.setRecruitNo(recruitNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rmRecruitHistVO
		model.addAttribute(retrieveRmRecruitHist(vo, searchVO));
		return "rm/rmRecruitHist/form";
	}

	/**
	 * 위촉 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmRecruitHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmRecruitHistVO retrieveRmRecruitHist(RmRecruitHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmRecruitHistService.retrieveRmRecruitHist(vo);
	}

	/**
	 * 위촉 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitHist/modify.do")
	public String updateRmRecruitHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmRecruitHistVO rmRecruitHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmRecruitHistVO", rmRecruitHistVO);
			return "rm/rmRecruitHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmRecruitHistVO.setUpdId(loginVO.getUserId());

		rmRecruitHistService.modifyRmRecruitHist(rmRecruitHistVO);
		status.setComplete();
		return "forward:/rm/rmRecruitHist/list.do";
	}

	/**
	 * 위촉 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitHist/remove.do")
	public String deleteRmRecruitHist(RmRecruitHistVO rmRecruitHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmRecruitHist : " + rmRecruitHistVO.getRecruitNo());
		rmRecruitHistService.removeRmRecruitHist(rmRecruitHistVO);
		status.setComplete();
		return "forward:/rm/rmRecruitHist/list.do";
	}

}
