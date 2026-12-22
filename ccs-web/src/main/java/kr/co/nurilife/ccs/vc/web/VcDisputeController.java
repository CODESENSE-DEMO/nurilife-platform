package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcDisputeService;
import kr.co.nurilife.ccs.vc.service.VcDisputeVO;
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
 * @Class Name : VcDisputeController.java
 * @Description : 분쟁조정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     윤태식         최초생성
 * @ 2014.12.08     정수진         CSR-2014-0508 컬럼 추가에 따른 수정
 * @ 2022.07.13     서준호         CSR-2022-0730 상품 개정 반영
 * @ 2024.01.06     조은비         CSR-2024-0865 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcDisputeController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeController.class);

	/** VcDisputeService */
	@Resource(name = "vcDisputeService")
	private VcDisputeService vcDisputeService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 분쟁조정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcDisputeList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcDisputeList.do")
	public String selectVcDisputeList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcDisputeService.selectVcDisputeList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcDisputeService.selectVcDisputeListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcDisputeList";
	}

	/**
	 * 분쟁조정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcDisputeRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcDisputeView.do")
	public String addVcDisputeView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcDisputeVO", new VcDisputeVO());
		return "vc/vcDisputeRegister";
	}

	/**
	 * 분쟁조정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcDispute.do", method = RequestMethod.POST)
	public String addVcDispute(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcDisputeVO vcDisputeVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcDisputeVO", vcDisputeVO);
			return "vc/vcDisputeRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcDisputeVO.setRegId(loginVO.getUserId());
		vcDisputeVO.setUpdId(loginVO.getUserId());

		vcDisputeService.insertVcDispute(vcDisputeVO);
		status.setComplete();
		return "forward:/vc/vcDisputeList.do";
	}

	/**
	 * 분쟁조정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcDisputeRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcDisputeView.do")
	public String updateVcDisputeView(@RequestParam("sel_disputeNo") String disputeNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcDisputeVO vo = new VcDisputeVO();
		vo.setDisputeNo(disputeNo);
		// 변수명은 CoC 에 따라 vcDisputeVO
		model.addAttribute(selectVcDispute(vo, searchVO));
		return "vc/vcDisputeRegister";
	}

	/**
	 * 분쟁조정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcDisputeVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcDisputeVO selectVcDispute(VcDisputeVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcDisputeService.selectVcDispute(vo);
	}

	/**
	 * 분쟁조정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcDispute.do")
	public String updateVcDispute(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcDisputeVO vcDisputeVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcDisputeVO", vcDisputeVO);
			return "vc/vcDisputeRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcDisputeVO.setUpdId(loginVO.getUserId());

		vcDisputeService.updateVcDispute(vcDisputeVO);
		status.setComplete();
		return "forward:/vc/vcDisputeList.do";
	}

	/**
	 * 분쟁조정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcDispute.do")
	public String deleteVcDispute(VcDisputeVO vcDisputeVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcDispute : " + vcDisputeVO.getDisputeNo());
		vcDisputeService.deleteVcDispute(vcDisputeVO);
		status.setComplete();
		return "forward:/vc/vcDisputeList.do";
	}

}
