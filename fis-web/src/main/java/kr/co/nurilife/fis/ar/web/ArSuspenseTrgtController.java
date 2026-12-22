package kr.co.nurilife.fis.ar.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ar.service.ArSuspenseTrgtService;
import kr.co.nurilife.fis.ar.service.ArSuspenseTrgtVO;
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
 * @Class Name : ArSuspenseTrgtController.java
 * @Description : 가수금 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.15     황보람         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ArSuspenseTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArSuspenseTrgtController.class);

	/** ArSuspenseTrgtService */
	@Resource(name = "arSuspenseTrgtService")
	private ArSuspenseTrgtService arSuspenseTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가수금 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ar/arSuspenseTrgtList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/arSuspenseTrgtList.do")
	public String selectArSuspenseTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = arSuspenseTrgtService.selectArSuspenseTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = arSuspenseTrgtService.selectArSuspenseTrgtListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ar/arSuspenseTrgtList";
	}

	/**
	 * 가수금 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arSuspenseTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/addArSuspenseTrgtView.do")
	public String addArSuspenseTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("arSuspenseTrgtVO", new ArSuspenseTrgtVO());
		return "ar/arSuspenseTrgtRegister";
	}

	/**
	 * 가수금 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/addArSuspenseTrgt.do", method = RequestMethod.POST)
	public String addArSuspenseTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArSuspenseTrgtVO arSuspenseTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arSuspenseTrgtVO", arSuspenseTrgtVO);
			return "ar/arSuspenseTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arSuspenseTrgtVO.setRegId(loginVO.getUserId());
		arSuspenseTrgtVO.setUpdId(loginVO.getUserId());

		arSuspenseTrgtService.insertArSuspenseTrgt(arSuspenseTrgtVO);
		status.setComplete();
		return "forward:/ar/arSuspenseTrgtList.do";
	}

	/**
	 * 가수금 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arSuspenseTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArSuspenseTrgtView.do")
	public String updateArSuspenseTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ArSuspenseTrgtVO vo = new ArSuspenseTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 arSuspenseTrgtVO
		model.addAttribute(selectArSuspenseTrgt(vo, searchVO));
		return "ar/arSuspenseTrgtRegister";
	}

	/**
	 * 가수금 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("arSuspenseTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public ArSuspenseTrgtVO selectArSuspenseTrgt(ArSuspenseTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return arSuspenseTrgtService.selectArSuspenseTrgt(vo);
	}

	/**
	 * 가수금 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArSuspenseTrgt.do")
	public String updateArSuspenseTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArSuspenseTrgtVO arSuspenseTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arSuspenseTrgtVO", arSuspenseTrgtVO);
			return "ar/arSuspenseTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arSuspenseTrgtVO.setUpdId(loginVO.getUserId());

		arSuspenseTrgtService.updateArSuspenseTrgt(arSuspenseTrgtVO);
		status.setComplete();
		return "forward:/ar/arSuspenseTrgtList.do";
	}

	/**
	 * 가수금 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/deleteArSuspenseTrgt.do")
	public String deleteArSuspenseTrgt(ArSuspenseTrgtVO arSuspenseTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ArSuspenseTrgt : " + arSuspenseTrgtVO.getExtrDt());
		arSuspenseTrgtService.deleteArSuspenseTrgt(arSuspenseTrgtVO);
		status.setComplete();
		return "forward:/ar/arSuspenseTrgtList.do";
	}

}
