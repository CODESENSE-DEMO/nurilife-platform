package kr.co.nurilife.nbs.nb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.nb.service.NbBeneficiaryService;
import kr.co.nurilife.nbs.nb.service.NbBeneficiaryVO;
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
 * @Class Name : NbBeneficiaryController.java
 * @Description : 수익자 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.16     조은비         최초생성
 * @ 2019.09.19     임재현         CSR-2019-0487 권한 체크 추가
 * @ 2020.10.03     오지은         CSR-2020-0064 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2011.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class NbBeneficiaryController {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbBeneficiaryController.class);

	/** NbBeneficiaryService */
	@Resource(name = "nbBeneficiaryService")
	private NbBeneficiaryService nbBeneficiaryService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수익자 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "nb/nbBeneficiaryList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/nbBeneficiaryList.do")
	public String selectNbBeneficiaryList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = nbBeneficiaryService.selectNbBeneficiaryList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = nbBeneficiaryService.selectNbBeneficiaryListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "nb/nbBeneficiaryList";
	}

	/**
	 * 수익자 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbBeneficiaryRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbBeneficiaryView.do", method = RequestMethod.GET)
	public String addNbBeneficiaryView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("nbBeneficiaryVO", new NbBeneficiaryVO());
		return "nb/nbBeneficiaryRegister";
	}

	/**
	 * 수익자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbBeneficiaryList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbBeneficiary.do", method = RequestMethod.POST)
	public String addNbBeneficiary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbBeneficiaryVO nbBeneficiaryVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbBeneficiaryVO", nbBeneficiaryVO);
			return "nb/nbBeneficiaryRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbBeneficiaryVO.setRegId(loginVO.getUserId());
		nbBeneficiaryVO.setUpdId(loginVO.getUserId());

		nbBeneficiaryService.insertNbBeneficiary(nbBeneficiaryVO);
		status.setComplete();
		return "forward:/nb/nbBeneficiaryList.do";
	}

	/**
	 * 수익자 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbBeneficiaryRegister"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbBeneficiaryView.do")
	public String updateNbBeneficiaryView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_benefSeq") String benefSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		NbBeneficiaryVO vo = new NbBeneficiaryVO();
		vo.setContNo(contNo);
		vo.setBenefSeq(benefSeq);
		// 변수명은 CoC 에 따라 nbBeneficiaryVO
		model.addAttribute(selectNbBeneficiary(vo, searchVO));
		return "nb/nbBeneficiaryRegister";
	}

	/**
	 * 수익자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbBeneficiaryVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("nbBeneficiaryVO") - 조회한 정보
	 * @exception Exception
	 */
	public NbBeneficiaryVO selectNbBeneficiary(NbBeneficiaryVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return nbBeneficiaryService.selectNbBeneficiary(vo);
	}

	/**
	 * 수익자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbBeneficiaryList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbBeneficiary.do")
	public String updateNbBeneficiary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbBeneficiaryVO nbBeneficiaryVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbBeneficiaryVO", nbBeneficiaryVO);
			return "nb/nbBeneficiaryRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbBeneficiaryVO.setUpdId(loginVO.getUserId());

		nbBeneficiaryService.updateNbBeneficiary(nbBeneficiaryVO);
		status.setComplete();
		return "forward:/nb/nbBeneficiaryList.do";
	}

	/**
	 * 수익자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbBeneficiaryList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/deleteNbBeneficiary.do")
	public String deleteNbBeneficiary(NbBeneficiaryVO nbBeneficiaryVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete NbBeneficiary : " + nbBeneficiaryVO.getContNo());
		nbBeneficiaryService.deleteNbBeneficiary(nbBeneficiaryVO);
		status.setComplete();
		return "forward:/nb/nbBeneficiaryList.do";
	}

}
