package kr.co.nurilife.nbs.nb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.nb.service.NbStatusHistService;
import kr.co.nurilife.nbs.nb.service.NbStatusHistVO;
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
 * @Class Name : NbStatusHistController.java
 * @Description : 청약상태이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.10     권혁진         최초생성
 * @ 2017.06.03     서준호         CSR-2017-0585 금감원 지적사항 반영
 * @ 2024.03.10     황보람         CSR-2024-0598 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2011.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class NbStatusHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbStatusHistController.class);

	/** NbStatusHistService */
	@Resource(name = "nbStatusHistService")
	private NbStatusHistService nbStatusHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 청약상태이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "nb/nbStatusHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/nbStatusHistList.do")
	public String selectNbStatusHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = nbStatusHistService.selectNbStatusHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = nbStatusHistService.selectNbStatusHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "nb/nbStatusHistList";
	}

	/**
	 * 청약상태이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbStatusHistRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbStatusHistView.do", method = RequestMethod.GET)
	public String addNbStatusHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("nbStatusHistVO", new NbStatusHistVO());
		return "nb/nbStatusHistRegister";
	}

	/**
	 * 청약상태이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbStatusHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbStatusHist.do", method = RequestMethod.POST)
	public String addNbStatusHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbStatusHistVO nbStatusHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbStatusHistVO", nbStatusHistVO);
			return "nb/nbStatusHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbStatusHistVO.setRegId(loginVO.getUserId());
		nbStatusHistVO.setUpdId(loginVO.getUserId());

		nbStatusHistService.insertNbStatusHist(nbStatusHistVO);
		status.setComplete();
		return "forward:/nb/nbStatusHistList.do";
	}

	/**
	 * 청약상태이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbStatusHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbStatusHistView.do")
	public String updateNbStatusHistView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		NbStatusHistVO vo = new NbStatusHistVO();
		vo.setContNo(contNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 nbStatusHistVO
		model.addAttribute(selectNbStatusHist(vo, searchVO));
		return "nb/nbStatusHistRegister";
	}

	/**
	 * 청약상태이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbStatusHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("nbStatusHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public NbStatusHistVO selectNbStatusHist(NbStatusHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return nbStatusHistService.selectNbStatusHist(vo);
	}

	/**
	 * 청약상태이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbStatusHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbStatusHist.do")
	public String updateNbStatusHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbStatusHistVO nbStatusHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbStatusHistVO", nbStatusHistVO);
			return "nb/nbStatusHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbStatusHistVO.setUpdId(loginVO.getUserId());

		nbStatusHistService.updateNbStatusHist(nbStatusHistVO);
		status.setComplete();
		return "forward:/nb/nbStatusHistList.do";
	}

	/**
	 * 청약상태이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbStatusHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/deleteNbStatusHist.do")
	public String deleteNbStatusHist(NbStatusHistVO nbStatusHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete NbStatusHist : " + nbStatusHistVO.getContNo());
		nbStatusHistService.deleteNbStatusHist(nbStatusHistVO);
		status.setComplete();
		return "forward:/nb/nbStatusHistList.do";
	}

}
