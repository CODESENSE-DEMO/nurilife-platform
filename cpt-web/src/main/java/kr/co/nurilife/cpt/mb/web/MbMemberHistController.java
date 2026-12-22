package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbMemberHistService;
import kr.co.nurilife.cpt.mb.service.MbMemberHistVO;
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
 * @Class Name : MbMemberHistController.java
 * @Description : 포털회원 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     신미경         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbMemberHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbMemberHistController.class);

	/** MbMemberHistService */
	@Resource(name = "mbMemberHistService")
	private MbMemberHistService mbMemberHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 포털회원 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbMemberHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbMemberHist/list.do")
	public String retrieveMbMemberHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbMemberHistService.retrieveMbMemberHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbMemberHistService.retrieveMbMemberHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbMemberHist/list";
	}

	/**
	 * 포털회원 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbMemberHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberHist/form.do")
	public String addMbMemberHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbMemberHistVO", new MbMemberHistVO());
		return "mb/mbMemberHist/form";
	}

	/**
	 * 포털회원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbMemberHist/regist.do", method = RequestMethod.POST)
	public String addMbMemberHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbMemberHistVO mbMemberHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbMemberHistVO", mbMemberHistVO);
			return "mb/mbMemberHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbMemberHistVO.setRegId(loginVO.getUserId());
		mbMemberHistVO.setUpdId(loginVO.getUserId());

		mbMemberHistService.registMbMemberHist(mbMemberHistVO);
		status.setComplete();
		return "forward:/mb/mbMemberHist/list.do";
	}

	/**
	 * 포털회원 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbMemberHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberHist/detail.do")
	public String updateMbMemberHistView(@RequestParam("sel_memberNo") String memberNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbMemberHistVO vo = new MbMemberHistVO();
		vo.setMemberNo(memberNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 mbMemberHistVO
		model.addAttribute(retrieveMbMemberHist(vo, searchVO));
		return "mb/mbMemberHist/form";
	}

	/**
	 * 포털회원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbMemberHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbMemberHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbMemberHistVO retrieveMbMemberHist(MbMemberHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbMemberHistService.retrieveMbMemberHist(vo);
	}

	/**
	 * 포털회원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberHist/modify.do")
	public String updateMbMemberHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbMemberHistVO mbMemberHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbMemberHistVO", mbMemberHistVO);
			return "mb/mbMemberHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbMemberHistVO.setUpdId(loginVO.getUserId());

		mbMemberHistService.modifyMbMemberHist(mbMemberHistVO);
		status.setComplete();
		return "forward:/mb/mbMemberHist/list.do";
	}

	/**
	 * 포털회원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberHist/remove.do")
	public String deleteMbMemberHist(MbMemberHistVO mbMemberHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbMemberHist : " + mbMemberHistVO.getMemberNo());
		mbMemberHistService.removeMbMemberHist(mbMemberHistVO);
		status.setComplete();
		return "forward:/mb/mbMemberHist/list.do";
	}

}
