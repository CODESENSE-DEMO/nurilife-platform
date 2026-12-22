package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsIbnrCrctService;
import kr.co.nurilife.fis.rs.service.RsIbnrCrctVO;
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
 * @Class Name : RsIbnrCrctController.java
 * @Description : 미보고발생손해액 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     윤태식         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsIbnrCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrCrctController.class);

	/** RsIbnrCrctService */
	@Resource(name = "rsIbnrCrctService")
	private RsIbnrCrctService rsIbnrCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 미보고발생손해액 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsIbnrCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsIbnrCrctList.do")
	public String selectRsIbnrCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsIbnrCrctService.selectRsIbnrCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsIbnrCrctService.selectRsIbnrCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsIbnrCrctList";
	}

	/**
	 * 미보고발생손해액 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsIbnrCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsIbnrCrctView.do")
	public String addRsIbnrCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsIbnrCrctVO", new RsIbnrCrctVO());
		return "rs/rsIbnrCrctRegister";
	}

	/**
	 * 미보고발생손해액 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsIbnrCrct.do", method = RequestMethod.POST)
	public String addRsIbnrCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsIbnrCrctVO rsIbnrCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsIbnrCrctVO", rsIbnrCrctVO);
			return "rs/rsIbnrCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsIbnrCrctVO.setRegId(loginVO.getUserId());
		rsIbnrCrctVO.setUpdId(loginVO.getUserId());

		rsIbnrCrctService.insertRsIbnrCrct(rsIbnrCrctVO);
		status.setComplete();
		return "forward:/rs/rsIbnrCrctList.do";
	}

	/**
	 * 미보고발생손해액 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsIbnrCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsIbnrCrctView.do")
	public String updateRsIbnrCrctView(@RequestParam("sel_ibnrNo") String ibnrNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsIbnrCrctVO vo = new RsIbnrCrctVO();
		vo.setIbnrNo(ibnrNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 rsIbnrCrctVO
		model.addAttribute(selectRsIbnrCrct(vo, searchVO));
		return "rs/rsIbnrCrctRegister";
	}

	/**
	 * 미보고발생손해액 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsIbnrCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsIbnrCrctVO selectRsIbnrCrct(RsIbnrCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsIbnrCrctService.selectRsIbnrCrct(vo);
	}

	/**
	 * 미보고발생손해액 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsIbnrCrct.do")
	public String updateRsIbnrCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsIbnrCrctVO rsIbnrCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsIbnrCrctVO", rsIbnrCrctVO);
			return "rs/rsIbnrCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsIbnrCrctVO.setUpdId(loginVO.getUserId());

		rsIbnrCrctService.updateRsIbnrCrct(rsIbnrCrctVO);
		status.setComplete();
		return "forward:/rs/rsIbnrCrctList.do";
	}

	/**
	 * 미보고발생손해액 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsIbnrCrct.do")
	public String deleteRsIbnrCrct(RsIbnrCrctVO rsIbnrCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsIbnrCrct : " + rsIbnrCrctVO.getIbnrNo());
		rsIbnrCrctService.deleteRsIbnrCrct(rsIbnrCrctVO);
		status.setComplete();
		return "forward:/rs/rsIbnrCrctList.do";
	}

}
