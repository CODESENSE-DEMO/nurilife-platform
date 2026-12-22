package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqVO;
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
 * @Class Name : RqSurrenderReqController.java
 * @Description : 해약신청 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     윤태식         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqSurrenderReqController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqController.class);

	/** RqSurrenderReqService */
	@Resource(name = "rqSurrenderReqService")
	private RqSurrenderReqService rqSurrenderReqService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해약신청 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqSurrenderReq/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqSurrenderReq/list.do")
	public String retrieveRqSurrenderReqList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqSurrenderReqService.retrieveRqSurrenderReqList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqSurrenderReqService.retrieveRqSurrenderReqListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqSurrenderReq/list";
	}

	/**
	 * 해약신청 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqSurrenderReq/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReq/form.do")
	public String addRqSurrenderReqView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqSurrenderReqVO", new RqSurrenderReqVO());
		return "rq/rqSurrenderReq/form";
	}

	/**
	 * 해약신청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReq/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqSurrenderReq/regist.do", method = RequestMethod.POST)
	public String addRqSurrenderReq(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqSurrenderReqVO rqSurrenderReqVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqSurrenderReqVO", rqSurrenderReqVO);
			return "rq/rqSurrenderReq/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqSurrenderReqVO.setRegId(loginVO.getUserId());
		rqSurrenderReqVO.setUpdId(loginVO.getUserId());

		rqSurrenderReqService.registRqSurrenderReq(rqSurrenderReqVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReq/list.do";
	}

	/**
	 * 해약신청 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqSurrenderReq/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReq/detail.do")
	public String updateRqSurrenderReqView(@RequestParam("sel_surrReqNo") String surrReqNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqSurrenderReqVO vo = new RqSurrenderReqVO();
		vo.setSurrReqNo(surrReqNo);
		// 변수명은 CoC 에 따라 rqSurrenderReqVO
		model.addAttribute(retrieveRqSurrenderReq(vo, searchVO));
		return "rq/rqSurrenderReq/form";
	}

	/**
	 * 해약신청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqSurrenderReqVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqSurrenderReqVO retrieveRqSurrenderReq(RqSurrenderReqVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqSurrenderReqService.retrieveRqSurrenderReq(vo);
	}

	/**
	 * 해약신청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReq/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReq/modify.do")
	public String updateRqSurrenderReq(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqSurrenderReqVO rqSurrenderReqVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqSurrenderReqVO", rqSurrenderReqVO);
			return "rq/rqSurrenderReq/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqSurrenderReqVO.setUpdId(loginVO.getUserId());

		rqSurrenderReqService.modifyRqSurrenderReq(rqSurrenderReqVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReq/list.do";
	}

	/**
	 * 해약신청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReq/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReq/remove.do")
	public String deleteRqSurrenderReq(RqSurrenderReqVO rqSurrenderReqVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqSurrenderReq : " + rqSurrenderReqVO.getSurrReqNo());
		rqSurrenderReqService.removeRqSurrenderReq(rqSurrenderReqVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReq/list.do";
	}

}
