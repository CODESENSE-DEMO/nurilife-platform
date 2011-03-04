package kr.co.nurilife.nbs.nb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.nb.service.NbDocumentService;
import kr.co.nurilife.nbs.nb.service.NbDocumentVO;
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
 * @Class Name : NbDocumentController.java
 * @Description : 구비서류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     황보람         최초생성
 * @ 2022.04.01     박지영         CSR-2022-0865 페이징 오류 수정
 * @ 2024.04.18     박지영         CSR-2024-0045 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class NbDocumentController {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbDocumentController.class);

	/** NbDocumentService */
	@Resource(name = "nbDocumentService")
	private NbDocumentService nbDocumentService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 구비서류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "nb/nbDocumentList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/nbDocumentList.do")
	public String selectNbDocumentList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = nbDocumentService.selectNbDocumentList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = nbDocumentService.selectNbDocumentListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "nb/nbDocumentList";
	}

	/**
	 * 구비서류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbDocumentRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbDocumentView.do", method = RequestMethod.GET)
	public String addNbDocumentView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("nbDocumentVO", new NbDocumentVO());
		return "nb/nbDocumentRegister";
	}

	/**
	 * 구비서류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbDocumentList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbDocument.do", method = RequestMethod.POST)
	public String addNbDocument(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbDocumentVO nbDocumentVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbDocumentVO", nbDocumentVO);
			return "nb/nbDocumentRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbDocumentVO.setRegId(loginVO.getUserId());
		nbDocumentVO.setUpdId(loginVO.getUserId());

		nbDocumentService.insertNbDocument(nbDocumentVO);
		status.setComplete();
		return "forward:/nb/nbDocumentList.do";
	}

	/**
	 * 구비서류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbDocumentRegister"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbDocumentView.do")
	public String updateNbDocumentView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_docSeq") String docSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		NbDocumentVO vo = new NbDocumentVO();
		vo.setContNo(contNo);
		vo.setDocSeq(docSeq);
		// 변수명은 CoC 에 따라 nbDocumentVO
		model.addAttribute(selectNbDocument(vo, searchVO));
		return "nb/nbDocumentRegister";
	}

	/**
	 * 구비서류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbDocumentVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("nbDocumentVO") - 조회한 정보
	 * @exception Exception
	 */
	public NbDocumentVO selectNbDocument(NbDocumentVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return nbDocumentService.selectNbDocument(vo);
	}

	/**
	 * 구비서류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbDocumentList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbDocument.do")
	public String updateNbDocument(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbDocumentVO nbDocumentVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbDocumentVO", nbDocumentVO);
			return "nb/nbDocumentRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbDocumentVO.setUpdId(loginVO.getUserId());

		nbDocumentService.updateNbDocument(nbDocumentVO);
		status.setComplete();
		return "forward:/nb/nbDocumentList.do";
	}

	/**
	 * 구비서류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbDocumentList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/deleteNbDocument.do")
	public String deleteNbDocument(NbDocumentVO nbDocumentVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete NbDocument : " + nbDocumentVO.getContNo());
		nbDocumentService.deleteNbDocument(nbDocumentVO);
		status.setComplete();
		return "forward:/nb/nbDocumentList.do";
	}

}
