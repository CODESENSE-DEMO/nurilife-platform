package kr.co.nurilife.fis.ap.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApPayReqService;
import kr.co.nurilife.fis.ap.service.ApPayReqVO;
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
 * @Class Name : ApPayReqController.java
 * @Description : 지급요청 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     신미경         최초생성
 * @ 2015.08.20     박지영         CSR-2015-0512 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApPayReqController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApPayReqController.class);

	/** ApPayReqService */
	@Resource(name = "apPayReqService")
	private ApPayReqService apPayReqService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 지급요청 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ap/apPayReqList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/apPayReqList.do")
	public String selectApPayReqList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = apPayReqService.selectApPayReqList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = apPayReqService.selectApPayReqListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ap/apPayReqList";
	}

	/**
	 * 지급요청 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apPayReqRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/addApPayReqView.do")
	public String addApPayReqView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("apPayReqVO", new ApPayReqVO());
		return "ap/apPayReqRegister";
	}

	/**
	 * 지급요청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apPayReqList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/addApPayReq.do", method = RequestMethod.POST)
	public String addApPayReq(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApPayReqVO apPayReqVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apPayReqVO", apPayReqVO);
			return "ap/apPayReqRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apPayReqVO.setRegId(loginVO.getUserId());
		apPayReqVO.setUpdId(loginVO.getUserId());

		apPayReqService.insertApPayReq(apPayReqVO);
		status.setComplete();
		return "forward:/ap/apPayReqList.do";
	}

	/**
	 * 지급요청 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apPayReqRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApPayReqView.do")
	public String updateApPayReqView(@RequestParam("sel_payReqNo") String payReqNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ApPayReqVO vo = new ApPayReqVO();
		vo.setPayReqNo(payReqNo);
		// 변수명은 CoC 에 따라 apPayReqVO
		model.addAttribute(selectApPayReq(vo, searchVO));
		return "ap/apPayReqRegister";
	}

	/**
	 * 지급요청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("apPayReqVO") - 조회한 정보
	 * @exception Exception
	 */
	public ApPayReqVO selectApPayReq(ApPayReqVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return apPayReqService.selectApPayReq(vo);
	}

	/**
	 * 지급요청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apPayReqList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApPayReq.do")
	public String updateApPayReq(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApPayReqVO apPayReqVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apPayReqVO", apPayReqVO);
			return "ap/apPayReqRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apPayReqVO.setUpdId(loginVO.getUserId());

		apPayReqService.updateApPayReq(apPayReqVO);
		status.setComplete();
		return "forward:/ap/apPayReqList.do";
	}

	/**
	 * 지급요청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apPayReqList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/deleteApPayReq.do")
	public String deleteApPayReq(ApPayReqVO apPayReqVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ApPayReq : " + apPayReqVO.getPayReqNo());
		apPayReqService.deleteApPayReq(apPayReqVO);
		status.setComplete();
		return "forward:/ap/apPayReqList.do";
	}

}
