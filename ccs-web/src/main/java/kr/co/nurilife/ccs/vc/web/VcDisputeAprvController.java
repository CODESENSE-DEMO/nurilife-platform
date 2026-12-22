package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcDisputeAprvService;
import kr.co.nurilife.ccs.vc.service.VcDisputeAprvVO;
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
 * @Class Name : VcDisputeAprvController.java
 * @Description : 분쟁조정 결재 Controller Class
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
public class VcDisputeAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeAprvController.class);

	/** VcDisputeAprvService */
	@Resource(name = "vcDisputeAprvService")
	private VcDisputeAprvService vcDisputeAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 분쟁조정 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcDisputeAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcDisputeAprvList.do")
	public String selectVcDisputeAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcDisputeAprvService.selectVcDisputeAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcDisputeAprvService.selectVcDisputeAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcDisputeAprvList";
	}

	/**
	 * 분쟁조정 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcDisputeAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcDisputeAprvView.do")
	public String addVcDisputeAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcDisputeAprvVO", new VcDisputeAprvVO());
		return "vc/vcDisputeAprvRegister";
	}

	/**
	 * 분쟁조정 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcDisputeAprv.do", method = RequestMethod.POST)
	public String addVcDisputeAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcDisputeAprvVO vcDisputeAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcDisputeAprvVO", vcDisputeAprvVO);
			return "vc/vcDisputeAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcDisputeAprvVO.setRegId(loginVO.getUserId());
		vcDisputeAprvVO.setUpdId(loginVO.getUserId());

		vcDisputeAprvService.insertVcDisputeAprv(vcDisputeAprvVO);
		status.setComplete();
		return "forward:/vc/vcDisputeAprvList.do";
	}

	/**
	 * 분쟁조정 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcDisputeAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcDisputeAprvView.do")
	public String updateVcDisputeAprvView(@RequestParam("sel_disputeNo") String disputeNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcDisputeAprvVO vo = new VcDisputeAprvVO();
		vo.setDisputeNo(disputeNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 vcDisputeAprvVO
		model.addAttribute(selectVcDisputeAprv(vo, searchVO));
		return "vc/vcDisputeAprvRegister";
	}

	/**
	 * 분쟁조정 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcDisputeAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcDisputeAprvVO selectVcDisputeAprv(VcDisputeAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcDisputeAprvService.selectVcDisputeAprv(vo);
	}

	/**
	 * 분쟁조정 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcDisputeAprv.do")
	public String updateVcDisputeAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcDisputeAprvVO vcDisputeAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcDisputeAprvVO", vcDisputeAprvVO);
			return "vc/vcDisputeAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcDisputeAprvVO.setUpdId(loginVO.getUserId());

		vcDisputeAprvService.updateVcDisputeAprv(vcDisputeAprvVO);
		status.setComplete();
		return "forward:/vc/vcDisputeAprvList.do";
	}

	/**
	 * 분쟁조정 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcDisputeAprv.do")
	public String deleteVcDisputeAprv(VcDisputeAprvVO vcDisputeAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcDisputeAprv : " + vcDisputeAprvVO.getDisputeNo());
		vcDisputeAprvService.deleteVcDisputeAprv(vcDisputeAprvVO);
		status.setComplete();
		return "forward:/vc/vcDisputeAprvList.do";
	}

}
