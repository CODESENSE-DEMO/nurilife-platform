package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxVatReportAtchService;
import kr.co.nurilife.fis.tx.service.TxVatReportAtchVO;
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
 * @Class Name : TxVatReportAtchController.java
 * @Description : 부가세신고 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     조은비         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxVatReportAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportAtchController.class);

	/** TxVatReportAtchService */
	@Resource(name = "txVatReportAtchService")
	private TxVatReportAtchService txVatReportAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 부가세신고 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txVatReportAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txVatReportAtchList.do")
	public String selectTxVatReportAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txVatReportAtchService.selectTxVatReportAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txVatReportAtchService.selectTxVatReportAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txVatReportAtchList";
	}

	/**
	 * 부가세신고 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txVatReportAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxVatReportAtchView.do")
	public String addTxVatReportAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txVatReportAtchVO", new TxVatReportAtchVO());
		return "tx/txVatReportAtchRegister";
	}

	/**
	 * 부가세신고 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxVatReportAtch.do", method = RequestMethod.POST)
	public String addTxVatReportAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxVatReportAtchVO txVatReportAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txVatReportAtchVO", txVatReportAtchVO);
			return "tx/txVatReportAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txVatReportAtchVO.setRegId(loginVO.getUserId());
		txVatReportAtchVO.setUpdId(loginVO.getUserId());

		txVatReportAtchService.insertTxVatReportAtch(txVatReportAtchVO);
		status.setComplete();
		return "forward:/tx/txVatReportAtchList.do";
	}

	/**
	 * 부가세신고 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txVatReportAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxVatReportAtchView.do")
	public String updateTxVatReportAtchView(@RequestParam("sel_vatReportNo") String vatReportNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxVatReportAtchVO vo = new TxVatReportAtchVO();
		vo.setVatReportNo(vatReportNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 txVatReportAtchVO
		model.addAttribute(selectTxVatReportAtch(vo, searchVO));
		return "tx/txVatReportAtchRegister";
	}

	/**
	 * 부가세신고 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txVatReportAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxVatReportAtchVO selectTxVatReportAtch(TxVatReportAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txVatReportAtchService.selectTxVatReportAtch(vo);
	}

	/**
	 * 부가세신고 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxVatReportAtch.do")
	public String updateTxVatReportAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxVatReportAtchVO txVatReportAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txVatReportAtchVO", txVatReportAtchVO);
			return "tx/txVatReportAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txVatReportAtchVO.setUpdId(loginVO.getUserId());

		txVatReportAtchService.updateTxVatReportAtch(txVatReportAtchVO);
		status.setComplete();
		return "forward:/tx/txVatReportAtchList.do";
	}

	/**
	 * 부가세신고 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxVatReportAtch.do")
	public String deleteTxVatReportAtch(TxVatReportAtchVO txVatReportAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxVatReportAtch : " + txVatReportAtchVO.getVatReportNo());
		txVatReportAtchService.deleteTxVatReportAtch(txVatReportAtchVO);
		status.setComplete();
		return "forward:/tx/txVatReportAtchList.do";
	}

}
