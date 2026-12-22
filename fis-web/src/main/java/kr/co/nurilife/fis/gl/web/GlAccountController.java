package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlAccountService;
import kr.co.nurilife.fis.gl.service.GlAccountVO;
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
 * @Class Name : GlAccountController.java
 * @Description : 계정과목 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     강민호         최초생성
 * @ 2020.08.25     임재현         CSR-2020-0023 금감원 지적사항 반영
 * @ 2023.02.16     한승우         CSR-2023-0250 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlAccountController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountController.class);

	/** GlAccountService */
	@Resource(name = "glAccountService")
	private GlAccountService glAccountService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계정과목 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glAccountList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glAccountList.do")
	public String selectGlAccountList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glAccountService.selectGlAccountList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glAccountService.selectGlAccountListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glAccountList";
	}

	/**
	 * 계정과목 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glAccountRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlAccountView.do")
	public String addGlAccountView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glAccountVO", new GlAccountVO());
		return "gl/glAccountRegister";
	}

	/**
	 * 계정과목을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlAccount.do", method = RequestMethod.POST)
	public String addGlAccount(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlAccountVO glAccountVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glAccountVO", glAccountVO);
			return "gl/glAccountRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glAccountVO.setRegId(loginVO.getUserId());
		glAccountVO.setUpdId(loginVO.getUserId());

		glAccountService.insertGlAccount(glAccountVO);
		status.setComplete();
		return "forward:/gl/glAccountList.do";
	}

	/**
	 * 계정과목 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glAccountRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlAccountView.do")
	public String updateGlAccountView(@RequestParam("sel_acctCd") String acctCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlAccountVO vo = new GlAccountVO();
		vo.setAcctCd(acctCd);
		// 변수명은 CoC 에 따라 glAccountVO
		model.addAttribute(selectGlAccount(vo, searchVO));
		return "gl/glAccountRegister";
	}

	/**
	 * 계정과목을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glAccountVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlAccountVO selectGlAccount(GlAccountVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glAccountService.selectGlAccount(vo);
	}

	/**
	 * 계정과목을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlAccount.do")
	public String updateGlAccount(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlAccountVO glAccountVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glAccountVO", glAccountVO);
			return "gl/glAccountRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glAccountVO.setUpdId(loginVO.getUserId());

		glAccountService.updateGlAccount(glAccountVO);
		status.setComplete();
		return "forward:/gl/glAccountList.do";
	}

	/**
	 * 계정과목을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlAccount.do")
	public String deleteGlAccount(GlAccountVO glAccountVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlAccount : " + glAccountVO.getAcctCd());
		glAccountService.deleteGlAccount(glAccountVO);
		status.setComplete();
		return "forward:/gl/glAccountList.do";
	}

}
