package kr.co.nurilife.fis.fa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaAssetMonClsService;
import kr.co.nurilife.fis.fa.service.FaAssetMonClsVO;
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
 * @Class Name : FaAssetMonClsController.java
 * @Description : 고정자산 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     윤태식         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaAssetMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetMonClsController.class);

	/** FaAssetMonClsService */
	@Resource(name = "faAssetMonClsService")
	private FaAssetMonClsService faAssetMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고정자산 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "fa/faAssetMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/faAssetMonClsList.do")
	public String selectFaAssetMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = faAssetMonClsService.selectFaAssetMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = faAssetMonClsService.selectFaAssetMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "fa/faAssetMonClsList";
	}

	/**
	 * 고정자산 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faAssetMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/addFaAssetMonClsView.do")
	public String addFaAssetMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("faAssetMonClsVO", new FaAssetMonClsVO());
		return "fa/faAssetMonClsRegister";
	}

	/**
	 * 고정자산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/addFaAssetMonCls.do", method = RequestMethod.POST)
	public String addFaAssetMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaAssetMonClsVO faAssetMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faAssetMonClsVO", faAssetMonClsVO);
			return "fa/faAssetMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faAssetMonClsVO.setRegId(loginVO.getUserId());
		faAssetMonClsVO.setUpdId(loginVO.getUserId());

		faAssetMonClsService.insertFaAssetMonCls(faAssetMonClsVO);
		status.setComplete();
		return "forward:/fa/faAssetMonClsList.do";
	}

	/**
	 * 고정자산 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faAssetMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaAssetMonClsView.do")
	public String updateFaAssetMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_assetTypeCd") String assetTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FaAssetMonClsVO vo = new FaAssetMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setAssetTypeCd(assetTypeCd);
		// 변수명은 CoC 에 따라 faAssetMonClsVO
		model.addAttribute(selectFaAssetMonCls(vo, searchVO));
		return "fa/faAssetMonClsRegister";
	}

	/**
	 * 고정자산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("faAssetMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public FaAssetMonClsVO selectFaAssetMonCls(FaAssetMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return faAssetMonClsService.selectFaAssetMonCls(vo);
	}

	/**
	 * 고정자산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaAssetMonCls.do")
	public String updateFaAssetMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaAssetMonClsVO faAssetMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faAssetMonClsVO", faAssetMonClsVO);
			return "fa/faAssetMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faAssetMonClsVO.setUpdId(loginVO.getUserId());

		faAssetMonClsService.updateFaAssetMonCls(faAssetMonClsVO);
		status.setComplete();
		return "forward:/fa/faAssetMonClsList.do";
	}

	/**
	 * 고정자산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/deleteFaAssetMonCls.do")
	public String deleteFaAssetMonCls(FaAssetMonClsVO faAssetMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FaAssetMonCls : " + faAssetMonClsVO.getCloseYm());
		faAssetMonClsService.deleteFaAssetMonCls(faAssetMonClsVO);
		status.setComplete();
		return "forward:/fa/faAssetMonClsList.do";
	}

}
