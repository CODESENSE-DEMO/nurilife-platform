package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdFaqService;
import kr.co.nurilife.cpt.bd.service.BdFaqVO;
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
 * @Class Name : BdFaqController.java
 * @Description : 자주묻는질문 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     서준호         최초생성
 * @ 2019.11.24     오지은         CSR-2019-0691 예외처리 보완
 * @ 2022.07.19     윤태식         CSR-2022-0092 개인정보 마스킹 적용
 * @ 2023.04.05     김성훈         CSR-2023-0828 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdFaqController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdFaqController.class);

	/** BdFaqService */
	@Resource(name = "bdFaqService")
	private BdFaqService bdFaqService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자주묻는질문 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdFaq/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdFaq/list.do")
	public String retrieveBdFaqList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdFaqService.retrieveBdFaqList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdFaqService.retrieveBdFaqListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdFaq/list";
	}

	/**
	 * 자주묻는질문 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdFaq/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaq/form.do")
	public String addBdFaqView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdFaqVO", new BdFaqVO());
		return "bd/bdFaq/form";
	}

	/**
	 * 자주묻는질문을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaq/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdFaq/regist.do", method = RequestMethod.POST)
	public String addBdFaq(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdFaqVO bdFaqVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdFaqVO", bdFaqVO);
			return "bd/bdFaq/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdFaqVO.setRegId(loginVO.getUserId());
		bdFaqVO.setUpdId(loginVO.getUserId());

		bdFaqService.registBdFaq(bdFaqVO);
		status.setComplete();
		return "forward:/bd/bdFaq/list.do";
	}

	/**
	 * 자주묻는질문 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdFaq/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaq/detail.do")
	public String updateBdFaqView(@RequestParam("sel_faqNo") String faqNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdFaqVO vo = new BdFaqVO();
		vo.setFaqNo(faqNo);
		// 변수명은 CoC 에 따라 bdFaqVO
		model.addAttribute(retrieveBdFaq(vo, searchVO));
		return "bd/bdFaq/form";
	}

	/**
	 * 자주묻는질문을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdFaqVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdFaqVO retrieveBdFaq(BdFaqVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdFaqService.retrieveBdFaq(vo);
	}

	/**
	 * 자주묻는질문을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaq/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaq/modify.do")
	public String updateBdFaq(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdFaqVO bdFaqVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdFaqVO", bdFaqVO);
			return "bd/bdFaq/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdFaqVO.setUpdId(loginVO.getUserId());

		bdFaqService.modifyBdFaq(bdFaqVO);
		status.setComplete();
		return "forward:/bd/bdFaq/list.do";
	}

	/**
	 * 자주묻는질문을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaq/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaq/remove.do")
	public String deleteBdFaq(BdFaqVO bdFaqVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdFaq : " + bdFaqVO.getFaqNo());
		bdFaqService.removeBdFaq(bdFaqVO);
		status.setComplete();
		return "forward:/bd/bdFaq/list.do";
	}

}
