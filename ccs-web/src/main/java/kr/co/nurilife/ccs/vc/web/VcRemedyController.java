package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcRemedyService;
import kr.co.nurilife.ccs.vc.service.VcRemedyVO;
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
 * @Class Name : VcRemedyController.java
 * @Description : 개선과제 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     황보람         최초생성
 * @ 2014.09.14     권혁진         CSR-2014-0884 상품 개정 반영
 * @ 2014.10.15     이정민         CSR-2014-0735 컬럼 추가에 따른 수정
 * @ 2021.04.12     권혁진         CSR-2021-0429 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcRemedyController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyController.class);

	/** VcRemedyService */
	@Resource(name = "vcRemedyService")
	private VcRemedyService vcRemedyService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 개선과제 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcRemedyList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcRemedyList.do")
	public String selectVcRemedyList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcRemedyService.selectVcRemedyList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcRemedyService.selectVcRemedyListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcRemedyList";
	}

	/**
	 * 개선과제 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcRemedyRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcRemedyView.do")
	public String addVcRemedyView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcRemedyVO", new VcRemedyVO());
		return "vc/vcRemedyRegister";
	}

	/**
	 * 개선과제을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcRemedy.do", method = RequestMethod.POST)
	public String addVcRemedy(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcRemedyVO vcRemedyVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcRemedyVO", vcRemedyVO);
			return "vc/vcRemedyRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcRemedyVO.setRegId(loginVO.getUserId());
		vcRemedyVO.setUpdId(loginVO.getUserId());

		vcRemedyService.insertVcRemedy(vcRemedyVO);
		status.setComplete();
		return "forward:/vc/vcRemedyList.do";
	}

	/**
	 * 개선과제 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcRemedyRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcRemedyView.do")
	public String updateVcRemedyView(@RequestParam("sel_remedyNo") String remedyNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcRemedyVO vo = new VcRemedyVO();
		vo.setRemedyNo(remedyNo);
		// 변수명은 CoC 에 따라 vcRemedyVO
		model.addAttribute(selectVcRemedy(vo, searchVO));
		return "vc/vcRemedyRegister";
	}

	/**
	 * 개선과제을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcRemedyVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcRemedyVO selectVcRemedy(VcRemedyVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcRemedyService.selectVcRemedy(vo);
	}

	/**
	 * 개선과제을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcRemedy.do")
	public String updateVcRemedy(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcRemedyVO vcRemedyVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcRemedyVO", vcRemedyVO);
			return "vc/vcRemedyRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcRemedyVO.setUpdId(loginVO.getUserId());

		vcRemedyService.updateVcRemedy(vcRemedyVO);
		status.setComplete();
		return "forward:/vc/vcRemedyList.do";
	}

	/**
	 * 개선과제을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcRemedy.do")
	public String deleteVcRemedy(VcRemedyVO vcRemedyVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcRemedy : " + vcRemedyVO.getRemedyNo());
		vcRemedyService.deleteVcRemedy(vcRemedyVO);
		status.setComplete();
		return "forward:/vc/vcRemedyList.do";
	}

}
