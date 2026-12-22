package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcRemedyAtchService;
import kr.co.nurilife.ccs.vc.service.VcRemedyAtchVO;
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
 * @Class Name : VcRemedyAtchController.java
 * @Description : 개선과제 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     오지은         최초생성
 * @ 2015.05.06     신미경         CSR-2015-0212 페이징 오류 수정
 * @ 2015.07.24     정수진         CSR-2015-0457 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcRemedyAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyAtchController.class);

	/** VcRemedyAtchService */
	@Resource(name = "vcRemedyAtchService")
	private VcRemedyAtchService vcRemedyAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 개선과제 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcRemedyAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcRemedyAtchList.do")
	public String selectVcRemedyAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcRemedyAtchService.selectVcRemedyAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcRemedyAtchService.selectVcRemedyAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcRemedyAtchList";
	}

	/**
	 * 개선과제 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcRemedyAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcRemedyAtchView.do")
	public String addVcRemedyAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcRemedyAtchVO", new VcRemedyAtchVO());
		return "vc/vcRemedyAtchRegister";
	}

	/**
	 * 개선과제 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcRemedyAtch.do", method = RequestMethod.POST)
	public String addVcRemedyAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcRemedyAtchVO vcRemedyAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcRemedyAtchVO", vcRemedyAtchVO);
			return "vc/vcRemedyAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcRemedyAtchVO.setRegId(loginVO.getUserId());
		vcRemedyAtchVO.setUpdId(loginVO.getUserId());

		vcRemedyAtchService.insertVcRemedyAtch(vcRemedyAtchVO);
		status.setComplete();
		return "forward:/vc/vcRemedyAtchList.do";
	}

	/**
	 * 개선과제 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcRemedyAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcRemedyAtchView.do")
	public String updateVcRemedyAtchView(@RequestParam("sel_remedyNo") String remedyNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcRemedyAtchVO vo = new VcRemedyAtchVO();
		vo.setRemedyNo(remedyNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 vcRemedyAtchVO
		model.addAttribute(selectVcRemedyAtch(vo, searchVO));
		return "vc/vcRemedyAtchRegister";
	}

	/**
	 * 개선과제 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcRemedyAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcRemedyAtchVO selectVcRemedyAtch(VcRemedyAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcRemedyAtchService.selectVcRemedyAtch(vo);
	}

	/**
	 * 개선과제 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcRemedyAtch.do")
	public String updateVcRemedyAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcRemedyAtchVO vcRemedyAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcRemedyAtchVO", vcRemedyAtchVO);
			return "vc/vcRemedyAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcRemedyAtchVO.setUpdId(loginVO.getUserId());

		vcRemedyAtchService.updateVcRemedyAtch(vcRemedyAtchVO);
		status.setComplete();
		return "forward:/vc/vcRemedyAtchList.do";
	}

	/**
	 * 개선과제 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcRemedyAtch.do")
	public String deleteVcRemedyAtch(VcRemedyAtchVO vcRemedyAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcRemedyAtch : " + vcRemedyAtchVO.getRemedyNo());
		vcRemedyAtchService.deleteVcRemedyAtch(vcRemedyAtchVO);
		status.setComplete();
		return "forward:/vc/vcRemedyAtchList.do";
	}

}
