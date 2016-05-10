package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaDividendService;
import kr.co.nurilife.nbs.pa.service.PaDividendVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : PaDividendController.java
 * @Description : 배당 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.14     조은비         최초생성
 * @ 2017.06.11     최동욱         CSR-2017-0683 성능 개선(인덱스 힌트 추가)
 * @ 2021.08.11     권혁진         CSR-2021-0413 페이징 오류 수정
 * @ 2023.12.16     김성훈         CSR-2023-0664 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2016.05.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaDividendController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaDividendController.class);

	/** PaDividendService */
	@Resource(name = "paDividendService")
	private PaDividendService paDividendService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 배당 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paDividend/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paDividend/list.do")
	public String retrievePaDividendList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paDividendService.retrievePaDividendList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paDividendService.retrievePaDividendListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paDividend/list";
	}

	/**
	 * 배당 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paDividend/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paDividend/form.do", method = RequestMethod.GET)
	public String addPaDividendView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paDividendVO", new PaDividendVO());
		return "pa/paDividend/form";
	}

	/**
	 * 배당을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paDividend/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paDividend/regist.do", method = RequestMethod.POST)
	public String addPaDividend(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaDividendVO paDividendVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paDividendVO", paDividendVO);
			return "pa/paDividend/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paDividendVO.setRegId(loginVO.getUserId());
		paDividendVO.setUpdId(loginVO.getUserId());

		paDividendService.registPaDividend(paDividendVO);
		status.setComplete();
		return "forward:/pa/paDividend/list.do";
	}

	/**
	 * 배당 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paDividend/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paDividend/detail.do")
	public String updatePaDividendView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_divYy") String divYy, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaDividendVO vo = new PaDividendVO();
		vo.setContNo(contNo);
		vo.setDivYy(divYy);
		// 변수명은 CoC 에 따라 paDividendVO
		model.addAttribute(retrievePaDividend(vo, searchVO));
		return "pa/paDividend/form";
	}

	/**
	 * 배당을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaDividendVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paDividendVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaDividendVO retrievePaDividend(PaDividendVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paDividendService.retrievePaDividend(vo);
	}

	/**
	 * 배당을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paDividend/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paDividend/modify.do")
	public String updatePaDividend(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaDividendVO paDividendVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paDividendVO", paDividendVO);
			return "pa/paDividend/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paDividendVO.setUpdId(loginVO.getUserId());

		paDividendService.modifyPaDividend(paDividendVO);
		status.setComplete();
		return "forward:/pa/paDividend/list.do";
	}

	/**
	 * 배당을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paDividend/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paDividend/remove.do")
	public String deletePaDividend(PaDividendVO paDividendVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaDividend : " + paDividendVO.getContNo());
		paDividendService.removePaDividend(paDividendVO);
		status.setComplete();
		return "forward:/pa/paDividend/list.do";
	}

}
