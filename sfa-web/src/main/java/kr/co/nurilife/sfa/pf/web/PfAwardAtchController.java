package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfAwardAtchService;
import kr.co.nurilife.sfa.pf.service.PfAwardAtchVO;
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
 * @Class Name : PfAwardAtchController.java
 * @Description : 시상 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     서준호         최초생성
 * @ 2017.01.26     윤태식         CSR-2017-0670 검색조건 기본값 변경
 * @ 2019.12.27     박지영         CSR-2019-0079 권한 체크 추가
 * @ 2020.12.25     임재현         CSR-2020-0155 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfAwardAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardAtchController.class);

	/** PfAwardAtchService */
	@Resource(name = "pfAwardAtchService")
	private PfAwardAtchService pfAwardAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 시상 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfAwardAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfAwardAtch/list.do")
	public String retrievePfAwardAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfAwardAtchService.retrievePfAwardAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfAwardAtchService.retrievePfAwardAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfAwardAtch/list";
	}

	/**
	 * 시상 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfAwardAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardAtch/form.do")
	public String addPfAwardAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfAwardAtchVO", new PfAwardAtchVO());
		return "pf/pfAwardAtch/form";
	}

	/**
	 * 시상 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfAwardAtch/regist.do", method = RequestMethod.POST)
	public String addPfAwardAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfAwardAtchVO pfAwardAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfAwardAtchVO", pfAwardAtchVO);
			return "pf/pfAwardAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfAwardAtchVO.setRegId(loginVO.getUserId());
		pfAwardAtchVO.setUpdId(loginVO.getUserId());

		pfAwardAtchService.registPfAwardAtch(pfAwardAtchVO);
		status.setComplete();
		return "forward:/pf/pfAwardAtch/list.do";
	}

	/**
	 * 시상 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfAwardAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardAtch/detail.do")
	public String updatePfAwardAtchView(@RequestParam("sel_awardNo") String awardNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfAwardAtchVO vo = new PfAwardAtchVO();
		vo.setAwardNo(awardNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 pfAwardAtchVO
		model.addAttribute(retrievePfAwardAtch(vo, searchVO));
		return "pf/pfAwardAtch/form";
	}

	/**
	 * 시상 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfAwardAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfAwardAtchVO retrievePfAwardAtch(PfAwardAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfAwardAtchService.retrievePfAwardAtch(vo);
	}

	/**
	 * 시상 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardAtch/modify.do")
	public String updatePfAwardAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfAwardAtchVO pfAwardAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfAwardAtchVO", pfAwardAtchVO);
			return "pf/pfAwardAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfAwardAtchVO.setUpdId(loginVO.getUserId());

		pfAwardAtchService.modifyPfAwardAtch(pfAwardAtchVO);
		status.setComplete();
		return "forward:/pf/pfAwardAtch/list.do";
	}

	/**
	 * 시상 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfAwardAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfAwardAtch/remove.do")
	public String deletePfAwardAtch(PfAwardAtchVO pfAwardAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfAwardAtch : " + pfAwardAtchVO.getAwardNo());
		pfAwardAtchService.removePfAwardAtch(pfAwardAtchVO);
		status.setComplete();
		return "forward:/pf/pfAwardAtch/list.do";
	}

}
