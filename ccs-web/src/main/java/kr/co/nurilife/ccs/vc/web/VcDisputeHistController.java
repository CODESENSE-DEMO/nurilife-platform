package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcDisputeHistService;
import kr.co.nurilife.ccs.vc.service.VcDisputeHistVO;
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
 * @Class Name : VcDisputeHistController.java
 * @Description : 분쟁조정 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     장혜린         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcDisputeHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeHistController.class);

	/** VcDisputeHistService */
	@Resource(name = "vcDisputeHistService")
	private VcDisputeHistService vcDisputeHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 분쟁조정 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcDisputeHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcDisputeHistList.do")
	public String selectVcDisputeHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcDisputeHistService.selectVcDisputeHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcDisputeHistService.selectVcDisputeHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcDisputeHistList";
	}

	/**
	 * 분쟁조정 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcDisputeHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcDisputeHistView.do")
	public String addVcDisputeHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcDisputeHistVO", new VcDisputeHistVO());
		return "vc/vcDisputeHistRegister";
	}

	/**
	 * 분쟁조정 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcDisputeHist.do", method = RequestMethod.POST)
	public String addVcDisputeHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcDisputeHistVO vcDisputeHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcDisputeHistVO", vcDisputeHistVO);
			return "vc/vcDisputeHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcDisputeHistVO.setRegId(loginVO.getUserId());
		vcDisputeHistVO.setUpdId(loginVO.getUserId());

		vcDisputeHistService.insertVcDisputeHist(vcDisputeHistVO);
		status.setComplete();
		return "forward:/vc/vcDisputeHistList.do";
	}

	/**
	 * 분쟁조정 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcDisputeHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcDisputeHistView.do")
	public String updateVcDisputeHistView(@RequestParam("sel_disputeNo") String disputeNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcDisputeHistVO vo = new VcDisputeHistVO();
		vo.setDisputeNo(disputeNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 vcDisputeHistVO
		model.addAttribute(selectVcDisputeHist(vo, searchVO));
		return "vc/vcDisputeHistRegister";
	}

	/**
	 * 분쟁조정 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcDisputeHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcDisputeHistVO selectVcDisputeHist(VcDisputeHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcDisputeHistService.selectVcDisputeHist(vo);
	}

	/**
	 * 분쟁조정 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcDisputeHist.do")
	public String updateVcDisputeHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcDisputeHistVO vcDisputeHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcDisputeHistVO", vcDisputeHistVO);
			return "vc/vcDisputeHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcDisputeHistVO.setUpdId(loginVO.getUserId());

		vcDisputeHistService.updateVcDisputeHist(vcDisputeHistVO);
		status.setComplete();
		return "forward:/vc/vcDisputeHistList.do";
	}

	/**
	 * 분쟁조정 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcDisputeHist.do")
	public String deleteVcDisputeHist(VcDisputeHistVO vcDisputeHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcDisputeHist : " + vcDisputeHistVO.getDisputeNo());
		vcDisputeHistService.deleteVcDisputeHist(vcDisputeHistVO);
		status.setComplete();
		return "forward:/vc/vcDisputeHistList.do";
	}

}
