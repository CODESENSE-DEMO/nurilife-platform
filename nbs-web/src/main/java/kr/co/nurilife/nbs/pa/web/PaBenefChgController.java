package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaBenefChgService;
import kr.co.nurilife.nbs.pa.service.PaBenefChgVO;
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
 * @Class Name : PaBenefChgController.java
 * @Description : 수익자변경 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.12     임재현         최초생성
 * @ 2020.09.26     권혁진         CSR-2020-0244 컬럼 추가에 따른 수정
 * @ 2020.11.18     오지은         CSR-2020-0635 정렬순서 변경
 * @ 2023.08.15     박지영         CSR-2023-0376 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2016.05.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaBenefChgController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaBenefChgController.class);

	/** PaBenefChgService */
	@Resource(name = "paBenefChgService")
	private PaBenefChgService paBenefChgService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수익자변경 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paBenefChg/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paBenefChg/list.do")
	public String retrievePaBenefChgList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paBenefChgService.retrievePaBenefChgList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paBenefChgService.retrievePaBenefChgListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paBenefChg/list";
	}

	/**
	 * 수익자변경 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paBenefChg/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paBenefChg/form.do", method = RequestMethod.GET)
	public String addPaBenefChgView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paBenefChgVO", new PaBenefChgVO());
		return "pa/paBenefChg/form";
	}

	/**
	 * 수익자변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paBenefChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paBenefChg/regist.do", method = RequestMethod.POST)
	public String addPaBenefChg(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaBenefChgVO paBenefChgVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paBenefChgVO", paBenefChgVO);
			return "pa/paBenefChg/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paBenefChgVO.setRegId(loginVO.getUserId());
		paBenefChgVO.setUpdId(loginVO.getUserId());

		paBenefChgService.registPaBenefChg(paBenefChgVO);
		status.setComplete();
		return "forward:/pa/paBenefChg/list.do";
	}

	/**
	 * 수익자변경 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paBenefChg/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paBenefChg/detail.do")
	public String updatePaBenefChgView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_chgSeq") String chgSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaBenefChgVO vo = new PaBenefChgVO();
		vo.setContNo(contNo);
		vo.setChgSeq(chgSeq);
		// 변수명은 CoC 에 따라 paBenefChgVO
		model.addAttribute(retrievePaBenefChg(vo, searchVO));
		return "pa/paBenefChg/form";
	}

	/**
	 * 수익자변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaBenefChgVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paBenefChgVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaBenefChgVO retrievePaBenefChg(PaBenefChgVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paBenefChgService.retrievePaBenefChg(vo);
	}

	/**
	 * 수익자변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paBenefChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paBenefChg/modify.do")
	public String updatePaBenefChg(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaBenefChgVO paBenefChgVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paBenefChgVO", paBenefChgVO);
			return "pa/paBenefChg/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paBenefChgVO.setUpdId(loginVO.getUserId());

		paBenefChgService.modifyPaBenefChg(paBenefChgVO);
		status.setComplete();
		return "forward:/pa/paBenefChg/list.do";
	}

	/**
	 * 수익자변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paBenefChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paBenefChg/remove.do")
	public String deletePaBenefChg(PaBenefChgVO paBenefChgVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaBenefChg : " + paBenefChgVO.getContNo());
		paBenefChgService.removePaBenefChg(paBenefChgVO);
		status.setComplete();
		return "forward:/pa/paBenefChg/list.do";
	}

}
