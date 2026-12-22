package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmTemplateHistService;
import kr.co.nurilife.ccs.sm.service.SmTemplateHistVO;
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
 * @Class Name : SmTemplateHistController.java
 * @Description : 메시지템플릿 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     장혜린         최초생성
 * @ 2023.08.05     박지영         CSR-2023-0774 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmTemplateHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateHistController.class);

	/** SmTemplateHistService */
	@Resource(name = "smTemplateHistService")
	private SmTemplateHistService smTemplateHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 메시지템플릿 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smTemplateHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smTemplateHistList.do")
	public String selectSmTemplateHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smTemplateHistService.selectSmTemplateHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smTemplateHistService.selectSmTemplateHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smTemplateHistList";
	}

	/**
	 * 메시지템플릿 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smTemplateHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmTemplateHistView.do")
	public String addSmTemplateHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smTemplateHistVO", new SmTemplateHistVO());
		return "sm/smTemplateHistRegister";
	}

	/**
	 * 메시지템플릿 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmTemplateHist.do", method = RequestMethod.POST)
	public String addSmTemplateHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmTemplateHistVO smTemplateHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smTemplateHistVO", smTemplateHistVO);
			return "sm/smTemplateHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smTemplateHistVO.setRegId(loginVO.getUserId());
		smTemplateHistVO.setUpdId(loginVO.getUserId());

		smTemplateHistService.insertSmTemplateHist(smTemplateHistVO);
		status.setComplete();
		return "forward:/sm/smTemplateHistList.do";
	}

	/**
	 * 메시지템플릿 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smTemplateHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmTemplateHistView.do")
	public String updateSmTemplateHistView(@RequestParam("sel_templateNo") String templateNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmTemplateHistVO vo = new SmTemplateHistVO();
		vo.setTemplateNo(templateNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 smTemplateHistVO
		model.addAttribute(selectSmTemplateHist(vo, searchVO));
		return "sm/smTemplateHistRegister";
	}

	/**
	 * 메시지템플릿 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smTemplateHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmTemplateHistVO selectSmTemplateHist(SmTemplateHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smTemplateHistService.selectSmTemplateHist(vo);
	}

	/**
	 * 메시지템플릿 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmTemplateHist.do")
	public String updateSmTemplateHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmTemplateHistVO smTemplateHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smTemplateHistVO", smTemplateHistVO);
			return "sm/smTemplateHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smTemplateHistVO.setUpdId(loginVO.getUserId());

		smTemplateHistService.updateSmTemplateHist(smTemplateHistVO);
		status.setComplete();
		return "forward:/sm/smTemplateHistList.do";
	}

	/**
	 * 메시지템플릿 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmTemplateHist.do")
	public String deleteSmTemplateHist(SmTemplateHistVO smTemplateHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmTemplateHist : " + smTemplateHistVO.getTemplateNo());
		smTemplateHistService.deleteSmTemplateHist(smTemplateHistVO);
		status.setComplete();
		return "forward:/sm/smTemplateHistList.do";
	}

}
