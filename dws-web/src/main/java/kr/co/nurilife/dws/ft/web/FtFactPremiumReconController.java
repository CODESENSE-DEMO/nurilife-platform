package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactPremiumReconService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumReconVO;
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
 * @Class Name : FtFactPremiumReconController.java
 * @Description : 수입보험료팩트 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     김성훈         최초생성
 * @ 2021.08.19     이정민         CSR-2021-0499 컬럼 추가에 따른 수정
 * @ 2022.04.07     한승우         CSR-2022-0708 페이징 오류 수정
 * @ 2024.06.14     이정민         CSR-2024-0642 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactPremiumReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumReconController.class);

	/** FtFactPremiumReconService */
	@Resource(name = "ftFactPremiumReconService")
	private FtFactPremiumReconService ftFactPremiumReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수입보험료팩트 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactPremiumRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactPremiumRecon/list.do")
	public String retrieveFtFactPremiumReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactPremiumReconService.retrieveFtFactPremiumReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactPremiumReconService.retrieveFtFactPremiumReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactPremiumRecon/list";
	}

	/**
	 * 수입보험료팩트 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactPremiumRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumRecon/form.do")
	public String addFtFactPremiumReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactPremiumReconVO", new FtFactPremiumReconVO());
		return "ft/ftFactPremiumRecon/form";
	}

	/**
	 * 수입보험료팩트 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactPremiumRecon/regist.do", method = RequestMethod.POST)
	public String addFtFactPremiumRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactPremiumReconVO ftFactPremiumReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactPremiumReconVO", ftFactPremiumReconVO);
			return "ft/ftFactPremiumRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactPremiumReconVO.setRegId(loginVO.getUserId());
		ftFactPremiumReconVO.setUpdId(loginVO.getUserId());

		ftFactPremiumReconService.registFtFactPremiumRecon(ftFactPremiumReconVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumRecon/list.do";
	}

	/**
	 * 수입보험료팩트 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactPremiumRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumRecon/detail.do")
	public String updateFtFactPremiumReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactPremiumReconVO vo = new FtFactPremiumReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 ftFactPremiumReconVO
		model.addAttribute(retrieveFtFactPremiumRecon(vo, searchVO));
		return "ft/ftFactPremiumRecon/form";
	}

	/**
	 * 수입보험료팩트 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactPremiumReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactPremiumReconVO retrieveFtFactPremiumRecon(FtFactPremiumReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactPremiumReconService.retrieveFtFactPremiumRecon(vo);
	}

	/**
	 * 수입보험료팩트 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumRecon/modify.do")
	public String updateFtFactPremiumRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactPremiumReconVO ftFactPremiumReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactPremiumReconVO", ftFactPremiumReconVO);
			return "ft/ftFactPremiumRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactPremiumReconVO.setUpdId(loginVO.getUserId());

		ftFactPremiumReconService.modifyFtFactPremiumRecon(ftFactPremiumReconVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumRecon/list.do";
	}

	/**
	 * 수입보험료팩트 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumRecon/remove.do")
	public String deleteFtFactPremiumRecon(FtFactPremiumReconVO ftFactPremiumReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactPremiumRecon : " + ftFactPremiumReconVO.getReconDt());
		ftFactPremiumReconService.removeFtFactPremiumRecon(ftFactPremiumReconVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumRecon/list.do";
	}

}
