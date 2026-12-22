package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxWithholdingCrctService;
import kr.co.nurilife.fis.tx.service.TxWithholdingCrctVO;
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
 * @Class Name : TxWithholdingCrctController.java
 * @Description : 원천세 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     김성훈         최초생성
 * @ 2015.12.21     장혜린         CSR-2015-0279 예외처리 보완
 * @ 2019.02.26     신미경         CSR-2019-0521 예외처리 보완
 * @ 2021.12.22     이정민         CSR-2021-0432 개인정보 마스킹 적용
 * @ 2023.05.12     한승우         CSR-2023-0450 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxWithholdingCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingCrctController.class);

	/** TxWithholdingCrctService */
	@Resource(name = "txWithholdingCrctService")
	private TxWithholdingCrctService txWithholdingCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 원천세 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txWithholdingCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txWithholdingCrctList.do")
	public String selectTxWithholdingCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txWithholdingCrctService.selectTxWithholdingCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txWithholdingCrctService.selectTxWithholdingCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txWithholdingCrctList";
	}

	/**
	 * 원천세 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txWithholdingCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxWithholdingCrctView.do")
	public String addTxWithholdingCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txWithholdingCrctVO", new TxWithholdingCrctVO());
		return "tx/txWithholdingCrctRegister";
	}

	/**
	 * 원천세 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxWithholdingCrct.do", method = RequestMethod.POST)
	public String addTxWithholdingCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxWithholdingCrctVO txWithholdingCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txWithholdingCrctVO", txWithholdingCrctVO);
			return "tx/txWithholdingCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txWithholdingCrctVO.setRegId(loginVO.getUserId());
		txWithholdingCrctVO.setUpdId(loginVO.getUserId());

		txWithholdingCrctService.insertTxWithholdingCrct(txWithholdingCrctVO);
		status.setComplete();
		return "forward:/tx/txWithholdingCrctList.do";
	}

	/**
	 * 원천세 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txWithholdingCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxWithholdingCrctView.do")
	public String updateTxWithholdingCrctView(@RequestParam("sel_withholdNo") String withholdNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxWithholdingCrctVO vo = new TxWithholdingCrctVO();
		vo.setWithholdNo(withholdNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 txWithholdingCrctVO
		model.addAttribute(selectTxWithholdingCrct(vo, searchVO));
		return "tx/txWithholdingCrctRegister";
	}

	/**
	 * 원천세 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txWithholdingCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxWithholdingCrctVO selectTxWithholdingCrct(TxWithholdingCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txWithholdingCrctService.selectTxWithholdingCrct(vo);
	}

	/**
	 * 원천세 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxWithholdingCrct.do")
	public String updateTxWithholdingCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxWithholdingCrctVO txWithholdingCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txWithholdingCrctVO", txWithholdingCrctVO);
			return "tx/txWithholdingCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txWithholdingCrctVO.setUpdId(loginVO.getUserId());

		txWithholdingCrctService.updateTxWithholdingCrct(txWithholdingCrctVO);
		status.setComplete();
		return "forward:/tx/txWithholdingCrctList.do";
	}

	/**
	 * 원천세 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxWithholdingCrct.do")
	public String deleteTxWithholdingCrct(TxWithholdingCrctVO txWithholdingCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxWithholdingCrct : " + txWithholdingCrctVO.getWithholdNo());
		txWithholdingCrctService.deleteTxWithholdingCrct(txWithholdingCrctVO);
		status.setComplete();
		return "forward:/tx/txWithholdingCrctList.do";
	}

}
