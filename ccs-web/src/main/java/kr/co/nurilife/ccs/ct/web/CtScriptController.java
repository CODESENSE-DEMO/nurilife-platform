package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtScriptService;
import kr.co.nurilife.ccs.ct.service.CtScriptVO;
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
 * @Class Name : CtScriptController.java
 * @Description : 상담스크립트 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     권혁진         최초생성
 * @ 2015.01.21     김성훈         CSR-2015-0061 개인정보 마스킹 적용
 * @ 2018.01.06     서준호         CSR-2018-0374 조회조건 추가
 * @ 2019.08.15     서준호         CSR-2019-0576 권한 체크 추가
 * @ 2020.03.23     박지영         CSR-2020-0769 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtScriptController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtScriptController.class);

	/** CtScriptService */
	@Resource(name = "ctScriptService")
	private CtScriptService ctScriptService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담스크립트 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctScriptList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctScriptList.do")
	public String selectCtScriptList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctScriptService.selectCtScriptList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctScriptService.selectCtScriptListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctScriptList";
	}

	/**
	 * 상담스크립트 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctScriptRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtScriptView.do")
	public String addCtScriptView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctScriptVO", new CtScriptVO());
		return "ct/ctScriptRegister";
	}

	/**
	 * 상담스크립트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtScript.do", method = RequestMethod.POST)
	public String addCtScript(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtScriptVO ctScriptVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctScriptVO", ctScriptVO);
			return "ct/ctScriptRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctScriptVO.setRegId(loginVO.getUserId());
		ctScriptVO.setUpdId(loginVO.getUserId());

		ctScriptService.insertCtScript(ctScriptVO);
		status.setComplete();
		return "forward:/ct/ctScriptList.do";
	}

	/**
	 * 상담스크립트 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctScriptRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtScriptView.do")
	public String updateCtScriptView(@RequestParam("sel_scriptNo") String scriptNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtScriptVO vo = new CtScriptVO();
		vo.setScriptNo(scriptNo);
		// 변수명은 CoC 에 따라 ctScriptVO
		model.addAttribute(selectCtScript(vo, searchVO));
		return "ct/ctScriptRegister";
	}

	/**
	 * 상담스크립트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctScriptVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtScriptVO selectCtScript(CtScriptVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctScriptService.selectCtScript(vo);
	}

	/**
	 * 상담스크립트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtScript.do")
	public String updateCtScript(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtScriptVO ctScriptVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctScriptVO", ctScriptVO);
			return "ct/ctScriptRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctScriptVO.setUpdId(loginVO.getUserId());

		ctScriptService.updateCtScript(ctScriptVO);
		status.setComplete();
		return "forward:/ct/ctScriptList.do";
	}

	/**
	 * 상담스크립트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtScript.do")
	public String deleteCtScript(CtScriptVO ctScriptVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtScript : " + ctScriptVO.getScriptNo());
		ctScriptService.deleteCtScript(ctScriptVO);
		status.setComplete();
		return "forward:/ct/ctScriptList.do";
	}

}
