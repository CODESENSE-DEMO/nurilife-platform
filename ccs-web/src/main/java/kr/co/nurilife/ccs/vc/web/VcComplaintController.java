package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcComplaintService;
import kr.co.nurilife.ccs.vc.service.VcComplaintVO;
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
 * @Class Name : VcComplaintController.java
 * @Description : 민원 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     황보람         최초생성
 * @ 2016.06.06     박지영         CSR-2016-0321 금감원 지적사항 반영
 * @ 2018.05.06     이정민         CSR-2018-0637 운영 오류 수정
 * @ 2018.08.27     이정민         CSR-2018-0490 컬럼 추가에 따른 수정
 * @ 2021.11.23     조은비         CSR-2021-0187 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcComplaintController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintController.class);

	/** VcComplaintService */
	@Resource(name = "vcComplaintService")
	private VcComplaintService vcComplaintService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 민원 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcComplaintList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcComplaintList.do")
	public String selectVcComplaintList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcComplaintService.selectVcComplaintList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcComplaintService.selectVcComplaintListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcComplaintList";
	}

	/**
	 * 민원 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcComplaintRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcComplaintView.do")
	public String addVcComplaintView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcComplaintVO", new VcComplaintVO());
		return "vc/vcComplaintRegister";
	}

	/**
	 * 민원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcComplaint.do", method = RequestMethod.POST)
	public String addVcComplaint(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcComplaintVO vcComplaintVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcComplaintVO", vcComplaintVO);
			return "vc/vcComplaintRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcComplaintVO.setRegId(loginVO.getUserId());
		vcComplaintVO.setUpdId(loginVO.getUserId());

		vcComplaintService.insertVcComplaint(vcComplaintVO);
		status.setComplete();
		return "forward:/vc/vcComplaintList.do";
	}

	/**
	 * 민원 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcComplaintRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcComplaintView.do")
	public String updateVcComplaintView(@RequestParam("sel_complaintNo") String complaintNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcComplaintVO vo = new VcComplaintVO();
		vo.setComplaintNo(complaintNo);
		// 변수명은 CoC 에 따라 vcComplaintVO
		model.addAttribute(selectVcComplaint(vo, searchVO));
		return "vc/vcComplaintRegister";
	}

	/**
	 * 민원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcComplaintVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcComplaintVO selectVcComplaint(VcComplaintVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcComplaintService.selectVcComplaint(vo);
	}

	/**
	 * 민원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcComplaint.do")
	public String updateVcComplaint(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcComplaintVO vcComplaintVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcComplaintVO", vcComplaintVO);
			return "vc/vcComplaintRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcComplaintVO.setUpdId(loginVO.getUserId());

		vcComplaintService.updateVcComplaint(vcComplaintVO);
		status.setComplete();
		return "forward:/vc/vcComplaintList.do";
	}

	/**
	 * 민원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcComplaint.do")
	public String deleteVcComplaint(VcComplaintVO vcComplaintVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcComplaint : " + vcComplaintVO.getComplaintNo());
		vcComplaintService.deleteVcComplaint(vcComplaintVO);
		status.setComplete();
		return "forward:/vc/vcComplaintList.do";
	}

}
