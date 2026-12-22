package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqInquiryHistService;
import kr.co.nurilife.cpt.rq.service.RqInquiryHistVO;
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
 * @Class Name : RqInquiryHistController.java
 * @Description : 온라인문의 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     정수진         최초생성
 * @ 2022.05.12     서준호         CSR-2022-0111 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqInquiryHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryHistController.class);

	/** RqInquiryHistService */
	@Resource(name = "rqInquiryHistService")
	private RqInquiryHistService rqInquiryHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 온라인문의 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqInquiryHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqInquiryHist/list.do")
	public String retrieveRqInquiryHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqInquiryHistService.retrieveRqInquiryHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqInquiryHistService.retrieveRqInquiryHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqInquiryHist/list";
	}

	/**
	 * 온라인문의 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqInquiryHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryHist/form.do")
	public String addRqInquiryHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqInquiryHistVO", new RqInquiryHistVO());
		return "rq/rqInquiryHist/form";
	}

	/**
	 * 온라인문의 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqInquiryHist/regist.do", method = RequestMethod.POST)
	public String addRqInquiryHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqInquiryHistVO rqInquiryHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqInquiryHistVO", rqInquiryHistVO);
			return "rq/rqInquiryHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqInquiryHistVO.setRegId(loginVO.getUserId());
		rqInquiryHistVO.setUpdId(loginVO.getUserId());

		rqInquiryHistService.registRqInquiryHist(rqInquiryHistVO);
		status.setComplete();
		return "forward:/rq/rqInquiryHist/list.do";
	}

	/**
	 * 온라인문의 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqInquiryHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryHist/detail.do")
	public String updateRqInquiryHistView(@RequestParam("sel_inquiryNo") String inquiryNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqInquiryHistVO vo = new RqInquiryHistVO();
		vo.setInquiryNo(inquiryNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rqInquiryHistVO
		model.addAttribute(retrieveRqInquiryHist(vo, searchVO));
		return "rq/rqInquiryHist/form";
	}

	/**
	 * 온라인문의 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqInquiryHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqInquiryHistVO retrieveRqInquiryHist(RqInquiryHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqInquiryHistService.retrieveRqInquiryHist(vo);
	}

	/**
	 * 온라인문의 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryHist/modify.do")
	public String updateRqInquiryHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqInquiryHistVO rqInquiryHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqInquiryHistVO", rqInquiryHistVO);
			return "rq/rqInquiryHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqInquiryHistVO.setUpdId(loginVO.getUserId());

		rqInquiryHistService.modifyRqInquiryHist(rqInquiryHistVO);
		status.setComplete();
		return "forward:/rq/rqInquiryHist/list.do";
	}

	/**
	 * 온라인문의 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryHist/remove.do")
	public String deleteRqInquiryHist(RqInquiryHistVO rqInquiryHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqInquiryHist : " + rqInquiryHistVO.getInquiryNo());
		rqInquiryHistService.removeRqInquiryHist(rqInquiryHistVO);
		status.setComplete();
		return "forward:/rq/rqInquiryHist/list.do";
	}

}
