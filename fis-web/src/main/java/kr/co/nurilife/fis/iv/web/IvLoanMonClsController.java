package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvLoanMonClsService;
import kr.co.nurilife.fis.iv.service.IvLoanMonClsVO;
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
 * @Class Name : IvLoanMonClsController.java
 * @Description : 대출자산 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     장혜린         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvLoanMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanMonClsController.class);

	/** IvLoanMonClsService */
	@Resource(name = "ivLoanMonClsService")
	private IvLoanMonClsService ivLoanMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 대출자산 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivLoanMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivLoanMonClsList.do")
	public String selectIvLoanMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivLoanMonClsService.selectIvLoanMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivLoanMonClsService.selectIvLoanMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivLoanMonClsList";
	}

	/**
	 * 대출자산 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivLoanMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvLoanMonClsView.do")
	public String addIvLoanMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivLoanMonClsVO", new IvLoanMonClsVO());
		return "iv/ivLoanMonClsRegister";
	}

	/**
	 * 대출자산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvLoanMonCls.do", method = RequestMethod.POST)
	public String addIvLoanMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvLoanMonClsVO ivLoanMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivLoanMonClsVO", ivLoanMonClsVO);
			return "iv/ivLoanMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivLoanMonClsVO.setRegId(loginVO.getUserId());
		ivLoanMonClsVO.setUpdId(loginVO.getUserId());

		ivLoanMonClsService.insertIvLoanMonCls(ivLoanMonClsVO);
		status.setComplete();
		return "forward:/iv/ivLoanMonClsList.do";
	}

	/**
	 * 대출자산 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivLoanMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvLoanMonClsView.do")
	public String updateIvLoanMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_loanTypeCd") String loanTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvLoanMonClsVO vo = new IvLoanMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setLoanTypeCd(loanTypeCd);
		// 변수명은 CoC 에 따라 ivLoanMonClsVO
		model.addAttribute(selectIvLoanMonCls(vo, searchVO));
		return "iv/ivLoanMonClsRegister";
	}

	/**
	 * 대출자산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivLoanMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvLoanMonClsVO selectIvLoanMonCls(IvLoanMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivLoanMonClsService.selectIvLoanMonCls(vo);
	}

	/**
	 * 대출자산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvLoanMonCls.do")
	public String updateIvLoanMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvLoanMonClsVO ivLoanMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivLoanMonClsVO", ivLoanMonClsVO);
			return "iv/ivLoanMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivLoanMonClsVO.setUpdId(loginVO.getUserId());

		ivLoanMonClsService.updateIvLoanMonCls(ivLoanMonClsVO);
		status.setComplete();
		return "forward:/iv/ivLoanMonClsList.do";
	}

	/**
	 * 대출자산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvLoanMonCls.do")
	public String deleteIvLoanMonCls(IvLoanMonClsVO ivLoanMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvLoanMonCls : " + ivLoanMonClsVO.getCloseYm());
		ivLoanMonClsService.deleteIvLoanMonCls(ivLoanMonClsVO);
		status.setComplete();
		return "forward:/iv/ivLoanMonClsList.do";
	}

}
