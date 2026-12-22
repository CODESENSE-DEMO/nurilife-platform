package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvFundHistService;
import kr.co.nurilife.fis.iv.service.IvFundHistVO;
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
 * @Class Name : IvFundHistController.java
 * @Description : 수익증권 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     신미경         최초생성
 * @ 2014.02.02     정수진         CSR-2014-0497 신규 상품 대응
 * @ 2020.11.08     강민호         CSR-2020-0781 예외처리 보완
 * @ 2022.02.25     장혜린         CSR-2022-0307 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvFundHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvFundHistController.class);

	/** IvFundHistService */
	@Resource(name = "ivFundHistService")
	private IvFundHistService ivFundHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수익증권 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivFundHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivFundHistList.do")
	public String selectIvFundHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivFundHistService.selectIvFundHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivFundHistService.selectIvFundHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivFundHistList";
	}

	/**
	 * 수익증권 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivFundHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvFundHistView.do")
	public String addIvFundHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivFundHistVO", new IvFundHistVO());
		return "iv/ivFundHistRegister";
	}

	/**
	 * 수익증권 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvFundHist.do", method = RequestMethod.POST)
	public String addIvFundHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvFundHistVO ivFundHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivFundHistVO", ivFundHistVO);
			return "iv/ivFundHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivFundHistVO.setRegId(loginVO.getUserId());
		ivFundHistVO.setUpdId(loginVO.getUserId());

		ivFundHistService.insertIvFundHist(ivFundHistVO);
		status.setComplete();
		return "forward:/iv/ivFundHistList.do";
	}

	/**
	 * 수익증권 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivFundHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvFundHistView.do")
	public String updateIvFundHistView(@RequestParam("sel_fundNo") String fundNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvFundHistVO vo = new IvFundHistVO();
		vo.setFundNo(fundNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ivFundHistVO
		model.addAttribute(selectIvFundHist(vo, searchVO));
		return "iv/ivFundHistRegister";
	}

	/**
	 * 수익증권 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivFundHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvFundHistVO selectIvFundHist(IvFundHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivFundHistService.selectIvFundHist(vo);
	}

	/**
	 * 수익증권 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvFundHist.do")
	public String updateIvFundHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvFundHistVO ivFundHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivFundHistVO", ivFundHistVO);
			return "iv/ivFundHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivFundHistVO.setUpdId(loginVO.getUserId());

		ivFundHistService.updateIvFundHist(ivFundHistVO);
		status.setComplete();
		return "forward:/iv/ivFundHistList.do";
	}

	/**
	 * 수익증권 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivFundHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvFundHist.do")
	public String deleteIvFundHist(IvFundHistVO ivFundHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvFundHist : " + ivFundHistVO.getFundNo());
		ivFundHistService.deleteIvFundHist(ivFundHistVO);
		status.setComplete();
		return "forward:/iv/ivFundHistList.do";
	}

}
