package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaContractorChgService;
import kr.co.nurilife.nbs.pa.service.PaContractorChgVO;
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
 * @Class Name : PaContractorChgController.java
 * @Description : 계약자변경 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.14     한승우         최초생성
 * @ 2017.01.14     장혜린         CSR-2017-0711 검색조건 기본값 변경
 * @ 2021.09.06     박지영         CSR-2021-0491 성능 개선(인덱스 힌트 추가)
 * @ 2023.01.27     윤태식         CSR-2023-0116 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaContractorChgController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaContractorChgController.class);

	/** PaContractorChgService */
	@Resource(name = "paContractorChgService")
	private PaContractorChgService paContractorChgService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약자변경 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paContractorChg/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paContractorChg/list.do")
	public String retrievePaContractorChgList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paContractorChgService.retrievePaContractorChgList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paContractorChgService.retrievePaContractorChgListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paContractorChg/list";
	}

	/**
	 * 계약자변경 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paContractorChg/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paContractorChg/form.do", method = RequestMethod.GET)
	public String addPaContractorChgView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paContractorChgVO", new PaContractorChgVO());
		return "pa/paContractorChg/form";
	}

	/**
	 * 계약자변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paContractorChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paContractorChg/regist.do", method = RequestMethod.POST)
	public String addPaContractorChg(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaContractorChgVO paContractorChgVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paContractorChgVO", paContractorChgVO);
			return "pa/paContractorChg/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paContractorChgVO.setRegId(loginVO.getUserId());
		paContractorChgVO.setUpdId(loginVO.getUserId());

		paContractorChgService.registPaContractorChg(paContractorChgVO);
		status.setComplete();
		return "forward:/pa/paContractorChg/list.do";
	}

	/**
	 * 계약자변경 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paContractorChg/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paContractorChg/detail.do")
	public String updatePaContractorChgView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_chgSeq") String chgSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaContractorChgVO vo = new PaContractorChgVO();
		vo.setContNo(contNo);
		vo.setChgSeq(chgSeq);
		// 변수명은 CoC 에 따라 paContractorChgVO
		model.addAttribute(retrievePaContractorChg(vo, searchVO));
		return "pa/paContractorChg/form";
	}

	/**
	 * 계약자변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaContractorChgVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paContractorChgVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaContractorChgVO retrievePaContractorChg(PaContractorChgVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paContractorChgService.retrievePaContractorChg(vo);
	}

	/**
	 * 계약자변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paContractorChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paContractorChg/modify.do")
	public String updatePaContractorChg(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaContractorChgVO paContractorChgVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paContractorChgVO", paContractorChgVO);
			return "pa/paContractorChg/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paContractorChgVO.setUpdId(loginVO.getUserId());

		paContractorChgService.modifyPaContractorChg(paContractorChgVO);
		status.setComplete();
		return "forward:/pa/paContractorChg/list.do";
	}

	/**
	 * 계약자변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paContractorChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paContractorChg/remove.do")
	public String deletePaContractorChg(PaContractorChgVO paContractorChgVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaContractorChg : " + paContractorChgVO.getContNo());
		paContractorChgService.removePaContractorChg(paContractorChgVO);
		status.setComplete();
		return "forward:/pa/paContractorChg/list.do";
	}

}
