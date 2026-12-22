package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcComplaintDtlService;
import kr.co.nurilife.ccs.vc.service.VcComplaintDtlVO;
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
 * @Class Name : VcComplaintDtlController.java
 * @Description : 민원 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     강민호         최초생성
 * @ 2018.07.18     신미경         CSR-2018-0549 차세대 전환 대응
 * @ 2020.01.14     임재현         CSR-2020-0620 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcComplaintDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintDtlController.class);

	/** VcComplaintDtlService */
	@Resource(name = "vcComplaintDtlService")
	private VcComplaintDtlService vcComplaintDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 민원 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcComplaintDtlList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcComplaintDtlList.do")
	public String selectVcComplaintDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcComplaintDtlService.selectVcComplaintDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcComplaintDtlService.selectVcComplaintDtlListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcComplaintDtlList";
	}

	/**
	 * 민원 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcComplaintDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcComplaintDtlView.do")
	public String addVcComplaintDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcComplaintDtlVO", new VcComplaintDtlVO());
		return "vc/vcComplaintDtlRegister";
	}

	/**
	 * 민원 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcComplaintDtl.do", method = RequestMethod.POST)
	public String addVcComplaintDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcComplaintDtlVO vcComplaintDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcComplaintDtlVO", vcComplaintDtlVO);
			return "vc/vcComplaintDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcComplaintDtlVO.setRegId(loginVO.getUserId());
		vcComplaintDtlVO.setUpdId(loginVO.getUserId());

		vcComplaintDtlService.insertVcComplaintDtl(vcComplaintDtlVO);
		status.setComplete();
		return "forward:/vc/vcComplaintDtlList.do";
	}

	/**
	 * 민원 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcComplaintDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcComplaintDtlView.do")
	public String updateVcComplaintDtlView(@RequestParam("sel_complaintNo") String complaintNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcComplaintDtlVO vo = new VcComplaintDtlVO();
		vo.setComplaintNo(complaintNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 vcComplaintDtlVO
		model.addAttribute(selectVcComplaintDtl(vo, searchVO));
		return "vc/vcComplaintDtlRegister";
	}

	/**
	 * 민원 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcComplaintDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcComplaintDtlVO selectVcComplaintDtl(VcComplaintDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcComplaintDtlService.selectVcComplaintDtl(vo);
	}

	/**
	 * 민원 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcComplaintDtl.do")
	public String updateVcComplaintDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcComplaintDtlVO vcComplaintDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcComplaintDtlVO", vcComplaintDtlVO);
			return "vc/vcComplaintDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcComplaintDtlVO.setUpdId(loginVO.getUserId());

		vcComplaintDtlService.updateVcComplaintDtl(vcComplaintDtlVO);
		status.setComplete();
		return "forward:/vc/vcComplaintDtlList.do";
	}

	/**
	 * 민원 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcComplaintDtl.do")
	public String deleteVcComplaintDtl(VcComplaintDtlVO vcComplaintDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcComplaintDtl : " + vcComplaintDtlVO.getComplaintNo());
		vcComplaintDtlService.deleteVcComplaintDtl(vcComplaintDtlVO);
		status.setComplete();
		return "forward:/vc/vcComplaintDtlList.do";
	}

}
