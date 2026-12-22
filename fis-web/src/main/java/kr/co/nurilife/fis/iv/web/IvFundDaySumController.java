package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvFundDaySumService;
import kr.co.nurilife.fis.iv.service.IvFundDaySumVO;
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
 * @Class Name : IvFundDaySumController.java
 * @Description : 수익증권 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     최동욱         최초생성
 * @ 2021.05.16     한승우         CSR-2021-0539 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvFundDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvFundDaySumController.class);

	/** IvFundDaySumService */
	@Resource(name = "ivFundDaySumService")
	private IvFundDaySumService ivFundDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수익증권 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivFundDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivFundDaySumList.do")
	public String selectIvFundDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivFundDaySumService.selectIvFundDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivFundDaySumService.selectIvFundDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivFundDaySumList";
	}

	/**
	 * 수익증권 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivFundDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvFundDaySumView.do")
	public String addIvFundDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivFundDaySumVO", new IvFundDaySumVO());
		return "iv/ivFundDaySumRegister";
	}

	/**
	 * 수익증권 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvFundDaySum.do", method = RequestMethod.POST)
	public String addIvFundDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvFundDaySumVO ivFundDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivFundDaySumVO", ivFundDaySumVO);
			return "iv/ivFundDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivFundDaySumVO.setRegId(loginVO.getUserId());
		ivFundDaySumVO.setUpdId(loginVO.getUserId());

		ivFundDaySumService.insertIvFundDaySum(ivFundDaySumVO);
		status.setComplete();
		return "forward:/iv/ivFundDaySumList.do";
	}

	/**
	 * 수익증권 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivFundDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvFundDaySumView.do")
	public String updateIvFundDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_fundTypeCd") String fundTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvFundDaySumVO vo = new IvFundDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setFundTypeCd(fundTypeCd);
		// 변수명은 CoC 에 따라 ivFundDaySumVO
		model.addAttribute(selectIvFundDaySum(vo, searchVO));
		return "iv/ivFundDaySumRegister";
	}

	/**
	 * 수익증권 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivFundDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvFundDaySumVO selectIvFundDaySum(IvFundDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivFundDaySumService.selectIvFundDaySum(vo);
	}

	/**
	 * 수익증권 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvFundDaySum.do")
	public String updateIvFundDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvFundDaySumVO ivFundDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivFundDaySumVO", ivFundDaySumVO);
			return "iv/ivFundDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivFundDaySumVO.setUpdId(loginVO.getUserId());

		ivFundDaySumService.updateIvFundDaySum(ivFundDaySumVO);
		status.setComplete();
		return "forward:/iv/ivFundDaySumList.do";
	}

	/**
	 * 수익증권 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvFundDaySum.do")
	public String deleteIvFundDaySum(IvFundDaySumVO ivFundDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvFundDaySum : " + ivFundDaySumVO.getSumDt());
		ivFundDaySumService.deleteIvFundDaySum(ivFundDaySumVO);
		status.setComplete();
		return "forward:/iv/ivFundDaySumList.do";
	}

}
