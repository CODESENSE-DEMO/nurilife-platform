package kr.co.nurilife.fis.ar.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ar.service.ArSuspenseReconService;
import kr.co.nurilife.fis.ar.service.ArSuspenseReconVO;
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
 * @Class Name : ArSuspenseReconController.java
 * @Description : 가수금 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     신미경         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ArSuspenseReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArSuspenseReconController.class);

	/** ArSuspenseReconService */
	@Resource(name = "arSuspenseReconService")
	private ArSuspenseReconService arSuspenseReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가수금 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ar/arSuspenseReconList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/arSuspenseReconList.do")
	public String selectArSuspenseReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = arSuspenseReconService.selectArSuspenseReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = arSuspenseReconService.selectArSuspenseReconListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ar/arSuspenseReconList";
	}

	/**
	 * 가수금 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arSuspenseReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/addArSuspenseReconView.do")
	public String addArSuspenseReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("arSuspenseReconVO", new ArSuspenseReconVO());
		return "ar/arSuspenseReconRegister";
	}

	/**
	 * 가수금 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseReconList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/addArSuspenseRecon.do", method = RequestMethod.POST)
	public String addArSuspenseRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArSuspenseReconVO arSuspenseReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arSuspenseReconVO", arSuspenseReconVO);
			return "ar/arSuspenseReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arSuspenseReconVO.setRegId(loginVO.getUserId());
		arSuspenseReconVO.setUpdId(loginVO.getUserId());

		arSuspenseReconService.insertArSuspenseRecon(arSuspenseReconVO);
		status.setComplete();
		return "forward:/ar/arSuspenseReconList.do";
	}

	/**
	 * 가수금 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arSuspenseReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArSuspenseReconView.do")
	public String updateArSuspenseReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ArSuspenseReconVO vo = new ArSuspenseReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 arSuspenseReconVO
		model.addAttribute(selectArSuspenseRecon(vo, searchVO));
		return "ar/arSuspenseReconRegister";
	}

	/**
	 * 가수금 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("arSuspenseReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public ArSuspenseReconVO selectArSuspenseRecon(ArSuspenseReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return arSuspenseReconService.selectArSuspenseRecon(vo);
	}

	/**
	 * 가수금 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArSuspenseRecon.do")
	public String updateArSuspenseRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArSuspenseReconVO arSuspenseReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arSuspenseReconVO", arSuspenseReconVO);
			return "ar/arSuspenseReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arSuspenseReconVO.setUpdId(loginVO.getUserId());

		arSuspenseReconService.updateArSuspenseRecon(arSuspenseReconVO);
		status.setComplete();
		return "forward:/ar/arSuspenseReconList.do";
	}

	/**
	 * 가수금 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/deleteArSuspenseRecon.do")
	public String deleteArSuspenseRecon(ArSuspenseReconVO arSuspenseReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ArSuspenseRecon : " + arSuspenseReconVO.getReconDt());
		arSuspenseReconService.deleteArSuspenseRecon(arSuspenseReconVO);
		status.setComplete();
		return "forward:/ar/arSuspenseReconList.do";
	}

}
