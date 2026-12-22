package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvBondMonClsService;
import kr.co.nurilife.fis.iv.service.IvBondMonClsVO;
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
 * @Class Name : IvBondMonClsController.java
 * @Description : 채권투자 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     임재현         최초생성
 * @ 2015.10.12     권혁진         CSR-2015-0712 화면 항목 변경
 * @ 2021.01.25     이정민         CSR-2021-0153 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvBondMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondMonClsController.class);

	/** IvBondMonClsService */
	@Resource(name = "ivBondMonClsService")
	private IvBondMonClsService ivBondMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 채권투자 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivBondMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivBondMonClsList.do")
	public String selectIvBondMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivBondMonClsService.selectIvBondMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivBondMonClsService.selectIvBondMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivBondMonClsList";
	}

	/**
	 * 채권투자 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivBondMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvBondMonClsView.do")
	public String addIvBondMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivBondMonClsVO", new IvBondMonClsVO());
		return "iv/ivBondMonClsRegister";
	}

	/**
	 * 채권투자 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvBondMonCls.do", method = RequestMethod.POST)
	public String addIvBondMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvBondMonClsVO ivBondMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivBondMonClsVO", ivBondMonClsVO);
			return "iv/ivBondMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivBondMonClsVO.setRegId(loginVO.getUserId());
		ivBondMonClsVO.setUpdId(loginVO.getUserId());

		ivBondMonClsService.insertIvBondMonCls(ivBondMonClsVO);
		status.setComplete();
		return "forward:/iv/ivBondMonClsList.do";
	}

	/**
	 * 채권투자 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivBondMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvBondMonClsView.do")
	public String updateIvBondMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_creditGradeCd") String creditGradeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvBondMonClsVO vo = new IvBondMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setCreditGradeCd(creditGradeCd);
		// 변수명은 CoC 에 따라 ivBondMonClsVO
		model.addAttribute(selectIvBondMonCls(vo, searchVO));
		return "iv/ivBondMonClsRegister";
	}

	/**
	 * 채권투자 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivBondMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvBondMonClsVO selectIvBondMonCls(IvBondMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivBondMonClsService.selectIvBondMonCls(vo);
	}

	/**
	 * 채권투자 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvBondMonCls.do")
	public String updateIvBondMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvBondMonClsVO ivBondMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivBondMonClsVO", ivBondMonClsVO);
			return "iv/ivBondMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivBondMonClsVO.setUpdId(loginVO.getUserId());

		ivBondMonClsService.updateIvBondMonCls(ivBondMonClsVO);
		status.setComplete();
		return "forward:/iv/ivBondMonClsList.do";
	}

	/**
	 * 채권투자 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvBondMonCls.do")
	public String deleteIvBondMonCls(IvBondMonClsVO ivBondMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvBondMonCls : " + ivBondMonClsVO.getCloseYm());
		ivBondMonClsService.deleteIvBondMonCls(ivBondMonClsVO);
		status.setComplete();
		return "forward:/iv/ivBondMonClsList.do";
	}

}
