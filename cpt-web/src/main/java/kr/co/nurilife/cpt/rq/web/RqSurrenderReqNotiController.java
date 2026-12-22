package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqNotiService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqNotiVO;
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
 * @Class Name : RqSurrenderReqNotiController.java
 * @Description : 해약신청 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     강민호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqSurrenderReqNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqNotiController.class);

	/** RqSurrenderReqNotiService */
	@Resource(name = "rqSurrenderReqNotiService")
	private RqSurrenderReqNotiService rqSurrenderReqNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해약신청 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqSurrenderReqNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqSurrenderReqNoti/list.do")
	public String retrieveRqSurrenderReqNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqSurrenderReqNotiService.retrieveRqSurrenderReqNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqSurrenderReqNotiService.retrieveRqSurrenderReqNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqSurrenderReqNoti/list";
	}

	/**
	 * 해약신청 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqSurrenderReqNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqNoti/form.do")
	public String addRqSurrenderReqNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqSurrenderReqNotiVO", new RqSurrenderReqNotiVO());
		return "rq/rqSurrenderReqNoti/form";
	}

	/**
	 * 해약신청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqSurrenderReqNoti/regist.do", method = RequestMethod.POST)
	public String addRqSurrenderReqNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqSurrenderReqNotiVO rqSurrenderReqNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqSurrenderReqNotiVO", rqSurrenderReqNotiVO);
			return "rq/rqSurrenderReqNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqSurrenderReqNotiVO.setRegId(loginVO.getUserId());
		rqSurrenderReqNotiVO.setUpdId(loginVO.getUserId());

		rqSurrenderReqNotiService.registRqSurrenderReqNoti(rqSurrenderReqNotiVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqNoti/list.do";
	}

	/**
	 * 해약신청 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqSurrenderReqNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqNoti/detail.do")
	public String updateRqSurrenderReqNotiView(@RequestParam("sel_surrReqNo") String surrReqNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqSurrenderReqNotiVO vo = new RqSurrenderReqNotiVO();
		vo.setSurrReqNo(surrReqNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 rqSurrenderReqNotiVO
		model.addAttribute(retrieveRqSurrenderReqNoti(vo, searchVO));
		return "rq/rqSurrenderReqNoti/form";
	}

	/**
	 * 해약신청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqSurrenderReqNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqSurrenderReqNotiVO retrieveRqSurrenderReqNoti(RqSurrenderReqNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqSurrenderReqNotiService.retrieveRqSurrenderReqNoti(vo);
	}

	/**
	 * 해약신청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqNoti/modify.do")
	public String updateRqSurrenderReqNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqSurrenderReqNotiVO rqSurrenderReqNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqSurrenderReqNotiVO", rqSurrenderReqNotiVO);
			return "rq/rqSurrenderReqNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqSurrenderReqNotiVO.setUpdId(loginVO.getUserId());

		rqSurrenderReqNotiService.modifyRqSurrenderReqNoti(rqSurrenderReqNotiVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqNoti/list.do";
	}

	/**
	 * 해약신청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqNoti/remove.do")
	public String deleteRqSurrenderReqNoti(RqSurrenderReqNotiVO rqSurrenderReqNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqSurrenderReqNoti : " + rqSurrenderReqNotiVO.getSurrReqNo());
		rqSurrenderReqNotiService.removeRqSurrenderReqNoti(rqSurrenderReqNotiVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqNoti/list.do";
	}

}
