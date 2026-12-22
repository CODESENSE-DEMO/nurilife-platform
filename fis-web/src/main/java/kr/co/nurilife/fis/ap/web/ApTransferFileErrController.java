package kr.co.nurilife.fis.ap.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApTransferFileErrService;
import kr.co.nurilife.fis.ap.service.ApTransferFileErrVO;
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
 * @Class Name : ApTransferFileErrController.java
 * @Description : 이체파일 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     윤태식         최초생성
 * @ 2023.12.19     권혁진         CSR-2023-0429 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApTransferFileErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApTransferFileErrController.class);

	/** ApTransferFileErrService */
	@Resource(name = "apTransferFileErrService")
	private ApTransferFileErrService apTransferFileErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이체파일 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ap/apTransferFileErrList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/apTransferFileErrList.do")
	public String selectApTransferFileErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = apTransferFileErrService.selectApTransferFileErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = apTransferFileErrService.selectApTransferFileErrListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ap/apTransferFileErrList";
	}

	/**
	 * 이체파일 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apTransferFileErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/addApTransferFileErrView.do")
	public String addApTransferFileErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("apTransferFileErrVO", new ApTransferFileErrVO());
		return "ap/apTransferFileErrRegister";
	}

	/**
	 * 이체파일 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileErrList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/addApTransferFileErr.do", method = RequestMethod.POST)
	public String addApTransferFileErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApTransferFileErrVO apTransferFileErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apTransferFileErrVO", apTransferFileErrVO);
			return "ap/apTransferFileErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apTransferFileErrVO.setRegId(loginVO.getUserId());
		apTransferFileErrVO.setUpdId(loginVO.getUserId());

		apTransferFileErrService.insertApTransferFileErr(apTransferFileErrVO);
		status.setComplete();
		return "forward:/ap/apTransferFileErrList.do";
	}

	/**
	 * 이체파일 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apTransferFileErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApTransferFileErrView.do")
	public String updateApTransferFileErrView(@RequestParam("sel_transferNo") String transferNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ApTransferFileErrVO vo = new ApTransferFileErrVO();
		vo.setTransferNo(transferNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 apTransferFileErrVO
		model.addAttribute(selectApTransferFileErr(vo, searchVO));
		return "ap/apTransferFileErrRegister";
	}

	/**
	 * 이체파일 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("apTransferFileErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public ApTransferFileErrVO selectApTransferFileErr(ApTransferFileErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return apTransferFileErrService.selectApTransferFileErr(vo);
	}

	/**
	 * 이체파일 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApTransferFileErr.do")
	public String updateApTransferFileErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApTransferFileErrVO apTransferFileErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apTransferFileErrVO", apTransferFileErrVO);
			return "ap/apTransferFileErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apTransferFileErrVO.setUpdId(loginVO.getUserId());

		apTransferFileErrService.updateApTransferFileErr(apTransferFileErrVO);
		status.setComplete();
		return "forward:/ap/apTransferFileErrList.do";
	}

	/**
	 * 이체파일 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/deleteApTransferFileErr.do")
	public String deleteApTransferFileErr(ApTransferFileErrVO apTransferFileErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ApTransferFileErr : " + apTransferFileErrVO.getTransferNo());
		apTransferFileErrService.deleteApTransferFileErr(apTransferFileErrVO);
		status.setComplete();
		return "forward:/ap/apTransferFileErrList.do";
	}

}
