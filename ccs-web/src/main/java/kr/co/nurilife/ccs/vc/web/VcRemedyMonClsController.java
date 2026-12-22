package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcRemedyMonClsService;
import kr.co.nurilife.ccs.vc.service.VcRemedyMonClsVO;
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
 * @Class Name : VcRemedyMonClsController.java
 * @Description : 개선과제 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     서준호         최초생성
 * @ 2015.05.03     강민호         CSR-2015-0387 성능 개선(인덱스 힌트 추가)
 * @ 2021.08.18     김성훈         CSR-2021-0701 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcRemedyMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyMonClsController.class);

	/** VcRemedyMonClsService */
	@Resource(name = "vcRemedyMonClsService")
	private VcRemedyMonClsService vcRemedyMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 개선과제 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcRemedyMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcRemedyMonClsList.do")
	public String selectVcRemedyMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcRemedyMonClsService.selectVcRemedyMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcRemedyMonClsService.selectVcRemedyMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcRemedyMonClsList";
	}

	/**
	 * 개선과제 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcRemedyMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcRemedyMonClsView.do")
	public String addVcRemedyMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcRemedyMonClsVO", new VcRemedyMonClsVO());
		return "vc/vcRemedyMonClsRegister";
	}

	/**
	 * 개선과제 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcRemedyMonCls.do", method = RequestMethod.POST)
	public String addVcRemedyMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcRemedyMonClsVO vcRemedyMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcRemedyMonClsVO", vcRemedyMonClsVO);
			return "vc/vcRemedyMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcRemedyMonClsVO.setRegId(loginVO.getUserId());
		vcRemedyMonClsVO.setUpdId(loginVO.getUserId());

		vcRemedyMonClsService.insertVcRemedyMonCls(vcRemedyMonClsVO);
		status.setComplete();
		return "forward:/vc/vcRemedyMonClsList.do";
	}

	/**
	 * 개선과제 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcRemedyMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcRemedyMonClsView.do")
	public String updateVcRemedyMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcRemedyMonClsVO vo = new VcRemedyMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 vcRemedyMonClsVO
		model.addAttribute(selectVcRemedyMonCls(vo, searchVO));
		return "vc/vcRemedyMonClsRegister";
	}

	/**
	 * 개선과제 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcRemedyMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcRemedyMonClsVO selectVcRemedyMonCls(VcRemedyMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcRemedyMonClsService.selectVcRemedyMonCls(vo);
	}

	/**
	 * 개선과제 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcRemedyMonCls.do")
	public String updateVcRemedyMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcRemedyMonClsVO vcRemedyMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcRemedyMonClsVO", vcRemedyMonClsVO);
			return "vc/vcRemedyMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcRemedyMonClsVO.setUpdId(loginVO.getUserId());

		vcRemedyMonClsService.updateVcRemedyMonCls(vcRemedyMonClsVO);
		status.setComplete();
		return "forward:/vc/vcRemedyMonClsList.do";
	}

	/**
	 * 개선과제 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcRemedyMonCls.do")
	public String deleteVcRemedyMonCls(VcRemedyMonClsVO vcRemedyMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcRemedyMonCls : " + vcRemedyMonClsVO.getCloseYm());
		vcRemedyMonClsService.deleteVcRemedyMonCls(vcRemedyMonClsVO);
		status.setComplete();
		return "forward:/vc/vcRemedyMonClsList.do";
	}

}
