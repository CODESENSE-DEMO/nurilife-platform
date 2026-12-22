package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlAccountHistService;
import kr.co.nurilife.fis.gl.service.GlAccountHistVO;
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
 * @Class Name : GlAccountHistController.java
 * @Description : 계정과목 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     오지은         최초생성
 * @ 2021.03.13     박지영         CSR-2021-0621 금감원 지적사항 반영
 * @ 2022.03.05     최동욱         CSR-2022-0764 컬럼 추가에 따른 수정
 * @ 2024.03.15     신미경         CSR-2024-0745 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlAccountHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountHistController.class);

	/** GlAccountHistService */
	@Resource(name = "glAccountHistService")
	private GlAccountHistService glAccountHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계정과목 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glAccountHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glAccountHistList.do")
	public String selectGlAccountHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glAccountHistService.selectGlAccountHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glAccountHistService.selectGlAccountHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glAccountHistList";
	}

	/**
	 * 계정과목 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glAccountHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlAccountHistView.do")
	public String addGlAccountHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glAccountHistVO", new GlAccountHistVO());
		return "gl/glAccountHistRegister";
	}

	/**
	 * 계정과목 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlAccountHist.do", method = RequestMethod.POST)
	public String addGlAccountHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlAccountHistVO glAccountHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glAccountHistVO", glAccountHistVO);
			return "gl/glAccountHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glAccountHistVO.setRegId(loginVO.getUserId());
		glAccountHistVO.setUpdId(loginVO.getUserId());

		glAccountHistService.insertGlAccountHist(glAccountHistVO);
		status.setComplete();
		return "forward:/gl/glAccountHistList.do";
	}

	/**
	 * 계정과목 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glAccountHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlAccountHistView.do")
	public String updateGlAccountHistView(@RequestParam("sel_acctCd") String acctCd, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlAccountHistVO vo = new GlAccountHistVO();
		vo.setAcctCd(acctCd);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 glAccountHistVO
		model.addAttribute(selectGlAccountHist(vo, searchVO));
		return "gl/glAccountHistRegister";
	}

	/**
	 * 계정과목 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glAccountHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlAccountHistVO selectGlAccountHist(GlAccountHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glAccountHistService.selectGlAccountHist(vo);
	}

	/**
	 * 계정과목 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlAccountHist.do")
	public String updateGlAccountHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlAccountHistVO glAccountHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glAccountHistVO", glAccountHistVO);
			return "gl/glAccountHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glAccountHistVO.setUpdId(loginVO.getUserId());

		glAccountHistService.updateGlAccountHist(glAccountHistVO);
		status.setComplete();
		return "forward:/gl/glAccountHistList.do";
	}

	/**
	 * 계정과목 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlAccountHist.do")
	public String deleteGlAccountHist(GlAccountHistVO glAccountHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlAccountHist : " + glAccountHistVO.getAcctCd());
		glAccountHistService.deleteGlAccountHist(glAccountHistVO);
		status.setComplete();
		return "forward:/gl/glAccountHistList.do";
	}

}
