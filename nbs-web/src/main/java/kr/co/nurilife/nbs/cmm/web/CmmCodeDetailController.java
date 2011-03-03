package kr.co.nurilife.nbs.cmm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cmm.service.CmmCodeDetailService;
import kr.co.nurilife.nbs.cmm.service.CmmCodeDetailVO;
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
 * @Class Name : CmmCodeDetailController.java
 * @Description : 공통상세코드 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     최동욱         최초생성
 * @ 2014.10.15     정수진         CSR-2014-0312 운영 오류 수정
 * @ 2019.09.12     신미경         CSR-2019-0564 개인정보 마스킹 적용
 * @ 2019.09.19     권혁진         CSR-2019-0756 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmmCodeDetailController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmmCodeDetailController.class);

	/** CmmCodeDetailService */
	@Resource(name = "cmmCodeDetailService")
	private CmmCodeDetailService cmmCodeDetailService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 공통상세코드 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cmm/cmmCodeDetailList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cmm/cmmCodeDetailList.do")
	public String selectCmmCodeDetailList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmmCodeDetailService.selectCmmCodeDetailList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmmCodeDetailService.selectCmmCodeDetailListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cmm/cmmCodeDetailList";
	}

	/**
	 * 공통상세코드 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cmm/cmmCodeDetailRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cmm/addCmmCodeDetailView.do", method = RequestMethod.GET)
	public String addCmmCodeDetailView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmmCodeDetailVO", new CmmCodeDetailVO());
		return "cmm/cmmCodeDetailRegister";
	}

	/**
	 * 공통상세코드을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cmm/cmmCodeDetailList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cmm/addCmmCodeDetail.do", method = RequestMethod.POST)
	public String addCmmCodeDetail(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmmCodeDetailVO cmmCodeDetailVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmmCodeDetailVO", cmmCodeDetailVO);
			return "cmm/cmmCodeDetailRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmmCodeDetailVO.setRegId(loginVO.getUserId());
		cmmCodeDetailVO.setUpdId(loginVO.getUserId());

		cmmCodeDetailService.insertCmmCodeDetail(cmmCodeDetailVO);
		status.setComplete();
		return "forward:/cmm/cmmCodeDetailList.do";
	}

	/**
	 * 공통상세코드 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cmm/cmmCodeDetailRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cmm/updateCmmCodeDetailView.do")
	public String updateCmmCodeDetailView(@RequestParam("sel_codeId") String codeId, @RequestParam("sel_code") String code, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmmCodeDetailVO vo = new CmmCodeDetailVO();
		vo.setCodeId(codeId);
		vo.setCode(code);
		// 변수명은 CoC 에 따라 cmmCodeDetailVO
		model.addAttribute(selectCmmCodeDetail(vo, searchVO));
		return "cmm/cmmCodeDetailRegister";
	}

	/**
	 * 공통상세코드을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmmCodeDetailVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmmCodeDetailVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmmCodeDetailVO selectCmmCodeDetail(CmmCodeDetailVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmmCodeDetailService.selectCmmCodeDetail(vo);
	}

	/**
	 * 공통상세코드을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cmm/cmmCodeDetailList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cmm/updateCmmCodeDetail.do")
	public String updateCmmCodeDetail(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmmCodeDetailVO cmmCodeDetailVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmmCodeDetailVO", cmmCodeDetailVO);
			return "cmm/cmmCodeDetailRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmmCodeDetailVO.setUpdId(loginVO.getUserId());

		cmmCodeDetailService.updateCmmCodeDetail(cmmCodeDetailVO);
		status.setComplete();
		return "forward:/cmm/cmmCodeDetailList.do";
	}

	/**
	 * 공통상세코드을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cmm/cmmCodeDetailList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cmm/deleteCmmCodeDetail.do")
	public String deleteCmmCodeDetail(CmmCodeDetailVO cmmCodeDetailVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmmCodeDetail : " + cmmCodeDetailVO.getCodeId());
		cmmCodeDetailService.deleteCmmCodeDetail(cmmCodeDetailVO);
		status.setComplete();
		return "forward:/cmm/cmmCodeDetailList.do";
	}

}
