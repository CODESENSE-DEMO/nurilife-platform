package kr.co.nurilife.nbs.nb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.nb.service.NbPayInfoService;
import kr.co.nurilife.nbs.nb.service.NbPayInfoVO;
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
 * @Class Name : NbPayInfoController.java
 * @Description : 초회보험료납입 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     오지은         최초생성
 * @ 2024.02.20     신미경         CSR-2024-0332 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class NbPayInfoController {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbPayInfoController.class);

	/** NbPayInfoService */
	@Resource(name = "nbPayInfoService")
	private NbPayInfoService nbPayInfoService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 초회보험료납입 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "nb/nbPayInfoList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/nbPayInfoList.do")
	public String selectNbPayInfoList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = nbPayInfoService.selectNbPayInfoList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = nbPayInfoService.selectNbPayInfoListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "nb/nbPayInfoList";
	}

	/**
	 * 초회보험료납입 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbPayInfoRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbPayInfoView.do", method = RequestMethod.GET)
	public String addNbPayInfoView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("nbPayInfoVO", new NbPayInfoVO());
		return "nb/nbPayInfoRegister";
	}

	/**
	 * 초회보험료납입을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbPayInfoList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbPayInfo.do", method = RequestMethod.POST)
	public String addNbPayInfo(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbPayInfoVO nbPayInfoVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbPayInfoVO", nbPayInfoVO);
			return "nb/nbPayInfoRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbPayInfoVO.setRegId(loginVO.getUserId());
		nbPayInfoVO.setUpdId(loginVO.getUserId());

		nbPayInfoService.insertNbPayInfo(nbPayInfoVO);
		status.setComplete();
		return "forward:/nb/nbPayInfoList.do";
	}

	/**
	 * 초회보험료납입 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbPayInfoRegister"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbPayInfoView.do")
	public String updateNbPayInfoView(@RequestParam("sel_contNo") String contNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		NbPayInfoVO vo = new NbPayInfoVO();
		vo.setContNo(contNo);
		// 변수명은 CoC 에 따라 nbPayInfoVO
		model.addAttribute(selectNbPayInfo(vo, searchVO));
		return "nb/nbPayInfoRegister";
	}

	/**
	 * 초회보험료납입을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbPayInfoVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("nbPayInfoVO") - 조회한 정보
	 * @exception Exception
	 */
	public NbPayInfoVO selectNbPayInfo(NbPayInfoVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return nbPayInfoService.selectNbPayInfo(vo);
	}

	/**
	 * 초회보험료납입을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbPayInfoList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbPayInfo.do")
	public String updateNbPayInfo(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbPayInfoVO nbPayInfoVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbPayInfoVO", nbPayInfoVO);
			return "nb/nbPayInfoRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbPayInfoVO.setUpdId(loginVO.getUserId());

		nbPayInfoService.updateNbPayInfo(nbPayInfoVO);
		status.setComplete();
		return "forward:/nb/nbPayInfoList.do";
	}

	/**
	 * 초회보험료납입을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbPayInfoList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/deleteNbPayInfo.do")
	public String deleteNbPayInfo(NbPayInfoVO nbPayInfoVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete NbPayInfo : " + nbPayInfoVO.getContNo());
		nbPayInfoService.deleteNbPayInfo(nbPayInfoVO);
		status.setComplete();
		return "forward:/nb/nbPayInfoList.do";
	}

}
