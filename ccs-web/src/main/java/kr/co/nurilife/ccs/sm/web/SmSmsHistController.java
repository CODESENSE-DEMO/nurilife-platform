package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmSmsHistService;
import kr.co.nurilife.ccs.sm.service.SmSmsHistVO;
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
 * @Class Name : SmSmsHistController.java
 * @Description : 문자발송 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     오지은         최초생성
 * @ 2015.10.14     황보람         CSR-2015-0338 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmSmsHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmSmsHistController.class);

	/** SmSmsHistService */
	@Resource(name = "smSmsHistService")
	private SmSmsHistService smSmsHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 문자발송 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smSmsHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smSmsHistList.do")
	public String selectSmSmsHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smSmsHistService.selectSmSmsHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smSmsHistService.selectSmSmsHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smSmsHistList";
	}

	/**
	 * 문자발송 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smSmsHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmSmsHistView.do")
	public String addSmSmsHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smSmsHistVO", new SmSmsHistVO());
		return "sm/smSmsHistRegister";
	}

	/**
	 * 문자발송 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmSmsHist.do", method = RequestMethod.POST)
	public String addSmSmsHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmSmsHistVO smSmsHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smSmsHistVO", smSmsHistVO);
			return "sm/smSmsHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smSmsHistVO.setRegId(loginVO.getUserId());
		smSmsHistVO.setUpdId(loginVO.getUserId());

		smSmsHistService.insertSmSmsHist(smSmsHistVO);
		status.setComplete();
		return "forward:/sm/smSmsHistList.do";
	}

	/**
	 * 문자발송 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smSmsHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmSmsHistView.do")
	public String updateSmSmsHistView(@RequestParam("sel_smsNo") String smsNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmSmsHistVO vo = new SmSmsHistVO();
		vo.setSmsNo(smsNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 smSmsHistVO
		model.addAttribute(selectSmSmsHist(vo, searchVO));
		return "sm/smSmsHistRegister";
	}

	/**
	 * 문자발송 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smSmsHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmSmsHistVO selectSmSmsHist(SmSmsHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smSmsHistService.selectSmSmsHist(vo);
	}

	/**
	 * 문자발송 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmSmsHist.do")
	public String updateSmSmsHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmSmsHistVO smSmsHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smSmsHistVO", smSmsHistVO);
			return "sm/smSmsHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smSmsHistVO.setUpdId(loginVO.getUserId());

		smSmsHistService.updateSmSmsHist(smSmsHistVO);
		status.setComplete();
		return "forward:/sm/smSmsHistList.do";
	}

	/**
	 * 문자발송 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmSmsHist.do")
	public String deleteSmSmsHist(SmSmsHistVO smSmsHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmSmsHist : " + smSmsHistVO.getSmsNo());
		smSmsHistService.deleteSmSmsHist(smSmsHistVO);
		status.setComplete();
		return "forward:/sm/smSmsHistList.do";
	}

}
