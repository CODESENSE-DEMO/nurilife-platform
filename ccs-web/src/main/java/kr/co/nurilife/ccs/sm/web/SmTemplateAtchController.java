package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmTemplateAtchService;
import kr.co.nurilife.ccs.sm.service.SmTemplateAtchVO;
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
 * @Class Name : SmTemplateAtchController.java
 * @Description : 메시지템플릿 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     박지영         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmTemplateAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateAtchController.class);

	/** SmTemplateAtchService */
	@Resource(name = "smTemplateAtchService")
	private SmTemplateAtchService smTemplateAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 메시지템플릿 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smTemplateAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smTemplateAtchList.do")
	public String selectSmTemplateAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smTemplateAtchService.selectSmTemplateAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smTemplateAtchService.selectSmTemplateAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smTemplateAtchList";
	}

	/**
	 * 메시지템플릿 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smTemplateAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmTemplateAtchView.do")
	public String addSmTemplateAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smTemplateAtchVO", new SmTemplateAtchVO());
		return "sm/smTemplateAtchRegister";
	}

	/**
	 * 메시지템플릿 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmTemplateAtch.do", method = RequestMethod.POST)
	public String addSmTemplateAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmTemplateAtchVO smTemplateAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smTemplateAtchVO", smTemplateAtchVO);
			return "sm/smTemplateAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smTemplateAtchVO.setRegId(loginVO.getUserId());
		smTemplateAtchVO.setUpdId(loginVO.getUserId());

		smTemplateAtchService.insertSmTemplateAtch(smTemplateAtchVO);
		status.setComplete();
		return "forward:/sm/smTemplateAtchList.do";
	}

	/**
	 * 메시지템플릿 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smTemplateAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmTemplateAtchView.do")
	public String updateSmTemplateAtchView(@RequestParam("sel_templateNo") String templateNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmTemplateAtchVO vo = new SmTemplateAtchVO();
		vo.setTemplateNo(templateNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 smTemplateAtchVO
		model.addAttribute(selectSmTemplateAtch(vo, searchVO));
		return "sm/smTemplateAtchRegister";
	}

	/**
	 * 메시지템플릿 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smTemplateAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmTemplateAtchVO selectSmTemplateAtch(SmTemplateAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smTemplateAtchService.selectSmTemplateAtch(vo);
	}

	/**
	 * 메시지템플릿 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmTemplateAtch.do")
	public String updateSmTemplateAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmTemplateAtchVO smTemplateAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smTemplateAtchVO", smTemplateAtchVO);
			return "sm/smTemplateAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smTemplateAtchVO.setUpdId(loginVO.getUserId());

		smTemplateAtchService.updateSmTemplateAtch(smTemplateAtchVO);
		status.setComplete();
		return "forward:/sm/smTemplateAtchList.do";
	}

	/**
	 * 메시지템플릿 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmTemplateAtch.do")
	public String deleteSmTemplateAtch(SmTemplateAtchVO smTemplateAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmTemplateAtch : " + smTemplateAtchVO.getTemplateNo());
		smTemplateAtchService.deleteSmTemplateAtch(smTemplateAtchVO);
		status.setComplete();
		return "forward:/sm/smTemplateAtchList.do";
	}

}
