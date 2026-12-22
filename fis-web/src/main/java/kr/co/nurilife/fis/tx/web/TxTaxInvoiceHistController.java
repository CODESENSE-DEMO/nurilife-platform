package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceHistService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceHistVO;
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
 * @Class Name : TxTaxInvoiceHistController.java
 * @Description : 세금계산서 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     임재현         최초생성
 * @ 2021.10.28     신미경         CSR-2021-0664 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxTaxInvoiceHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceHistController.class);

	/** TxTaxInvoiceHistService */
	@Resource(name = "txTaxInvoiceHistService")
	private TxTaxInvoiceHistService txTaxInvoiceHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 세금계산서 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txTaxInvoiceHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txTaxInvoiceHistList.do")
	public String selectTxTaxInvoiceHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txTaxInvoiceHistService.selectTxTaxInvoiceHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txTaxInvoiceHistService.selectTxTaxInvoiceHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txTaxInvoiceHistList";
	}

	/**
	 * 세금계산서 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txTaxInvoiceHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxTaxInvoiceHistView.do")
	public String addTxTaxInvoiceHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txTaxInvoiceHistVO", new TxTaxInvoiceHistVO());
		return "tx/txTaxInvoiceHistRegister";
	}

	/**
	 * 세금계산서 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxTaxInvoiceHist.do", method = RequestMethod.POST)
	public String addTxTaxInvoiceHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxTaxInvoiceHistVO txTaxInvoiceHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txTaxInvoiceHistVO", txTaxInvoiceHistVO);
			return "tx/txTaxInvoiceHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txTaxInvoiceHistVO.setRegId(loginVO.getUserId());
		txTaxInvoiceHistVO.setUpdId(loginVO.getUserId());

		txTaxInvoiceHistService.insertTxTaxInvoiceHist(txTaxInvoiceHistVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceHistList.do";
	}

	/**
	 * 세금계산서 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txTaxInvoiceHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxTaxInvoiceHistView.do")
	public String updateTxTaxInvoiceHistView(@RequestParam("sel_invoiceNo") String invoiceNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxTaxInvoiceHistVO vo = new TxTaxInvoiceHistVO();
		vo.setInvoiceNo(invoiceNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 txTaxInvoiceHistVO
		model.addAttribute(selectTxTaxInvoiceHist(vo, searchVO));
		return "tx/txTaxInvoiceHistRegister";
	}

	/**
	 * 세금계산서 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txTaxInvoiceHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxTaxInvoiceHistVO selectTxTaxInvoiceHist(TxTaxInvoiceHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txTaxInvoiceHistService.selectTxTaxInvoiceHist(vo);
	}

	/**
	 * 세금계산서 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxTaxInvoiceHist.do")
	public String updateTxTaxInvoiceHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxTaxInvoiceHistVO txTaxInvoiceHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txTaxInvoiceHistVO", txTaxInvoiceHistVO);
			return "tx/txTaxInvoiceHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txTaxInvoiceHistVO.setUpdId(loginVO.getUserId());

		txTaxInvoiceHistService.updateTxTaxInvoiceHist(txTaxInvoiceHistVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceHistList.do";
	}

	/**
	 * 세금계산서 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxTaxInvoiceHist.do")
	public String deleteTxTaxInvoiceHist(TxTaxInvoiceHistVO txTaxInvoiceHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxTaxInvoiceHist : " + txTaxInvoiceHistVO.getInvoiceNo());
		txTaxInvoiceHistService.deleteTxTaxInvoiceHist(txTaxInvoiceHistVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceHistList.do";
	}

}
