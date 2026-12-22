package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionHistService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionHistVO;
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
 * @Class Name : VcVocOpinionHistController.java
 * @Description : 고객의소리 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     강민호         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcVocOpinionHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionHistController.class);

	/** VcVocOpinionHistService */
	@Resource(name = "vcVocOpinionHistService")
	private VcVocOpinionHistService vcVocOpinionHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객의소리 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcVocOpinionHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcVocOpinionHistList.do")
	public String selectVcVocOpinionHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcVocOpinionHistService.selectVcVocOpinionHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcVocOpinionHistService.selectVcVocOpinionHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcVocOpinionHistList";
	}

	/**
	 * 고객의소리 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcVocOpinionHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcVocOpinionHistView.do")
	public String addVcVocOpinionHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcVocOpinionHistVO", new VcVocOpinionHistVO());
		return "vc/vcVocOpinionHistRegister";
	}

	/**
	 * 고객의소리 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcVocOpinionHist.do", method = RequestMethod.POST)
	public String addVcVocOpinionHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcVocOpinionHistVO vcVocOpinionHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcVocOpinionHistVO", vcVocOpinionHistVO);
			return "vc/vcVocOpinionHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcVocOpinionHistVO.setRegId(loginVO.getUserId());
		vcVocOpinionHistVO.setUpdId(loginVO.getUserId());

		vcVocOpinionHistService.insertVcVocOpinionHist(vcVocOpinionHistVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionHistList.do";
	}

	/**
	 * 고객의소리 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcVocOpinionHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcVocOpinionHistView.do")
	public String updateVcVocOpinionHistView(@RequestParam("sel_vocNo") String vocNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcVocOpinionHistVO vo = new VcVocOpinionHistVO();
		vo.setVocNo(vocNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 vcVocOpinionHistVO
		model.addAttribute(selectVcVocOpinionHist(vo, searchVO));
		return "vc/vcVocOpinionHistRegister";
	}

	/**
	 * 고객의소리 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcVocOpinionHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcVocOpinionHistVO selectVcVocOpinionHist(VcVocOpinionHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcVocOpinionHistService.selectVcVocOpinionHist(vo);
	}

	/**
	 * 고객의소리 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcVocOpinionHist.do")
	public String updateVcVocOpinionHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcVocOpinionHistVO vcVocOpinionHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcVocOpinionHistVO", vcVocOpinionHistVO);
			return "vc/vcVocOpinionHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcVocOpinionHistVO.setUpdId(loginVO.getUserId());

		vcVocOpinionHistService.updateVcVocOpinionHist(vcVocOpinionHistVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionHistList.do";
	}

	/**
	 * 고객의소리 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcVocOpinionHist.do")
	public String deleteVcVocOpinionHist(VcVocOpinionHistVO vcVocOpinionHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcVocOpinionHist : " + vcVocOpinionHistVO.getVocNo());
		vcVocOpinionHistService.deleteVcVocOpinionHist(vcVocOpinionHistVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionHistList.do";
	}

}
