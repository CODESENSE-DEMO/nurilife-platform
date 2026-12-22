package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqClaimReqNotiService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqNotiVO;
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
 * @Class Name : RqClaimReqNotiController.java
 * @Description : 보험금청구 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     권혁진         최초생성
 * @ 2019.05.04     황보람         CSR-2019-0590 예외처리 보완
 * @ 2023.04.04     한승우         CSR-2023-0228 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqClaimReqNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqClaimReqNotiController.class);

	/** RqClaimReqNotiService */
	@Resource(name = "rqClaimReqNotiService")
	private RqClaimReqNotiService rqClaimReqNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험금청구 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqClaimReqNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqClaimReqNoti/list.do")
	public String retrieveRqClaimReqNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqClaimReqNotiService.retrieveRqClaimReqNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqClaimReqNotiService.retrieveRqClaimReqNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqClaimReqNoti/list";
	}

	/**
	 * 보험금청구 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqClaimReqNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqNoti/form.do")
	public String addRqClaimReqNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqClaimReqNotiVO", new RqClaimReqNotiVO());
		return "rq/rqClaimReqNoti/form";
	}

	/**
	 * 보험금청구 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqClaimReqNoti/regist.do", method = RequestMethod.POST)
	public String addRqClaimReqNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqClaimReqNotiVO rqClaimReqNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqClaimReqNotiVO", rqClaimReqNotiVO);
			return "rq/rqClaimReqNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqClaimReqNotiVO.setRegId(loginVO.getUserId());
		rqClaimReqNotiVO.setUpdId(loginVO.getUserId());

		rqClaimReqNotiService.registRqClaimReqNoti(rqClaimReqNotiVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqNoti/list.do";
	}

	/**
	 * 보험금청구 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqClaimReqNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqNoti/detail.do")
	public String updateRqClaimReqNotiView(@RequestParam("sel_claimReqNo") String claimReqNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqClaimReqNotiVO vo = new RqClaimReqNotiVO();
		vo.setClaimReqNo(claimReqNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 rqClaimReqNotiVO
		model.addAttribute(retrieveRqClaimReqNoti(vo, searchVO));
		return "rq/rqClaimReqNoti/form";
	}

	/**
	 * 보험금청구 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqClaimReqNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqClaimReqNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqClaimReqNotiVO retrieveRqClaimReqNoti(RqClaimReqNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqClaimReqNotiService.retrieveRqClaimReqNoti(vo);
	}

	/**
	 * 보험금청구 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqNoti/modify.do")
	public String updateRqClaimReqNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqClaimReqNotiVO rqClaimReqNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqClaimReqNotiVO", rqClaimReqNotiVO);
			return "rq/rqClaimReqNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqClaimReqNotiVO.setUpdId(loginVO.getUserId());

		rqClaimReqNotiService.modifyRqClaimReqNoti(rqClaimReqNotiVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqNoti/list.do";
	}

	/**
	 * 보험금청구 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqNoti/remove.do")
	public String deleteRqClaimReqNoti(RqClaimReqNotiVO rqClaimReqNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqClaimReqNoti : " + rqClaimReqNotiVO.getClaimReqNo());
		rqClaimReqNotiService.removeRqClaimReqNoti(rqClaimReqNotiVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqNoti/list.do";
	}

}
