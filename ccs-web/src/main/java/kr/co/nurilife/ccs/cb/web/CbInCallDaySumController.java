package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbInCallDaySumService;
import kr.co.nurilife.ccs.cb.service.CbInCallDaySumVO;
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
 * @Class Name : CbInCallDaySumController.java
 * @Description : 인바운드콜 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     서준호         최초생성
 * @ 2016.11.13     임재현         CSR-2016-0874 페이징 오류 수정
 * @ 2017.01.23     박지영         CSR-2017-0506 예외처리 보완
 * @ 2022.02.08     서준호         CSR-2022-0740 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbInCallDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbInCallDaySumController.class);

	/** CbInCallDaySumService */
	@Resource(name = "cbInCallDaySumService")
	private CbInCallDaySumService cbInCallDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 인바운드콜 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbInCallDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbInCallDaySumList.do")
	public String selectCbInCallDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbInCallDaySumService.selectCbInCallDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbInCallDaySumService.selectCbInCallDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbInCallDaySumList";
	}

	/**
	 * 인바운드콜 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbInCallDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbInCallDaySumView.do")
	public String addCbInCallDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbInCallDaySumVO", new CbInCallDaySumVO());
		return "cb/cbInCallDaySumRegister";
	}

	/**
	 * 인바운드콜 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbInCallDaySum.do", method = RequestMethod.POST)
	public String addCbInCallDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbInCallDaySumVO cbInCallDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbInCallDaySumVO", cbInCallDaySumVO);
			return "cb/cbInCallDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbInCallDaySumVO.setRegId(loginVO.getUserId());
		cbInCallDaySumVO.setUpdId(loginVO.getUserId());

		cbInCallDaySumService.insertCbInCallDaySum(cbInCallDaySumVO);
		status.setComplete();
		return "forward:/cb/cbInCallDaySumList.do";
	}

	/**
	 * 인바운드콜 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbInCallDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbInCallDaySumView.do")
	public String updateCbInCallDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_ivrMenuCd") String ivrMenuCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbInCallDaySumVO vo = new CbInCallDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setIvrMenuCd(ivrMenuCd);
		// 변수명은 CoC 에 따라 cbInCallDaySumVO
		model.addAttribute(selectCbInCallDaySum(vo, searchVO));
		return "cb/cbInCallDaySumRegister";
	}

	/**
	 * 인바운드콜 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbInCallDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbInCallDaySumVO selectCbInCallDaySum(CbInCallDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbInCallDaySumService.selectCbInCallDaySum(vo);
	}

	/**
	 * 인바운드콜 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbInCallDaySum.do")
	public String updateCbInCallDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbInCallDaySumVO cbInCallDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbInCallDaySumVO", cbInCallDaySumVO);
			return "cb/cbInCallDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbInCallDaySumVO.setUpdId(loginVO.getUserId());

		cbInCallDaySumService.updateCbInCallDaySum(cbInCallDaySumVO);
		status.setComplete();
		return "forward:/cb/cbInCallDaySumList.do";
	}

	/**
	 * 인바운드콜 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbInCallDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbInCallDaySum.do")
	public String deleteCbInCallDaySum(CbInCallDaySumVO cbInCallDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbInCallDaySum : " + cbInCallDaySumVO.getSumDt());
		cbInCallDaySumService.deleteCbInCallDaySum(cbInCallDaySumVO);
		status.setComplete();
		return "forward:/cb/cbInCallDaySumList.do";
	}

}
