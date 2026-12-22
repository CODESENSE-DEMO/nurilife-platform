package kr.co.nurilife.fis.tx.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.tx.service.TxWithholdingMonClsService;
import kr.co.nurilife.fis.tx.service.TxWithholdingMonClsVO;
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
 * @Class Name : TxWithholdingMonClsController.java
 * @Description : 원천세 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     한승우         최초생성
 * @ 2017.07.06     윤태식         CSR-2017-0199 페이징 오류 수정
 * @ 2023.10.12     장혜린         CSR-2023-0092 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class TxWithholdingMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingMonClsController.class);

	/** TxWithholdingMonClsService */
	@Resource(name = "txWithholdingMonClsService")
	private TxWithholdingMonClsService txWithholdingMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 원천세 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "tx/txWithholdingMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/txWithholdingMonClsList.do")
	public String selectTxWithholdingMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = txWithholdingMonClsService.selectTxWithholdingMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = txWithholdingMonClsService.selectTxWithholdingMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "tx/txWithholdingMonClsList";
	}

	/**
	 * 원천세 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txWithholdingMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/addTxWithholdingMonClsView.do")
	public String addTxWithholdingMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("txWithholdingMonClsVO", new TxWithholdingMonClsVO());
		return "tx/txWithholdingMonClsRegister";
	}

	/**
	 * 원천세 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/tx/addTxWithholdingMonCls.do", method = RequestMethod.POST)
	public String addTxWithholdingMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxWithholdingMonClsVO txWithholdingMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txWithholdingMonClsVO", txWithholdingMonClsVO);
			return "tx/txWithholdingMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txWithholdingMonClsVO.setRegId(loginVO.getUserId());
		txWithholdingMonClsVO.setUpdId(loginVO.getUserId());

		txWithholdingMonClsService.insertTxWithholdingMonCls(txWithholdingMonClsVO);
		status.setComplete();
		return "forward:/tx/txWithholdingMonClsList.do";
	}

	/**
	 * 원천세 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "tx/txWithholdingMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxWithholdingMonClsView.do")
	public String updateTxWithholdingMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_incomeTypeCd") String incomeTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		TxWithholdingMonClsVO vo = new TxWithholdingMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setIncomeTypeCd(incomeTypeCd);
		// 변수명은 CoC 에 따라 txWithholdingMonClsVO
		model.addAttribute(selectTxWithholdingMonCls(vo, searchVO));
		return "tx/txWithholdingMonClsRegister";
	}

	/**
	 * 원천세 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("txWithholdingMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public TxWithholdingMonClsVO selectTxWithholdingMonCls(TxWithholdingMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return txWithholdingMonClsService.selectTxWithholdingMonCls(vo);
	}

	/**
	 * 원천세 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/updateTxWithholdingMonCls.do")
	public String updateTxWithholdingMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, TxWithholdingMonClsVO txWithholdingMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("txWithholdingMonClsVO", txWithholdingMonClsVO);
			return "tx/txWithholdingMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		txWithholdingMonClsVO.setUpdId(loginVO.getUserId());

		txWithholdingMonClsService.updateTxWithholdingMonCls(txWithholdingMonClsVO);
		status.setComplete();
		return "forward:/tx/txWithholdingMonClsList.do";
	}

	/**
	 * 원천세 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/tx/txWithholdingMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/tx/deleteTxWithholdingMonCls.do")
	public String deleteTxWithholdingMonCls(TxWithholdingMonClsVO txWithholdingMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete TxWithholdingMonCls : " + txWithholdingMonClsVO.getCloseYm());
		txWithholdingMonClsService.deleteTxWithholdingMonCls(txWithholdingMonClsVO);
		status.setComplete();
		return "forward:/tx/txWithholdingMonClsList.do";
	}

}
