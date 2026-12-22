package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlClosingHistService;
import kr.co.nurilife.fis.gl.service.GlClosingHistVO;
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
 * @Class Name : GlClosingHistController.java
 * @Description : 결산작업 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     정수진         최초생성
 * @ 2013.06.05     황보람         CSR-2013-0402 성능 개선(인덱스 힌트 추가)
 * @ 2018.09.09     임재현         CSR-2018-0469 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlClosingHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlClosingHistController.class);

	/** GlClosingHistService */
	@Resource(name = "glClosingHistService")
	private GlClosingHistService glClosingHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 결산작업 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glClosingHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glClosingHistList.do")
	public String selectGlClosingHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glClosingHistService.selectGlClosingHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glClosingHistService.selectGlClosingHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glClosingHistList";
	}

	/**
	 * 결산작업 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glClosingHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlClosingHistView.do")
	public String addGlClosingHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glClosingHistVO", new GlClosingHistVO());
		return "gl/glClosingHistRegister";
	}

	/**
	 * 결산작업 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlClosingHist.do", method = RequestMethod.POST)
	public String addGlClosingHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlClosingHistVO glClosingHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glClosingHistVO", glClosingHistVO);
			return "gl/glClosingHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glClosingHistVO.setRegId(loginVO.getUserId());
		glClosingHistVO.setUpdId(loginVO.getUserId());

		glClosingHistService.insertGlClosingHist(glClosingHistVO);
		status.setComplete();
		return "forward:/gl/glClosingHistList.do";
	}

	/**
	 * 결산작업 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glClosingHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlClosingHistView.do")
	public String updateGlClosingHistView(@RequestParam("sel_closingNo") String closingNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlClosingHistVO vo = new GlClosingHistVO();
		vo.setClosingNo(closingNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 glClosingHistVO
		model.addAttribute(selectGlClosingHist(vo, searchVO));
		return "gl/glClosingHistRegister";
	}

	/**
	 * 결산작업 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glClosingHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlClosingHistVO selectGlClosingHist(GlClosingHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glClosingHistService.selectGlClosingHist(vo);
	}

	/**
	 * 결산작업 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlClosingHist.do")
	public String updateGlClosingHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlClosingHistVO glClosingHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glClosingHistVO", glClosingHistVO);
			return "gl/glClosingHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glClosingHistVO.setUpdId(loginVO.getUserId());

		glClosingHistService.updateGlClosingHist(glClosingHistVO);
		status.setComplete();
		return "forward:/gl/glClosingHistList.do";
	}

	/**
	 * 결산작업 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlClosingHist.do")
	public String deleteGlClosingHist(GlClosingHistVO glClosingHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlClosingHist : " + glClosingHistVO.getClosingNo());
		glClosingHistService.deleteGlClosingHist(glClosingHistVO);
		status.setComplete();
		return "forward:/gl/glClosingHistList.do";
	}

}
