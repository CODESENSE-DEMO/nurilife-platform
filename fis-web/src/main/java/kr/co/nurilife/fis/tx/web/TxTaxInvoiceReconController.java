package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceReconService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceReconVO;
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
 * @Class Name : TxTaxInvoiceReconController.java
 * @Description : 세금계산서 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     한승우         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxTaxInvoiceReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceReconController.class);

	/** TxTaxInvoiceReconService */
	@Resource(name = "txTaxInvoiceReconService")
	private TxTaxInvoiceReconService txTaxInvoiceReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 세금계산서 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txTaxInvoiceReconList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txTaxInvoiceReconList.do")
	public String selectTxTaxInvoiceReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txTaxInvoiceReconService.selectTxTaxInvoiceReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txTaxInvoiceReconService.selectTxTaxInvoiceReconListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txTaxInvoiceReconList";
	}

	/**
	 * 세금계산서 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txTaxInvoiceReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxTaxInvoiceReconView.do")
	public String addTxTaxInvoiceReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txTaxInvoiceReconVO", new TxTaxInvoiceReconVO());
		return "tx/txTaxInvoiceReconRegister";
	}

	/**
	 * 세금계산서 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceReconList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxTaxInvoiceRecon.do", method = RequestMethod.POST)
	public String addTxTaxInvoiceRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxTaxInvoiceReconVO txTaxInvoiceReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txTaxInvoiceReconVO", txTaxInvoiceReconVO);
			return "tx/txTaxInvoiceReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txTaxInvoiceReconVO.setRegId(loginVO.getUserId());
		txTaxInvoiceReconVO.setUpdId(loginVO.getUserId());

		txTaxInvoiceReconService.insertTxTaxInvoiceRecon(txTaxInvoiceReconVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceReconList.do";
	}

	/**
	 * 세금계산서 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txTaxInvoiceReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxTaxInvoiceReconView.do")
	public String updateTxTaxInvoiceReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxTaxInvoiceReconVO vo = new TxTaxInvoiceReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 txTaxInvoiceReconVO
		model.addAttribute(selectTxTaxInvoiceRecon(vo, searchVO));
		return "tx/txTaxInvoiceReconRegister";
	}

	/**
	 * 세금계산서 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txTaxInvoiceReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxTaxInvoiceReconVO selectTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txTaxInvoiceReconService.selectTxTaxInvoiceRecon(vo);
	}

	/**
	 * 세금계산서 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxTaxInvoiceRecon.do")
	public String updateTxTaxInvoiceRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxTaxInvoiceReconVO txTaxInvoiceReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txTaxInvoiceReconVO", txTaxInvoiceReconVO);
			return "tx/txTaxInvoiceReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txTaxInvoiceReconVO.setUpdId(loginVO.getUserId());

		txTaxInvoiceReconService.updateTxTaxInvoiceRecon(txTaxInvoiceReconVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceReconList.do";
	}

	/**
	 * 세금계산서 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txTaxInvoiceReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxTaxInvoiceRecon.do")
	public String deleteTxTaxInvoiceRecon(TxTaxInvoiceReconVO txTaxInvoiceReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxTaxInvoiceRecon : " + txTaxInvoiceReconVO.getReconDt());
		txTaxInvoiceReconService.deleteTxTaxInvoiceRecon(txTaxInvoiceReconVO);
		status.setComplete();
		return "forward:/tx/txTaxInvoiceReconList.do";
	}

}
