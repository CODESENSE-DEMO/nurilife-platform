package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactPremiumService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumVO;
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
 * @Class Name : FtFactPremiumController.java
 * @Description : 수입보험료팩트 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     서준호         최초생성
 * @ 2018.07.27     신미경         CSR-2018-0090 권한 체크 추가
 * @ 2019.05.19     조은비         CSR-2019-0298 예외처리 보완
 * @ 2024.03.13     황보람         CSR-2024-0856 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactPremiumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumController.class);

	/** FtFactPremiumService */
	@Resource(name = "ftFactPremiumService")
	private FtFactPremiumService ftFactPremiumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수입보험료팩트 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactPremium/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactPremium/list.do")
	public String retrieveFtFactPremiumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactPremiumService.retrieveFtFactPremiumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactPremiumService.retrieveFtFactPremiumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactPremium/list";
	}

	/**
	 * 수입보험료팩트 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactPremium/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremium/form.do")
	public String addFtFactPremiumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactPremiumVO", new FtFactPremiumVO());
		return "ft/ftFactPremium/form";
	}

	/**
	 * 수입보험료팩트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremium/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactPremium/regist.do", method = RequestMethod.POST)
	public String addFtFactPremium(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactPremiumVO ftFactPremiumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactPremiumVO", ftFactPremiumVO);
			return "ft/ftFactPremium/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactPremiumVO.setRegId(loginVO.getUserId());
		ftFactPremiumVO.setUpdId(loginVO.getUserId());

		ftFactPremiumService.registFtFactPremium(ftFactPremiumVO);
		status.setComplete();
		return "forward:/ft/ftFactPremium/list.do";
	}

	/**
	 * 수입보험료팩트 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactPremium/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremium/detail.do")
	public String updateFtFactPremiumView(@RequestParam("sel_factPremNo") String factPremNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactPremiumVO vo = new FtFactPremiumVO();
		vo.setFactPremNo(factPremNo);
		// 변수명은 CoC 에 따라 ftFactPremiumVO
		model.addAttribute(retrieveFtFactPremium(vo, searchVO));
		return "ft/ftFactPremium/form";
	}

	/**
	 * 수입보험료팩트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactPremiumVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactPremiumVO retrieveFtFactPremium(FtFactPremiumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactPremiumService.retrieveFtFactPremium(vo);
	}

	/**
	 * 수입보험료팩트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremium/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremium/modify.do")
	public String updateFtFactPremium(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactPremiumVO ftFactPremiumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactPremiumVO", ftFactPremiumVO);
			return "ft/ftFactPremium/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactPremiumVO.setUpdId(loginVO.getUserId());

		ftFactPremiumService.modifyFtFactPremium(ftFactPremiumVO);
		status.setComplete();
		return "forward:/ft/ftFactPremium/list.do";
	}

	/**
	 * 수입보험료팩트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremium/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremium/remove.do")
	public String deleteFtFactPremium(FtFactPremiumVO ftFactPremiumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactPremium : " + ftFactPremiumVO.getFactPremNo());
		ftFactPremiumService.removeFtFactPremium(ftFactPremiumVO);
		status.setComplete();
		return "forward:/ft/ftFactPremium/list.do";
	}

}
