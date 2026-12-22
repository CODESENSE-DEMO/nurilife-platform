package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbCallbackTrgtService;
import kr.co.nurilife.ccs.cb.service.CbCallbackTrgtVO;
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
 * @Class Name : CbCallbackTrgtController.java
 * @Description : 콜백 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     권혁진         최초생성
 * @ 2014.11.06     한승우         CSR-2014-0416 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbCallbackTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbCallbackTrgtController.class);

	/** CbCallbackTrgtService */
	@Resource(name = "cbCallbackTrgtService")
	private CbCallbackTrgtService cbCallbackTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 콜백 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbCallbackTrgtList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbCallbackTrgtList.do")
	public String selectCbCallbackTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbCallbackTrgtService.selectCbCallbackTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbCallbackTrgtService.selectCbCallbackTrgtListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbCallbackTrgtList";
	}

	/**
	 * 콜백 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbCallbackTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbCallbackTrgtView.do")
	public String addCbCallbackTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbCallbackTrgtVO", new CbCallbackTrgtVO());
		return "cb/cbCallbackTrgtRegister";
	}

	/**
	 * 콜백 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbCallbackTrgt.do", method = RequestMethod.POST)
	public String addCbCallbackTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbCallbackTrgtVO cbCallbackTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbCallbackTrgtVO", cbCallbackTrgtVO);
			return "cb/cbCallbackTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbCallbackTrgtVO.setRegId(loginVO.getUserId());
		cbCallbackTrgtVO.setUpdId(loginVO.getUserId());

		cbCallbackTrgtService.insertCbCallbackTrgt(cbCallbackTrgtVO);
		status.setComplete();
		return "forward:/cb/cbCallbackTrgtList.do";
	}

	/**
	 * 콜백 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbCallbackTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbCallbackTrgtView.do")
	public String updateCbCallbackTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbCallbackTrgtVO vo = new CbCallbackTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 cbCallbackTrgtVO
		model.addAttribute(selectCbCallbackTrgt(vo, searchVO));
		return "cb/cbCallbackTrgtRegister";
	}

	/**
	 * 콜백 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbCallbackTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbCallbackTrgtVO selectCbCallbackTrgt(CbCallbackTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbCallbackTrgtService.selectCbCallbackTrgt(vo);
	}

	/**
	 * 콜백 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbCallbackTrgt.do")
	public String updateCbCallbackTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbCallbackTrgtVO cbCallbackTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbCallbackTrgtVO", cbCallbackTrgtVO);
			return "cb/cbCallbackTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbCallbackTrgtVO.setUpdId(loginVO.getUserId());

		cbCallbackTrgtService.updateCbCallbackTrgt(cbCallbackTrgtVO);
		status.setComplete();
		return "forward:/cb/cbCallbackTrgtList.do";
	}

	/**
	 * 콜백 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbCallbackTrgt.do")
	public String deleteCbCallbackTrgt(CbCallbackTrgtVO cbCallbackTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbCallbackTrgt : " + cbCallbackTrgtVO.getExtrDt());
		cbCallbackTrgtService.deleteCbCallbackTrgt(cbCallbackTrgtVO);
		status.setComplete();
		return "forward:/cb/cbCallbackTrgtList.do";
	}

}
