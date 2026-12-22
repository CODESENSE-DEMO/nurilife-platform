package kr.co.nurilife.fis.fa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaAssetAprvService;
import kr.co.nurilife.fis.fa.service.FaAssetAprvVO;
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
 * @Class Name : FaAssetAprvController.java
 * @Description : 고정자산 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     김성훈         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaAssetAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetAprvController.class);

	/** FaAssetAprvService */
	@Resource(name = "faAssetAprvService")
	private FaAssetAprvService faAssetAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고정자산 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "fa/faAssetAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/faAssetAprvList.do")
	public String selectFaAssetAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = faAssetAprvService.selectFaAssetAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = faAssetAprvService.selectFaAssetAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "fa/faAssetAprvList";
	}

	/**
	 * 고정자산 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faAssetAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/addFaAssetAprvView.do")
	public String addFaAssetAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("faAssetAprvVO", new FaAssetAprvVO());
		return "fa/faAssetAprvRegister";
	}

	/**
	 * 고정자산 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/addFaAssetAprv.do", method = RequestMethod.POST)
	public String addFaAssetAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaAssetAprvVO faAssetAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faAssetAprvVO", faAssetAprvVO);
			return "fa/faAssetAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faAssetAprvVO.setRegId(loginVO.getUserId());
		faAssetAprvVO.setUpdId(loginVO.getUserId());

		faAssetAprvService.insertFaAssetAprv(faAssetAprvVO);
		status.setComplete();
		return "forward:/fa/faAssetAprvList.do";
	}

	/**
	 * 고정자산 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faAssetAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaAssetAprvView.do")
	public String updateFaAssetAprvView(@RequestParam("sel_assetNo") String assetNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FaAssetAprvVO vo = new FaAssetAprvVO();
		vo.setAssetNo(assetNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 faAssetAprvVO
		model.addAttribute(selectFaAssetAprv(vo, searchVO));
		return "fa/faAssetAprvRegister";
	}

	/**
	 * 고정자산 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("faAssetAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public FaAssetAprvVO selectFaAssetAprv(FaAssetAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return faAssetAprvService.selectFaAssetAprv(vo);
	}

	/**
	 * 고정자산 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaAssetAprv.do")
	public String updateFaAssetAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaAssetAprvVO faAssetAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faAssetAprvVO", faAssetAprvVO);
			return "fa/faAssetAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faAssetAprvVO.setUpdId(loginVO.getUserId());

		faAssetAprvService.updateFaAssetAprv(faAssetAprvVO);
		status.setComplete();
		return "forward:/fa/faAssetAprvList.do";
	}

	/**
	 * 고정자산 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/deleteFaAssetAprv.do")
	public String deleteFaAssetAprv(FaAssetAprvVO faAssetAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FaAssetAprv : " + faAssetAprvVO.getAssetNo());
		faAssetAprvService.deleteFaAssetAprv(faAssetAprvVO);
		status.setComplete();
		return "forward:/fa/faAssetAprvList.do";
	}

}
