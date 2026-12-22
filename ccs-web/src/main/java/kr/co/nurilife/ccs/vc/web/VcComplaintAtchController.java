package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcComplaintAtchService;
import kr.co.nurilife.ccs.vc.service.VcComplaintAtchVO;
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
 * @Class Name : VcComplaintAtchController.java
 * @Description : 민원 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     신미경         최초생성
 * @ 2020.05.10     신미경         CSR-2020-0478 화면 항목 변경
 * @ 2022.06.03     권혁진         CSR-2022-0590 운영 오류 수정
 * @ 2022.07.02     정수진         CSR-2022-0406 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcComplaintAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintAtchController.class);

	/** VcComplaintAtchService */
	@Resource(name = "vcComplaintAtchService")
	private VcComplaintAtchService vcComplaintAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 민원 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcComplaintAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcComplaintAtchList.do")
	public String selectVcComplaintAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcComplaintAtchService.selectVcComplaintAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcComplaintAtchService.selectVcComplaintAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcComplaintAtchList";
	}

	/**
	 * 민원 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcComplaintAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcComplaintAtchView.do")
	public String addVcComplaintAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcComplaintAtchVO", new VcComplaintAtchVO());
		return "vc/vcComplaintAtchRegister";
	}

	/**
	 * 민원 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcComplaintAtch.do", method = RequestMethod.POST)
	public String addVcComplaintAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcComplaintAtchVO vcComplaintAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcComplaintAtchVO", vcComplaintAtchVO);
			return "vc/vcComplaintAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcComplaintAtchVO.setRegId(loginVO.getUserId());
		vcComplaintAtchVO.setUpdId(loginVO.getUserId());

		vcComplaintAtchService.insertVcComplaintAtch(vcComplaintAtchVO);
		status.setComplete();
		return "forward:/vc/vcComplaintAtchList.do";
	}

	/**
	 * 민원 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcComplaintAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcComplaintAtchView.do")
	public String updateVcComplaintAtchView(@RequestParam("sel_complaintNo") String complaintNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcComplaintAtchVO vo = new VcComplaintAtchVO();
		vo.setComplaintNo(complaintNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 vcComplaintAtchVO
		model.addAttribute(selectVcComplaintAtch(vo, searchVO));
		return "vc/vcComplaintAtchRegister";
	}

	/**
	 * 민원 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcComplaintAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcComplaintAtchVO selectVcComplaintAtch(VcComplaintAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcComplaintAtchService.selectVcComplaintAtch(vo);
	}

	/**
	 * 민원 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcComplaintAtch.do")
	public String updateVcComplaintAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcComplaintAtchVO vcComplaintAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcComplaintAtchVO", vcComplaintAtchVO);
			return "vc/vcComplaintAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcComplaintAtchVO.setUpdId(loginVO.getUserId());

		vcComplaintAtchService.updateVcComplaintAtch(vcComplaintAtchVO);
		status.setComplete();
		return "forward:/vc/vcComplaintAtchList.do";
	}

	/**
	 * 민원 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcComplaintAtch.do")
	public String deleteVcComplaintAtch(VcComplaintAtchVO vcComplaintAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcComplaintAtch : " + vcComplaintAtchVO.getComplaintNo());
		vcComplaintAtchService.deleteVcComplaintAtch(vcComplaintAtchVO);
		status.setComplete();
		return "forward:/vc/vcComplaintAtchList.do";
	}

}
