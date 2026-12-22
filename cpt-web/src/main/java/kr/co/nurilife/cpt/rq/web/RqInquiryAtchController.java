package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqInquiryAtchService;
import kr.co.nurilife.cpt.rq.service.RqInquiryAtchVO;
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
 * @Class Name : RqInquiryAtchController.java
 * @Description : 온라인문의 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     권혁진         최초생성
 * @ 2019.03.19     조은비         CSR-2019-0468 운영 오류 수정
 * @ 2019.06.25     오지은         CSR-2019-0732 운영 오류 수정
 * @ 2020.08.13     신미경         CSR-2020-0681 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqInquiryAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryAtchController.class);

	/** RqInquiryAtchService */
	@Resource(name = "rqInquiryAtchService")
	private RqInquiryAtchService rqInquiryAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 온라인문의 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqInquiryAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqInquiryAtch/list.do")
	public String retrieveRqInquiryAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqInquiryAtchService.retrieveRqInquiryAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqInquiryAtchService.retrieveRqInquiryAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqInquiryAtch/list";
	}

	/**
	 * 온라인문의 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqInquiryAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryAtch/form.do")
	public String addRqInquiryAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqInquiryAtchVO", new RqInquiryAtchVO());
		return "rq/rqInquiryAtch/form";
	}

	/**
	 * 온라인문의 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqInquiryAtch/regist.do", method = RequestMethod.POST)
	public String addRqInquiryAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqInquiryAtchVO rqInquiryAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqInquiryAtchVO", rqInquiryAtchVO);
			return "rq/rqInquiryAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqInquiryAtchVO.setRegId(loginVO.getUserId());
		rqInquiryAtchVO.setUpdId(loginVO.getUserId());

		rqInquiryAtchService.registRqInquiryAtch(rqInquiryAtchVO);
		status.setComplete();
		return "forward:/rq/rqInquiryAtch/list.do";
	}

	/**
	 * 온라인문의 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqInquiryAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryAtch/detail.do")
	public String updateRqInquiryAtchView(@RequestParam("sel_inquiryNo") String inquiryNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqInquiryAtchVO vo = new RqInquiryAtchVO();
		vo.setInquiryNo(inquiryNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 rqInquiryAtchVO
		model.addAttribute(retrieveRqInquiryAtch(vo, searchVO));
		return "rq/rqInquiryAtch/form";
	}

	/**
	 * 온라인문의 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqInquiryAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqInquiryAtchVO retrieveRqInquiryAtch(RqInquiryAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqInquiryAtchService.retrieveRqInquiryAtch(vo);
	}

	/**
	 * 온라인문의 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryAtch/modify.do")
	public String updateRqInquiryAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqInquiryAtchVO rqInquiryAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqInquiryAtchVO", rqInquiryAtchVO);
			return "rq/rqInquiryAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqInquiryAtchVO.setUpdId(loginVO.getUserId());

		rqInquiryAtchService.modifyRqInquiryAtch(rqInquiryAtchVO);
		status.setComplete();
		return "forward:/rq/rqInquiryAtch/list.do";
	}

	/**
	 * 온라인문의 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiryAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiryAtch/remove.do")
	public String deleteRqInquiryAtch(RqInquiryAtchVO rqInquiryAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqInquiryAtch : " + rqInquiryAtchVO.getInquiryNo());
		rqInquiryAtchService.removeRqInquiryAtch(rqInquiryAtchVO);
		status.setComplete();
		return "forward:/rq/rqInquiryAtch/list.do";
	}

}
