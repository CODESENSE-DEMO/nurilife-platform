package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcDisputeAtchService;
import kr.co.nurilife.ccs.vc.service.VcDisputeAtchVO;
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
 * @Class Name : VcDisputeAtchController.java
 * @Description : 분쟁조정 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     박지영         최초생성
 * @ 2019.02.18     박지영         CSR-2019-0161 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcDisputeAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeAtchController.class);

	/** VcDisputeAtchService */
	@Resource(name = "vcDisputeAtchService")
	private VcDisputeAtchService vcDisputeAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 분쟁조정 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcDisputeAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcDisputeAtchList.do")
	public String selectVcDisputeAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcDisputeAtchService.selectVcDisputeAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcDisputeAtchService.selectVcDisputeAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcDisputeAtchList";
	}

	/**
	 * 분쟁조정 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcDisputeAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcDisputeAtchView.do")
	public String addVcDisputeAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcDisputeAtchVO", new VcDisputeAtchVO());
		return "vc/vcDisputeAtchRegister";
	}

	/**
	 * 분쟁조정 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcDisputeAtch.do", method = RequestMethod.POST)
	public String addVcDisputeAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcDisputeAtchVO vcDisputeAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcDisputeAtchVO", vcDisputeAtchVO);
			return "vc/vcDisputeAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcDisputeAtchVO.setRegId(loginVO.getUserId());
		vcDisputeAtchVO.setUpdId(loginVO.getUserId());

		vcDisputeAtchService.insertVcDisputeAtch(vcDisputeAtchVO);
		status.setComplete();
		return "forward:/vc/vcDisputeAtchList.do";
	}

	/**
	 * 분쟁조정 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcDisputeAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcDisputeAtchView.do")
	public String updateVcDisputeAtchView(@RequestParam("sel_disputeNo") String disputeNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcDisputeAtchVO vo = new VcDisputeAtchVO();
		vo.setDisputeNo(disputeNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 vcDisputeAtchVO
		model.addAttribute(selectVcDisputeAtch(vo, searchVO));
		return "vc/vcDisputeAtchRegister";
	}

	/**
	 * 분쟁조정 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcDisputeAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcDisputeAtchVO selectVcDisputeAtch(VcDisputeAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcDisputeAtchService.selectVcDisputeAtch(vo);
	}

	/**
	 * 분쟁조정 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcDisputeAtch.do")
	public String updateVcDisputeAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcDisputeAtchVO vcDisputeAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcDisputeAtchVO", vcDisputeAtchVO);
			return "vc/vcDisputeAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcDisputeAtchVO.setUpdId(loginVO.getUserId());

		vcDisputeAtchService.updateVcDisputeAtch(vcDisputeAtchVO);
		status.setComplete();
		return "forward:/vc/vcDisputeAtchList.do";
	}

	/**
	 * 분쟁조정 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcDisputeAtch.do")
	public String deleteVcDisputeAtch(VcDisputeAtchVO vcDisputeAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcDisputeAtch : " + vcDisputeAtchVO.getDisputeNo());
		vcDisputeAtchService.deleteVcDisputeAtch(vcDisputeAtchVO);
		status.setComplete();
		return "forward:/vc/vcDisputeAtchList.do";
	}

}
