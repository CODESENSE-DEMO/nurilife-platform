package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionAtchService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionAtchVO;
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
 * @Class Name : VcVocOpinionAtchController.java
 * @Description : 고객의소리 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     신미경         최초생성
 * @ 2021.01.27     강민호         CSR-2021-0077 예외처리 보완
 * @ 2024.02.14     한승우         CSR-2024-0019 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcVocOpinionAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionAtchController.class);

	/** VcVocOpinionAtchService */
	@Resource(name = "vcVocOpinionAtchService")
	private VcVocOpinionAtchService vcVocOpinionAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객의소리 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcVocOpinionAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcVocOpinionAtchList.do")
	public String selectVcVocOpinionAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcVocOpinionAtchService.selectVcVocOpinionAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcVocOpinionAtchService.selectVcVocOpinionAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcVocOpinionAtchList";
	}

	/**
	 * 고객의소리 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcVocOpinionAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcVocOpinionAtchView.do")
	public String addVcVocOpinionAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcVocOpinionAtchVO", new VcVocOpinionAtchVO());
		return "vc/vcVocOpinionAtchRegister";
	}

	/**
	 * 고객의소리 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcVocOpinionAtch.do", method = RequestMethod.POST)
	public String addVcVocOpinionAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcVocOpinionAtchVO vcVocOpinionAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcVocOpinionAtchVO", vcVocOpinionAtchVO);
			return "vc/vcVocOpinionAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcVocOpinionAtchVO.setRegId(loginVO.getUserId());
		vcVocOpinionAtchVO.setUpdId(loginVO.getUserId());

		vcVocOpinionAtchService.insertVcVocOpinionAtch(vcVocOpinionAtchVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionAtchList.do";
	}

	/**
	 * 고객의소리 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcVocOpinionAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcVocOpinionAtchView.do")
	public String updateVcVocOpinionAtchView(@RequestParam("sel_vocNo") String vocNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcVocOpinionAtchVO vo = new VcVocOpinionAtchVO();
		vo.setVocNo(vocNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 vcVocOpinionAtchVO
		model.addAttribute(selectVcVocOpinionAtch(vo, searchVO));
		return "vc/vcVocOpinionAtchRegister";
	}

	/**
	 * 고객의소리 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcVocOpinionAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcVocOpinionAtchVO selectVcVocOpinionAtch(VcVocOpinionAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcVocOpinionAtchService.selectVcVocOpinionAtch(vo);
	}

	/**
	 * 고객의소리 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcVocOpinionAtch.do")
	public String updateVcVocOpinionAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcVocOpinionAtchVO vcVocOpinionAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcVocOpinionAtchVO", vcVocOpinionAtchVO);
			return "vc/vcVocOpinionAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcVocOpinionAtchVO.setUpdId(loginVO.getUserId());

		vcVocOpinionAtchService.updateVcVocOpinionAtch(vcVocOpinionAtchVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionAtchList.do";
	}

	/**
	 * 고객의소리 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcVocOpinionAtch.do")
	public String deleteVcVocOpinionAtch(VcVocOpinionAtchVO vcVocOpinionAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcVocOpinionAtch : " + vcVocOpinionAtchVO.getVocNo());
		vcVocOpinionAtchService.deleteVcVocOpinionAtch(vcVocOpinionAtchVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionAtchList.do";
	}

}
