package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmSmsErrService;
import kr.co.nurilife.ccs.sm.service.SmSmsErrVO;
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
 * @Class Name : SmSmsErrController.java
 * @Description : 문자발송 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     한승우         최초생성
 * @ 2016.02.16     장혜린         CSR-2016-0426 성능 개선(인덱스 힌트 추가)
 * @ 2018.06.05     최동욱         CSR-2018-0684 컬럼 추가에 따른 수정
 * @ 2021.01.28     정수진         CSR-2021-0519 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmSmsErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmSmsErrController.class);

	/** SmSmsErrService */
	@Resource(name = "smSmsErrService")
	private SmSmsErrService smSmsErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 문자발송 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smSmsErrList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smSmsErrList.do")
	public String selectSmSmsErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smSmsErrService.selectSmSmsErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smSmsErrService.selectSmSmsErrListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smSmsErrList";
	}

	/**
	 * 문자발송 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smSmsErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmSmsErrView.do")
	public String addSmSmsErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smSmsErrVO", new SmSmsErrVO());
		return "sm/smSmsErrRegister";
	}

	/**
	 * 문자발송 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsErrList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmSmsErr.do", method = RequestMethod.POST)
	public String addSmSmsErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmSmsErrVO smSmsErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smSmsErrVO", smSmsErrVO);
			return "sm/smSmsErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smSmsErrVO.setRegId(loginVO.getUserId());
		smSmsErrVO.setUpdId(loginVO.getUserId());

		smSmsErrService.insertSmSmsErr(smSmsErrVO);
		status.setComplete();
		return "forward:/sm/smSmsErrList.do";
	}

	/**
	 * 문자발송 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smSmsErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmSmsErrView.do")
	public String updateSmSmsErrView(@RequestParam("sel_smsNo") String smsNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmSmsErrVO vo = new SmSmsErrVO();
		vo.setSmsNo(smsNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 smSmsErrVO
		model.addAttribute(selectSmSmsErr(vo, searchVO));
		return "sm/smSmsErrRegister";
	}

	/**
	 * 문자발송 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smSmsErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmSmsErrVO selectSmSmsErr(SmSmsErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smSmsErrService.selectSmSmsErr(vo);
	}

	/**
	 * 문자발송 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmSmsErr.do")
	public String updateSmSmsErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmSmsErrVO smSmsErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smSmsErrVO", smSmsErrVO);
			return "sm/smSmsErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smSmsErrVO.setUpdId(loginVO.getUserId());

		smSmsErrService.updateSmSmsErr(smSmsErrVO);
		status.setComplete();
		return "forward:/sm/smSmsErrList.do";
	}

	/**
	 * 문자발송 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmSmsErr.do")
	public String deleteSmSmsErr(SmSmsErrVO smSmsErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmSmsErr : " + smSmsErrVO.getSmsNo());
		smSmsErrService.deleteSmSmsErr(smSmsErrVO);
		status.setComplete();
		return "forward:/sm/smSmsErrList.do";
	}

}
