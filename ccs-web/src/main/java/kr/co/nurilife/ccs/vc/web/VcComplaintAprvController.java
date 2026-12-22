package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcComplaintAprvService;
import kr.co.nurilife.ccs.vc.service.VcComplaintAprvVO;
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
 * @Class Name : VcComplaintAprvController.java
 * @Description : 민원 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     신미경         최초생성
 * @ 2022.01.12     조은비         CSR-2022-0135 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcComplaintAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintAprvController.class);

	/** VcComplaintAprvService */
	@Resource(name = "vcComplaintAprvService")
	private VcComplaintAprvService vcComplaintAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 민원 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcComplaintAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcComplaintAprvList.do")
	public String selectVcComplaintAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcComplaintAprvService.selectVcComplaintAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcComplaintAprvService.selectVcComplaintAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcComplaintAprvList";
	}

	/**
	 * 민원 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcComplaintAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcComplaintAprvView.do")
	public String addVcComplaintAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcComplaintAprvVO", new VcComplaintAprvVO());
		return "vc/vcComplaintAprvRegister";
	}

	/**
	 * 민원 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcComplaintAprv.do", method = RequestMethod.POST)
	public String addVcComplaintAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcComplaintAprvVO vcComplaintAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcComplaintAprvVO", vcComplaintAprvVO);
			return "vc/vcComplaintAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcComplaintAprvVO.setRegId(loginVO.getUserId());
		vcComplaintAprvVO.setUpdId(loginVO.getUserId());

		vcComplaintAprvService.insertVcComplaintAprv(vcComplaintAprvVO);
		status.setComplete();
		return "forward:/vc/vcComplaintAprvList.do";
	}

	/**
	 * 민원 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcComplaintAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcComplaintAprvView.do")
	public String updateVcComplaintAprvView(@RequestParam("sel_complaintNo") String complaintNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcComplaintAprvVO vo = new VcComplaintAprvVO();
		vo.setComplaintNo(complaintNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 vcComplaintAprvVO
		model.addAttribute(selectVcComplaintAprv(vo, searchVO));
		return "vc/vcComplaintAprvRegister";
	}

	/**
	 * 민원 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcComplaintAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcComplaintAprvVO selectVcComplaintAprv(VcComplaintAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcComplaintAprvService.selectVcComplaintAprv(vo);
	}

	/**
	 * 민원 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcComplaintAprv.do")
	public String updateVcComplaintAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcComplaintAprvVO vcComplaintAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcComplaintAprvVO", vcComplaintAprvVO);
			return "vc/vcComplaintAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcComplaintAprvVO.setUpdId(loginVO.getUserId());

		vcComplaintAprvService.updateVcComplaintAprv(vcComplaintAprvVO);
		status.setComplete();
		return "forward:/vc/vcComplaintAprvList.do";
	}

	/**
	 * 민원 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcComplaintAprv.do")
	public String deleteVcComplaintAprv(VcComplaintAprvVO vcComplaintAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcComplaintAprv : " + vcComplaintAprvVO.getComplaintNo());
		vcComplaintAprvService.deleteVcComplaintAprv(vcComplaintAprvVO);
		status.setComplete();
		return "forward:/vc/vcComplaintAprvList.do";
	}

}
