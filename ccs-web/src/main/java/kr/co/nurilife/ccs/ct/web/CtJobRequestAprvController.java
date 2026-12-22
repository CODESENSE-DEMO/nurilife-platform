package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtJobRequestAprvService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestAprvVO;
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
 * @Class Name : CtJobRequestAprvController.java
 * @Description : 업무의뢰 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     최동욱         최초생성
 * @ 2014.11.07     정수진         CSR-2014-0380 성능 개선(인덱스 힌트 추가)
 * @ 2017.01.10     임재현         CSR-2017-0524 컬럼 추가에 따른 수정
 * @ 2019.02.04     신미경         CSR-2019-0678 화면 항목 변경
 * @ 2021.11.08     권혁진         CSR-2021-0082 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtJobRequestAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestAprvController.class);

	/** CtJobRequestAprvService */
	@Resource(name = "ctJobRequestAprvService")
	private CtJobRequestAprvService ctJobRequestAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 업무의뢰 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctJobRequestAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctJobRequestAprvList.do")
	public String selectCtJobRequestAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctJobRequestAprvService.selectCtJobRequestAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctJobRequestAprvService.selectCtJobRequestAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctJobRequestAprvList";
	}

	/**
	 * 업무의뢰 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctJobRequestAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtJobRequestAprvView.do")
	public String addCtJobRequestAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctJobRequestAprvVO", new CtJobRequestAprvVO());
		return "ct/ctJobRequestAprvRegister";
	}

	/**
	 * 업무의뢰 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtJobRequestAprv.do", method = RequestMethod.POST)
	public String addCtJobRequestAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtJobRequestAprvVO ctJobRequestAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctJobRequestAprvVO", ctJobRequestAprvVO);
			return "ct/ctJobRequestAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctJobRequestAprvVO.setRegId(loginVO.getUserId());
		ctJobRequestAprvVO.setUpdId(loginVO.getUserId());

		ctJobRequestAprvService.insertCtJobRequestAprv(ctJobRequestAprvVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestAprvList.do";
	}

	/**
	 * 업무의뢰 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctJobRequestAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtJobRequestAprvView.do")
	public String updateCtJobRequestAprvView(@RequestParam("sel_jobReqNo") String jobReqNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtJobRequestAprvVO vo = new CtJobRequestAprvVO();
		vo.setJobReqNo(jobReqNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 ctJobRequestAprvVO
		model.addAttribute(selectCtJobRequestAprv(vo, searchVO));
		return "ct/ctJobRequestAprvRegister";
	}

	/**
	 * 업무의뢰 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctJobRequestAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtJobRequestAprvVO selectCtJobRequestAprv(CtJobRequestAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctJobRequestAprvService.selectCtJobRequestAprv(vo);
	}

	/**
	 * 업무의뢰 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtJobRequestAprv.do")
	public String updateCtJobRequestAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtJobRequestAprvVO ctJobRequestAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctJobRequestAprvVO", ctJobRequestAprvVO);
			return "ct/ctJobRequestAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctJobRequestAprvVO.setUpdId(loginVO.getUserId());

		ctJobRequestAprvService.updateCtJobRequestAprv(ctJobRequestAprvVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestAprvList.do";
	}

	/**
	 * 업무의뢰 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtJobRequestAprv.do")
	public String deleteCtJobRequestAprv(CtJobRequestAprvVO ctJobRequestAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtJobRequestAprv : " + ctJobRequestAprvVO.getJobReqNo());
		ctJobRequestAprvService.deleteCtJobRequestAprv(ctJobRequestAprvVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestAprvList.do";
	}

}
