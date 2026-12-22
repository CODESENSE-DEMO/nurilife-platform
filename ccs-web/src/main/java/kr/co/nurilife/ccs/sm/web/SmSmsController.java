package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmSmsService;
import kr.co.nurilife.ccs.sm.service.SmSmsVO;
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
 * @Class Name : SmSmsController.java
 * @Description : 문자발송 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     박지영         최초생성
 * @ 2017.10.15     정수진         CSR-2017-0837 불필요 로그 정리
 * @ 2020.02.10     최동욱         CSR-2020-0297 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmSmsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmSmsController.class);

	/** SmSmsService */
	@Resource(name = "smSmsService")
	private SmSmsService smSmsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 문자발송 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smSmsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smSmsList.do")
	public String selectSmSmsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smSmsService.selectSmSmsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smSmsService.selectSmSmsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smSmsList";
	}

	/**
	 * 문자발송 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smSmsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmSmsView.do")
	public String addSmSmsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smSmsVO", new SmSmsVO());
		return "sm/smSmsRegister";
	}

	/**
	 * 문자발송을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmSms.do", method = RequestMethod.POST)
	public String addSmSms(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmSmsVO smSmsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smSmsVO", smSmsVO);
			return "sm/smSmsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smSmsVO.setRegId(loginVO.getUserId());
		smSmsVO.setUpdId(loginVO.getUserId());

		smSmsService.insertSmSms(smSmsVO);
		status.setComplete();
		return "forward:/sm/smSmsList.do";
	}

	/**
	 * 문자발송 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smSmsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmSmsView.do")
	public String updateSmSmsView(@RequestParam("sel_smsNo") String smsNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmSmsVO vo = new SmSmsVO();
		vo.setSmsNo(smsNo);
		// 변수명은 CoC 에 따라 smSmsVO
		model.addAttribute(selectSmSms(vo, searchVO));
		return "sm/smSmsRegister";
	}

	/**
	 * 문자발송을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smSmsVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmSmsVO selectSmSms(SmSmsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smSmsService.selectSmSms(vo);
	}

	/**
	 * 문자발송을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmSms.do")
	public String updateSmSms(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmSmsVO smSmsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smSmsVO", smSmsVO);
			return "sm/smSmsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smSmsVO.setUpdId(loginVO.getUserId());

		smSmsService.updateSmSms(smSmsVO);
		status.setComplete();
		return "forward:/sm/smSmsList.do";
	}

	/**
	 * 문자발송을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmSms.do")
	public String deleteSmSms(SmSmsVO smSmsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmSms : " + smSmsVO.getSmsNo());
		smSmsService.deleteSmSms(smSmsVO);
		status.setComplete();
		return "forward:/sm/smSmsList.do";
	}

}
