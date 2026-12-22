package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxWithholdingReconService;
import kr.co.nurilife.fis.tx.service.TxWithholdingReconVO;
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
 * @Class Name : TxWithholdingReconController.java
 * @Description : 원천세 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     한승우         최초생성
 * @ 2024.11.17     서준호         CSR-2024-0761 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxWithholdingReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingReconController.class);

	/** TxWithholdingReconService */
	@Resource(name = "txWithholdingReconService")
	private TxWithholdingReconService txWithholdingReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 원천세 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txWithholdingReconList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txWithholdingReconList.do")
	public String selectTxWithholdingReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txWithholdingReconService.selectTxWithholdingReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txWithholdingReconService.selectTxWithholdingReconListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txWithholdingReconList";
	}

	/**
	 * 원천세 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txWithholdingReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxWithholdingReconView.do")
	public String addTxWithholdingReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txWithholdingReconVO", new TxWithholdingReconVO());
		return "tx/txWithholdingReconRegister";
	}

	/**
	 * 원천세 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingReconList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxWithholdingRecon.do", method = RequestMethod.POST)
	public String addTxWithholdingRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxWithholdingReconVO txWithholdingReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txWithholdingReconVO", txWithholdingReconVO);
			return "tx/txWithholdingReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txWithholdingReconVO.setRegId(loginVO.getUserId());
		txWithholdingReconVO.setUpdId(loginVO.getUserId());

		txWithholdingReconService.insertTxWithholdingRecon(txWithholdingReconVO);
		status.setComplete();
		return "forward:/tx/txWithholdingReconList.do";
	}

	/**
	 * 원천세 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txWithholdingReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxWithholdingReconView.do")
	public String updateTxWithholdingReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxWithholdingReconVO vo = new TxWithholdingReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 txWithholdingReconVO
		model.addAttribute(selectTxWithholdingRecon(vo, searchVO));
		return "tx/txWithholdingReconRegister";
	}

	/**
	 * 원천세 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txWithholdingReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxWithholdingReconVO selectTxWithholdingRecon(TxWithholdingReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txWithholdingReconService.selectTxWithholdingRecon(vo);
	}

	/**
	 * 원천세 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxWithholdingRecon.do")
	public String updateTxWithholdingRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxWithholdingReconVO txWithholdingReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txWithholdingReconVO", txWithholdingReconVO);
			return "tx/txWithholdingReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txWithholdingReconVO.setUpdId(loginVO.getUserId());

		txWithholdingReconService.updateTxWithholdingRecon(txWithholdingReconVO);
		status.setComplete();
		return "forward:/tx/txWithholdingReconList.do";
	}

	/**
	 * 원천세 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxWithholdingRecon.do")
	public String deleteTxWithholdingRecon(TxWithholdingReconVO txWithholdingReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxWithholdingRecon : " + txWithholdingReconVO.getReconDt());
		txWithholdingReconService.deleteTxWithholdingRecon(txWithholdingReconVO);
		status.setComplete();
		return "forward:/tx/txWithholdingReconList.do";
	}

}
