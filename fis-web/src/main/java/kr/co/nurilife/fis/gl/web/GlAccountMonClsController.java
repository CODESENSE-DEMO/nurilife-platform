package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlAccountMonClsService;
import kr.co.nurilife.fis.gl.service.GlAccountMonClsVO;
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
 * @Class Name : GlAccountMonClsController.java
 * @Description : 계정과목 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     최동욱         최초생성
 * @ 2013.12.22     김성훈         CSR-2013-0095 차세대 전환 대응
 * @ 2014.11.22     정수진         CSR-2014-0814 신규 상품 대응
 * @ 2017.12.09     윤태식         CSR-2017-0470 신규 상품 대응
 * @ 2021.12.25     김성훈         CSR-2021-0879 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlAccountMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountMonClsController.class);

	/** GlAccountMonClsService */
	@Resource(name = "glAccountMonClsService")
	private GlAccountMonClsService glAccountMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계정과목 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glAccountMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glAccountMonClsList.do")
	public String selectGlAccountMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glAccountMonClsService.selectGlAccountMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glAccountMonClsService.selectGlAccountMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glAccountMonClsList";
	}

	/**
	 * 계정과목 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glAccountMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlAccountMonClsView.do")
	public String addGlAccountMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glAccountMonClsVO", new GlAccountMonClsVO());
		return "gl/glAccountMonClsRegister";
	}

	/**
	 * 계정과목 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlAccountMonCls.do", method = RequestMethod.POST)
	public String addGlAccountMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlAccountMonClsVO glAccountMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glAccountMonClsVO", glAccountMonClsVO);
			return "gl/glAccountMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glAccountMonClsVO.setRegId(loginVO.getUserId());
		glAccountMonClsVO.setUpdId(loginVO.getUserId());

		glAccountMonClsService.insertGlAccountMonCls(glAccountMonClsVO);
		status.setComplete();
		return "forward:/gl/glAccountMonClsList.do";
	}

	/**
	 * 계정과목 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glAccountMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlAccountMonClsView.do")
	public String updateGlAccountMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_acctTypeCd") String acctTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlAccountMonClsVO vo = new GlAccountMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setAcctTypeCd(acctTypeCd);
		// 변수명은 CoC 에 따라 glAccountMonClsVO
		model.addAttribute(selectGlAccountMonCls(vo, searchVO));
		return "gl/glAccountMonClsRegister";
	}

	/**
	 * 계정과목 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glAccountMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlAccountMonClsVO selectGlAccountMonCls(GlAccountMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glAccountMonClsService.selectGlAccountMonCls(vo);
	}

	/**
	 * 계정과목 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlAccountMonCls.do")
	public String updateGlAccountMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlAccountMonClsVO glAccountMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glAccountMonClsVO", glAccountMonClsVO);
			return "gl/glAccountMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glAccountMonClsVO.setUpdId(loginVO.getUserId());

		glAccountMonClsService.updateGlAccountMonCls(glAccountMonClsVO);
		status.setComplete();
		return "forward:/gl/glAccountMonClsList.do";
	}

	/**
	 * 계정과목 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlAccountMonCls.do")
	public String deleteGlAccountMonCls(GlAccountMonClsVO glAccountMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlAccountMonCls : " + glAccountMonClsVO.getCloseYm());
		glAccountMonClsService.deleteGlAccountMonCls(glAccountMonClsVO);
		status.setComplete();
		return "forward:/gl/glAccountMonClsList.do";
	}

}
