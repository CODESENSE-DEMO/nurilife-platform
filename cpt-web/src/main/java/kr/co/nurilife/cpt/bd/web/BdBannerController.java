package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdBannerService;
import kr.co.nurilife.cpt.bd.service.BdBannerVO;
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
 * @Class Name : BdBannerController.java
 * @Description : 배너 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     박지영         최초생성
 * @ 2021.07.11     황보람         CSR-2021-0658 컬럼 추가에 따른 수정
 * @ 2024.05.19     임재현         CSR-2024-0260 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdBannerController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdBannerController.class);

	/** BdBannerService */
	@Resource(name = "bdBannerService")
	private BdBannerService bdBannerService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 배너 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdBanner/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdBanner/list.do")
	public String retrieveBdBannerList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdBannerService.retrieveBdBannerList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdBannerService.retrieveBdBannerListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdBanner/list";
	}

	/**
	 * 배너 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdBanner/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBanner/form.do")
	public String addBdBannerView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdBannerVO", new BdBannerVO());
		return "bd/bdBanner/form";
	}

	/**
	 * 배너을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBanner/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdBanner/regist.do", method = RequestMethod.POST)
	public String addBdBanner(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdBannerVO bdBannerVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdBannerVO", bdBannerVO);
			return "bd/bdBanner/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdBannerVO.setRegId(loginVO.getUserId());
		bdBannerVO.setUpdId(loginVO.getUserId());

		bdBannerService.registBdBanner(bdBannerVO);
		status.setComplete();
		return "forward:/bd/bdBanner/list.do";
	}

	/**
	 * 배너 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdBanner/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBanner/detail.do")
	public String updateBdBannerView(@RequestParam("sel_bannerNo") String bannerNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdBannerVO vo = new BdBannerVO();
		vo.setBannerNo(bannerNo);
		// 변수명은 CoC 에 따라 bdBannerVO
		model.addAttribute(retrieveBdBanner(vo, searchVO));
		return "bd/bdBanner/form";
	}

	/**
	 * 배너을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdBannerVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdBannerVO retrieveBdBanner(BdBannerVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdBannerService.retrieveBdBanner(vo);
	}

	/**
	 * 배너을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBanner/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBanner/modify.do")
	public String updateBdBanner(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdBannerVO bdBannerVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdBannerVO", bdBannerVO);
			return "bd/bdBanner/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdBannerVO.setUpdId(loginVO.getUserId());

		bdBannerService.modifyBdBanner(bdBannerVO);
		status.setComplete();
		return "forward:/bd/bdBanner/list.do";
	}

	/**
	 * 배너을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBanner/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBanner/remove.do")
	public String deleteBdBanner(BdBannerVO bdBannerVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdBanner : " + bdBannerVO.getBannerNo());
		bdBannerService.removeBdBanner(bdBannerVO);
		status.setComplete();
		return "forward:/bd/bdBanner/list.do";
	}

}
