package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxWithholdingService;
import kr.co.nurilife.fis.tx.service.TxWithholdingVO;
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
 * @Class Name : TxWithholdingController.java
 * @Description : 원천세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     임재현         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxWithholdingController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingController.class);

	/** TxWithholdingService */
	@Resource(name = "txWithholdingService")
	private TxWithholdingService txWithholdingService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 원천세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txWithholdingList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txWithholdingList.do")
	public String selectTxWithholdingList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txWithholdingService.selectTxWithholdingList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txWithholdingService.selectTxWithholdingListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txWithholdingList";
	}

	/**
	 * 원천세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txWithholdingRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxWithholdingView.do")
	public String addTxWithholdingView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txWithholdingVO", new TxWithholdingVO());
		return "tx/txWithholdingRegister";
	}

	/**
	 * 원천세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxWithholding.do", method = RequestMethod.POST)
	public String addTxWithholding(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxWithholdingVO txWithholdingVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txWithholdingVO", txWithholdingVO);
			return "tx/txWithholdingRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txWithholdingVO.setRegId(loginVO.getUserId());
		txWithholdingVO.setUpdId(loginVO.getUserId());

		txWithholdingService.insertTxWithholding(txWithholdingVO);
		status.setComplete();
		return "forward:/tx/txWithholdingList.do";
	}

	/**
	 * 원천세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txWithholdingRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxWithholdingView.do")
	public String updateTxWithholdingView(@RequestParam("sel_withholdNo") String withholdNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxWithholdingVO vo = new TxWithholdingVO();
		vo.setWithholdNo(withholdNo);
		// 변수명은 CoC 에 따라 txWithholdingVO
		model.addAttribute(selectTxWithholding(vo, searchVO));
		return "tx/txWithholdingRegister";
	}

	/**
	 * 원천세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txWithholdingVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxWithholdingVO selectTxWithholding(TxWithholdingVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txWithholdingService.selectTxWithholding(vo);
	}

	/**
	 * 원천세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxWithholding.do")
	public String updateTxWithholding(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxWithholdingVO txWithholdingVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txWithholdingVO", txWithholdingVO);
			return "tx/txWithholdingRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txWithholdingVO.setUpdId(loginVO.getUserId());

		txWithholdingService.updateTxWithholding(txWithholdingVO);
		status.setComplete();
		return "forward:/tx/txWithholdingList.do";
	}

	/**
	 * 원천세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxWithholding.do")
	public String deleteTxWithholding(TxWithholdingVO txWithholdingVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxWithholding : " + txWithholdingVO.getWithholdNo());
		txWithholdingService.deleteTxWithholding(txWithholdingVO);
		status.setComplete();
		return "forward:/tx/txWithholdingList.do";
	}

}
