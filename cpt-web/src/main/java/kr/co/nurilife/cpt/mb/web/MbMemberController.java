package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbMemberService;
import kr.co.nurilife.cpt.mb.service.MbMemberVO;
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
 * @Class Name : MbMemberController.java
 * @Description : 포털회원 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     권혁진         최초생성
 * @ 2020.03.16     이정민         CSR-2020-0295 성능 개선(인덱스 힌트 추가)
 * @ 2020.12.24     황보람         CSR-2020-0762 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbMemberController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbMemberController.class);

	/** MbMemberService */
	@Resource(name = "mbMemberService")
	private MbMemberService mbMemberService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 포털회원 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbMember/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbMember/list.do")
	public String retrieveMbMemberList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbMemberService.retrieveMbMemberList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbMemberService.retrieveMbMemberListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbMember/list";
	}

	/**
	 * 포털회원 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbMember/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMember/form.do")
	public String addMbMemberView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbMemberVO", new MbMemberVO());
		return "mb/mbMember/form";
	}

	/**
	 * 포털회원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMember/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbMember/regist.do", method = RequestMethod.POST)
	public String addMbMember(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbMemberVO mbMemberVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbMemberVO", mbMemberVO);
			return "mb/mbMember/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbMemberVO.setRegId(loginVO.getUserId());
		mbMemberVO.setUpdId(loginVO.getUserId());

		mbMemberService.registMbMember(mbMemberVO);
		status.setComplete();
		return "forward:/mb/mbMember/list.do";
	}

	/**
	 * 포털회원 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbMember/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMember/detail.do")
	public String updateMbMemberView(@RequestParam("sel_memberNo") String memberNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbMemberVO vo = new MbMemberVO();
		vo.setMemberNo(memberNo);
		// 변수명은 CoC 에 따라 mbMemberVO
		model.addAttribute(retrieveMbMember(vo, searchVO));
		return "mb/mbMember/form";
	}

	/**
	 * 포털회원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbMemberVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbMemberVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbMemberVO retrieveMbMember(MbMemberVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbMemberService.retrieveMbMember(vo);
	}

	/**
	 * 포털회원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMember/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMember/modify.do")
	public String updateMbMember(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbMemberVO mbMemberVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbMemberVO", mbMemberVO);
			return "mb/mbMember/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbMemberVO.setUpdId(loginVO.getUserId());

		mbMemberService.modifyMbMember(mbMemberVO);
		status.setComplete();
		return "forward:/mb/mbMember/list.do";
	}

	/**
	 * 포털회원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMember/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMember/remove.do")
	public String deleteMbMember(MbMemberVO mbMemberVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbMember : " + mbMemberVO.getMemberNo());
		mbMemberService.removeMbMember(mbMemberVO);
		status.setComplete();
		return "forward:/mb/mbMember/list.do";
	}

}
