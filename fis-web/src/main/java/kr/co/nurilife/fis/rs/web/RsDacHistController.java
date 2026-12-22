package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsDacHistService;
import kr.co.nurilife.fis.rs.service.RsDacHistVO;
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
 * @Class Name : RsDacHistController.java
 * @Description : 이연신계약비 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     권혁진         최초생성
 * @ 2015.02.11     권혁진         CSR-2015-0844 페이징 오류 수정
 * @ 2019.03.05     박지영         CSR-2019-0765 성능 개선(인덱스 힌트 추가)
 * @ 2020.10.03     최동욱         CSR-2020-0743 검색조건 기본값 변경
 * @ 2020.10.09     윤태식         CSR-2020-0680 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsDacHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacHistController.class);

	/** RsDacHistService */
	@Resource(name = "rsDacHistService")
	private RsDacHistService rsDacHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이연신계약비 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsDacHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsDacHistList.do")
	public String selectRsDacHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsDacHistService.selectRsDacHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsDacHistService.selectRsDacHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsDacHistList";
	}

	/**
	 * 이연신계약비 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsDacHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsDacHistView.do")
	public String addRsDacHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsDacHistVO", new RsDacHistVO());
		return "rs/rsDacHistRegister";
	}

	/**
	 * 이연신계약비 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsDacHist.do", method = RequestMethod.POST)
	public String addRsDacHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsDacHistVO rsDacHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsDacHistVO", rsDacHistVO);
			return "rs/rsDacHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsDacHistVO.setRegId(loginVO.getUserId());
		rsDacHistVO.setUpdId(loginVO.getUserId());

		rsDacHistService.insertRsDacHist(rsDacHistVO);
		status.setComplete();
		return "forward:/rs/rsDacHistList.do";
	}

	/**
	 * 이연신계약비 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsDacHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsDacHistView.do")
	public String updateRsDacHistView(@RequestParam("sel_dacNo") String dacNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsDacHistVO vo = new RsDacHistVO();
		vo.setDacNo(dacNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rsDacHistVO
		model.addAttribute(selectRsDacHist(vo, searchVO));
		return "rs/rsDacHistRegister";
	}

	/**
	 * 이연신계약비 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsDacHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsDacHistVO selectRsDacHist(RsDacHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsDacHistService.selectRsDacHist(vo);
	}

	/**
	 * 이연신계약비 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsDacHist.do")
	public String updateRsDacHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsDacHistVO rsDacHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsDacHistVO", rsDacHistVO);
			return "rs/rsDacHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsDacHistVO.setUpdId(loginVO.getUserId());

		rsDacHistService.updateRsDacHist(rsDacHistVO);
		status.setComplete();
		return "forward:/rs/rsDacHistList.do";
	}

	/**
	 * 이연신계약비 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsDacHist.do")
	public String deleteRsDacHist(RsDacHistVO rsDacHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsDacHist : " + rsDacHistVO.getDacNo());
		rsDacHistService.deleteRsDacHist(rsDacHistVO);
		status.setComplete();
		return "forward:/rs/rsDacHistList.do";
	}

}
