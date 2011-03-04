package kr.co.nurilife.nbs.nb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.nb.service.NbDisclosureService;
import kr.co.nurilife.nbs.nb.service.NbDisclosureVO;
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
 * @Class Name : NbDisclosureController.java
 * @Description : 고지사항 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.01     장혜린         최초생성
 * @ 2012.09.24     장혜린         CSR-2012-0189 화면 항목 변경
 * @ 2016.05.11     윤태식         CSR-2016-0244 컬럼 추가에 따른 수정
 * @ 2021.10.18     조은비         CSR-2021-0677 신규 상품 대응
 * @ 2022.04.18     장혜린         CSR-2022-0188 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class NbDisclosureController {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbDisclosureController.class);

	/** NbDisclosureService */
	@Resource(name = "nbDisclosureService")
	private NbDisclosureService nbDisclosureService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고지사항 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "nb/nbDisclosureList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/nbDisclosureList.do")
	public String selectNbDisclosureList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = nbDisclosureService.selectNbDisclosureList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = nbDisclosureService.selectNbDisclosureListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "nb/nbDisclosureList";
	}

	/**
	 * 고지사항 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbDisclosureRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbDisclosureView.do", method = RequestMethod.GET)
	public String addNbDisclosureView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("nbDisclosureVO", new NbDisclosureVO());
		return "nb/nbDisclosureRegister";
	}

	/**
	 * 고지사항을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbDisclosureList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbDisclosure.do", method = RequestMethod.POST)
	public String addNbDisclosure(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbDisclosureVO nbDisclosureVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbDisclosureVO", nbDisclosureVO);
			return "nb/nbDisclosureRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbDisclosureVO.setRegId(loginVO.getUserId());
		nbDisclosureVO.setUpdId(loginVO.getUserId());

		nbDisclosureService.insertNbDisclosure(nbDisclosureVO);
		status.setComplete();
		return "forward:/nb/nbDisclosureList.do";
	}

	/**
	 * 고지사항 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbDisclosureRegister"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbDisclosureView.do")
	public String updateNbDisclosureView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_discSeq") String discSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		NbDisclosureVO vo = new NbDisclosureVO();
		vo.setContNo(contNo);
		vo.setDiscSeq(discSeq);
		// 변수명은 CoC 에 따라 nbDisclosureVO
		model.addAttribute(selectNbDisclosure(vo, searchVO));
		return "nb/nbDisclosureRegister";
	}

	/**
	 * 고지사항을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbDisclosureVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("nbDisclosureVO") - 조회한 정보
	 * @exception Exception
	 */
	public NbDisclosureVO selectNbDisclosure(NbDisclosureVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return nbDisclosureService.selectNbDisclosure(vo);
	}

	/**
	 * 고지사항을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbDisclosureList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbDisclosure.do")
	public String updateNbDisclosure(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbDisclosureVO nbDisclosureVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbDisclosureVO", nbDisclosureVO);
			return "nb/nbDisclosureRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbDisclosureVO.setUpdId(loginVO.getUserId());

		nbDisclosureService.updateNbDisclosure(nbDisclosureVO);
		status.setComplete();
		return "forward:/nb/nbDisclosureList.do";
	}

	/**
	 * 고지사항을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbDisclosureList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/deleteNbDisclosure.do")
	public String deleteNbDisclosure(NbDisclosureVO nbDisclosureVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete NbDisclosure : " + nbDisclosureVO.getContNo());
		nbDisclosureService.deleteNbDisclosure(nbDisclosureVO);
		status.setComplete();
		return "forward:/nb/nbDisclosureList.do";
	}

}
