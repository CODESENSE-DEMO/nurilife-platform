package kr.co.nurilife.fis.fa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaAssetCrctService;
import kr.co.nurilife.fis.fa.service.FaAssetCrctVO;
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
 * @Class Name : FaAssetCrctController.java
 * @Description : 고정자산 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     황보람         최초생성
 * @ 2016.02.07     이정민         CSR-2016-0267 금감원 지적사항 반영
 * @ 2017.02.03     권혁진         CSR-2017-0740 개인정보 마스킹 적용
 * @ 2018.08.05     권혁진         CSR-2018-0819 상품 개정 반영
 * @ 2020.07.08     신미경         CSR-2020-0024 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaAssetCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetCrctController.class);

	/** FaAssetCrctService */
	@Resource(name = "faAssetCrctService")
	private FaAssetCrctService faAssetCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고정자산 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "fa/faAssetCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/faAssetCrctList.do")
	public String selectFaAssetCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = faAssetCrctService.selectFaAssetCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = faAssetCrctService.selectFaAssetCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "fa/faAssetCrctList";
	}

	/**
	 * 고정자산 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faAssetCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/addFaAssetCrctView.do")
	public String addFaAssetCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("faAssetCrctVO", new FaAssetCrctVO());
		return "fa/faAssetCrctRegister";
	}

	/**
	 * 고정자산 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/addFaAssetCrct.do", method = RequestMethod.POST)
	public String addFaAssetCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaAssetCrctVO faAssetCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faAssetCrctVO", faAssetCrctVO);
			return "fa/faAssetCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faAssetCrctVO.setRegId(loginVO.getUserId());
		faAssetCrctVO.setUpdId(loginVO.getUserId());

		faAssetCrctService.insertFaAssetCrct(faAssetCrctVO);
		status.setComplete();
		return "forward:/fa/faAssetCrctList.do";
	}

	/**
	 * 고정자산 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faAssetCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaAssetCrctView.do")
	public String updateFaAssetCrctView(@RequestParam("sel_assetNo") String assetNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FaAssetCrctVO vo = new FaAssetCrctVO();
		vo.setAssetNo(assetNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 faAssetCrctVO
		model.addAttribute(selectFaAssetCrct(vo, searchVO));
		return "fa/faAssetCrctRegister";
	}

	/**
	 * 고정자산 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("faAssetCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public FaAssetCrctVO selectFaAssetCrct(FaAssetCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return faAssetCrctService.selectFaAssetCrct(vo);
	}

	/**
	 * 고정자산 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaAssetCrct.do")
	public String updateFaAssetCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaAssetCrctVO faAssetCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faAssetCrctVO", faAssetCrctVO);
			return "fa/faAssetCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faAssetCrctVO.setUpdId(loginVO.getUserId());

		faAssetCrctService.updateFaAssetCrct(faAssetCrctVO);
		status.setComplete();
		return "forward:/fa/faAssetCrctList.do";
	}

	/**
	 * 고정자산 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/deleteFaAssetCrct.do")
	public String deleteFaAssetCrct(FaAssetCrctVO faAssetCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FaAssetCrct : " + faAssetCrctVO.getAssetNo());
		faAssetCrctService.deleteFaAssetCrct(faAssetCrctVO);
		status.setComplete();
		return "forward:/fa/faAssetCrctList.do";
	}

}
