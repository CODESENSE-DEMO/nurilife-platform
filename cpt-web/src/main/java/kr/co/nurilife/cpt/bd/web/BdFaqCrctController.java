package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdFaqCrctService;
import kr.co.nurilife.cpt.bd.service.BdFaqCrctVO;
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
 * @Class Name : BdFaqCrctController.java
 * @Description : 자주묻는질문 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     권혁진         최초생성
 * @ 2019.02.08     김성훈         CSR-2019-0209 권한 체크 추가
 * @ 2019.05.13     권혁진         CSR-2019-0017 화면 항목 변경
 * @ 2023.02.18     강민호         CSR-2023-0806 조회조건 추가
 * @ 2023.11.26     권혁진         CSR-2023-0863 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdFaqCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdFaqCrctController.class);

	/** BdFaqCrctService */
	@Resource(name = "bdFaqCrctService")
	private BdFaqCrctService bdFaqCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자주묻는질문 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdFaqCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdFaqCrct/list.do")
	public String retrieveBdFaqCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdFaqCrctService.retrieveBdFaqCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdFaqCrctService.retrieveBdFaqCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdFaqCrct/list";
	}

	/**
	 * 자주묻는질문 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdFaqCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqCrct/form.do")
	public String addBdFaqCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdFaqCrctVO", new BdFaqCrctVO());
		return "bd/bdFaqCrct/form";
	}

	/**
	 * 자주묻는질문 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaqCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdFaqCrct/regist.do", method = RequestMethod.POST)
	public String addBdFaqCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdFaqCrctVO bdFaqCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdFaqCrctVO", bdFaqCrctVO);
			return "bd/bdFaqCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdFaqCrctVO.setRegId(loginVO.getUserId());
		bdFaqCrctVO.setUpdId(loginVO.getUserId());

		bdFaqCrctService.registBdFaqCrct(bdFaqCrctVO);
		status.setComplete();
		return "forward:/bd/bdFaqCrct/list.do";
	}

	/**
	 * 자주묻는질문 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdFaqCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqCrct/detail.do")
	public String updateBdFaqCrctView(@RequestParam("sel_faqNo") String faqNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdFaqCrctVO vo = new BdFaqCrctVO();
		vo.setFaqNo(faqNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 bdFaqCrctVO
		model.addAttribute(retrieveBdFaqCrct(vo, searchVO));
		return "bd/bdFaqCrct/form";
	}

	/**
	 * 자주묻는질문 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdFaqCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdFaqCrctVO retrieveBdFaqCrct(BdFaqCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdFaqCrctService.retrieveBdFaqCrct(vo);
	}

	/**
	 * 자주묻는질문 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaqCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqCrct/modify.do")
	public String updateBdFaqCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdFaqCrctVO bdFaqCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdFaqCrctVO", bdFaqCrctVO);
			return "bd/bdFaqCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdFaqCrctVO.setUpdId(loginVO.getUserId());

		bdFaqCrctService.modifyBdFaqCrct(bdFaqCrctVO);
		status.setComplete();
		return "forward:/bd/bdFaqCrct/list.do";
	}

	/**
	 * 자주묻는질문 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaqCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqCrct/remove.do")
	public String deleteBdFaqCrct(BdFaqCrctVO bdFaqCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdFaqCrct : " + bdFaqCrctVO.getFaqNo());
		bdFaqCrctService.removeBdFaqCrct(bdFaqCrctVO);
		status.setComplete();
		return "forward:/bd/bdFaqCrct/list.do";
	}

}
