package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceErrService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceErrVO;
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
 * @Class Name : TxTaxInvoiceErrController.java
 * @Description : 세금계산서 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     임재현         최초생성
 * @ 2016.04.24     조은비         CSR-2016-0189 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxTaxInvoiceErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceErrController.class);

	/** TxTaxInvoiceErrService */
	@Resource(name = "txTaxInvoiceErrService")
	private TxTaxInvoiceErrService txTaxInvoiceErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 세금계산서 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txTaxInvoiceErrList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txTaxInvoiceErrList.do")
	public String selectTxTaxInvoiceErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txTaxInvoiceErrService.selectTxTaxInvoiceErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txTaxInvoiceErrService.selectTxTaxInvoiceErrListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txTaxInvoiceErrList";
	}

	/**
	 * 세금계산서 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txTaxInvoiceErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxTaxInvoiceErrView.do")
	public String addTxTaxInvoiceErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txTaxInvoiceErrVO", new TxTaxInvoiceErrVO());
		return "tx/txTaxInvoiceErrRegister";
	}

	/**
	 * 세금계산서 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceErrList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxTaxInvoiceErr.do", method = RequestMethod.POST)
	public String addTxTaxInvoiceErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxTaxInvoiceErrVO txTaxInvoiceErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txTaxInvoiceErrVO", txTaxInvoiceErrVO);
			return "tx/txTaxInvoiceErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txTaxInvoiceErrVO.setRegId(loginVO.getUserId());
		txTaxInvoiceErrVO.setUpdId(loginVO.getUserId());

		txTaxInvoiceErrService.insertTxTaxInvoiceErr(txTaxInvoiceErrVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceErrList.do";
	}

	/**
	 * 세금계산서 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txTaxInvoiceErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxTaxInvoiceErrView.do")
	public String updateTxTaxInvoiceErrView(@RequestParam("sel_invoiceNo") String invoiceNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxTaxInvoiceErrVO vo = new TxTaxInvoiceErrVO();
		vo.setInvoiceNo(invoiceNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 txTaxInvoiceErrVO
		model.addAttribute(selectTxTaxInvoiceErr(vo, searchVO));
		return "tx/txTaxInvoiceErrRegister";
	}

	/**
	 * 세금계산서 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txTaxInvoiceErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxTaxInvoiceErrVO selectTxTaxInvoiceErr(TxTaxInvoiceErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txTaxInvoiceErrService.selectTxTaxInvoiceErr(vo);
	}

	/**
	 * 세금계산서 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxTaxInvoiceErr.do")
	public String updateTxTaxInvoiceErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxTaxInvoiceErrVO txTaxInvoiceErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txTaxInvoiceErrVO", txTaxInvoiceErrVO);
			return "tx/txTaxInvoiceErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txTaxInvoiceErrVO.setUpdId(loginVO.getUserId());

		txTaxInvoiceErrService.updateTxTaxInvoiceErr(txTaxInvoiceErrVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceErrList.do";
	}

	/**
	 * 세금계산서 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxTaxInvoiceErr.do")
	public String deleteTxTaxInvoiceErr(TxTaxInvoiceErrVO txTaxInvoiceErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxTaxInvoiceErr : " + txTaxInvoiceErrVO.getInvoiceNo());
		txTaxInvoiceErrService.deleteTxTaxInvoiceErr(txTaxInvoiceErrVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceErrList.do";
	}

}
