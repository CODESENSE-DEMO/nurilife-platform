package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaAddrChgService;
import kr.co.nurilife.nbs.pa.service.PaAddrChgVO;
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
 * @Class Name : PaAddrChgController.java
 * @Description : 주소변경 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.26     박지영         최초생성
 * @ 2024.01.27     최동욱         CSR-2024-0861 예외처리 보완
 * @ 2024.03.13     정수진         CSR-2024-0157 차세대 전환 대응
 * @ 2024.10.20     조은비         CSR-2024-0381 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2016.05.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaAddrChgController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaAddrChgController.class);

	/** PaAddrChgService */
	@Resource(name = "paAddrChgService")
	private PaAddrChgService paAddrChgService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 주소변경 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paAddrChg/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paAddrChg/list.do")
	public String retrievePaAddrChgList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paAddrChgService.retrievePaAddrChgList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paAddrChgService.retrievePaAddrChgListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paAddrChg/list";
	}

	/**
	 * 주소변경 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paAddrChg/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paAddrChg/form.do", method = RequestMethod.GET)
	public String addPaAddrChgView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paAddrChgVO", new PaAddrChgVO());
		return "pa/paAddrChg/form";
	}

	/**
	 * 주소변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paAddrChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paAddrChg/regist.do", method = RequestMethod.POST)
	public String addPaAddrChg(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaAddrChgVO paAddrChgVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paAddrChgVO", paAddrChgVO);
			return "pa/paAddrChg/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paAddrChgVO.setRegId(loginVO.getUserId());
		paAddrChgVO.setUpdId(loginVO.getUserId());

		paAddrChgService.registPaAddrChg(paAddrChgVO);
		status.setComplete();
		return "forward:/pa/paAddrChg/list.do";
	}

	/**
	 * 주소변경 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paAddrChg/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paAddrChg/detail.do")
	public String updatePaAddrChgView(@RequestParam("sel_custNo") String custNo, @RequestParam("sel_chgSeq") String chgSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaAddrChgVO vo = new PaAddrChgVO();
		vo.setCustNo(custNo);
		vo.setChgSeq(chgSeq);
		// 변수명은 CoC 에 따라 paAddrChgVO
		model.addAttribute(retrievePaAddrChg(vo, searchVO));
		return "pa/paAddrChg/form";
	}

	/**
	 * 주소변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaAddrChgVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paAddrChgVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaAddrChgVO retrievePaAddrChg(PaAddrChgVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paAddrChgService.retrievePaAddrChg(vo);
	}

	/**
	 * 주소변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paAddrChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paAddrChg/modify.do")
	public String updatePaAddrChg(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaAddrChgVO paAddrChgVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paAddrChgVO", paAddrChgVO);
			return "pa/paAddrChg/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paAddrChgVO.setUpdId(loginVO.getUserId());

		paAddrChgService.modifyPaAddrChg(paAddrChgVO);
		status.setComplete();
		return "forward:/pa/paAddrChg/list.do";
	}

	/**
	 * 주소변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paAddrChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paAddrChg/remove.do")
	public String deletePaAddrChg(PaAddrChgVO paAddrChgVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaAddrChg : " + paAddrChgVO.getCustNo());
		paAddrChgService.removePaAddrChg(paAddrChgVO);
		status.setComplete();
		return "forward:/pa/paAddrChg/list.do";
	}

}
