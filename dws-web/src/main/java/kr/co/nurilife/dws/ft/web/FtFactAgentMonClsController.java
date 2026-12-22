package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactAgentMonClsService;
import kr.co.nurilife.dws.ft.service.FtFactAgentMonClsVO;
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
 * @Class Name : FtFactAgentMonClsController.java
 * @Description : 설계사실적팩트 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     임재현         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactAgentMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactAgentMonClsController.class);

	/** FtFactAgentMonClsService */
	@Resource(name = "ftFactAgentMonClsService")
	private FtFactAgentMonClsService ftFactAgentMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 설계사실적팩트 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactAgentMonCls/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactAgentMonCls/list.do")
	public String retrieveFtFactAgentMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactAgentMonClsService.retrieveFtFactAgentMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactAgentMonClsService.retrieveFtFactAgentMonClsListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactAgentMonCls/list";
	}

	/**
	 * 설계사실적팩트 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactAgentMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentMonCls/form.do")
	public String addFtFactAgentMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactAgentMonClsVO", new FtFactAgentMonClsVO());
		return "ft/ftFactAgentMonCls/form";
	}

	/**
	 * 설계사실적팩트 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactAgentMonCls/regist.do", method = RequestMethod.POST)
	public String addFtFactAgentMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactAgentMonClsVO ftFactAgentMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactAgentMonClsVO", ftFactAgentMonClsVO);
			return "ft/ftFactAgentMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactAgentMonClsVO.setRegId(loginVO.getUserId());
		ftFactAgentMonClsVO.setUpdId(loginVO.getUserId());

		ftFactAgentMonClsService.registFtFactAgentMonCls(ftFactAgentMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentMonCls/list.do";
	}

	/**
	 * 설계사실적팩트 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactAgentMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentMonCls/detail.do")
	public String updateFtFactAgentMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactAgentMonClsVO vo = new FtFactAgentMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 ftFactAgentMonClsVO
		model.addAttribute(retrieveFtFactAgentMonCls(vo, searchVO));
		return "ft/ftFactAgentMonCls/form";
	}

	/**
	 * 설계사실적팩트 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactAgentMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactAgentMonClsVO retrieveFtFactAgentMonCls(FtFactAgentMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactAgentMonClsService.retrieveFtFactAgentMonCls(vo);
	}

	/**
	 * 설계사실적팩트 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentMonCls/modify.do")
	public String updateFtFactAgentMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactAgentMonClsVO ftFactAgentMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactAgentMonClsVO", ftFactAgentMonClsVO);
			return "ft/ftFactAgentMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactAgentMonClsVO.setUpdId(loginVO.getUserId());

		ftFactAgentMonClsService.modifyFtFactAgentMonCls(ftFactAgentMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentMonCls/list.do";
	}

	/**
	 * 설계사실적팩트 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentMonCls/remove.do")
	public String deleteFtFactAgentMonCls(FtFactAgentMonClsVO ftFactAgentMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactAgentMonCls : " + ftFactAgentMonClsVO.getCloseYm());
		ftFactAgentMonClsService.removeFtFactAgentMonCls(ftFactAgentMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentMonCls/list.do";
	}

}
