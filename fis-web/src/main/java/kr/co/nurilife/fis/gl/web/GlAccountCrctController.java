package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlAccountCrctService;
import kr.co.nurilife.fis.gl.service.GlAccountCrctVO;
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
 * @Class Name : GlAccountCrctController.java
 * @Description : 계정과목 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     임재현         최초생성
 * @ 2018.06.08     임재현         CSR-2018-0570 개인정보 마스킹 적용
 * @ 2019.04.12     신미경         CSR-2019-0082 금감원 지적사항 반영
 * @ 2020.07.03     박지영         CSR-2020-0885 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlAccountCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountCrctController.class);

	/** GlAccountCrctService */
	@Resource(name = "glAccountCrctService")
	private GlAccountCrctService glAccountCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계정과목 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glAccountCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glAccountCrctList.do")
	public String selectGlAccountCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glAccountCrctService.selectGlAccountCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glAccountCrctService.selectGlAccountCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glAccountCrctList";
	}

	/**
	 * 계정과목 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glAccountCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlAccountCrctView.do")
	public String addGlAccountCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glAccountCrctVO", new GlAccountCrctVO());
		return "gl/glAccountCrctRegister";
	}

	/**
	 * 계정과목 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlAccountCrct.do", method = RequestMethod.POST)
	public String addGlAccountCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlAccountCrctVO glAccountCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glAccountCrctVO", glAccountCrctVO);
			return "gl/glAccountCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glAccountCrctVO.setRegId(loginVO.getUserId());
		glAccountCrctVO.setUpdId(loginVO.getUserId());

		glAccountCrctService.insertGlAccountCrct(glAccountCrctVO);
		status.setComplete();
		return "forward:/gl/glAccountCrctList.do";
	}

	/**
	 * 계정과목 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glAccountCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlAccountCrctView.do")
	public String updateGlAccountCrctView(@RequestParam("sel_acctCd") String acctCd, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlAccountCrctVO vo = new GlAccountCrctVO();
		vo.setAcctCd(acctCd);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 glAccountCrctVO
		model.addAttribute(selectGlAccountCrct(vo, searchVO));
		return "gl/glAccountCrctRegister";
	}

	/**
	 * 계정과목 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glAccountCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlAccountCrctVO selectGlAccountCrct(GlAccountCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glAccountCrctService.selectGlAccountCrct(vo);
	}

	/**
	 * 계정과목 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlAccountCrct.do")
	public String updateGlAccountCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlAccountCrctVO glAccountCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glAccountCrctVO", glAccountCrctVO);
			return "gl/glAccountCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glAccountCrctVO.setUpdId(loginVO.getUserId());

		glAccountCrctService.updateGlAccountCrct(glAccountCrctVO);
		status.setComplete();
		return "forward:/gl/glAccountCrctList.do";
	}

	/**
	 * 계정과목 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glAccountCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlAccountCrct.do")
	public String deleteGlAccountCrct(GlAccountCrctVO glAccountCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlAccountCrct : " + glAccountCrctVO.getAcctCd());
		glAccountCrctService.deleteGlAccountCrct(glAccountCrctVO);
		status.setComplete();
		return "forward:/gl/glAccountCrctList.do";
	}

}
