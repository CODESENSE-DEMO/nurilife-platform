package kr.co.nurilife.nbs.sy.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.sy.service.SyLoginHistService;
import kr.co.nurilife.nbs.sy.service.SyLoginHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : SyLoginHistController.java
 * @Description : 접속이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.12     윤태식         최초생성
 * @ 2015.04.12     이정민         CSR-2015-0409 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2011.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SyLoginHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyLoginHistController.class);

	/** SyLoginHistService */
	@Resource(name = "syLoginHistService")
	private SyLoginHistService syLoginHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 접속이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sy/syLoginHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/syLoginHistList.do")
	public String selectSyLoginHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = syLoginHistService.selectSyLoginHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = syLoginHistService.selectSyLoginHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sy/syLoginHistList";
	}

	/**
	 * 접속이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syLoginHistRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyLoginHistView.do", method = RequestMethod.GET)
	public String addSyLoginHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("syLoginHistVO", new SyLoginHistVO());
		return "sy/syLoginHistRegister";
	}

	/**
	 * 접속이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syLoginHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyLoginHist.do", method = RequestMethod.POST)
	public String addSyLoginHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyLoginHistVO syLoginHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syLoginHistVO", syLoginHistVO);
			return "sy/syLoginHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syLoginHistVO.setRegId(loginVO.getUserId());
		syLoginHistVO.setUpdId(loginVO.getUserId());

		syLoginHistService.insertSyLoginHist(syLoginHistVO);
		status.setComplete();
		return "forward:/sy/syLoginHistList.do";
	}

	/**
	 * 접속이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syLoginHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyLoginHistView.do")
	public String updateSyLoginHistView(@RequestParam("sel_loginSn") String loginSn, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SyLoginHistVO vo = new SyLoginHistVO();
		vo.setLoginSn(loginSn);
		// 변수명은 CoC 에 따라 syLoginHistVO
		model.addAttribute(selectSyLoginHist(vo, searchVO));
		return "sy/syLoginHistRegister";
	}

	/**
	 * 접속이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyLoginHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("syLoginHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public SyLoginHistVO selectSyLoginHist(SyLoginHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return syLoginHistService.selectSyLoginHist(vo);
	}

	/**
	 * 접속이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syLoginHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyLoginHist.do")
	public String updateSyLoginHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyLoginHistVO syLoginHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syLoginHistVO", syLoginHistVO);
			return "sy/syLoginHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syLoginHistVO.setUpdId(loginVO.getUserId());

		syLoginHistService.updateSyLoginHist(syLoginHistVO);
		status.setComplete();
		return "forward:/sy/syLoginHistList.do";
	}

	/**
	 * 접속이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syLoginHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/deleteSyLoginHist.do")
	public String deleteSyLoginHist(SyLoginHistVO syLoginHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SyLoginHist : " + syLoginHistVO.getLoginSn());
		syLoginHistService.deleteSyLoginHist(syLoginHistVO);
		status.setComplete();
		return "forward:/sy/syLoginHistList.do";
	}

}
