package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsReserveMonClsService;
import kr.co.nurilife.fis.rs.service.RsReserveMonClsVO;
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
 * @Class Name : RsReserveMonClsController.java
 * @Description : 책임준비금 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     오지은         최초생성
 * @ 2014.08.08     임재현         CSR-2014-0250 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsReserveMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsReserveMonClsController.class);

	/** RsReserveMonClsService */
	@Resource(name = "rsReserveMonClsService")
	private RsReserveMonClsService rsReserveMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 책임준비금 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsReserveMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsReserveMonClsList.do")
	public String selectRsReserveMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsReserveMonClsService.selectRsReserveMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsReserveMonClsService.selectRsReserveMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsReserveMonClsList";
	}

	/**
	 * 책임준비금 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsReserveMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsReserveMonClsView.do")
	public String addRsReserveMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsReserveMonClsVO", new RsReserveMonClsVO());
		return "rs/rsReserveMonClsRegister";
	}

	/**
	 * 책임준비금 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsReserveMonCls.do", method = RequestMethod.POST)
	public String addRsReserveMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsReserveMonClsVO rsReserveMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsReserveMonClsVO", rsReserveMonClsVO);
			return "rs/rsReserveMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsReserveMonClsVO.setRegId(loginVO.getUserId());
		rsReserveMonClsVO.setUpdId(loginVO.getUserId());

		rsReserveMonClsService.insertRsReserveMonCls(rsReserveMonClsVO);
		status.setComplete();
		return "forward:/rs/rsReserveMonClsList.do";
	}

	/**
	 * 책임준비금 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsReserveMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsReserveMonClsView.do")
	public String updateRsReserveMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_prodCatCd") String prodCatCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsReserveMonClsVO vo = new RsReserveMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setProdCatCd(prodCatCd);
		// 변수명은 CoC 에 따라 rsReserveMonClsVO
		model.addAttribute(selectRsReserveMonCls(vo, searchVO));
		return "rs/rsReserveMonClsRegister";
	}

	/**
	 * 책임준비금 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsReserveMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsReserveMonClsVO selectRsReserveMonCls(RsReserveMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsReserveMonClsService.selectRsReserveMonCls(vo);
	}

	/**
	 * 책임준비금 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsReserveMonCls.do")
	public String updateRsReserveMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsReserveMonClsVO rsReserveMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsReserveMonClsVO", rsReserveMonClsVO);
			return "rs/rsReserveMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsReserveMonClsVO.setUpdId(loginVO.getUserId());

		rsReserveMonClsService.updateRsReserveMonCls(rsReserveMonClsVO);
		status.setComplete();
		return "forward:/rs/rsReserveMonClsList.do";
	}

	/**
	 * 책임준비금 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsReserveMonCls.do")
	public String deleteRsReserveMonCls(RsReserveMonClsVO rsReserveMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsReserveMonCls : " + rsReserveMonClsVO.getCloseYm());
		rsReserveMonClsService.deleteRsReserveMonCls(rsReserveMonClsVO);
		status.setComplete();
		return "forward:/rs/rsReserveMonClsList.do";
	}

}
