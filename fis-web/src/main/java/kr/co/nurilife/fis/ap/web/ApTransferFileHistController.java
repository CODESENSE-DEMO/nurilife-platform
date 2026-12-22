package kr.co.nurilife.fis.ap.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApTransferFileHistService;
import kr.co.nurilife.fis.ap.service.ApTransferFileHistVO;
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
 * @Class Name : ApTransferFileHistController.java
 * @Description : 이체파일 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     오지은         최초생성
 * @ 2021.09.09     이정민         CSR-2021-0595 컬럼 추가에 따른 수정
 * @ 2022.11.28     박지영         CSR-2022-0476 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApTransferFileHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApTransferFileHistController.class);

	/** ApTransferFileHistService */
	@Resource(name = "apTransferFileHistService")
	private ApTransferFileHistService apTransferFileHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이체파일 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ap/apTransferFileHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/apTransferFileHistList.do")
	public String selectApTransferFileHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = apTransferFileHistService.selectApTransferFileHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = apTransferFileHistService.selectApTransferFileHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ap/apTransferFileHistList";
	}

	/**
	 * 이체파일 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apTransferFileHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/addApTransferFileHistView.do")
	public String addApTransferFileHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("apTransferFileHistVO", new ApTransferFileHistVO());
		return "ap/apTransferFileHistRegister";
	}

	/**
	 * 이체파일 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/addApTransferFileHist.do", method = RequestMethod.POST)
	public String addApTransferFileHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApTransferFileHistVO apTransferFileHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apTransferFileHistVO", apTransferFileHistVO);
			return "ap/apTransferFileHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apTransferFileHistVO.setRegId(loginVO.getUserId());
		apTransferFileHistVO.setUpdId(loginVO.getUserId());

		apTransferFileHistService.insertApTransferFileHist(apTransferFileHistVO);
		status.setComplete();
		return "forward:/ap/apTransferFileHistList.do";
	}

	/**
	 * 이체파일 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apTransferFileHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApTransferFileHistView.do")
	public String updateApTransferFileHistView(@RequestParam("sel_transferNo") String transferNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ApTransferFileHistVO vo = new ApTransferFileHistVO();
		vo.setTransferNo(transferNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 apTransferFileHistVO
		model.addAttribute(selectApTransferFileHist(vo, searchVO));
		return "ap/apTransferFileHistRegister";
	}

	/**
	 * 이체파일 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("apTransferFileHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public ApTransferFileHistVO selectApTransferFileHist(ApTransferFileHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return apTransferFileHistService.selectApTransferFileHist(vo);
	}

	/**
	 * 이체파일 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApTransferFileHist.do")
	public String updateApTransferFileHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApTransferFileHistVO apTransferFileHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apTransferFileHistVO", apTransferFileHistVO);
			return "ap/apTransferFileHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apTransferFileHistVO.setUpdId(loginVO.getUserId());

		apTransferFileHistService.updateApTransferFileHist(apTransferFileHistVO);
		status.setComplete();
		return "forward:/ap/apTransferFileHistList.do";
	}

	/**
	 * 이체파일 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/deleteApTransferFileHist.do")
	public String deleteApTransferFileHist(ApTransferFileHistVO apTransferFileHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ApTransferFileHist : " + apTransferFileHistVO.getTransferNo());
		apTransferFileHistService.deleteApTransferFileHist(apTransferFileHistVO);
		status.setComplete();
		return "forward:/ap/apTransferFileHistList.do";
	}

}
