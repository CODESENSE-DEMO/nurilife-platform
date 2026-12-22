package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlClosingReconService;
import kr.co.nurilife.fis.gl.service.GlClosingReconVO;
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
 * @Class Name : GlClosingReconController.java
 * @Description : 결산작업 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     김성훈         최초생성
 * @ 2019.11.04     장혜린         CSR-2019-0411 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlClosingReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlClosingReconController.class);

	/** GlClosingReconService */
	@Resource(name = "glClosingReconService")
	private GlClosingReconService glClosingReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 결산작업 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glClosingReconList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glClosingReconList.do")
	public String selectGlClosingReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glClosingReconService.selectGlClosingReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glClosingReconService.selectGlClosingReconListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glClosingReconList";
	}

	/**
	 * 결산작업 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glClosingReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlClosingReconView.do")
	public String addGlClosingReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glClosingReconVO", new GlClosingReconVO());
		return "gl/glClosingReconRegister";
	}

	/**
	 * 결산작업 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingReconList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlClosingRecon.do", method = RequestMethod.POST)
	public String addGlClosingRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlClosingReconVO glClosingReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glClosingReconVO", glClosingReconVO);
			return "gl/glClosingReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glClosingReconVO.setRegId(loginVO.getUserId());
		glClosingReconVO.setUpdId(loginVO.getUserId());

		glClosingReconService.insertGlClosingRecon(glClosingReconVO);
		status.setComplete();
		return "forward:/gl/glClosingReconList.do";
	}

	/**
	 * 결산작업 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glClosingReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlClosingReconView.do")
	public String updateGlClosingReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlClosingReconVO vo = new GlClosingReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 glClosingReconVO
		model.addAttribute(selectGlClosingRecon(vo, searchVO));
		return "gl/glClosingReconRegister";
	}

	/**
	 * 결산작업 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glClosingReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlClosingReconVO selectGlClosingRecon(GlClosingReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glClosingReconService.selectGlClosingRecon(vo);
	}

	/**
	 * 결산작업 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlClosingRecon.do")
	public String updateGlClosingRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlClosingReconVO glClosingReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glClosingReconVO", glClosingReconVO);
			return "gl/glClosingReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glClosingReconVO.setUpdId(loginVO.getUserId());

		glClosingReconService.updateGlClosingRecon(glClosingReconVO);
		status.setComplete();
		return "forward:/gl/glClosingReconList.do";
	}

	/**
	 * 결산작업 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlClosingRecon.do")
	public String deleteGlClosingRecon(GlClosingReconVO glClosingReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlClosingRecon : " + glClosingReconVO.getReconDt());
		glClosingReconService.deleteGlClosingRecon(glClosingReconVO);
		status.setComplete();
		return "forward:/gl/glClosingReconList.do";
	}

}
