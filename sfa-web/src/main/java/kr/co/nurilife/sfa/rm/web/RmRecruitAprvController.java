package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmRecruitAprvService;
import kr.co.nurilife.sfa.rm.service.RmRecruitAprvVO;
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
 * @Class Name : RmRecruitAprvController.java
 * @Description : 위촉 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     황보람         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmRecruitAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitAprvController.class);

	/** RmRecruitAprvService */
	@Resource(name = "rmRecruitAprvService")
	private RmRecruitAprvService rmRecruitAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 위촉 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmRecruitAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmRecruitAprv/list.do")
	public String retrieveRmRecruitAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmRecruitAprvService.retrieveRmRecruitAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmRecruitAprvService.retrieveRmRecruitAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmRecruitAprv/list";
	}

	/**
	 * 위촉 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmRecruitAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitAprv/form.do")
	public String addRmRecruitAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmRecruitAprvVO", new RmRecruitAprvVO());
		return "rm/rmRecruitAprv/form";
	}

	/**
	 * 위촉 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmRecruitAprv/regist.do", method = RequestMethod.POST)
	public String addRmRecruitAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmRecruitAprvVO rmRecruitAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmRecruitAprvVO", rmRecruitAprvVO);
			return "rm/rmRecruitAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmRecruitAprvVO.setRegId(loginVO.getUserId());
		rmRecruitAprvVO.setUpdId(loginVO.getUserId());

		rmRecruitAprvService.registRmRecruitAprv(rmRecruitAprvVO);
		status.setComplete();
		return "forward:/rm/rmRecruitAprv/list.do";
	}

	/**
	 * 위촉 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmRecruitAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitAprv/detail.do")
	public String updateRmRecruitAprvView(@RequestParam("sel_recruitNo") String recruitNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmRecruitAprvVO vo = new RmRecruitAprvVO();
		vo.setRecruitNo(recruitNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 rmRecruitAprvVO
		model.addAttribute(retrieveRmRecruitAprv(vo, searchVO));
		return "rm/rmRecruitAprv/form";
	}

	/**
	 * 위촉 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmRecruitAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmRecruitAprvVO retrieveRmRecruitAprv(RmRecruitAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmRecruitAprvService.retrieveRmRecruitAprv(vo);
	}

	/**
	 * 위촉 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitAprv/modify.do")
	public String updateRmRecruitAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmRecruitAprvVO rmRecruitAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmRecruitAprvVO", rmRecruitAprvVO);
			return "rm/rmRecruitAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmRecruitAprvVO.setUpdId(loginVO.getUserId());

		rmRecruitAprvService.modifyRmRecruitAprv(rmRecruitAprvVO);
		status.setComplete();
		return "forward:/rm/rmRecruitAprv/list.do";
	}

	/**
	 * 위촉 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitAprv/remove.do")
	public String deleteRmRecruitAprv(RmRecruitAprvVO rmRecruitAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmRecruitAprv : " + rmRecruitAprvVO.getRecruitNo());
		rmRecruitAprvService.removeRmRecruitAprv(rmRecruitAprvVO);
		status.setComplete();
		return "forward:/rm/rmRecruitAprv/list.do";
	}

}
