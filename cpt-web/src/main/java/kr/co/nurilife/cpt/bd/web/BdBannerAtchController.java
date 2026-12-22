package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdBannerAtchService;
import kr.co.nurilife.cpt.bd.service.BdBannerAtchVO;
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
 * @Class Name : BdBannerAtchController.java
 * @Description : 배너 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     권혁진         최초생성
 * @ 2022.07.26     황보람         CSR-2022-0339 권한 체크 추가
 * @ 2023.07.19     권혁진         CSR-2023-0008 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdBannerAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdBannerAtchController.class);

	/** BdBannerAtchService */
	@Resource(name = "bdBannerAtchService")
	private BdBannerAtchService bdBannerAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 배너 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdBannerAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdBannerAtch/list.do")
	public String retrieveBdBannerAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdBannerAtchService.retrieveBdBannerAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdBannerAtchService.retrieveBdBannerAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdBannerAtch/list";
	}

	/**
	 * 배너 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdBannerAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerAtch/form.do")
	public String addBdBannerAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdBannerAtchVO", new BdBannerAtchVO());
		return "bd/bdBannerAtch/form";
	}

	/**
	 * 배너 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdBannerAtch/regist.do", method = RequestMethod.POST)
	public String addBdBannerAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdBannerAtchVO bdBannerAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdBannerAtchVO", bdBannerAtchVO);
			return "bd/bdBannerAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdBannerAtchVO.setRegId(loginVO.getUserId());
		bdBannerAtchVO.setUpdId(loginVO.getUserId());

		bdBannerAtchService.registBdBannerAtch(bdBannerAtchVO);
		status.setComplete();
		return "forward:/bd/bdBannerAtch/list.do";
	}

	/**
	 * 배너 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdBannerAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerAtch/detail.do")
	public String updateBdBannerAtchView(@RequestParam("sel_bannerNo") String bannerNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdBannerAtchVO vo = new BdBannerAtchVO();
		vo.setBannerNo(bannerNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 bdBannerAtchVO
		model.addAttribute(retrieveBdBannerAtch(vo, searchVO));
		return "bd/bdBannerAtch/form";
	}

	/**
	 * 배너 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdBannerAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdBannerAtchVO retrieveBdBannerAtch(BdBannerAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdBannerAtchService.retrieveBdBannerAtch(vo);
	}

	/**
	 * 배너 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerAtch/modify.do")
	public String updateBdBannerAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdBannerAtchVO bdBannerAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdBannerAtchVO", bdBannerAtchVO);
			return "bd/bdBannerAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdBannerAtchVO.setUpdId(loginVO.getUserId());

		bdBannerAtchService.modifyBdBannerAtch(bdBannerAtchVO);
		status.setComplete();
		return "forward:/bd/bdBannerAtch/list.do";
	}

	/**
	 * 배너 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerAtch/remove.do")
	public String deleteBdBannerAtch(BdBannerAtchVO bdBannerAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdBannerAtch : " + bdBannerAtchVO.getBannerNo());
		bdBannerAtchService.removeBdBannerAtch(bdBannerAtchVO);
		status.setComplete();
		return "forward:/bd/bdBannerAtch/list.do";
	}

}
