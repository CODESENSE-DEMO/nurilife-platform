package kr.co.nurilife.nbs.uw.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.uw.service.UwMedicalService;
import kr.co.nurilife.nbs.uw.service.UwMedicalVO;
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
 * @Class Name : UwMedicalController.java
 * @Description : 건강검진 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.20     권혁진         최초생성
 * @ 2013.07.19     김성훈         CSR-2013-0282 페이징 오류 수정
 * @ 2022.09.20     강민호         CSR-2022-0150 개인정보 마스킹 적용
 * @ 2023.08.15     강민호         CSR-2023-0522 예외처리 보완
 * @ 2024.02.22     황보람         CSR-2024-0329 화면 항목 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2011.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class UwMedicalController {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwMedicalController.class);

	/** UwMedicalService */
	@Resource(name = "uwMedicalService")
	private UwMedicalService uwMedicalService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 건강검진 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "uw/uwMedicalList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/uwMedicalList.do")
	public String selectUwMedicalList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = uwMedicalService.selectUwMedicalList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = uwMedicalService.selectUwMedicalListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "uw/uwMedicalList";
	}

	/**
	 * 건강검진 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwMedicalRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwMedicalView.do", method = RequestMethod.GET)
	public String addUwMedicalView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("uwMedicalVO", new UwMedicalVO());
		return "uw/uwMedicalRegister";
	}

	/**
	 * 건강검진을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwMedicalList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwMedical.do", method = RequestMethod.POST)
	public String addUwMedical(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwMedicalVO uwMedicalVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwMedicalVO", uwMedicalVO);
			return "uw/uwMedicalRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwMedicalVO.setRegId(loginVO.getUserId());
		uwMedicalVO.setUpdId(loginVO.getUserId());

		uwMedicalService.insertUwMedical(uwMedicalVO);
		status.setComplete();
		return "forward:/uw/uwMedicalList.do";
	}

	/**
	 * 건강검진 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwMedicalRegister"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwMedicalView.do")
	public String updateUwMedicalView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_medSeq") String medSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		UwMedicalVO vo = new UwMedicalVO();
		vo.setContNo(contNo);
		vo.setMedSeq(medSeq);
		// 변수명은 CoC 에 따라 uwMedicalVO
		model.addAttribute(selectUwMedical(vo, searchVO));
		return "uw/uwMedicalRegister";
	}

	/**
	 * 건강검진을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwMedicalVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("uwMedicalVO") - 조회한 정보
	 * @exception Exception
	 */
	public UwMedicalVO selectUwMedical(UwMedicalVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return uwMedicalService.selectUwMedical(vo);
	}

	/**
	 * 건강검진을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwMedicalList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwMedical.do")
	public String updateUwMedical(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwMedicalVO uwMedicalVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwMedicalVO", uwMedicalVO);
			return "uw/uwMedicalRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwMedicalVO.setUpdId(loginVO.getUserId());

		uwMedicalService.updateUwMedical(uwMedicalVO);
		status.setComplete();
		return "forward:/uw/uwMedicalList.do";
	}

	/**
	 * 건강검진을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwMedicalList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/deleteUwMedical.do")
	public String deleteUwMedical(UwMedicalVO uwMedicalVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete UwMedical : " + uwMedicalVO.getContNo());
		uwMedicalService.deleteUwMedical(uwMedicalVO);
		status.setComplete();
		return "forward:/uw/uwMedicalList.do";
	}

}
