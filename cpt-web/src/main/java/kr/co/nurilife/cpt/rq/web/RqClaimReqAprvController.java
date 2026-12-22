package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqClaimReqAprvService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqAprvVO;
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
 * @Class Name : RqClaimReqAprvController.java
 * @Description : 보험금청구 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.02     정수진         최초생성
 * @ 2024.09.11     신미경         CSR-2024-0132 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqClaimReqAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqClaimReqAprvController.class);

	/** RqClaimReqAprvService */
	@Resource(name = "rqClaimReqAprvService")
	private RqClaimReqAprvService rqClaimReqAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험금청구 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqClaimReqAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqClaimReqAprv/list.do")
	public String retrieveRqClaimReqAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqClaimReqAprvService.retrieveRqClaimReqAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqClaimReqAprvService.retrieveRqClaimReqAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqClaimReqAprv/list";
	}

	/**
	 * 보험금청구 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqClaimReqAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqAprv/form.do")
	public String addRqClaimReqAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqClaimReqAprvVO", new RqClaimReqAprvVO());
		return "rq/rqClaimReqAprv/form";
	}

	/**
	 * 보험금청구 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqClaimReqAprv/regist.do", method = RequestMethod.POST)
	public String addRqClaimReqAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqClaimReqAprvVO rqClaimReqAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqClaimReqAprvVO", rqClaimReqAprvVO);
			return "rq/rqClaimReqAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqClaimReqAprvVO.setRegId(loginVO.getUserId());
		rqClaimReqAprvVO.setUpdId(loginVO.getUserId());

		rqClaimReqAprvService.registRqClaimReqAprv(rqClaimReqAprvVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqAprv/list.do";
	}

	/**
	 * 보험금청구 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqClaimReqAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqAprv/detail.do")
	public String updateRqClaimReqAprvView(@RequestParam("sel_claimReqNo") String claimReqNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqClaimReqAprvVO vo = new RqClaimReqAprvVO();
		vo.setClaimReqNo(claimReqNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 rqClaimReqAprvVO
		model.addAttribute(retrieveRqClaimReqAprv(vo, searchVO));
		return "rq/rqClaimReqAprv/form";
	}

	/**
	 * 보험금청구 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqClaimReqAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqClaimReqAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqClaimReqAprvVO retrieveRqClaimReqAprv(RqClaimReqAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqClaimReqAprvService.retrieveRqClaimReqAprv(vo);
	}

	/**
	 * 보험금청구 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqAprv/modify.do")
	public String updateRqClaimReqAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqClaimReqAprvVO rqClaimReqAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqClaimReqAprvVO", rqClaimReqAprvVO);
			return "rq/rqClaimReqAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqClaimReqAprvVO.setUpdId(loginVO.getUserId());

		rqClaimReqAprvService.modifyRqClaimReqAprv(rqClaimReqAprvVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqAprv/list.do";
	}

	/**
	 * 보험금청구 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqAprv/remove.do")
	public String deleteRqClaimReqAprv(RqClaimReqAprvVO rqClaimReqAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqClaimReqAprv : " + rqClaimReqAprvVO.getClaimReqNo());
		rqClaimReqAprvService.removeRqClaimReqAprv(rqClaimReqAprvVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqAprv/list.do";
	}

}
