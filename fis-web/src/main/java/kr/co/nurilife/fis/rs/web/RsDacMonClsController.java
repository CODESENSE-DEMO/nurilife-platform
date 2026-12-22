package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsDacMonClsService;
import kr.co.nurilife.fis.rs.service.RsDacMonClsVO;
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
 * @Class Name : RsDacMonClsController.java
 * @Description : 이연신계약비 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     신미경         최초생성
 * @ 2023.01.23     서준호         CSR-2023-0176 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsDacMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacMonClsController.class);

	/** RsDacMonClsService */
	@Resource(name = "rsDacMonClsService")
	private RsDacMonClsService rsDacMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이연신계약비 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsDacMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsDacMonClsList.do")
	public String selectRsDacMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsDacMonClsService.selectRsDacMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsDacMonClsService.selectRsDacMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsDacMonClsList";
	}

	/**
	 * 이연신계약비 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsDacMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsDacMonClsView.do")
	public String addRsDacMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsDacMonClsVO", new RsDacMonClsVO());
		return "rs/rsDacMonClsRegister";
	}

	/**
	 * 이연신계약비 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsDacMonCls.do", method = RequestMethod.POST)
	public String addRsDacMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsDacMonClsVO rsDacMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsDacMonClsVO", rsDacMonClsVO);
			return "rs/rsDacMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsDacMonClsVO.setRegId(loginVO.getUserId());
		rsDacMonClsVO.setUpdId(loginVO.getUserId());

		rsDacMonClsService.insertRsDacMonCls(rsDacMonClsVO);
		status.setComplete();
		return "forward:/rs/rsDacMonClsList.do";
	}

	/**
	 * 이연신계약비 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsDacMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsDacMonClsView.do")
	public String updateRsDacMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsDacMonClsVO vo = new RsDacMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 rsDacMonClsVO
		model.addAttribute(selectRsDacMonCls(vo, searchVO));
		return "rs/rsDacMonClsRegister";
	}

	/**
	 * 이연신계약비 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsDacMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsDacMonClsVO selectRsDacMonCls(RsDacMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsDacMonClsService.selectRsDacMonCls(vo);
	}

	/**
	 * 이연신계약비 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsDacMonCls.do")
	public String updateRsDacMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsDacMonClsVO rsDacMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsDacMonClsVO", rsDacMonClsVO);
			return "rs/rsDacMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsDacMonClsVO.setUpdId(loginVO.getUserId());

		rsDacMonClsService.updateRsDacMonCls(rsDacMonClsVO);
		status.setComplete();
		return "forward:/rs/rsDacMonClsList.do";
	}

	/**
	 * 이연신계약비 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsDacMonCls.do")
	public String deleteRsDacMonCls(RsDacMonClsVO rsDacMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsDacMonCls : " + rsDacMonClsVO.getCloseYm());
		rsDacMonClsService.deleteRsDacMonCls(rsDacMonClsVO);
		status.setComplete();
		return "forward:/rs/rsDacMonClsList.do";
	}

}
