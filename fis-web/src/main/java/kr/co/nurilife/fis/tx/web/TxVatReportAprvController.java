package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxVatReportAprvService;
import kr.co.nurilife.fis.tx.service.TxVatReportAprvVO;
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
 * @Class Name : TxVatReportAprvController.java
 * @Description : 부가세신고 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     오지은         최초생성
 * @ 2013.05.25     박지영         CSR-2013-0523 불필요 로그 정리
 * @ 2013.06.19     강민호         CSR-2013-0843 신규 상품 대응
 * @ 2014.07.17     한승우         CSR-2014-0217 금감원 지적사항 반영
 * @ 2024.07.28     조은비         CSR-2024-0218 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxVatReportAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportAprvController.class);

	/** TxVatReportAprvService */
	@Resource(name = "txVatReportAprvService")
	private TxVatReportAprvService txVatReportAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 부가세신고 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txVatReportAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txVatReportAprvList.do")
	public String selectTxVatReportAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txVatReportAprvService.selectTxVatReportAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txVatReportAprvService.selectTxVatReportAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txVatReportAprvList";
	}

	/**
	 * 부가세신고 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txVatReportAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxVatReportAprvView.do")
	public String addTxVatReportAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txVatReportAprvVO", new TxVatReportAprvVO());
		return "tx/txVatReportAprvRegister";
	}

	/**
	 * 부가세신고 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxVatReportAprv.do", method = RequestMethod.POST)
	public String addTxVatReportAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxVatReportAprvVO txVatReportAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txVatReportAprvVO", txVatReportAprvVO);
			return "tx/txVatReportAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txVatReportAprvVO.setRegId(loginVO.getUserId());
		txVatReportAprvVO.setUpdId(loginVO.getUserId());

		txVatReportAprvService.insertTxVatReportAprv(txVatReportAprvVO);
		status.setComplete();
		return "forward:/tx/txVatReportAprvList.do";
	}

	/**
	 * 부가세신고 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txVatReportAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxVatReportAprvView.do")
	public String updateTxVatReportAprvView(@RequestParam("sel_vatReportNo") String vatReportNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxVatReportAprvVO vo = new TxVatReportAprvVO();
		vo.setVatReportNo(vatReportNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 txVatReportAprvVO
		model.addAttribute(selectTxVatReportAprv(vo, searchVO));
		return "tx/txVatReportAprvRegister";
	}

	/**
	 * 부가세신고 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txVatReportAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxVatReportAprvVO selectTxVatReportAprv(TxVatReportAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txVatReportAprvService.selectTxVatReportAprv(vo);
	}

	/**
	 * 부가세신고 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxVatReportAprv.do")
	public String updateTxVatReportAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxVatReportAprvVO txVatReportAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txVatReportAprvVO", txVatReportAprvVO);
			return "tx/txVatReportAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txVatReportAprvVO.setUpdId(loginVO.getUserId());

		txVatReportAprvService.updateTxVatReportAprv(txVatReportAprvVO);
		status.setComplete();
		return "forward:/tx/txVatReportAprvList.do";
	}

	/**
	 * 부가세신고 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txVatReportAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxVatReportAprv.do")
	public String deleteTxVatReportAprv(TxVatReportAprvVO txVatReportAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxVatReportAprv : " + txVatReportAprvVO.getVatReportNo());
		txVatReportAprvService.deleteTxVatReportAprv(txVatReportAprvVO);
		status.setComplete();
		return "forward:/tx/txVatReportAprvList.do";
	}

}
