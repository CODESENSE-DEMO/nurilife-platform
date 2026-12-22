package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqInquiryNotiService;
import kr.co.nurilife.cpt.rq.service.RqInquiryNotiVO;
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
 * @Class Name : RqInquiryNotiController.java
 * @Description : 온라인문의 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     임재현         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqInquiryNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryNotiController.class);

	/** RqInquiryNotiService */
	@Resource(name = "rqInquiryNotiService")
	private RqInquiryNotiService rqInquiryNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 온라인문의 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqInquiryNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqInquiryNoti/list.do")
	public String retrieveRqInquiryNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqInquiryNotiService.retrieveRqInquiryNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqInquiryNotiService.retrieveRqInquiryNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqInquiryNoti/list";
	}

	/**
	 * 온라인문의 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqInquiryNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryNoti/form.do")
	public String addRqInquiryNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqInquiryNotiVO", new RqInquiryNotiVO());
		return "rq/rqInquiryNoti/form";
	}

	/**
	 * 온라인문의 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqInquiryNoti/regist.do", method = RequestMethod.POST)
	public String addRqInquiryNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqInquiryNotiVO rqInquiryNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqInquiryNotiVO", rqInquiryNotiVO);
			return "rq/rqInquiryNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqInquiryNotiVO.setRegId(loginVO.getUserId());
		rqInquiryNotiVO.setUpdId(loginVO.getUserId());

		rqInquiryNotiService.registRqInquiryNoti(rqInquiryNotiVO);
		status.setComplete();
		return "forward:/rq/rqInquiryNoti/list.do";
	}

	/**
	 * 온라인문의 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqInquiryNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryNoti/detail.do")
	public String updateRqInquiryNotiView(@RequestParam("sel_inquiryNo") String inquiryNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqInquiryNotiVO vo = new RqInquiryNotiVO();
		vo.setInquiryNo(inquiryNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 rqInquiryNotiVO
		model.addAttribute(retrieveRqInquiryNoti(vo, searchVO));
		return "rq/rqInquiryNoti/form";
	}

	/**
	 * 온라인문의 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqInquiryNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqInquiryNotiVO retrieveRqInquiryNoti(RqInquiryNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqInquiryNotiService.retrieveRqInquiryNoti(vo);
	}

	/**
	 * 온라인문의 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryNoti/modify.do")
	public String updateRqInquiryNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqInquiryNotiVO rqInquiryNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqInquiryNotiVO", rqInquiryNotiVO);
			return "rq/rqInquiryNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqInquiryNotiVO.setUpdId(loginVO.getUserId());

		rqInquiryNotiService.modifyRqInquiryNoti(rqInquiryNotiVO);
		status.setComplete();
		return "forward:/rq/rqInquiryNoti/list.do";
	}

	/**
	 * 온라인문의 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryNoti/remove.do")
	public String deleteRqInquiryNoti(RqInquiryNotiVO rqInquiryNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqInquiryNoti : " + rqInquiryNotiVO.getInquiryNo());
		rqInquiryNotiService.removeRqInquiryNoti(rqInquiryNotiVO);
		status.setComplete();
		return "forward:/rq/rqInquiryNoti/list.do";
	}

}
