package kr.co.nurilife.nbs.sy.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.sy.service.SyBranchService;
import kr.co.nurilife.nbs.sy.service.SyBranchVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : SyBranchController.java
 * @Description : 지점 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.28     신미경         최초생성
 * @ 2021.09.15     강민호         CSR-2021-0494 신규 상품 대응
 * @ 2022.09.22     조은비         CSR-2022-0695 상품 개정 반영
 * @ 2024.02.08     박지영         CSR-2024-0855 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2011.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SyBranchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyBranchController.class);

	/** SyBranchService */
	@Resource(name = "syBranchService")
	private SyBranchService syBranchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 지점 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sy/syBranchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/syBranchList.do")
	public String selectSyBranchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = syBranchService.selectSyBranchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = syBranchService.selectSyBranchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sy/syBranchList";
	}

	/**
	 * 지점 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syBranchRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyBranchView.do", method = RequestMethod.GET)
	public String addSyBranchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("syBranchVO", new SyBranchVO());
		return "sy/syBranchRegister";
	}

	/**
	 * 지점을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syBranchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyBranch.do", method = RequestMethod.POST)
	public String addSyBranch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyBranchVO syBranchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syBranchVO", syBranchVO);
			return "sy/syBranchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syBranchVO.setRegId(loginVO.getUserId());
		syBranchVO.setUpdId(loginVO.getUserId());

		syBranchService.insertSyBranch(syBranchVO);
		status.setComplete();
		return "forward:/sy/syBranchList.do";
	}

	/**
	 * 지점 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syBranchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyBranchView.do")
	public String updateSyBranchView(@RequestParam("sel_branchCd") String branchCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SyBranchVO vo = new SyBranchVO();
		vo.setBranchCd(branchCd);
		// 변수명은 CoC 에 따라 syBranchVO
		model.addAttribute(selectSyBranch(vo, searchVO));
		return "sy/syBranchRegister";
	}

	/**
	 * 지점을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyBranchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("syBranchVO") - 조회한 정보
	 * @exception Exception
	 */
	public SyBranchVO selectSyBranch(SyBranchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return syBranchService.selectSyBranch(vo);
	}

	/**
	 * 지점을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syBranchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyBranch.do")
	public String updateSyBranch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyBranchVO syBranchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syBranchVO", syBranchVO);
			return "sy/syBranchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syBranchVO.setUpdId(loginVO.getUserId());

		syBranchService.updateSyBranch(syBranchVO);
		status.setComplete();
		return "forward:/sy/syBranchList.do";
	}

	/**
	 * 지점을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syBranchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/deleteSyBranch.do")
	public String deleteSyBranch(SyBranchVO syBranchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SyBranch : " + syBranchVO.getBranchCd());
		syBranchService.deleteSyBranch(syBranchVO);
		status.setComplete();
		return "forward:/sy/syBranchList.do";
	}

}
