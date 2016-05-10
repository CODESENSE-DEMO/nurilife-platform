package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaPayCycleChgService;
import kr.co.nurilife.nbs.pa.service.PaPayCycleChgVO;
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
 * @Class Name : PaPayCycleChgController.java
 * @Description : 납입주기변경 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.01     권혁진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaPayCycleChgController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaPayCycleChgController.class);

	/** PaPayCycleChgService */
	@Resource(name = "paPayCycleChgService")
	private PaPayCycleChgService paPayCycleChgService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 납입주기변경 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paPayCycleChg/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paPayCycleChg/list.do")
	public String retrievePaPayCycleChgList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paPayCycleChgService.retrievePaPayCycleChgList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paPayCycleChgService.retrievePaPayCycleChgListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paPayCycleChg/list";
	}

	/**
	 * 납입주기변경 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paPayCycleChg/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paPayCycleChg/form.do", method = RequestMethod.GET)
	public String addPaPayCycleChgView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paPayCycleChgVO", new PaPayCycleChgVO());
		return "pa/paPayCycleChg/form";
	}

	/**
	 * 납입주기변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paPayCycleChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paPayCycleChg/regist.do", method = RequestMethod.POST)
	public String addPaPayCycleChg(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaPayCycleChgVO paPayCycleChgVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paPayCycleChgVO", paPayCycleChgVO);
			return "pa/paPayCycleChg/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paPayCycleChgVO.setRegId(loginVO.getUserId());
		paPayCycleChgVO.setUpdId(loginVO.getUserId());

		paPayCycleChgService.registPaPayCycleChg(paPayCycleChgVO);
		status.setComplete();
		return "forward:/pa/paPayCycleChg/list.do";
	}

	/**
	 * 납입주기변경 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paPayCycleChg/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paPayCycleChg/detail.do")
	public String updatePaPayCycleChgView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_chgSeq") String chgSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaPayCycleChgVO vo = new PaPayCycleChgVO();
		vo.setContNo(contNo);
		vo.setChgSeq(chgSeq);
		// 변수명은 CoC 에 따라 paPayCycleChgVO
		model.addAttribute(retrievePaPayCycleChg(vo, searchVO));
		return "pa/paPayCycleChg/form";
	}

	/**
	 * 납입주기변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaPayCycleChgVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paPayCycleChgVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaPayCycleChgVO retrievePaPayCycleChg(PaPayCycleChgVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paPayCycleChgService.retrievePaPayCycleChg(vo);
	}

	/**
	 * 납입주기변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paPayCycleChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paPayCycleChg/modify.do")
	public String updatePaPayCycleChg(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaPayCycleChgVO paPayCycleChgVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paPayCycleChgVO", paPayCycleChgVO);
			return "pa/paPayCycleChg/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paPayCycleChgVO.setUpdId(loginVO.getUserId());

		paPayCycleChgService.modifyPaPayCycleChg(paPayCycleChgVO);
		status.setComplete();
		return "forward:/pa/paPayCycleChg/list.do";
	}

	/**
	 * 납입주기변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paPayCycleChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paPayCycleChg/remove.do")
	public String deletePaPayCycleChg(PaPayCycleChgVO paPayCycleChgVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaPayCycleChg : " + paPayCycleChgVO.getContNo());
		paPayCycleChgService.removePaPayCycleChg(paPayCycleChgVO);
		status.setComplete();
		return "forward:/pa/paPayCycleChg/list.do";
	}

}
