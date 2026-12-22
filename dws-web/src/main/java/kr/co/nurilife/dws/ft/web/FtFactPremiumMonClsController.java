package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactPremiumMonClsService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumMonClsVO;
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
 * @Class Name : FtFactPremiumMonClsController.java
 * @Description : 수입보험료팩트 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     임재현         최초생성
 * @ 2020.01.09     한승우         CSR-2020-0590 예외처리 보완
 * @ 2020.03.10     서준호         CSR-2020-0713 불필요 로그 정리
 * @ 2021.05.12     임재현         CSR-2021-0209 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactPremiumMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumMonClsController.class);

	/** FtFactPremiumMonClsService */
	@Resource(name = "ftFactPremiumMonClsService")
	private FtFactPremiumMonClsService ftFactPremiumMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수입보험료팩트 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactPremiumMonCls/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactPremiumMonCls/list.do")
	public String retrieveFtFactPremiumMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactPremiumMonClsService.retrieveFtFactPremiumMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactPremiumMonClsService.retrieveFtFactPremiumMonClsListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactPremiumMonCls/list";
	}

	/**
	 * 수입보험료팩트 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactPremiumMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumMonCls/form.do")
	public String addFtFactPremiumMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactPremiumMonClsVO", new FtFactPremiumMonClsVO());
		return "ft/ftFactPremiumMonCls/form";
	}

	/**
	 * 수입보험료팩트 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactPremiumMonCls/regist.do", method = RequestMethod.POST)
	public String addFtFactPremiumMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactPremiumMonClsVO ftFactPremiumMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactPremiumMonClsVO", ftFactPremiumMonClsVO);
			return "ft/ftFactPremiumMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactPremiumMonClsVO.setRegId(loginVO.getUserId());
		ftFactPremiumMonClsVO.setUpdId(loginVO.getUserId());

		ftFactPremiumMonClsService.registFtFactPremiumMonCls(ftFactPremiumMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumMonCls/list.do";
	}

	/**
	 * 수입보험료팩트 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactPremiumMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumMonCls/detail.do")
	public String updateFtFactPremiumMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_channelCd") String channelCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactPremiumMonClsVO vo = new FtFactPremiumMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setChannelCd(channelCd);
		// 변수명은 CoC 에 따라 ftFactPremiumMonClsVO
		model.addAttribute(retrieveFtFactPremiumMonCls(vo, searchVO));
		return "ft/ftFactPremiumMonCls/form";
	}

	/**
	 * 수입보험료팩트 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactPremiumMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactPremiumMonClsVO retrieveFtFactPremiumMonCls(FtFactPremiumMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactPremiumMonClsService.retrieveFtFactPremiumMonCls(vo);
	}

	/**
	 * 수입보험료팩트 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumMonCls/modify.do")
	public String updateFtFactPremiumMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactPremiumMonClsVO ftFactPremiumMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactPremiumMonClsVO", ftFactPremiumMonClsVO);
			return "ft/ftFactPremiumMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactPremiumMonClsVO.setUpdId(loginVO.getUserId());

		ftFactPremiumMonClsService.modifyFtFactPremiumMonCls(ftFactPremiumMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumMonCls/list.do";
	}

	/**
	 * 수입보험료팩트 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumMonCls/remove.do")
	public String deleteFtFactPremiumMonCls(FtFactPremiumMonClsVO ftFactPremiumMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactPremiumMonCls : " + ftFactPremiumMonClsVO.getCloseYm());
		ftFactPremiumMonClsService.removeFtFactPremiumMonCls(ftFactPremiumMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumMonCls/list.do";
	}

}
