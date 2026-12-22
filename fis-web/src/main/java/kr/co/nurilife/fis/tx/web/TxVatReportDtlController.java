package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxVatReportDtlService;
import kr.co.nurilife.fis.tx.service.TxVatReportDtlVO;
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
 * @Class Name : TxVatReportDtlController.java
 * @Description : 부가세신고 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     서준호         최초생성
 * @ 2019.04.20     장혜린         CSR-2019-0110 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxVatReportDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportDtlController.class);

	/** TxVatReportDtlService */
	@Resource(name = "txVatReportDtlService")
	private TxVatReportDtlService txVatReportDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 부가세신고 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txVatReportDtlList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txVatReportDtlList.do")
	public String selectTxVatReportDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txVatReportDtlService.selectTxVatReportDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txVatReportDtlService.selectTxVatReportDtlListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txVatReportDtlList";
	}

	/**
	 * 부가세신고 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txVatReportDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxVatReportDtlView.do")
	public String addTxVatReportDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txVatReportDtlVO", new TxVatReportDtlVO());
		return "tx/txVatReportDtlRegister";
	}

	/**
	 * 부가세신고 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxVatReportDtl.do", method = RequestMethod.POST)
	public String addTxVatReportDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxVatReportDtlVO txVatReportDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txVatReportDtlVO", txVatReportDtlVO);
			return "tx/txVatReportDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txVatReportDtlVO.setRegId(loginVO.getUserId());
		txVatReportDtlVO.setUpdId(loginVO.getUserId());

		txVatReportDtlService.insertTxVatReportDtl(txVatReportDtlVO);
		status.setComplete();
		return "forward:/tx/txVatReportDtlList.do";
	}

	/**
	 * 부가세신고 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txVatReportDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxVatReportDtlView.do")
	public String updateTxVatReportDtlView(@RequestParam("sel_vatReportNo") String vatReportNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxVatReportDtlVO vo = new TxVatReportDtlVO();
		vo.setVatReportNo(vatReportNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 txVatReportDtlVO
		model.addAttribute(selectTxVatReportDtl(vo, searchVO));
		return "tx/txVatReportDtlRegister";
	}

	/**
	 * 부가세신고 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txVatReportDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxVatReportDtlVO selectTxVatReportDtl(TxVatReportDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txVatReportDtlService.selectTxVatReportDtl(vo);
	}

	/**
	 * 부가세신고 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxVatReportDtl.do")
	public String updateTxVatReportDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxVatReportDtlVO txVatReportDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txVatReportDtlVO", txVatReportDtlVO);
			return "tx/txVatReportDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txVatReportDtlVO.setUpdId(loginVO.getUserId());

		txVatReportDtlService.updateTxVatReportDtl(txVatReportDtlVO);
		status.setComplete();
		return "forward:/tx/txVatReportDtlList.do";
	}

	/**
	 * 부가세신고 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxVatReportDtl.do")
	public String deleteTxVatReportDtl(TxVatReportDtlVO txVatReportDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxVatReportDtl : " + txVatReportDtlVO.getVatReportNo());
		txVatReportDtlService.deleteTxVatReportDtl(txVatReportDtlVO);
		status.setComplete();
		return "forward:/tx/txVatReportDtlList.do";
	}

}
