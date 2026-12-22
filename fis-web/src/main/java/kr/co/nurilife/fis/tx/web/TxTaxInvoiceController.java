package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceVO;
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
 * @Class Name : TxTaxInvoiceController.java
 * @Description : 세금계산서 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     황보람         최초생성
 * @ 2016.11.17     한승우         CSR-2016-0183 화면 항목 변경
 * @ 2019.04.14     윤태식         CSR-2019-0092 정렬순서 변경
 * @ 2019.10.11     강민호         CSR-2019-0229 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxTaxInvoiceController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceController.class);

	/** TxTaxInvoiceService */
	@Resource(name = "txTaxInvoiceService")
	private TxTaxInvoiceService txTaxInvoiceService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 세금계산서 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txTaxInvoiceList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txTaxInvoiceList.do")
	public String selectTxTaxInvoiceList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txTaxInvoiceService.selectTxTaxInvoiceList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txTaxInvoiceService.selectTxTaxInvoiceListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txTaxInvoiceList";
	}

	/**
	 * 세금계산서 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txTaxInvoiceRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxTaxInvoiceView.do")
	public String addTxTaxInvoiceView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txTaxInvoiceVO", new TxTaxInvoiceVO());
		return "tx/txTaxInvoiceRegister";
	}

	/**
	 * 세금계산서을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxTaxInvoice.do", method = RequestMethod.POST)
	public String addTxTaxInvoice(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxTaxInvoiceVO txTaxInvoiceVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txTaxInvoiceVO", txTaxInvoiceVO);
			return "tx/txTaxInvoiceRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txTaxInvoiceVO.setRegId(loginVO.getUserId());
		txTaxInvoiceVO.setUpdId(loginVO.getUserId());

		txTaxInvoiceService.insertTxTaxInvoice(txTaxInvoiceVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceList.do";
	}

	/**
	 * 세금계산서 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txTaxInvoiceRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxTaxInvoiceView.do")
	public String updateTxTaxInvoiceView(@RequestParam("sel_invoiceNo") String invoiceNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxTaxInvoiceVO vo = new TxTaxInvoiceVO();
		vo.setInvoiceNo(invoiceNo);
		// 변수명은 CoC 에 따라 txTaxInvoiceVO
		model.addAttribute(selectTxTaxInvoice(vo, searchVO));
		return "tx/txTaxInvoiceRegister";
	}

	/**
	 * 세금계산서을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txTaxInvoiceVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxTaxInvoiceVO selectTxTaxInvoice(TxTaxInvoiceVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txTaxInvoiceService.selectTxTaxInvoice(vo);
	}

	/**
	 * 세금계산서을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxTaxInvoice.do")
	public String updateTxTaxInvoice(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxTaxInvoiceVO txTaxInvoiceVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txTaxInvoiceVO", txTaxInvoiceVO);
			return "tx/txTaxInvoiceRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txTaxInvoiceVO.setUpdId(loginVO.getUserId());

		txTaxInvoiceService.updateTxTaxInvoice(txTaxInvoiceVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceList.do";
	}

	/**
	 * 세금계산서을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxTaxInvoice.do")
	public String deleteTxTaxInvoice(TxTaxInvoiceVO txTaxInvoiceVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxTaxInvoice : " + txTaxInvoiceVO.getInvoiceNo());
		txTaxInvoiceService.deleteTxTaxInvoice(txTaxInvoiceVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceList.do";
	}

}
