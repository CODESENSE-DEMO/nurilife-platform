package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbOutCallErrService;
import kr.co.nurilife.ccs.cb.service.CbOutCallErrVO;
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
 * @Class Name : CbOutCallErrController.java
 * @Description : 아웃바운드콜 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     권혁진         최초생성
 * @ 2017.03.02     장혜린         CSR-2017-0628 정렬순서 변경
 * @ 2021.07.28     서준호         CSR-2021-0154 화면 항목 변경
 * @ 2022.04.12     조은비         CSR-2022-0380 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbOutCallErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbOutCallErrController.class);

	/** CbOutCallErrService */
	@Resource(name = "cbOutCallErrService")
	private CbOutCallErrService cbOutCallErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 아웃바운드콜 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbOutCallErrList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbOutCallErrList.do")
	public String selectCbOutCallErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbOutCallErrService.selectCbOutCallErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbOutCallErrService.selectCbOutCallErrListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbOutCallErrList";
	}

	/**
	 * 아웃바운드콜 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbOutCallErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbOutCallErrView.do")
	public String addCbOutCallErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbOutCallErrVO", new CbOutCallErrVO());
		return "cb/cbOutCallErrRegister";
	}

	/**
	 * 아웃바운드콜 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbOutCallErrList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbOutCallErr.do", method = RequestMethod.POST)
	public String addCbOutCallErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbOutCallErrVO cbOutCallErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbOutCallErrVO", cbOutCallErrVO);
			return "cb/cbOutCallErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbOutCallErrVO.setRegId(loginVO.getUserId());
		cbOutCallErrVO.setUpdId(loginVO.getUserId());

		cbOutCallErrService.insertCbOutCallErr(cbOutCallErrVO);
		status.setComplete();
		return "forward:/cb/cbOutCallErrList.do";
	}

	/**
	 * 아웃바운드콜 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbOutCallErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbOutCallErrView.do")
	public String updateCbOutCallErrView(@RequestParam("sel_outCallNo") String outCallNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbOutCallErrVO vo = new CbOutCallErrVO();
		vo.setOutCallNo(outCallNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 cbOutCallErrVO
		model.addAttribute(selectCbOutCallErr(vo, searchVO));
		return "cb/cbOutCallErrRegister";
	}

	/**
	 * 아웃바운드콜 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbOutCallErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbOutCallErrVO selectCbOutCallErr(CbOutCallErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbOutCallErrService.selectCbOutCallErr(vo);
	}

	/**
	 * 아웃바운드콜 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbOutCallErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbOutCallErr.do")
	public String updateCbOutCallErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbOutCallErrVO cbOutCallErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbOutCallErrVO", cbOutCallErrVO);
			return "cb/cbOutCallErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbOutCallErrVO.setUpdId(loginVO.getUserId());

		cbOutCallErrService.updateCbOutCallErr(cbOutCallErrVO);
		status.setComplete();
		return "forward:/cb/cbOutCallErrList.do";
	}

	/**
	 * 아웃바운드콜 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbOutCallErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbOutCallErr.do")
	public String deleteCbOutCallErr(CbOutCallErrVO cbOutCallErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbOutCallErr : " + cbOutCallErrVO.getOutCallNo());
		cbOutCallErrService.deleteCbOutCallErr(cbOutCallErrVO);
		status.setComplete();
		return "forward:/cb/cbOutCallErrList.do";
	}

}
