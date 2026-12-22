package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmEventHistService;
import kr.co.nurilife.sfa.cm.service.CmEventHistVO;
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
 * @Class Name : CmEventHistController.java
 * @Description : 고객이벤트 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     서준호         최초생성
 * @ 2018.07.28     정수진         CSR-2018-0295 예외처리 보완
 * @ 2018.12.28     서준호         CSR-2018-0127 개인정보 마스킹 적용
 * @ 2020.11.06     신미경         CSR-2020-0031 조회조건 추가
 * @ 2023.10.15     임재현         CSR-2023-0861 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmEventHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmEventHistController.class);

	/** CmEventHistService */
	@Resource(name = "cmEventHistService")
	private CmEventHistService cmEventHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객이벤트 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmEventHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmEventHist/list.do")
	public String retrieveCmEventHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmEventHistService.retrieveCmEventHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmEventHistService.retrieveCmEventHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmEventHist/list";
	}

	/**
	 * 고객이벤트 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmEventHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventHist/form.do")
	public String addCmEventHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmEventHistVO", new CmEventHistVO());
		return "cm/cmEventHist/form";
	}

	/**
	 * 고객이벤트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEventHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmEventHist/regist.do", method = RequestMethod.POST)
	public String addCmEventHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmEventHistVO cmEventHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmEventHistVO", cmEventHistVO);
			return "cm/cmEventHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmEventHistVO.setRegId(loginVO.getUserId());
		cmEventHistVO.setUpdId(loginVO.getUserId());

		cmEventHistService.registCmEventHist(cmEventHistVO);
		status.setComplete();
		return "forward:/cm/cmEventHist/list.do";
	}

	/**
	 * 고객이벤트 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmEventHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventHist/detail.do")
	public String updateCmEventHistView(@RequestParam("sel_eventNo") String eventNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmEventHistVO vo = new CmEventHistVO();
		vo.setEventNo(eventNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 cmEventHistVO
		model.addAttribute(retrieveCmEventHist(vo, searchVO));
		return "cm/cmEventHist/form";
	}

	/**
	 * 고객이벤트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmEventHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmEventHistVO retrieveCmEventHist(CmEventHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmEventHistService.retrieveCmEventHist(vo);
	}

	/**
	 * 고객이벤트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEventHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventHist/modify.do")
	public String updateCmEventHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmEventHistVO cmEventHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmEventHistVO", cmEventHistVO);
			return "cm/cmEventHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmEventHistVO.setUpdId(loginVO.getUserId());

		cmEventHistService.modifyCmEventHist(cmEventHistVO);
		status.setComplete();
		return "forward:/cm/cmEventHist/list.do";
	}

	/**
	 * 고객이벤트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEventHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventHist/remove.do")
	public String deleteCmEventHist(CmEventHistVO cmEventHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmEventHist : " + cmEventHistVO.getEventNo());
		cmEventHistService.removeCmEventHist(cmEventHistVO);
		status.setComplete();
		return "forward:/cm/cmEventHist/list.do";
	}

}
