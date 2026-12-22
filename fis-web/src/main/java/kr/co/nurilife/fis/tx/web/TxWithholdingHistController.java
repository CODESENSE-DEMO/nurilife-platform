package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxWithholdingHistService;
import kr.co.nurilife.fis.tx.service.TxWithholdingHistVO;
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
 * @Class Name : TxWithholdingHistController.java
 * @Description : 원천세 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     한승우         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxWithholdingHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingHistController.class);

	/** TxWithholdingHistService */
	@Resource(name = "txWithholdingHistService")
	private TxWithholdingHistService txWithholdingHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 원천세 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txWithholdingHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txWithholdingHistList.do")
	public String selectTxWithholdingHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txWithholdingHistService.selectTxWithholdingHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txWithholdingHistService.selectTxWithholdingHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txWithholdingHistList";
	}

	/**
	 * 원천세 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txWithholdingHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxWithholdingHistView.do")
	public String addTxWithholdingHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txWithholdingHistVO", new TxWithholdingHistVO());
		return "tx/txWithholdingHistRegister";
	}

	/**
	 * 원천세 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxWithholdingHist.do", method = RequestMethod.POST)
	public String addTxWithholdingHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxWithholdingHistVO txWithholdingHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txWithholdingHistVO", txWithholdingHistVO);
			return "tx/txWithholdingHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txWithholdingHistVO.setRegId(loginVO.getUserId());
		txWithholdingHistVO.setUpdId(loginVO.getUserId());

		txWithholdingHistService.insertTxWithholdingHist(txWithholdingHistVO);
		status.setComplete();
		return "forward:/tx/txWithholdingHistList.do";
	}

	/**
	 * 원천세 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txWithholdingHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxWithholdingHistView.do")
	public String updateTxWithholdingHistView(@RequestParam("sel_withholdNo") String withholdNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxWithholdingHistVO vo = new TxWithholdingHistVO();
		vo.setWithholdNo(withholdNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 txWithholdingHistVO
		model.addAttribute(selectTxWithholdingHist(vo, searchVO));
		return "tx/txWithholdingHistRegister";
	}

	/**
	 * 원천세 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txWithholdingHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxWithholdingHistVO selectTxWithholdingHist(TxWithholdingHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txWithholdingHistService.selectTxWithholdingHist(vo);
	}

	/**
	 * 원천세 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxWithholdingHist.do")
	public String updateTxWithholdingHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxWithholdingHistVO txWithholdingHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txWithholdingHistVO", txWithholdingHistVO);
			return "tx/txWithholdingHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txWithholdingHistVO.setUpdId(loginVO.getUserId());

		txWithholdingHistService.updateTxWithholdingHist(txWithholdingHistVO);
		status.setComplete();
		return "forward:/tx/txWithholdingHistList.do";
	}

	/**
	 * 원천세 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxWithholdingHist.do")
	public String deleteTxWithholdingHist(TxWithholdingHistVO txWithholdingHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxWithholdingHist : " + txWithholdingHistVO.getWithholdNo());
		txWithholdingHistService.deleteTxWithholdingHist(txWithholdingHistVO);
		status.setComplete();
		return "forward:/tx/txWithholdingHistList.do";
	}

}
