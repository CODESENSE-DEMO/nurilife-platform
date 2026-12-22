package kr.co.nurilife.fis.ap.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApPayReqNotiService;
import kr.co.nurilife.fis.ap.service.ApPayReqNotiVO;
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
 * @Class Name : ApPayReqNotiController.java
 * @Description : 지급요청 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     황보람         최초생성
 * @ 2015.02.09     임재현         CSR-2015-0895 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApPayReqNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApPayReqNotiController.class);

	/** ApPayReqNotiService */
	@Resource(name = "apPayReqNotiService")
	private ApPayReqNotiService apPayReqNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 지급요청 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ap/apPayReqNotiList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/apPayReqNotiList.do")
	public String selectApPayReqNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = apPayReqNotiService.selectApPayReqNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = apPayReqNotiService.selectApPayReqNotiListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ap/apPayReqNotiList";
	}

	/**
	 * 지급요청 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apPayReqNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/addApPayReqNotiView.do")
	public String addApPayReqNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("apPayReqNotiVO", new ApPayReqNotiVO());
		return "ap/apPayReqNotiRegister";
	}

	/**
	 * 지급요청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apPayReqNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/addApPayReqNoti.do", method = RequestMethod.POST)
	public String addApPayReqNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApPayReqNotiVO apPayReqNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apPayReqNotiVO", apPayReqNotiVO);
			return "ap/apPayReqNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apPayReqNotiVO.setRegId(loginVO.getUserId());
		apPayReqNotiVO.setUpdId(loginVO.getUserId());

		apPayReqNotiService.insertApPayReqNoti(apPayReqNotiVO);
		status.setComplete();
		return "forward:/ap/apPayReqNotiList.do";
	}

	/**
	 * 지급요청 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apPayReqNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApPayReqNotiView.do")
	public String updateApPayReqNotiView(@RequestParam("sel_payReqNo") String payReqNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ApPayReqNotiVO vo = new ApPayReqNotiVO();
		vo.setPayReqNo(payReqNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 apPayReqNotiVO
		model.addAttribute(selectApPayReqNoti(vo, searchVO));
		return "ap/apPayReqNotiRegister";
	}

	/**
	 * 지급요청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("apPayReqNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public ApPayReqNotiVO selectApPayReqNoti(ApPayReqNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return apPayReqNotiService.selectApPayReqNoti(vo);
	}

	/**
	 * 지급요청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apPayReqNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApPayReqNoti.do")
	public String updateApPayReqNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApPayReqNotiVO apPayReqNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apPayReqNotiVO", apPayReqNotiVO);
			return "ap/apPayReqNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apPayReqNotiVO.setUpdId(loginVO.getUserId());

		apPayReqNotiService.updateApPayReqNoti(apPayReqNotiVO);
		status.setComplete();
		return "forward:/ap/apPayReqNotiList.do";
	}

	/**
	 * 지급요청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apPayReqNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/deleteApPayReqNoti.do")
	public String deleteApPayReqNoti(ApPayReqNotiVO apPayReqNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ApPayReqNoti : " + apPayReqNotiVO.getPayReqNo());
		apPayReqNotiService.deleteApPayReqNoti(apPayReqNotiVO);
		status.setComplete();
		return "forward:/ap/apPayReqNotiList.do";
	}

}
