package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbOutCallDaySumService;
import kr.co.nurilife.ccs.cb.service.CbOutCallDaySumVO;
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
 * @Class Name : CbOutCallDaySumController.java
 * @Description : 아웃바운드콜 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     장혜린         최초생성
 * @ 2015.06.15     김성훈         CSR-2015-0489 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbOutCallDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbOutCallDaySumController.class);

	/** CbOutCallDaySumService */
	@Resource(name = "cbOutCallDaySumService")
	private CbOutCallDaySumService cbOutCallDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 아웃바운드콜 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbOutCallDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbOutCallDaySumList.do")
	public String selectCbOutCallDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbOutCallDaySumService.selectCbOutCallDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbOutCallDaySumService.selectCbOutCallDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbOutCallDaySumList";
	}

	/**
	 * 아웃바운드콜 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbOutCallDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbOutCallDaySumView.do")
	public String addCbOutCallDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbOutCallDaySumVO", new CbOutCallDaySumVO());
		return "cb/cbOutCallDaySumRegister";
	}

	/**
	 * 아웃바운드콜 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbOutCallDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbOutCallDaySum.do", method = RequestMethod.POST)
	public String addCbOutCallDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbOutCallDaySumVO cbOutCallDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbOutCallDaySumVO", cbOutCallDaySumVO);
			return "cb/cbOutCallDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbOutCallDaySumVO.setRegId(loginVO.getUserId());
		cbOutCallDaySumVO.setUpdId(loginVO.getUserId());

		cbOutCallDaySumService.insertCbOutCallDaySum(cbOutCallDaySumVO);
		status.setComplete();
		return "forward:/cb/cbOutCallDaySumList.do";
	}

	/**
	 * 아웃바운드콜 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbOutCallDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbOutCallDaySumView.do")
	public String updateCbOutCallDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_resultCd") String resultCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbOutCallDaySumVO vo = new CbOutCallDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setResultCd(resultCd);
		// 변수명은 CoC 에 따라 cbOutCallDaySumVO
		model.addAttribute(selectCbOutCallDaySum(vo, searchVO));
		return "cb/cbOutCallDaySumRegister";
	}

	/**
	 * 아웃바운드콜 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbOutCallDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbOutCallDaySumVO selectCbOutCallDaySum(CbOutCallDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbOutCallDaySumService.selectCbOutCallDaySum(vo);
	}

	/**
	 * 아웃바운드콜 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbOutCallDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbOutCallDaySum.do")
	public String updateCbOutCallDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbOutCallDaySumVO cbOutCallDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbOutCallDaySumVO", cbOutCallDaySumVO);
			return "cb/cbOutCallDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbOutCallDaySumVO.setUpdId(loginVO.getUserId());

		cbOutCallDaySumService.updateCbOutCallDaySum(cbOutCallDaySumVO);
		status.setComplete();
		return "forward:/cb/cbOutCallDaySumList.do";
	}

	/**
	 * 아웃바운드콜 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbOutCallDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbOutCallDaySum.do")
	public String deleteCbOutCallDaySum(CbOutCallDaySumVO cbOutCallDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbOutCallDaySum : " + cbOutCallDaySumVO.getSumDt());
		cbOutCallDaySumService.deleteCbOutCallDaySum(cbOutCallDaySumVO);
		status.setComplete();
		return "forward:/cb/cbOutCallDaySumList.do";
	}

}
