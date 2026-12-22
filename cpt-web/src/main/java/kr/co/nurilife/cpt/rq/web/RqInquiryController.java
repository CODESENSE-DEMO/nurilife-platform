package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqInquiryService;
import kr.co.nurilife.cpt.rq.service.RqInquiryVO;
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
 * @Class Name : RqInquiryController.java
 * @Description : 온라인문의 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     한승우         최초생성
 * @ 2019.04.17     황보람         CSR-2019-0216 운영 오류 수정
 * @ 2022.06.11     정수진         CSR-2022-0059 상품 개정 반영
 * @ 2023.05.02     장혜린         CSR-2023-0039 정렬순서 변경
 * @ 2023.12.10     황보람         CSR-2023-0727 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqInquiryController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryController.class);

	/** RqInquiryService */
	@Resource(name = "rqInquiryService")
	private RqInquiryService rqInquiryService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 온라인문의 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqInquiry/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqInquiry/list.do")
	public String retrieveRqInquiryList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqInquiryService.retrieveRqInquiryList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqInquiryService.retrieveRqInquiryListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqInquiry/list";
	}

	/**
	 * 온라인문의 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqInquiry/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiry/form.do")
	public String addRqInquiryView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqInquiryVO", new RqInquiryVO());
		return "rq/rqInquiry/form";
	}

	/**
	 * 온라인문의을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiry/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqInquiry/regist.do", method = RequestMethod.POST)
	public String addRqInquiry(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqInquiryVO rqInquiryVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqInquiryVO", rqInquiryVO);
			return "rq/rqInquiry/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqInquiryVO.setRegId(loginVO.getUserId());
		rqInquiryVO.setUpdId(loginVO.getUserId());

		rqInquiryService.registRqInquiry(rqInquiryVO);
		status.setComplete();
		return "forward:/rq/rqInquiry/list.do";
	}

	/**
	 * 온라인문의 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqInquiry/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiry/detail.do")
	public String updateRqInquiryView(@RequestParam("sel_inquiryNo") String inquiryNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqInquiryVO vo = new RqInquiryVO();
		vo.setInquiryNo(inquiryNo);
		// 변수명은 CoC 에 따라 rqInquiryVO
		model.addAttribute(retrieveRqInquiry(vo, searchVO));
		return "rq/rqInquiry/form";
	}

	/**
	 * 온라인문의을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqInquiryVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqInquiryVO retrieveRqInquiry(RqInquiryVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqInquiryService.retrieveRqInquiry(vo);
	}

	/**
	 * 온라인문의을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiry/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiry/modify.do")
	public String updateRqInquiry(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqInquiryVO rqInquiryVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqInquiryVO", rqInquiryVO);
			return "rq/rqInquiry/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqInquiryVO.setUpdId(loginVO.getUserId());

		rqInquiryService.modifyRqInquiry(rqInquiryVO);
		status.setComplete();
		return "forward:/rq/rqInquiry/list.do";
	}

	/**
	 * 온라인문의을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqInquiry/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqInquiry/remove.do")
	public String deleteRqInquiry(RqInquiryVO rqInquiryVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqInquiry : " + rqInquiryVO.getInquiryNo());
		rqInquiryService.removeRqInquiry(rqInquiryVO);
		status.setComplete();
		return "forward:/rq/rqInquiry/list.do";
	}

}
