package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxVatReportService;
import kr.co.nurilife.fis.tx.service.TxVatReportVO;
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
 * @Class Name : TxVatReportController.java
 * @Description : 부가세신고 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     한승우         최초생성
 * @ 2019.10.03     정수진         CSR-2019-0680 페이징 오류 수정
 * @ 2023.02.07     윤태식         CSR-2023-0632 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxVatReportController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportController.class);

	/** TxVatReportService */
	@Resource(name = "txVatReportService")
	private TxVatReportService txVatReportService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 부가세신고 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txVatReportList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txVatReportList.do")
	public String selectTxVatReportList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txVatReportService.selectTxVatReportList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txVatReportService.selectTxVatReportListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txVatReportList";
	}

	/**
	 * 부가세신고 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txVatReportRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxVatReportView.do")
	public String addTxVatReportView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txVatReportVO", new TxVatReportVO());
		return "tx/txVatReportRegister";
	}

	/**
	 * 부가세신고을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxVatReport.do", method = RequestMethod.POST)
	public String addTxVatReport(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxVatReportVO txVatReportVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txVatReportVO", txVatReportVO);
			return "tx/txVatReportRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txVatReportVO.setRegId(loginVO.getUserId());
		txVatReportVO.setUpdId(loginVO.getUserId());

		txVatReportService.insertTxVatReport(txVatReportVO);
		status.setComplete();
		return "forward:/tx/txVatReportList.do";
	}

	/**
	 * 부가세신고 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txVatReportRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxVatReportView.do")
	public String updateTxVatReportView(@RequestParam("sel_vatReportNo") String vatReportNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxVatReportVO vo = new TxVatReportVO();
		vo.setVatReportNo(vatReportNo);
		// 변수명은 CoC 에 따라 txVatReportVO
		model.addAttribute(selectTxVatReport(vo, searchVO));
		return "tx/txVatReportRegister";
	}

	/**
	 * 부가세신고을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txVatReportVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxVatReportVO selectTxVatReport(TxVatReportVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txVatReportService.selectTxVatReport(vo);
	}

	/**
	 * 부가세신고을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxVatReport.do")
	public String updateTxVatReport(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxVatReportVO txVatReportVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txVatReportVO", txVatReportVO);
			return "tx/txVatReportRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txVatReportVO.setUpdId(loginVO.getUserId());

		txVatReportService.updateTxVatReport(txVatReportVO);
		status.setComplete();
		return "forward:/tx/txVatReportList.do";
	}

	/**
	 * 부가세신고을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxVatReport.do")
	public String deleteTxVatReport(TxVatReportVO txVatReportVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxVatReport : " + txVatReportVO.getVatReportNo());
		txVatReportService.deleteTxVatReport(txVatReportVO);
		status.setComplete();
		return "forward:/tx/txVatReportList.do";
	}

}
