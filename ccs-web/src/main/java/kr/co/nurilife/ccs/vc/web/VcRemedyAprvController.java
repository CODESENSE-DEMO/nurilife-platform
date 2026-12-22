package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcRemedyAprvService;
import kr.co.nurilife.ccs.vc.service.VcRemedyAprvVO;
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
 * @Class Name : VcRemedyAprvController.java
 * @Description : 개선과제 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     조은비         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcRemedyAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyAprvController.class);

	/** VcRemedyAprvService */
	@Resource(name = "vcRemedyAprvService")
	private VcRemedyAprvService vcRemedyAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 개선과제 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcRemedyAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcRemedyAprvList.do")
	public String selectVcRemedyAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcRemedyAprvService.selectVcRemedyAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcRemedyAprvService.selectVcRemedyAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcRemedyAprvList";
	}

	/**
	 * 개선과제 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcRemedyAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcRemedyAprvView.do")
	public String addVcRemedyAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcRemedyAprvVO", new VcRemedyAprvVO());
		return "vc/vcRemedyAprvRegister";
	}

	/**
	 * 개선과제 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcRemedyAprv.do", method = RequestMethod.POST)
	public String addVcRemedyAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcRemedyAprvVO vcRemedyAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcRemedyAprvVO", vcRemedyAprvVO);
			return "vc/vcRemedyAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcRemedyAprvVO.setRegId(loginVO.getUserId());
		vcRemedyAprvVO.setUpdId(loginVO.getUserId());

		vcRemedyAprvService.insertVcRemedyAprv(vcRemedyAprvVO);
		status.setComplete();
		return "forward:/vc/vcRemedyAprvList.do";
	}

	/**
	 * 개선과제 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcRemedyAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcRemedyAprvView.do")
	public String updateVcRemedyAprvView(@RequestParam("sel_remedyNo") String remedyNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcRemedyAprvVO vo = new VcRemedyAprvVO();
		vo.setRemedyNo(remedyNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 vcRemedyAprvVO
		model.addAttribute(selectVcRemedyAprv(vo, searchVO));
		return "vc/vcRemedyAprvRegister";
	}

	/**
	 * 개선과제 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcRemedyAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcRemedyAprvVO selectVcRemedyAprv(VcRemedyAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcRemedyAprvService.selectVcRemedyAprv(vo);
	}

	/**
	 * 개선과제 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcRemedyAprv.do")
	public String updateVcRemedyAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcRemedyAprvVO vcRemedyAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcRemedyAprvVO", vcRemedyAprvVO);
			return "vc/vcRemedyAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcRemedyAprvVO.setUpdId(loginVO.getUserId());

		vcRemedyAprvService.updateVcRemedyAprv(vcRemedyAprvVO);
		status.setComplete();
		return "forward:/vc/vcRemedyAprvList.do";
	}

	/**
	 * 개선과제 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcRemedyAprv.do")
	public String deleteVcRemedyAprv(VcRemedyAprvVO vcRemedyAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcRemedyAprv : " + vcRemedyAprvVO.getRemedyNo());
		vcRemedyAprvService.deleteVcRemedyAprv(vcRemedyAprvVO);
		status.setComplete();
		return "forward:/vc/vcRemedyAprvList.do";
	}

}
