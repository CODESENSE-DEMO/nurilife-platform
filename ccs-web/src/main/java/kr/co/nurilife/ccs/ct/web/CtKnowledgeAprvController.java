package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeAprvService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeAprvVO;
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
 * @Class Name : CtKnowledgeAprvController.java
 * @Description : 지식정보 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     권혁진         최초생성
 * @ 2015.05.20     김성훈         CSR-2015-0059 불필요 로그 정리
 * @ 2015.07.21     권혁진         CSR-2015-0373 불필요 로그 정리
 * @ 2022.08.08     김성훈         CSR-2022-0219 페이징 오류 수정
 * @ 2022.12.25     오지은         CSR-2022-0112 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtKnowledgeAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeAprvController.class);

	/** CtKnowledgeAprvService */
	@Resource(name = "ctKnowledgeAprvService")
	private CtKnowledgeAprvService ctKnowledgeAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 지식정보 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctKnowledgeAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctKnowledgeAprvList.do")
	public String selectCtKnowledgeAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctKnowledgeAprvService.selectCtKnowledgeAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctKnowledgeAprvService.selectCtKnowledgeAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctKnowledgeAprvList";
	}

	/**
	 * 지식정보 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctKnowledgeAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtKnowledgeAprvView.do")
	public String addCtKnowledgeAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctKnowledgeAprvVO", new CtKnowledgeAprvVO());
		return "ct/ctKnowledgeAprvRegister";
	}

	/**
	 * 지식정보 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtKnowledgeAprv.do", method = RequestMethod.POST)
	public String addCtKnowledgeAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtKnowledgeAprvVO ctKnowledgeAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctKnowledgeAprvVO", ctKnowledgeAprvVO);
			return "ct/ctKnowledgeAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctKnowledgeAprvVO.setRegId(loginVO.getUserId());
		ctKnowledgeAprvVO.setUpdId(loginVO.getUserId());

		ctKnowledgeAprvService.insertCtKnowledgeAprv(ctKnowledgeAprvVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeAprvList.do";
	}

	/**
	 * 지식정보 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctKnowledgeAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtKnowledgeAprvView.do")
	public String updateCtKnowledgeAprvView(@RequestParam("sel_knowNo") String knowNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtKnowledgeAprvVO vo = new CtKnowledgeAprvVO();
		vo.setKnowNo(knowNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 ctKnowledgeAprvVO
		model.addAttribute(selectCtKnowledgeAprv(vo, searchVO));
		return "ct/ctKnowledgeAprvRegister";
	}

	/**
	 * 지식정보 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctKnowledgeAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtKnowledgeAprvVO selectCtKnowledgeAprv(CtKnowledgeAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctKnowledgeAprvService.selectCtKnowledgeAprv(vo);
	}

	/**
	 * 지식정보 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtKnowledgeAprv.do")
	public String updateCtKnowledgeAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtKnowledgeAprvVO ctKnowledgeAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctKnowledgeAprvVO", ctKnowledgeAprvVO);
			return "ct/ctKnowledgeAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctKnowledgeAprvVO.setUpdId(loginVO.getUserId());

		ctKnowledgeAprvService.updateCtKnowledgeAprv(ctKnowledgeAprvVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeAprvList.do";
	}

	/**
	 * 지식정보 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtKnowledgeAprv.do")
	public String deleteCtKnowledgeAprv(CtKnowledgeAprvVO ctKnowledgeAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtKnowledgeAprv : " + ctKnowledgeAprvVO.getKnowNo());
		ctKnowledgeAprvService.deleteCtKnowledgeAprv(ctKnowledgeAprvVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeAprvList.do";
	}

}
