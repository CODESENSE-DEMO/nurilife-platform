package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtScriptHistService;
import kr.co.nurilife.ccs.ct.service.CtScriptHistVO;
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
 * @Class Name : CtScriptHistController.java
 * @Description : 상담스크립트 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     임재현         최초생성
 * @ 2018.07.09     강민호         CSR-2018-0476 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtScriptHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtScriptHistController.class);

	/** CtScriptHistService */
	@Resource(name = "ctScriptHistService")
	private CtScriptHistService ctScriptHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담스크립트 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctScriptHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctScriptHistList.do")
	public String selectCtScriptHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctScriptHistService.selectCtScriptHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctScriptHistService.selectCtScriptHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctScriptHistList";
	}

	/**
	 * 상담스크립트 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctScriptHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtScriptHistView.do")
	public String addCtScriptHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctScriptHistVO", new CtScriptHistVO());
		return "ct/ctScriptHistRegister";
	}

	/**
	 * 상담스크립트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtScriptHist.do", method = RequestMethod.POST)
	public String addCtScriptHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtScriptHistVO ctScriptHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctScriptHistVO", ctScriptHistVO);
			return "ct/ctScriptHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctScriptHistVO.setRegId(loginVO.getUserId());
		ctScriptHistVO.setUpdId(loginVO.getUserId());

		ctScriptHistService.insertCtScriptHist(ctScriptHistVO);
		status.setComplete();
		return "forward:/ct/ctScriptHistList.do";
	}

	/**
	 * 상담스크립트 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctScriptHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtScriptHistView.do")
	public String updateCtScriptHistView(@RequestParam("sel_scriptNo") String scriptNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtScriptHistVO vo = new CtScriptHistVO();
		vo.setScriptNo(scriptNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ctScriptHistVO
		model.addAttribute(selectCtScriptHist(vo, searchVO));
		return "ct/ctScriptHistRegister";
	}

	/**
	 * 상담스크립트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctScriptHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtScriptHistVO selectCtScriptHist(CtScriptHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctScriptHistService.selectCtScriptHist(vo);
	}

	/**
	 * 상담스크립트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtScriptHist.do")
	public String updateCtScriptHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtScriptHistVO ctScriptHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctScriptHistVO", ctScriptHistVO);
			return "ct/ctScriptHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctScriptHistVO.setUpdId(loginVO.getUserId());

		ctScriptHistService.updateCtScriptHist(ctScriptHistVO);
		status.setComplete();
		return "forward:/ct/ctScriptHistList.do";
	}

	/**
	 * 상담스크립트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtScriptHist.do")
	public String deleteCtScriptHist(CtScriptHistVO ctScriptHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtScriptHist : " + ctScriptHistVO.getScriptNo());
		ctScriptHistService.deleteCtScriptHist(ctScriptHistVO);
		status.setComplete();
		return "forward:/ct/ctScriptHistList.do";
	}

}
