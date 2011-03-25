package kr.co.nurilife.nbs.uw.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.uw.service.UwExclusionService;
import kr.co.nurilife.nbs.uw.service.UwExclusionVO;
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
 * @Class Name : UwExclusionController.java
 * @Description : 부담보 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.05     정수진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class UwExclusionController {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwExclusionController.class);

	/** UwExclusionService */
	@Resource(name = "uwExclusionService")
	private UwExclusionService uwExclusionService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 부담보 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "uw/uwExclusionList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/uwExclusionList.do")
	public String selectUwExclusionList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = uwExclusionService.selectUwExclusionList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = uwExclusionService.selectUwExclusionListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "uw/uwExclusionList";
	}

	/**
	 * 부담보 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwExclusionRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwExclusionView.do", method = RequestMethod.GET)
	public String addUwExclusionView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("uwExclusionVO", new UwExclusionVO());
		return "uw/uwExclusionRegister";
	}

	/**
	 * 부담보을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwExclusionList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwExclusion.do", method = RequestMethod.POST)
	public String addUwExclusion(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwExclusionVO uwExclusionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwExclusionVO", uwExclusionVO);
			return "uw/uwExclusionRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwExclusionVO.setRegId(loginVO.getUserId());
		uwExclusionVO.setUpdId(loginVO.getUserId());

		uwExclusionService.insertUwExclusion(uwExclusionVO);
		status.setComplete();
		return "forward:/uw/uwExclusionList.do";
	}

	/**
	 * 부담보 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwExclusionRegister"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwExclusionView.do")
	public String updateUwExclusionView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_exclSeq") String exclSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		UwExclusionVO vo = new UwExclusionVO();
		vo.setContNo(contNo);
		vo.setExclSeq(exclSeq);
		// 변수명은 CoC 에 따라 uwExclusionVO
		model.addAttribute(selectUwExclusion(vo, searchVO));
		return "uw/uwExclusionRegister";
	}

	/**
	 * 부담보을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwExclusionVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("uwExclusionVO") - 조회한 정보
	 * @exception Exception
	 */
	public UwExclusionVO selectUwExclusion(UwExclusionVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return uwExclusionService.selectUwExclusion(vo);
	}

	/**
	 * 부담보을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwExclusionList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwExclusion.do")
	public String updateUwExclusion(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwExclusionVO uwExclusionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwExclusionVO", uwExclusionVO);
			return "uw/uwExclusionRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwExclusionVO.setUpdId(loginVO.getUserId());

		uwExclusionService.updateUwExclusion(uwExclusionVO);
		status.setComplete();
		return "forward:/uw/uwExclusionList.do";
	}

	/**
	 * 부담보을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwExclusionList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/deleteUwExclusion.do")
	public String deleteUwExclusion(UwExclusionVO uwExclusionVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete UwExclusion : " + uwExclusionVO.getContNo());
		uwExclusionService.deleteUwExclusion(uwExclusionVO);
		status.setComplete();
		return "forward:/uw/uwExclusionList.do";
	}

}
