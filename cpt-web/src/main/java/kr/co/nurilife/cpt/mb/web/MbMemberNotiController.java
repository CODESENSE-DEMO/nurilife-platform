package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbMemberNotiService;
import kr.co.nurilife.cpt.mb.service.MbMemberNotiVO;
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
 * @Class Name : MbMemberNotiController.java
 * @Description : 포털회원 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     오지은         최초생성
 * @ 2019.02.23     정수진         CSR-2019-0400 차세대 전환 대응
 * @ 2020.01.10     정수진         CSR-2020-0657 조회조건 추가
 * @ 2024.11.26     윤태식         CSR-2024-0704 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbMemberNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbMemberNotiController.class);

	/** MbMemberNotiService */
	@Resource(name = "mbMemberNotiService")
	private MbMemberNotiService mbMemberNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 포털회원 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbMemberNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbMemberNoti/list.do")
	public String retrieveMbMemberNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbMemberNotiService.retrieveMbMemberNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbMemberNotiService.retrieveMbMemberNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbMemberNoti/list";
	}

	/**
	 * 포털회원 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbMemberNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberNoti/form.do")
	public String addMbMemberNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbMemberNotiVO", new MbMemberNotiVO());
		return "mb/mbMemberNoti/form";
	}

	/**
	 * 포털회원 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbMemberNoti/regist.do", method = RequestMethod.POST)
	public String addMbMemberNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbMemberNotiVO mbMemberNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbMemberNotiVO", mbMemberNotiVO);
			return "mb/mbMemberNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbMemberNotiVO.setRegId(loginVO.getUserId());
		mbMemberNotiVO.setUpdId(loginVO.getUserId());

		mbMemberNotiService.registMbMemberNoti(mbMemberNotiVO);
		status.setComplete();
		return "forward:/mb/mbMemberNoti/list.do";
	}

	/**
	 * 포털회원 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbMemberNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberNoti/detail.do")
	public String updateMbMemberNotiView(@RequestParam("sel_memberNo") String memberNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbMemberNotiVO vo = new MbMemberNotiVO();
		vo.setMemberNo(memberNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 mbMemberNotiVO
		model.addAttribute(retrieveMbMemberNoti(vo, searchVO));
		return "mb/mbMemberNoti/form";
	}

	/**
	 * 포털회원 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbMemberNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbMemberNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbMemberNotiVO retrieveMbMemberNoti(MbMemberNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbMemberNotiService.retrieveMbMemberNoti(vo);
	}

	/**
	 * 포털회원 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberNoti/modify.do")
	public String updateMbMemberNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbMemberNotiVO mbMemberNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbMemberNotiVO", mbMemberNotiVO);
			return "mb/mbMemberNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbMemberNotiVO.setUpdId(loginVO.getUserId());

		mbMemberNotiService.modifyMbMemberNoti(mbMemberNotiVO);
		status.setComplete();
		return "forward:/mb/mbMemberNoti/list.do";
	}

	/**
	 * 포털회원 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberNoti/remove.do")
	public String deleteMbMemberNoti(MbMemberNotiVO mbMemberNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbMemberNoti : " + mbMemberNotiVO.getMemberNo());
		mbMemberNotiService.removeMbMemberNoti(mbMemberNotiVO);
		status.setComplete();
		return "forward:/mb/mbMemberNoti/list.do";
	}

}
