package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxVatReportHistService;
import kr.co.nurilife.fis.tx.service.TxVatReportHistVO;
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
 * @Class Name : TxVatReportHistController.java
 * @Description : 부가세신고 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     최동욱         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxVatReportHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportHistController.class);

	/** TxVatReportHistService */
	@Resource(name = "txVatReportHistService")
	private TxVatReportHistService txVatReportHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 부가세신고 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txVatReportHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txVatReportHistList.do")
	public String selectTxVatReportHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txVatReportHistService.selectTxVatReportHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txVatReportHistService.selectTxVatReportHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txVatReportHistList";
	}

	/**
	 * 부가세신고 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txVatReportHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxVatReportHistView.do")
	public String addTxVatReportHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txVatReportHistVO", new TxVatReportHistVO());
		return "tx/txVatReportHistRegister";
	}

	/**
	 * 부가세신고 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxVatReportHist.do", method = RequestMethod.POST)
	public String addTxVatReportHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxVatReportHistVO txVatReportHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txVatReportHistVO", txVatReportHistVO);
			return "tx/txVatReportHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txVatReportHistVO.setRegId(loginVO.getUserId());
		txVatReportHistVO.setUpdId(loginVO.getUserId());

		txVatReportHistService.insertTxVatReportHist(txVatReportHistVO);
		status.setComplete();
		return "forward:/tx/txVatReportHistList.do";
	}

	/**
	 * 부가세신고 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txVatReportHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxVatReportHistView.do")
	public String updateTxVatReportHistView(@RequestParam("sel_vatReportNo") String vatReportNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxVatReportHistVO vo = new TxVatReportHistVO();
		vo.setVatReportNo(vatReportNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 txVatReportHistVO
		model.addAttribute(selectTxVatReportHist(vo, searchVO));
		return "tx/txVatReportHistRegister";
	}

	/**
	 * 부가세신고 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txVatReportHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxVatReportHistVO selectTxVatReportHist(TxVatReportHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txVatReportHistService.selectTxVatReportHist(vo);
	}

	/**
	 * 부가세신고 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxVatReportHist.do")
	public String updateTxVatReportHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxVatReportHistVO txVatReportHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txVatReportHistVO", txVatReportHistVO);
			return "tx/txVatReportHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txVatReportHistVO.setUpdId(loginVO.getUserId());

		txVatReportHistService.updateTxVatReportHist(txVatReportHistVO);
		status.setComplete();
		return "forward:/tx/txVatReportHistList.do";
	}

	/**
	 * 부가세신고 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxVatReportHist.do")
	public String deleteTxVatReportHist(TxVatReportHistVO txVatReportHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxVatReportHist : " + txVatReportHistVO.getVatReportNo());
		txVatReportHistService.deleteTxVatReportHist(txVatReportHistVO);
		status.setComplete();
		return "forward:/tx/txVatReportHistList.do";
	}

}
