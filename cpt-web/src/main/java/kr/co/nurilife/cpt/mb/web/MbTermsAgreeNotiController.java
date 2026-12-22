package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeNotiService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeNotiVO;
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
 * @Class Name : MbTermsAgreeNotiController.java
 * @Description : 약관동의 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     권혁진         최초생성
 * @ 2020.12.12     조은비         CSR-2020-0837 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbTermsAgreeNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeNotiController.class);

	/** MbTermsAgreeNotiService */
	@Resource(name = "mbTermsAgreeNotiService")
	private MbTermsAgreeNotiService mbTermsAgreeNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 약관동의 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbTermsAgreeNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbTermsAgreeNoti/list.do")
	public String retrieveMbTermsAgreeNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbTermsAgreeNotiService.retrieveMbTermsAgreeNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbTermsAgreeNotiService.retrieveMbTermsAgreeNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbTermsAgreeNoti/list";
	}

	/**
	 * 약관동의 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbTermsAgreeNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeNoti/form.do")
	public String addMbTermsAgreeNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbTermsAgreeNotiVO", new MbTermsAgreeNotiVO());
		return "mb/mbTermsAgreeNoti/form";
	}

	/**
	 * 약관동의 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbTermsAgreeNoti/regist.do", method = RequestMethod.POST)
	public String addMbTermsAgreeNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbTermsAgreeNotiVO mbTermsAgreeNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbTermsAgreeNotiVO", mbTermsAgreeNotiVO);
			return "mb/mbTermsAgreeNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbTermsAgreeNotiVO.setRegId(loginVO.getUserId());
		mbTermsAgreeNotiVO.setUpdId(loginVO.getUserId());

		mbTermsAgreeNotiService.registMbTermsAgreeNoti(mbTermsAgreeNotiVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeNoti/list.do";
	}

	/**
	 * 약관동의 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbTermsAgreeNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeNoti/detail.do")
	public String updateMbTermsAgreeNotiView(@RequestParam("sel_agreeNo") String agreeNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbTermsAgreeNotiVO vo = new MbTermsAgreeNotiVO();
		vo.setAgreeNo(agreeNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 mbTermsAgreeNotiVO
		model.addAttribute(retrieveMbTermsAgreeNoti(vo, searchVO));
		return "mb/mbTermsAgreeNoti/form";
	}

	/**
	 * 약관동의 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbTermsAgreeNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbTermsAgreeNotiVO retrieveMbTermsAgreeNoti(MbTermsAgreeNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbTermsAgreeNotiService.retrieveMbTermsAgreeNoti(vo);
	}

	/**
	 * 약관동의 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeNoti/modify.do")
	public String updateMbTermsAgreeNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbTermsAgreeNotiVO mbTermsAgreeNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbTermsAgreeNotiVO", mbTermsAgreeNotiVO);
			return "mb/mbTermsAgreeNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbTermsAgreeNotiVO.setUpdId(loginVO.getUserId());

		mbTermsAgreeNotiService.modifyMbTermsAgreeNoti(mbTermsAgreeNotiVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeNoti/list.do";
	}

	/**
	 * 약관동의 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeNoti/remove.do")
	public String deleteMbTermsAgreeNoti(MbTermsAgreeNotiVO mbTermsAgreeNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbTermsAgreeNoti : " + mbTermsAgreeNotiVO.getAgreeNo());
		mbTermsAgreeNotiService.removeMbTermsAgreeNoti(mbTermsAgreeNotiVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeNoti/list.do";
	}

}
