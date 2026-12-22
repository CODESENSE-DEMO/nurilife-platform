package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcComplaintHistService;
import kr.co.nurilife.ccs.vc.service.VcComplaintHistVO;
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
 * @Class Name : VcComplaintHistController.java
 * @Description : 민원 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     조은비         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcComplaintHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintHistController.class);

	/** VcComplaintHistService */
	@Resource(name = "vcComplaintHistService")
	private VcComplaintHistService vcComplaintHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 민원 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcComplaintHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcComplaintHistList.do")
	public String selectVcComplaintHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcComplaintHistService.selectVcComplaintHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcComplaintHistService.selectVcComplaintHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcComplaintHistList";
	}

	/**
	 * 민원 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcComplaintHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcComplaintHistView.do")
	public String addVcComplaintHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcComplaintHistVO", new VcComplaintHistVO());
		return "vc/vcComplaintHistRegister";
	}

	/**
	 * 민원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcComplaintHist.do", method = RequestMethod.POST)
	public String addVcComplaintHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcComplaintHistVO vcComplaintHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcComplaintHistVO", vcComplaintHistVO);
			return "vc/vcComplaintHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcComplaintHistVO.setRegId(loginVO.getUserId());
		vcComplaintHistVO.setUpdId(loginVO.getUserId());

		vcComplaintHistService.insertVcComplaintHist(vcComplaintHistVO);
		status.setComplete();
		return "forward:/vc/vcComplaintHistList.do";
	}

	/**
	 * 민원 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcComplaintHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcComplaintHistView.do")
	public String updateVcComplaintHistView(@RequestParam("sel_complaintNo") String complaintNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcComplaintHistVO vo = new VcComplaintHistVO();
		vo.setComplaintNo(complaintNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 vcComplaintHistVO
		model.addAttribute(selectVcComplaintHist(vo, searchVO));
		return "vc/vcComplaintHistRegister";
	}

	/**
	 * 민원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcComplaintHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcComplaintHistVO selectVcComplaintHist(VcComplaintHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcComplaintHistService.selectVcComplaintHist(vo);
	}

	/**
	 * 민원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcComplaintHist.do")
	public String updateVcComplaintHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcComplaintHistVO vcComplaintHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcComplaintHistVO", vcComplaintHistVO);
			return "vc/vcComplaintHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcComplaintHistVO.setUpdId(loginVO.getUserId());

		vcComplaintHistService.updateVcComplaintHist(vcComplaintHistVO);
		status.setComplete();
		return "forward:/vc/vcComplaintHistList.do";
	}

	/**
	 * 민원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcComplaintHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcComplaintHist.do")
	public String deleteVcComplaintHist(VcComplaintHistVO vcComplaintHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcComplaintHist : " + vcComplaintHistVO.getComplaintNo());
		vcComplaintHistService.deleteVcComplaintHist(vcComplaintHistVO);
		status.setComplete();
		return "forward:/vc/vcComplaintHistList.do";
	}

}
