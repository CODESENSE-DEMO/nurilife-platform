package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmTemplateCrctService;
import kr.co.nurilife.ccs.sm.service.SmTemplateCrctVO;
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
 * @Class Name : SmTemplateCrctController.java
 * @Description : 메시지템플릿 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     이정민         최초생성
 * @ 2019.07.06     강민호         CSR-2019-0114 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmTemplateCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateCrctController.class);

	/** SmTemplateCrctService */
	@Resource(name = "smTemplateCrctService")
	private SmTemplateCrctService smTemplateCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 메시지템플릿 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smTemplateCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smTemplateCrctList.do")
	public String selectSmTemplateCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smTemplateCrctService.selectSmTemplateCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smTemplateCrctService.selectSmTemplateCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smTemplateCrctList";
	}

	/**
	 * 메시지템플릿 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smTemplateCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmTemplateCrctView.do")
	public String addSmTemplateCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smTemplateCrctVO", new SmTemplateCrctVO());
		return "sm/smTemplateCrctRegister";
	}

	/**
	 * 메시지템플릿 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmTemplateCrct.do", method = RequestMethod.POST)
	public String addSmTemplateCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmTemplateCrctVO smTemplateCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smTemplateCrctVO", smTemplateCrctVO);
			return "sm/smTemplateCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smTemplateCrctVO.setRegId(loginVO.getUserId());
		smTemplateCrctVO.setUpdId(loginVO.getUserId());

		smTemplateCrctService.insertSmTemplateCrct(smTemplateCrctVO);
		status.setComplete();
		return "forward:/sm/smTemplateCrctList.do";
	}

	/**
	 * 메시지템플릿 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smTemplateCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmTemplateCrctView.do")
	public String updateSmTemplateCrctView(@RequestParam("sel_templateNo") String templateNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmTemplateCrctVO vo = new SmTemplateCrctVO();
		vo.setTemplateNo(templateNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 smTemplateCrctVO
		model.addAttribute(selectSmTemplateCrct(vo, searchVO));
		return "sm/smTemplateCrctRegister";
	}

	/**
	 * 메시지템플릿 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smTemplateCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmTemplateCrctVO selectSmTemplateCrct(SmTemplateCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smTemplateCrctService.selectSmTemplateCrct(vo);
	}

	/**
	 * 메시지템플릿 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmTemplateCrct.do")
	public String updateSmTemplateCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmTemplateCrctVO smTemplateCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smTemplateCrctVO", smTemplateCrctVO);
			return "sm/smTemplateCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smTemplateCrctVO.setUpdId(loginVO.getUserId());

		smTemplateCrctService.updateSmTemplateCrct(smTemplateCrctVO);
		status.setComplete();
		return "forward:/sm/smTemplateCrctList.do";
	}

	/**
	 * 메시지템플릿 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmTemplateCrct.do")
	public String deleteSmTemplateCrct(SmTemplateCrctVO smTemplateCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmTemplateCrct : " + smTemplateCrctVO.getTemplateNo());
		smTemplateCrctService.deleteSmTemplateCrct(smTemplateCrctVO);
		status.setComplete();
		return "forward:/sm/smTemplateCrctList.do";
	}

}
