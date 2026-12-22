package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlClosingErrService;
import kr.co.nurilife.fis.gl.service.GlClosingErrVO;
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
 * @Class Name : GlClosingErrController.java
 * @Description : 결산작업 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     오지은         최초생성
 * @ 2014.07.13     윤태식         CSR-2014-0328 성능 개선(인덱스 힌트 추가)
 * @ 2020.07.08     신미경         CSR-2020-0881 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlClosingErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlClosingErrController.class);

	/** GlClosingErrService */
	@Resource(name = "glClosingErrService")
	private GlClosingErrService glClosingErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 결산작업 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glClosingErrList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glClosingErrList.do")
	public String selectGlClosingErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glClosingErrService.selectGlClosingErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glClosingErrService.selectGlClosingErrListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glClosingErrList";
	}

	/**
	 * 결산작업 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glClosingErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlClosingErrView.do")
	public String addGlClosingErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glClosingErrVO", new GlClosingErrVO());
		return "gl/glClosingErrRegister";
	}

	/**
	 * 결산작업 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingErrList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlClosingErr.do", method = RequestMethod.POST)
	public String addGlClosingErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlClosingErrVO glClosingErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glClosingErrVO", glClosingErrVO);
			return "gl/glClosingErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glClosingErrVO.setRegId(loginVO.getUserId());
		glClosingErrVO.setUpdId(loginVO.getUserId());

		glClosingErrService.insertGlClosingErr(glClosingErrVO);
		status.setComplete();
		return "forward:/gl/glClosingErrList.do";
	}

	/**
	 * 결산작업 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glClosingErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlClosingErrView.do")
	public String updateGlClosingErrView(@RequestParam("sel_closingNo") String closingNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlClosingErrVO vo = new GlClosingErrVO();
		vo.setClosingNo(closingNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 glClosingErrVO
		model.addAttribute(selectGlClosingErr(vo, searchVO));
		return "gl/glClosingErrRegister";
	}

	/**
	 * 결산작업 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glClosingErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlClosingErrVO selectGlClosingErr(GlClosingErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glClosingErrService.selectGlClosingErr(vo);
	}

	/**
	 * 결산작업 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlClosingErr.do")
	public String updateGlClosingErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlClosingErrVO glClosingErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glClosingErrVO", glClosingErrVO);
			return "gl/glClosingErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glClosingErrVO.setUpdId(loginVO.getUserId());

		glClosingErrService.updateGlClosingErr(glClosingErrVO);
		status.setComplete();
		return "forward:/gl/glClosingErrList.do";
	}

	/**
	 * 결산작업 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlClosingErr.do")
	public String deleteGlClosingErr(GlClosingErrVO glClosingErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlClosingErr : " + glClosingErrVO.getClosingNo());
		glClosingErrService.deleteGlClosingErr(glClosingErrVO);
		status.setComplete();
		return "forward:/gl/glClosingErrList.do";
	}

}
