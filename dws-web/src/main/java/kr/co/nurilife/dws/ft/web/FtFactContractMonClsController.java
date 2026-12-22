package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactContractMonClsService;
import kr.co.nurilife.dws.ft.service.FtFactContractMonClsVO;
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
 * @Class Name : FtFactContractMonClsController.java
 * @Description : 계약팩트 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     김성훈         최초생성
 * @ 2019.07.28     한승우         CSR-2019-0622 불필요 로그 정리
 * @ 2020.12.16     신미경         CSR-2020-0486 신규 상품 대응
 * @ 2022.02.01     김성훈         CSR-2022-0494 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactContractMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactContractMonClsController.class);

	/** FtFactContractMonClsService */
	@Resource(name = "ftFactContractMonClsService")
	private FtFactContractMonClsService ftFactContractMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약팩트 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactContractMonCls/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactContractMonCls/list.do")
	public String retrieveFtFactContractMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactContractMonClsService.retrieveFtFactContractMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactContractMonClsService.retrieveFtFactContractMonClsListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactContractMonCls/list";
	}

	/**
	 * 계약팩트 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactContractMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractMonCls/form.do")
	public String addFtFactContractMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactContractMonClsVO", new FtFactContractMonClsVO());
		return "ft/ftFactContractMonCls/form";
	}

	/**
	 * 계약팩트 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactContractMonCls/regist.do", method = RequestMethod.POST)
	public String addFtFactContractMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactContractMonClsVO ftFactContractMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactContractMonClsVO", ftFactContractMonClsVO);
			return "ft/ftFactContractMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactContractMonClsVO.setRegId(loginVO.getUserId());
		ftFactContractMonClsVO.setUpdId(loginVO.getUserId());

		ftFactContractMonClsService.registFtFactContractMonCls(ftFactContractMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactContractMonCls/list.do";
	}

	/**
	 * 계약팩트 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactContractMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractMonCls/detail.do")
	public String updateFtFactContractMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactContractMonClsVO vo = new FtFactContractMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 ftFactContractMonClsVO
		model.addAttribute(retrieveFtFactContractMonCls(vo, searchVO));
		return "ft/ftFactContractMonCls/form";
	}

	/**
	 * 계약팩트 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactContractMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactContractMonClsVO retrieveFtFactContractMonCls(FtFactContractMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactContractMonClsService.retrieveFtFactContractMonCls(vo);
	}

	/**
	 * 계약팩트 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractMonCls/modify.do")
	public String updateFtFactContractMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactContractMonClsVO ftFactContractMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactContractMonClsVO", ftFactContractMonClsVO);
			return "ft/ftFactContractMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactContractMonClsVO.setUpdId(loginVO.getUserId());

		ftFactContractMonClsService.modifyFtFactContractMonCls(ftFactContractMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactContractMonCls/list.do";
	}

	/**
	 * 계약팩트 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractMonCls/remove.do")
	public String deleteFtFactContractMonCls(FtFactContractMonClsVO ftFactContractMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactContractMonCls : " + ftFactContractMonClsVO.getCloseYm());
		ftFactContractMonClsService.removeFtFactContractMonCls(ftFactContractMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactContractMonCls/list.do";
	}

}
