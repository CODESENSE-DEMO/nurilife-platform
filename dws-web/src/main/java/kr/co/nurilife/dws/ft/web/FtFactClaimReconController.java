package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactClaimReconService;
import kr.co.nurilife.dws.ft.service.FtFactClaimReconVO;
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
 * @Class Name : FtFactClaimReconController.java
 * @Description : 보험금팩트 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     오지은         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactClaimReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactClaimReconController.class);

	/** FtFactClaimReconService */
	@Resource(name = "ftFactClaimReconService")
	private FtFactClaimReconService ftFactClaimReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험금팩트 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactClaimRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactClaimRecon/list.do")
	public String retrieveFtFactClaimReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactClaimReconService.retrieveFtFactClaimReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactClaimReconService.retrieveFtFactClaimReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactClaimRecon/list";
	}

	/**
	 * 보험금팩트 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactClaimRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimRecon/form.do")
	public String addFtFactClaimReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactClaimReconVO", new FtFactClaimReconVO());
		return "ft/ftFactClaimRecon/form";
	}

	/**
	 * 보험금팩트 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactClaimRecon/regist.do", method = RequestMethod.POST)
	public String addFtFactClaimRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactClaimReconVO ftFactClaimReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactClaimReconVO", ftFactClaimReconVO);
			return "ft/ftFactClaimRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactClaimReconVO.setRegId(loginVO.getUserId());
		ftFactClaimReconVO.setUpdId(loginVO.getUserId());

		ftFactClaimReconService.registFtFactClaimRecon(ftFactClaimReconVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimRecon/list.do";
	}

	/**
	 * 보험금팩트 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactClaimRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimRecon/detail.do")
	public String updateFtFactClaimReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactClaimReconVO vo = new FtFactClaimReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 ftFactClaimReconVO
		model.addAttribute(retrieveFtFactClaimRecon(vo, searchVO));
		return "ft/ftFactClaimRecon/form";
	}

	/**
	 * 보험금팩트 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactClaimReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactClaimReconVO retrieveFtFactClaimRecon(FtFactClaimReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactClaimReconService.retrieveFtFactClaimRecon(vo);
	}

	/**
	 * 보험금팩트 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimRecon/modify.do")
	public String updateFtFactClaimRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactClaimReconVO ftFactClaimReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactClaimReconVO", ftFactClaimReconVO);
			return "ft/ftFactClaimRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactClaimReconVO.setUpdId(loginVO.getUserId());

		ftFactClaimReconService.modifyFtFactClaimRecon(ftFactClaimReconVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimRecon/list.do";
	}

	/**
	 * 보험금팩트 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimRecon/remove.do")
	public String deleteFtFactClaimRecon(FtFactClaimReconVO ftFactClaimReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactClaimRecon : " + ftFactClaimReconVO.getReconDt());
		ftFactClaimReconService.removeFtFactClaimRecon(ftFactClaimReconVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimRecon/list.do";
	}

}
