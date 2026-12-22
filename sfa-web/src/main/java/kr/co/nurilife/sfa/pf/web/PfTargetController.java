package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfTargetService;
import kr.co.nurilife.sfa.pf.service.PfTargetVO;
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
 * @Class Name : PfTargetController.java
 * @Description : 영업목표 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     권혁진         최초생성
 * @ 2016.07.11     박지영         CSR-2016-0857 페이징 오류 수정
 * @ 2023.06.10     박지영         CSR-2023-0597 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfTargetController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetController.class);

	/** PfTargetService */
	@Resource(name = "pfTargetService")
	private PfTargetService pfTargetService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 영업목표 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfTarget/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfTarget/list.do")
	public String retrievePfTargetList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfTargetService.retrievePfTargetList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfTargetService.retrievePfTargetListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfTarget/list";
	}

	/**
	 * 영업목표 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfTarget/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTarget/form.do")
	public String addPfTargetView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfTargetVO", new PfTargetVO());
		return "pf/pfTarget/form";
	}

	/**
	 * 영업목표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTarget/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfTarget/regist.do", method = RequestMethod.POST)
	public String addPfTarget(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfTargetVO pfTargetVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfTargetVO", pfTargetVO);
			return "pf/pfTarget/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfTargetVO.setRegId(loginVO.getUserId());
		pfTargetVO.setUpdId(loginVO.getUserId());

		pfTargetService.registPfTarget(pfTargetVO);
		status.setComplete();
		return "forward:/pf/pfTarget/list.do";
	}

	/**
	 * 영업목표 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfTarget/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTarget/detail.do")
	public String updatePfTargetView(@RequestParam("sel_targetNo") String targetNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfTargetVO vo = new PfTargetVO();
		vo.setTargetNo(targetNo);
		// 변수명은 CoC 에 따라 pfTargetVO
		model.addAttribute(retrievePfTarget(vo, searchVO));
		return "pf/pfTarget/form";
	}

	/**
	 * 영업목표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfTargetVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfTargetVO retrievePfTarget(PfTargetVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfTargetService.retrievePfTarget(vo);
	}

	/**
	 * 영업목표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTarget/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTarget/modify.do")
	public String updatePfTarget(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfTargetVO pfTargetVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfTargetVO", pfTargetVO);
			return "pf/pfTarget/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfTargetVO.setUpdId(loginVO.getUserId());

		pfTargetService.modifyPfTarget(pfTargetVO);
		status.setComplete();
		return "forward:/pf/pfTarget/list.do";
	}

	/**
	 * 영업목표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTarget/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTarget/remove.do")
	public String deletePfTarget(PfTargetVO pfTargetVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfTarget : " + pfTargetVO.getTargetNo());
		pfTargetService.removePfTarget(pfTargetVO);
		status.setComplete();
		return "forward:/pf/pfTarget/list.do";
	}

}
