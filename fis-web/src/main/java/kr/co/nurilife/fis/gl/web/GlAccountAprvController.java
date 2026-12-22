package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlAccountAprvService;
import kr.co.nurilife.fis.gl.service.GlAccountAprvVO;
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
 * @Class Name : GlAccountAprvController.java
 * @Description : 계정과목 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.02     박지영         최초생성
 * @ 2023.03.16     장혜린         CSR-2023-0115 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlAccountAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountAprvController.class);

	/** GlAccountAprvService */
	@Resource(name = "glAccountAprvService")
	private GlAccountAprvService glAccountAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계정과목 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glAccountAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glAccountAprvList.do")
	public String selectGlAccountAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glAccountAprvService.selectGlAccountAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glAccountAprvService.selectGlAccountAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glAccountAprvList";
	}

	/**
	 * 계정과목 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glAccountAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlAccountAprvView.do")
	public String addGlAccountAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glAccountAprvVO", new GlAccountAprvVO());
		return "gl/glAccountAprvRegister";
	}

	/**
	 * 계정과목 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlAccountAprv.do", method = RequestMethod.POST)
	public String addGlAccountAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlAccountAprvVO glAccountAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glAccountAprvVO", glAccountAprvVO);
			return "gl/glAccountAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glAccountAprvVO.setRegId(loginVO.getUserId());
		glAccountAprvVO.setUpdId(loginVO.getUserId());

		glAccountAprvService.insertGlAccountAprv(glAccountAprvVO);
		status.setComplete();
		return "forward:/gl/glAccountAprvList.do";
	}

	/**
	 * 계정과목 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glAccountAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlAccountAprvView.do")
	public String updateGlAccountAprvView(@RequestParam("sel_acctCd") String acctCd, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlAccountAprvVO vo = new GlAccountAprvVO();
		vo.setAcctCd(acctCd);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 glAccountAprvVO
		model.addAttribute(selectGlAccountAprv(vo, searchVO));
		return "gl/glAccountAprvRegister";
	}

	/**
	 * 계정과목 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glAccountAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlAccountAprvVO selectGlAccountAprv(GlAccountAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glAccountAprvService.selectGlAccountAprv(vo);
	}

	/**
	 * 계정과목 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlAccountAprv.do")
	public String updateGlAccountAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlAccountAprvVO glAccountAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glAccountAprvVO", glAccountAprvVO);
			return "gl/glAccountAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glAccountAprvVO.setUpdId(loginVO.getUserId());

		glAccountAprvService.updateGlAccountAprv(glAccountAprvVO);
		status.setComplete();
		return "forward:/gl/glAccountAprvList.do";
	}

	/**
	 * 계정과목 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlAccountAprv.do")
	public String deleteGlAccountAprv(GlAccountAprvVO glAccountAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlAccountAprv : " + glAccountAprvVO.getAcctCd());
		glAccountAprvService.deleteGlAccountAprv(glAccountAprvVO);
		status.setComplete();
		return "forward:/gl/glAccountAprvList.do";
	}

}
