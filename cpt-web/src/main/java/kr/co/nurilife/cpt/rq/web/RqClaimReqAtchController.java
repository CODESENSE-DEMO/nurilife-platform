package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqClaimReqAtchService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqAtchVO;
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
 * @Class Name : RqClaimReqAtchController.java
 * @Description : 보험금청구 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     최동욱         최초생성
 * @ 2019.07.09     황보람         CSR-2019-0643 검색조건 기본값 변경
 * @ 2022.10.20     이정민         CSR-2022-0016 검색조건 기본값 변경
 * @ 2022.11.05     서준호         CSR-2022-0070 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqClaimReqAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqClaimReqAtchController.class);

	/** RqClaimReqAtchService */
	@Resource(name = "rqClaimReqAtchService")
	private RqClaimReqAtchService rqClaimReqAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험금청구 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqClaimReqAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqClaimReqAtch/list.do")
	public String retrieveRqClaimReqAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqClaimReqAtchService.retrieveRqClaimReqAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqClaimReqAtchService.retrieveRqClaimReqAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqClaimReqAtch/list";
	}

	/**
	 * 보험금청구 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqClaimReqAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqAtch/form.do")
	public String addRqClaimReqAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqClaimReqAtchVO", new RqClaimReqAtchVO());
		return "rq/rqClaimReqAtch/form";
	}

	/**
	 * 보험금청구 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqClaimReqAtch/regist.do", method = RequestMethod.POST)
	public String addRqClaimReqAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqClaimReqAtchVO rqClaimReqAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqClaimReqAtchVO", rqClaimReqAtchVO);
			return "rq/rqClaimReqAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqClaimReqAtchVO.setRegId(loginVO.getUserId());
		rqClaimReqAtchVO.setUpdId(loginVO.getUserId());

		rqClaimReqAtchService.registRqClaimReqAtch(rqClaimReqAtchVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqAtch/list.do";
	}

	/**
	 * 보험금청구 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqClaimReqAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqAtch/detail.do")
	public String updateRqClaimReqAtchView(@RequestParam("sel_claimReqNo") String claimReqNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqClaimReqAtchVO vo = new RqClaimReqAtchVO();
		vo.setClaimReqNo(claimReqNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 rqClaimReqAtchVO
		model.addAttribute(retrieveRqClaimReqAtch(vo, searchVO));
		return "rq/rqClaimReqAtch/form";
	}

	/**
	 * 보험금청구 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqClaimReqAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqClaimReqAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqClaimReqAtchVO retrieveRqClaimReqAtch(RqClaimReqAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqClaimReqAtchService.retrieveRqClaimReqAtch(vo);
	}

	/**
	 * 보험금청구 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqAtch/modify.do")
	public String updateRqClaimReqAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqClaimReqAtchVO rqClaimReqAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqClaimReqAtchVO", rqClaimReqAtchVO);
			return "rq/rqClaimReqAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqClaimReqAtchVO.setUpdId(loginVO.getUserId());

		rqClaimReqAtchService.modifyRqClaimReqAtch(rqClaimReqAtchVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqAtch/list.do";
	}

	/**
	 * 보험금청구 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqAtch/remove.do")
	public String deleteRqClaimReqAtch(RqClaimReqAtchVO rqClaimReqAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqClaimReqAtch : " + rqClaimReqAtchVO.getClaimReqNo());
		rqClaimReqAtchService.removeRqClaimReqAtch(rqClaimReqAtchVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqAtch/list.do";
	}

}
