package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqInquiryErrService;
import kr.co.nurilife.cpt.rq.service.RqInquiryErrVO;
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
 * @Class Name : RqInquiryErrController.java
 * @Description : 온라인문의 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     권혁진         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqInquiryErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryErrController.class);

	/** RqInquiryErrService */
	@Resource(name = "rqInquiryErrService")
	private RqInquiryErrService rqInquiryErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 온라인문의 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqInquiryErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqInquiryErr/list.do")
	public String retrieveRqInquiryErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqInquiryErrService.retrieveRqInquiryErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqInquiryErrService.retrieveRqInquiryErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqInquiryErr/list";
	}

	/**
	 * 온라인문의 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqInquiryErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryErr/form.do")
	public String addRqInquiryErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqInquiryErrVO", new RqInquiryErrVO());
		return "rq/rqInquiryErr/form";
	}

	/**
	 * 온라인문의 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqInquiryErr/regist.do", method = RequestMethod.POST)
	public String addRqInquiryErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqInquiryErrVO rqInquiryErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqInquiryErrVO", rqInquiryErrVO);
			return "rq/rqInquiryErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqInquiryErrVO.setRegId(loginVO.getUserId());
		rqInquiryErrVO.setUpdId(loginVO.getUserId());

		rqInquiryErrService.registRqInquiryErr(rqInquiryErrVO);
		status.setComplete();
		return "forward:/rq/rqInquiryErr/list.do";
	}

	/**
	 * 온라인문의 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqInquiryErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryErr/detail.do")
	public String updateRqInquiryErrView(@RequestParam("sel_inquiryNo") String inquiryNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqInquiryErrVO vo = new RqInquiryErrVO();
		vo.setInquiryNo(inquiryNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 rqInquiryErrVO
		model.addAttribute(retrieveRqInquiryErr(vo, searchVO));
		return "rq/rqInquiryErr/form";
	}

	/**
	 * 온라인문의 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqInquiryErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqInquiryErrVO retrieveRqInquiryErr(RqInquiryErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqInquiryErrService.retrieveRqInquiryErr(vo);
	}

	/**
	 * 온라인문의 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryErr/modify.do")
	public String updateRqInquiryErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqInquiryErrVO rqInquiryErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqInquiryErrVO", rqInquiryErrVO);
			return "rq/rqInquiryErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqInquiryErrVO.setUpdId(loginVO.getUserId());

		rqInquiryErrService.modifyRqInquiryErr(rqInquiryErrVO);
		status.setComplete();
		return "forward:/rq/rqInquiryErr/list.do";
	}

	/**
	 * 온라인문의 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryErr/remove.do")
	public String deleteRqInquiryErr(RqInquiryErrVO rqInquiryErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqInquiryErr : " + rqInquiryErrVO.getInquiryNo());
		rqInquiryErrService.removeRqInquiryErr(rqInquiryErrVO);
		status.setComplete();
		return "forward:/rq/rqInquiryErr/list.do";
	}

}
