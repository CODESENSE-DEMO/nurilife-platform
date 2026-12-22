package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfAwardNotiService;
import kr.co.nurilife.sfa.pf.service.PfAwardNotiVO;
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
 * @Class Name : PfAwardNotiController.java
 * @Description : 시상 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     장혜린         최초생성
 * @ 2018.06.01     권혁진         CSR-2018-0754 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfAwardNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardNotiController.class);

	/** PfAwardNotiService */
	@Resource(name = "pfAwardNotiService")
	private PfAwardNotiService pfAwardNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 시상 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfAwardNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfAwardNoti/list.do")
	public String retrievePfAwardNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfAwardNotiService.retrievePfAwardNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfAwardNotiService.retrievePfAwardNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfAwardNoti/list";
	}

	/**
	 * 시상 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfAwardNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardNoti/form.do")
	public String addPfAwardNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfAwardNotiVO", new PfAwardNotiVO());
		return "pf/pfAwardNoti/form";
	}

	/**
	 * 시상 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfAwardNoti/regist.do", method = RequestMethod.POST)
	public String addPfAwardNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfAwardNotiVO pfAwardNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfAwardNotiVO", pfAwardNotiVO);
			return "pf/pfAwardNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfAwardNotiVO.setRegId(loginVO.getUserId());
		pfAwardNotiVO.setUpdId(loginVO.getUserId());

		pfAwardNotiService.registPfAwardNoti(pfAwardNotiVO);
		status.setComplete();
		return "forward:/pf/pfAwardNoti/list.do";
	}

	/**
	 * 시상 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfAwardNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardNoti/detail.do")
	public String updatePfAwardNotiView(@RequestParam("sel_awardNo") String awardNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfAwardNotiVO vo = new PfAwardNotiVO();
		vo.setAwardNo(awardNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 pfAwardNotiVO
		model.addAttribute(retrievePfAwardNoti(vo, searchVO));
		return "pf/pfAwardNoti/form";
	}

	/**
	 * 시상 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfAwardNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfAwardNotiVO retrievePfAwardNoti(PfAwardNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfAwardNotiService.retrievePfAwardNoti(vo);
	}

	/**
	 * 시상 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardNoti/modify.do")
	public String updatePfAwardNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfAwardNotiVO pfAwardNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfAwardNotiVO", pfAwardNotiVO);
			return "pf/pfAwardNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfAwardNotiVO.setUpdId(loginVO.getUserId());

		pfAwardNotiService.modifyPfAwardNoti(pfAwardNotiVO);
		status.setComplete();
		return "forward:/pf/pfAwardNoti/list.do";
	}

	/**
	 * 시상 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardNoti/remove.do")
	public String deletePfAwardNoti(PfAwardNotiVO pfAwardNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfAwardNoti : " + pfAwardNotiVO.getAwardNo());
		pfAwardNotiService.removePfAwardNoti(pfAwardNotiVO);
		status.setComplete();
		return "forward:/pf/pfAwardNoti/list.do";
	}

}
