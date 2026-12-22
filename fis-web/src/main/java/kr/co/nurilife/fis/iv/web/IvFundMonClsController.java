package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvFundMonClsService;
import kr.co.nurilife.fis.iv.service.IvFundMonClsVO;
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
 * @Class Name : IvFundMonClsController.java
 * @Description : 수익증권 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     이정민         최초생성
 * @ 2015.09.17     김성훈         CSR-2015-0719 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvFundMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvFundMonClsController.class);

	/** IvFundMonClsService */
	@Resource(name = "ivFundMonClsService")
	private IvFundMonClsService ivFundMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수익증권 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivFundMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivFundMonClsList.do")
	public String selectIvFundMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivFundMonClsService.selectIvFundMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivFundMonClsService.selectIvFundMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivFundMonClsList";
	}

	/**
	 * 수익증권 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivFundMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvFundMonClsView.do")
	public String addIvFundMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivFundMonClsVO", new IvFundMonClsVO());
		return "iv/ivFundMonClsRegister";
	}

	/**
	 * 수익증권 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvFundMonCls.do", method = RequestMethod.POST)
	public String addIvFundMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvFundMonClsVO ivFundMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivFundMonClsVO", ivFundMonClsVO);
			return "iv/ivFundMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivFundMonClsVO.setRegId(loginVO.getUserId());
		ivFundMonClsVO.setUpdId(loginVO.getUserId());

		ivFundMonClsService.insertIvFundMonCls(ivFundMonClsVO);
		status.setComplete();
		return "forward:/iv/ivFundMonClsList.do";
	}

	/**
	 * 수익증권 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivFundMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvFundMonClsView.do")
	public String updateIvFundMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_fundTypeCd") String fundTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvFundMonClsVO vo = new IvFundMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setFundTypeCd(fundTypeCd);
		// 변수명은 CoC 에 따라 ivFundMonClsVO
		model.addAttribute(selectIvFundMonCls(vo, searchVO));
		return "iv/ivFundMonClsRegister";
	}

	/**
	 * 수익증권 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivFundMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvFundMonClsVO selectIvFundMonCls(IvFundMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivFundMonClsService.selectIvFundMonCls(vo);
	}

	/**
	 * 수익증권 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvFundMonCls.do")
	public String updateIvFundMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvFundMonClsVO ivFundMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivFundMonClsVO", ivFundMonClsVO);
			return "iv/ivFundMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivFundMonClsVO.setUpdId(loginVO.getUserId());

		ivFundMonClsService.updateIvFundMonCls(ivFundMonClsVO);
		status.setComplete();
		return "forward:/iv/ivFundMonClsList.do";
	}

	/**
	 * 수익증권 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvFundMonCls.do")
	public String deleteIvFundMonCls(IvFundMonClsVO ivFundMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvFundMonCls : " + ivFundMonClsVO.getCloseYm());
		ivFundMonClsService.deleteIvFundMonCls(ivFundMonClsVO);
		status.setComplete();
		return "forward:/iv/ivFundMonClsList.do";
	}

}
