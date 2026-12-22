package kr.co.nurilife.dws.dq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityResultAtchService;
import kr.co.nurilife.dws.dq.service.DqQualityResultAtchVO;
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
 * @Class Name : DqQualityResultAtchController.java
 * @Description : 품질점검결과 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     박지영         최초생성
 * @ 2021.05.20     신미경         CSR-2021-0794 정렬순서 변경
 * @ 2023.09.04     이정민         CSR-2023-0017 성능 개선(인덱스 힌트 추가)
 * @ 2024.03.21     박지영         CSR-2024-0754 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityResultAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultAtchController.class);

	/** DqQualityResultAtchService */
	@Resource(name = "dqQualityResultAtchService")
	private DqQualityResultAtchService dqQualityResultAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 품질점검결과 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dq/dqQualityResultAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityResultAtch/list.do")
	public String retrieveDqQualityResultAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dqQualityResultAtchService.retrieveDqQualityResultAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dqQualityResultAtchService.retrieveDqQualityResultAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dq/dqQualityResultAtch/list";
	}

	/**
	 * 품질점검결과 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityResultAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultAtch/form.do")
	public String addDqQualityResultAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dqQualityResultAtchVO", new DqQualityResultAtchVO());
		return "dq/dqQualityResultAtch/form";
	}

	/**
	 * 품질점검결과 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityResultAtch/regist.do", method = RequestMethod.POST)
	public String addDqQualityResultAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityResultAtchVO dqQualityResultAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityResultAtchVO", dqQualityResultAtchVO);
			return "dq/dqQualityResultAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityResultAtchVO.setRegId(loginVO.getUserId());
		dqQualityResultAtchVO.setUpdId(loginVO.getUserId());

		dqQualityResultAtchService.registDqQualityResultAtch(dqQualityResultAtchVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultAtch/list.do";
	}

	/**
	 * 품질점검결과 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityResultAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultAtch/detail.do")
	public String updateDqQualityResultAtchView(@RequestParam("sel_dqResultNo") String dqResultNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DqQualityResultAtchVO vo = new DqQualityResultAtchVO();
		vo.setDqResultNo(dqResultNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 dqQualityResultAtchVO
		model.addAttribute(retrieveDqQualityResultAtch(vo, searchVO));
		return "dq/dqQualityResultAtch/form";
	}

	/**
	 * 품질점검결과 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dqQualityResultAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public DqQualityResultAtchVO retrieveDqQualityResultAtch(DqQualityResultAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dqQualityResultAtchService.retrieveDqQualityResultAtch(vo);
	}

	/**
	 * 품질점검결과 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultAtch/modify.do")
	public String updateDqQualityResultAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityResultAtchVO dqQualityResultAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityResultAtchVO", dqQualityResultAtchVO);
			return "dq/dqQualityResultAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityResultAtchVO.setUpdId(loginVO.getUserId());

		dqQualityResultAtchService.modifyDqQualityResultAtch(dqQualityResultAtchVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultAtch/list.do";
	}

	/**
	 * 품질점검결과 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultAtch/remove.do")
	public String deleteDqQualityResultAtch(DqQualityResultAtchVO dqQualityResultAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DqQualityResultAtch : " + dqQualityResultAtchVO.getDqResultNo());
		dqQualityResultAtchService.removeDqQualityResultAtch(dqQualityResultAtchVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultAtch/list.do";
	}

}
