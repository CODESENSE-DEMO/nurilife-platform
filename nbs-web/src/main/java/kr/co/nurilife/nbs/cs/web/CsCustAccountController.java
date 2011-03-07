package kr.co.nurilife.nbs.cs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cs.service.CsCustAccountService;
import kr.co.nurilife.nbs.cs.service.CsCustAccountVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : CsCustAccountController.java
 * @Description : 고객계좌 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     한승우         최초생성
 * @ 2015.10.27     권혁진         CSR-2015-0596 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CsCustAccountController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CsCustAccountController.class);

	/** CsCustAccountService */
	@Resource(name = "csCustAccountService")
	private CsCustAccountService csCustAccountService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객계좌 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cs/csCustAccountList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/csCustAccountList.do")
	public String selectCsCustAccountList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = csCustAccountService.selectCsCustAccountList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = csCustAccountService.selectCsCustAccountListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cs/csCustAccountList";
	}

	/**
	 * 고객계좌 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cs/csCustAccountRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/addCsCustAccountView.do", method = RequestMethod.GET)
	public String addCsCustAccountView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("csCustAccountVO", new CsCustAccountVO());
		return "cs/csCustAccountRegister";
	}

	/**
	 * 고객계좌을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustAccountList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/addCsCustAccount.do", method = RequestMethod.POST)
	public String addCsCustAccount(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CsCustAccountVO csCustAccountVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("csCustAccountVO", csCustAccountVO);
			return "cs/csCustAccountRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		csCustAccountVO.setRegId(loginVO.getUserId());
		csCustAccountVO.setUpdId(loginVO.getUserId());

		csCustAccountService.insertCsCustAccount(csCustAccountVO);
		status.setComplete();
		return "forward:/cs/csCustAccountList.do";
	}

	/**
	 * 고객계좌 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cs/csCustAccountRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cs/updateCsCustAccountView.do")
	public String updateCsCustAccountView(@RequestParam("sel_custNo") String custNo, @RequestParam("sel_acctSeq") String acctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CsCustAccountVO vo = new CsCustAccountVO();
		vo.setCustNo(custNo);
		vo.setAcctSeq(acctSeq);
		// 변수명은 CoC 에 따라 csCustAccountVO
		model.addAttribute(selectCsCustAccount(vo, searchVO));
		return "cs/csCustAccountRegister";
	}

	/**
	 * 고객계좌을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustAccountVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("csCustAccountVO") - 조회한 정보
	 * @exception Exception
	 */
	public CsCustAccountVO selectCsCustAccount(CsCustAccountVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return csCustAccountService.selectCsCustAccount(vo);
	}

	/**
	 * 고객계좌을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustAccountList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cs/updateCsCustAccount.do")
	public String updateCsCustAccount(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CsCustAccountVO csCustAccountVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("csCustAccountVO", csCustAccountVO);
			return "cs/csCustAccountRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		csCustAccountVO.setUpdId(loginVO.getUserId());

		csCustAccountService.updateCsCustAccount(csCustAccountVO);
		status.setComplete();
		return "forward:/cs/csCustAccountList.do";
	}

	/**
	 * 고객계좌을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustAccountList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cs/deleteCsCustAccount.do")
	public String deleteCsCustAccount(CsCustAccountVO csCustAccountVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CsCustAccount : " + csCustAccountVO.getCustNo());
		csCustAccountService.deleteCsCustAccount(csCustAccountVO);
		status.setComplete();
		return "forward:/cs/csCustAccountList.do";
	}

}
