package kr.co.nurilife.nbs.nb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.nb.service.NbInsuredService;
import kr.co.nurilife.nbs.nb.service.NbInsuredVO;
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
 * @Class Name : NbInsuredController.java
 * @Description : 피보험자 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.14     강민호         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2011.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class NbInsuredController {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbInsuredController.class);

	/** NbInsuredService */
	@Resource(name = "nbInsuredService")
	private NbInsuredService nbInsuredService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 피보험자 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "nb/nbInsuredList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/nbInsuredList.do")
	public String selectNbInsuredList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = nbInsuredService.selectNbInsuredList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = nbInsuredService.selectNbInsuredListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "nb/nbInsuredList";
	}

	/**
	 * 피보험자 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbInsuredRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbInsuredView.do", method = RequestMethod.GET)
	public String addNbInsuredView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("nbInsuredVO", new NbInsuredVO());
		return "nb/nbInsuredRegister";
	}

	/**
	 * 피보험자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbInsuredList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbInsured.do", method = RequestMethod.POST)
	public String addNbInsured(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbInsuredVO nbInsuredVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbInsuredVO", nbInsuredVO);
			return "nb/nbInsuredRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbInsuredVO.setRegId(loginVO.getUserId());
		nbInsuredVO.setUpdId(loginVO.getUserId());

		nbInsuredService.insertNbInsured(nbInsuredVO);
		status.setComplete();
		return "forward:/nb/nbInsuredList.do";
	}

	/**
	 * 피보험자 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbInsuredRegister"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbInsuredView.do")
	public String updateNbInsuredView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_insuredSeq") String insuredSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		NbInsuredVO vo = new NbInsuredVO();
		vo.setContNo(contNo);
		vo.setInsuredSeq(insuredSeq);
		// 변수명은 CoC 에 따라 nbInsuredVO
		model.addAttribute(selectNbInsured(vo, searchVO));
		return "nb/nbInsuredRegister";
	}

	/**
	 * 피보험자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbInsuredVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("nbInsuredVO") - 조회한 정보
	 * @exception Exception
	 */
	public NbInsuredVO selectNbInsured(NbInsuredVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return nbInsuredService.selectNbInsured(vo);
	}

	/**
	 * 피보험자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbInsuredList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbInsured.do")
	public String updateNbInsured(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbInsuredVO nbInsuredVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbInsuredVO", nbInsuredVO);
			return "nb/nbInsuredRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbInsuredVO.setUpdId(loginVO.getUserId());

		nbInsuredService.updateNbInsured(nbInsuredVO);
		status.setComplete();
		return "forward:/nb/nbInsuredList.do";
	}

	/**
	 * 피보험자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbInsuredList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/deleteNbInsured.do")
	public String deleteNbInsured(NbInsuredVO nbInsuredVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete NbInsured : " + nbInsuredVO.getContNo());
		nbInsuredService.deleteNbInsured(nbInsuredVO);
		status.setComplete();
		return "forward:/nb/nbInsuredList.do";
	}

}
