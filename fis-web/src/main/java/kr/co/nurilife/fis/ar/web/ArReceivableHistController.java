package kr.co.nurilife.fis.ar.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ar.service.ArReceivableHistService;
import kr.co.nurilife.fis.ar.service.ArReceivableHistVO;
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
 * @Class Name : ArReceivableHistController.java
 * @Description : 미수채권 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     서준호         최초생성
 * @ 2014.12.17     한승우         CSR-2014-0556 신규 상품 대응
 * @ 2015.06.24     강민호         CSR-2015-0137 운영 오류 수정
 * @ 2020.04.09     김성훈         CSR-2020-0323 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ArReceivableHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableHistController.class);

	/** ArReceivableHistService */
	@Resource(name = "arReceivableHistService")
	private ArReceivableHistService arReceivableHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 미수채권 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ar/arReceivableHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/arReceivableHistList.do")
	public String selectArReceivableHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = arReceivableHistService.selectArReceivableHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = arReceivableHistService.selectArReceivableHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ar/arReceivableHistList";
	}

	/**
	 * 미수채권 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arReceivableHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/addArReceivableHistView.do")
	public String addArReceivableHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("arReceivableHistVO", new ArReceivableHistVO());
		return "ar/arReceivableHistRegister";
	}

	/**
	 * 미수채권 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/addArReceivableHist.do", method = RequestMethod.POST)
	public String addArReceivableHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArReceivableHistVO arReceivableHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arReceivableHistVO", arReceivableHistVO);
			return "ar/arReceivableHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arReceivableHistVO.setRegId(loginVO.getUserId());
		arReceivableHistVO.setUpdId(loginVO.getUserId());

		arReceivableHistService.insertArReceivableHist(arReceivableHistVO);
		status.setComplete();
		return "forward:/ar/arReceivableHistList.do";
	}

	/**
	 * 미수채권 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arReceivableHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArReceivableHistView.do")
	public String updateArReceivableHistView(@RequestParam("sel_recvNo") String recvNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ArReceivableHistVO vo = new ArReceivableHistVO();
		vo.setRecvNo(recvNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 arReceivableHistVO
		model.addAttribute(selectArReceivableHist(vo, searchVO));
		return "ar/arReceivableHistRegister";
	}

	/**
	 * 미수채권 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("arReceivableHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public ArReceivableHistVO selectArReceivableHist(ArReceivableHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return arReceivableHistService.selectArReceivableHist(vo);
	}

	/**
	 * 미수채권 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArReceivableHist.do")
	public String updateArReceivableHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArReceivableHistVO arReceivableHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arReceivableHistVO", arReceivableHistVO);
			return "ar/arReceivableHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arReceivableHistVO.setUpdId(loginVO.getUserId());

		arReceivableHistService.updateArReceivableHist(arReceivableHistVO);
		status.setComplete();
		return "forward:/ar/arReceivableHistList.do";
	}

	/**
	 * 미수채권 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arReceivableHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/deleteArReceivableHist.do")
	public String deleteArReceivableHist(ArReceivableHistVO arReceivableHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ArReceivableHist : " + arReceivableHistVO.getRecvNo());
		arReceivableHistService.deleteArReceivableHist(arReceivableHistVO);
		status.setComplete();
		return "forward:/ar/arReceivableHistList.do";
	}

}
