package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvFundService;
import kr.co.nurilife.fis.iv.service.IvFundVO;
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
 * @Class Name : IvFundController.java
 * @Description : 수익증권 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     임재현         최초생성
 * @ 2016.02.07     강민호         CSR-2016-0806 조회조건 추가
 * @ 2019.06.05     정수진         CSR-2019-0229 운영 오류 수정
 * @ 2020.03.26     박지영         CSR-2020-0433 컬럼 추가에 따른 수정
 * @ 2021.08.13     오지은         CSR-2021-0343 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvFundController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvFundController.class);

	/** IvFundService */
	@Resource(name = "ivFundService")
	private IvFundService ivFundService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수익증권 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivFundList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivFundList.do")
	public String selectIvFundList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivFundService.selectIvFundList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivFundService.selectIvFundListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivFundList";
	}

	/**
	 * 수익증권 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivFundRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvFundView.do")
	public String addIvFundView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivFundVO", new IvFundVO());
		return "iv/ivFundRegister";
	}

	/**
	 * 수익증권을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvFund.do", method = RequestMethod.POST)
	public String addIvFund(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvFundVO ivFundVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivFundVO", ivFundVO);
			return "iv/ivFundRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivFundVO.setRegId(loginVO.getUserId());
		ivFundVO.setUpdId(loginVO.getUserId());

		ivFundService.insertIvFund(ivFundVO);
		status.setComplete();
		return "forward:/iv/ivFundList.do";
	}

	/**
	 * 수익증권 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivFundRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvFundView.do")
	public String updateIvFundView(@RequestParam("sel_fundNo") String fundNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvFundVO vo = new IvFundVO();
		vo.setFundNo(fundNo);
		// 변수명은 CoC 에 따라 ivFundVO
		model.addAttribute(selectIvFund(vo, searchVO));
		return "iv/ivFundRegister";
	}

	/**
	 * 수익증권을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivFundVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvFundVO selectIvFund(IvFundVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivFundService.selectIvFund(vo);
	}

	/**
	 * 수익증권을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvFund.do")
	public String updateIvFund(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvFundVO ivFundVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivFundVO", ivFundVO);
			return "iv/ivFundRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivFundVO.setUpdId(loginVO.getUserId());

		ivFundService.updateIvFund(ivFundVO);
		status.setComplete();
		return "forward:/iv/ivFundList.do";
	}

	/**
	 * 수익증권을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvFund.do")
	public String deleteIvFund(IvFundVO ivFundVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvFund : " + ivFundVO.getFundNo());
		ivFundService.deleteIvFund(ivFundVO);
		status.setComplete();
		return "forward:/iv/ivFundList.do";
	}

}
