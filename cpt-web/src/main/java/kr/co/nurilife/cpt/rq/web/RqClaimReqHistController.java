package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqClaimReqHistService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqHistVO;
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
 * @Class Name : RqClaimReqHistController.java
 * @Description : 보험금청구 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     윤태식         최초생성
 * @ 2021.06.12     장혜린         CSR-2021-0472 검색조건 기본값 변경
 * @ 2022.05.25     최동욱         CSR-2022-0167 운영 오류 수정
 * @ 2023.07.01     오지은         CSR-2023-0009 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqClaimReqHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqClaimReqHistController.class);

	/** RqClaimReqHistService */
	@Resource(name = "rqClaimReqHistService")
	private RqClaimReqHistService rqClaimReqHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험금청구 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqClaimReqHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqClaimReqHist/list.do")
	public String retrieveRqClaimReqHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqClaimReqHistService.retrieveRqClaimReqHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqClaimReqHistService.retrieveRqClaimReqHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqClaimReqHist/list";
	}

	/**
	 * 보험금청구 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqClaimReqHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqHist/form.do")
	public String addRqClaimReqHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqClaimReqHistVO", new RqClaimReqHistVO());
		return "rq/rqClaimReqHist/form";
	}

	/**
	 * 보험금청구 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqClaimReqHist/regist.do", method = RequestMethod.POST)
	public String addRqClaimReqHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqClaimReqHistVO rqClaimReqHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqClaimReqHistVO", rqClaimReqHistVO);
			return "rq/rqClaimReqHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqClaimReqHistVO.setRegId(loginVO.getUserId());
		rqClaimReqHistVO.setUpdId(loginVO.getUserId());

		rqClaimReqHistService.registRqClaimReqHist(rqClaimReqHistVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqHist/list.do";
	}

	/**
	 * 보험금청구 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqClaimReqHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqHist/detail.do")
	public String updateRqClaimReqHistView(@RequestParam("sel_claimReqNo") String claimReqNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqClaimReqHistVO vo = new RqClaimReqHistVO();
		vo.setClaimReqNo(claimReqNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rqClaimReqHistVO
		model.addAttribute(retrieveRqClaimReqHist(vo, searchVO));
		return "rq/rqClaimReqHist/form";
	}

	/**
	 * 보험금청구 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqClaimReqHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqClaimReqHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqClaimReqHistVO retrieveRqClaimReqHist(RqClaimReqHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqClaimReqHistService.retrieveRqClaimReqHist(vo);
	}

	/**
	 * 보험금청구 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqHist/modify.do")
	public String updateRqClaimReqHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqClaimReqHistVO rqClaimReqHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqClaimReqHistVO", rqClaimReqHistVO);
			return "rq/rqClaimReqHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqClaimReqHistVO.setUpdId(loginVO.getUserId());

		rqClaimReqHistService.modifyRqClaimReqHist(rqClaimReqHistVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqHist/list.do";
	}

	/**
	 * 보험금청구 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqClaimReqHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqClaimReqHist/remove.do")
	public String deleteRqClaimReqHist(RqClaimReqHistVO rqClaimReqHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqClaimReqHist : " + rqClaimReqHistVO.getClaimReqNo());
		rqClaimReqHistService.removeRqClaimReqHist(rqClaimReqHistVO);
		status.setComplete();
		return "forward:/rq/rqClaimReqHist/list.do";
	}

}
