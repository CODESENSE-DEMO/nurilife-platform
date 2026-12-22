package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionDaySumService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionDaySumVO;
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
 * @Class Name : VcVocOpinionDaySumController.java
 * @Description : 고객의소리 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     강민호         최초생성
 * @ 2015.03.01     임재현         CSR-2015-0037 정렬순서 변경
 * @ 2016.02.28     강민호         CSR-2016-0520 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcVocOpinionDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionDaySumController.class);

	/** VcVocOpinionDaySumService */
	@Resource(name = "vcVocOpinionDaySumService")
	private VcVocOpinionDaySumService vcVocOpinionDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객의소리 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcVocOpinionDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcVocOpinionDaySumList.do")
	public String selectVcVocOpinionDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcVocOpinionDaySumService.selectVcVocOpinionDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcVocOpinionDaySumService.selectVcVocOpinionDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcVocOpinionDaySumList";
	}

	/**
	 * 고객의소리 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcVocOpinionDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcVocOpinionDaySumView.do")
	public String addVcVocOpinionDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcVocOpinionDaySumVO", new VcVocOpinionDaySumVO());
		return "vc/vcVocOpinionDaySumRegister";
	}

	/**
	 * 고객의소리 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcVocOpinionDaySum.do", method = RequestMethod.POST)
	public String addVcVocOpinionDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcVocOpinionDaySumVO vcVocOpinionDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcVocOpinionDaySumVO", vcVocOpinionDaySumVO);
			return "vc/vcVocOpinionDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcVocOpinionDaySumVO.setRegId(loginVO.getUserId());
		vcVocOpinionDaySumVO.setUpdId(loginVO.getUserId());

		vcVocOpinionDaySumService.insertVcVocOpinionDaySum(vcVocOpinionDaySumVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionDaySumList.do";
	}

	/**
	 * 고객의소리 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcVocOpinionDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcVocOpinionDaySumView.do")
	public String updateVcVocOpinionDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_vocTypeCd") String vocTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcVocOpinionDaySumVO vo = new VcVocOpinionDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setVocTypeCd(vocTypeCd);
		// 변수명은 CoC 에 따라 vcVocOpinionDaySumVO
		model.addAttribute(selectVcVocOpinionDaySum(vo, searchVO));
		return "vc/vcVocOpinionDaySumRegister";
	}

	/**
	 * 고객의소리 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcVocOpinionDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcVocOpinionDaySumVO selectVcVocOpinionDaySum(VcVocOpinionDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcVocOpinionDaySumService.selectVcVocOpinionDaySum(vo);
	}

	/**
	 * 고객의소리 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcVocOpinionDaySum.do")
	public String updateVcVocOpinionDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcVocOpinionDaySumVO vcVocOpinionDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcVocOpinionDaySumVO", vcVocOpinionDaySumVO);
			return "vc/vcVocOpinionDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcVocOpinionDaySumVO.setUpdId(loginVO.getUserId());

		vcVocOpinionDaySumService.updateVcVocOpinionDaySum(vcVocOpinionDaySumVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionDaySumList.do";
	}

	/**
	 * 고객의소리 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcVocOpinionDaySum.do")
	public String deleteVcVocOpinionDaySum(VcVocOpinionDaySumVO vcVocOpinionDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcVocOpinionDaySum : " + vcVocOpinionDaySumVO.getSumDt());
		vcVocOpinionDaySumService.deleteVcVocOpinionDaySum(vcVocOpinionDaySumVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionDaySumList.do";
	}

}
