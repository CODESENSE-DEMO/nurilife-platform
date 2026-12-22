package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceNotiService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceNotiVO;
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
 * @Class Name : TxTaxInvoiceNotiController.java
 * @Description : 세금계산서 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     장혜린         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxTaxInvoiceNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceNotiController.class);

	/** TxTaxInvoiceNotiService */
	@Resource(name = "txTaxInvoiceNotiService")
	private TxTaxInvoiceNotiService txTaxInvoiceNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 세금계산서 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txTaxInvoiceNotiList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txTaxInvoiceNotiList.do")
	public String selectTxTaxInvoiceNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txTaxInvoiceNotiService.selectTxTaxInvoiceNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txTaxInvoiceNotiService.selectTxTaxInvoiceNotiListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txTaxInvoiceNotiList";
	}

	/**
	 * 세금계산서 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txTaxInvoiceNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxTaxInvoiceNotiView.do")
	public String addTxTaxInvoiceNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txTaxInvoiceNotiVO", new TxTaxInvoiceNotiVO());
		return "tx/txTaxInvoiceNotiRegister";
	}

	/**
	 * 세금계산서 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxTaxInvoiceNoti.do", method = RequestMethod.POST)
	public String addTxTaxInvoiceNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxTaxInvoiceNotiVO txTaxInvoiceNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txTaxInvoiceNotiVO", txTaxInvoiceNotiVO);
			return "tx/txTaxInvoiceNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txTaxInvoiceNotiVO.setRegId(loginVO.getUserId());
		txTaxInvoiceNotiVO.setUpdId(loginVO.getUserId());

		txTaxInvoiceNotiService.insertTxTaxInvoiceNoti(txTaxInvoiceNotiVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceNotiList.do";
	}

	/**
	 * 세금계산서 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txTaxInvoiceNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxTaxInvoiceNotiView.do")
	public String updateTxTaxInvoiceNotiView(@RequestParam("sel_invoiceNo") String invoiceNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxTaxInvoiceNotiVO vo = new TxTaxInvoiceNotiVO();
		vo.setInvoiceNo(invoiceNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 txTaxInvoiceNotiVO
		model.addAttribute(selectTxTaxInvoiceNoti(vo, searchVO));
		return "tx/txTaxInvoiceNotiRegister";
	}

	/**
	 * 세금계산서 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txTaxInvoiceNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxTaxInvoiceNotiVO selectTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txTaxInvoiceNotiService.selectTxTaxInvoiceNoti(vo);
	}

	/**
	 * 세금계산서 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxTaxInvoiceNoti.do")
	public String updateTxTaxInvoiceNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxTaxInvoiceNotiVO txTaxInvoiceNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txTaxInvoiceNotiVO", txTaxInvoiceNotiVO);
			return "tx/txTaxInvoiceNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txTaxInvoiceNotiVO.setUpdId(loginVO.getUserId());

		txTaxInvoiceNotiService.updateTxTaxInvoiceNoti(txTaxInvoiceNotiVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceNotiList.do";
	}

	/**
	 * 세금계산서 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxTaxInvoiceNoti.do")
	public String deleteTxTaxInvoiceNoti(TxTaxInvoiceNotiVO txTaxInvoiceNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxTaxInvoiceNoti : " + txTaxInvoiceNotiVO.getInvoiceNo());
		txTaxInvoiceNotiService.deleteTxTaxInvoiceNoti(txTaxInvoiceNotiVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceNotiList.do";
	}

}
