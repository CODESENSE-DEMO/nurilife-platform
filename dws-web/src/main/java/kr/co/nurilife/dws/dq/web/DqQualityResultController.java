package kr.co.nurilife.dws.dq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityResultService;
import kr.co.nurilife.dws.dq.service.DqQualityResultVO;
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
 * @Class Name : DqQualityResultController.java
 * @Description : 품질점검결과 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     김성훈         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityResultController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultController.class);

	/** DqQualityResultService */
	@Resource(name = "dqQualityResultService")
	private DqQualityResultService dqQualityResultService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 품질점검결과 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dq/dqQualityResult/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityResult/list.do")
	public String retrieveDqQualityResultList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dqQualityResultService.retrieveDqQualityResultList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dqQualityResultService.retrieveDqQualityResultListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dq/dqQualityResult/list";
	}

	/**
	 * 품질점검결과 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityResult/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResult/form.do")
	public String addDqQualityResultView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dqQualityResultVO", new DqQualityResultVO());
		return "dq/dqQualityResult/form";
	}

	/**
	 * 품질점검결과을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResult/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityResult/regist.do", method = RequestMethod.POST)
	public String addDqQualityResult(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityResultVO dqQualityResultVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityResultVO", dqQualityResultVO);
			return "dq/dqQualityResult/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityResultVO.setRegId(loginVO.getUserId());
		dqQualityResultVO.setUpdId(loginVO.getUserId());

		dqQualityResultService.registDqQualityResult(dqQualityResultVO);
		status.setComplete();
		return "forward:/dq/dqQualityResult/list.do";
	}

	/**
	 * 품질점검결과 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityResult/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResult/detail.do")
	public String updateDqQualityResultView(@RequestParam("sel_dqResultNo") String dqResultNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DqQualityResultVO vo = new DqQualityResultVO();
		vo.setDqResultNo(dqResultNo);
		// 변수명은 CoC 에 따라 dqQualityResultVO
		model.addAttribute(retrieveDqQualityResult(vo, searchVO));
		return "dq/dqQualityResult/form";
	}

	/**
	 * 품질점검결과을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dqQualityResultVO") - 조회한 정보
	 * @exception Exception
	 */
	public DqQualityResultVO retrieveDqQualityResult(DqQualityResultVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dqQualityResultService.retrieveDqQualityResult(vo);
	}

	/**
	 * 품질점검결과을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResult/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResult/modify.do")
	public String updateDqQualityResult(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityResultVO dqQualityResultVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityResultVO", dqQualityResultVO);
			return "dq/dqQualityResult/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityResultVO.setUpdId(loginVO.getUserId());

		dqQualityResultService.modifyDqQualityResult(dqQualityResultVO);
		status.setComplete();
		return "forward:/dq/dqQualityResult/list.do";
	}

	/**
	 * 품질점검결과을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResult/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResult/remove.do")
	public String deleteDqQualityResult(DqQualityResultVO dqQualityResultVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DqQualityResult : " + dqQualityResultVO.getDqResultNo());
		dqQualityResultService.removeDqQualityResult(dqQualityResultVO);
		status.setComplete();
		return "forward:/dq/dqQualityResult/list.do";
	}

}
