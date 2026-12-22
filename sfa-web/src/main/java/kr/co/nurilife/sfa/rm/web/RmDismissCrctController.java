package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmDismissCrctService;
import kr.co.nurilife.sfa.rm.service.RmDismissCrctVO;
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
 * @Class Name : RmDismissCrctController.java
 * @Description : 해촉 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     장혜린         최초생성
 * @ 2019.08.21     박지영         CSR-2019-0047 신규 상품 대응
 * @ 2021.05.14     이정민         CSR-2021-0008 금감원 지적사항 반영
 * @ 2021.10.21     강민호         CSR-2021-0804 성능 개선(인덱스 힌트 추가)
 * @ 2021.11.26     박지영         CSR-2021-0049 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmDismissCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmDismissCrctController.class);

	/** RmDismissCrctService */
	@Resource(name = "rmDismissCrctService")
	private RmDismissCrctService rmDismissCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해촉 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmDismissCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmDismissCrct/list.do")
	public String retrieveRmDismissCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmDismissCrctService.retrieveRmDismissCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmDismissCrctService.retrieveRmDismissCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmDismissCrct/list";
	}

	/**
	 * 해촉 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmDismissCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissCrct/form.do")
	public String addRmDismissCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmDismissCrctVO", new RmDismissCrctVO());
		return "rm/rmDismissCrct/form";
	}

	/**
	 * 해촉 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismissCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmDismissCrct/regist.do", method = RequestMethod.POST)
	public String addRmDismissCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmDismissCrctVO rmDismissCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmDismissCrctVO", rmDismissCrctVO);
			return "rm/rmDismissCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmDismissCrctVO.setRegId(loginVO.getUserId());
		rmDismissCrctVO.setUpdId(loginVO.getUserId());

		rmDismissCrctService.registRmDismissCrct(rmDismissCrctVO);
		status.setComplete();
		return "forward:/rm/rmDismissCrct/list.do";
	}

	/**
	 * 해촉 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmDismissCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissCrct/detail.do")
	public String updateRmDismissCrctView(@RequestParam("sel_dismissNo") String dismissNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmDismissCrctVO vo = new RmDismissCrctVO();
		vo.setDismissNo(dismissNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 rmDismissCrctVO
		model.addAttribute(retrieveRmDismissCrct(vo, searchVO));
		return "rm/rmDismissCrct/form";
	}

	/**
	 * 해촉 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmDismissCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmDismissCrctVO retrieveRmDismissCrct(RmDismissCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmDismissCrctService.retrieveRmDismissCrct(vo);
	}

	/**
	 * 해촉 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismissCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissCrct/modify.do")
	public String updateRmDismissCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmDismissCrctVO rmDismissCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmDismissCrctVO", rmDismissCrctVO);
			return "rm/rmDismissCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmDismissCrctVO.setUpdId(loginVO.getUserId());

		rmDismissCrctService.modifyRmDismissCrct(rmDismissCrctVO);
		status.setComplete();
		return "forward:/rm/rmDismissCrct/list.do";
	}

	/**
	 * 해촉 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismissCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissCrct/remove.do")
	public String deleteRmDismissCrct(RmDismissCrctVO rmDismissCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmDismissCrct : " + rmDismissCrctVO.getDismissNo());
		rmDismissCrctService.removeRmDismissCrct(rmDismissCrctVO);
		status.setComplete();
		return "forward:/rm/rmDismissCrct/list.do";
	}

}
