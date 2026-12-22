package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StChangeLogReconService;
import kr.co.nurilife.dws.st.service.StChangeLogReconVO;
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
 * @Class Name : StChangeLogReconController.java
 * @Description : 변경분수집 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     임재현         최초생성
 * @ 2019.06.10     조은비         CSR-2019-0352 성능 개선(인덱스 힌트 추가)
 * @ 2022.01.15     윤태식         CSR-2022-0841 검색조건 기본값 변경
 * @ 2024.08.15     장혜린         CSR-2024-0525 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StChangeLogReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StChangeLogReconController.class);

	/** StChangeLogReconService */
	@Resource(name = "stChangeLogReconService")
	private StChangeLogReconService stChangeLogReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 변경분수집 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stChangeLogRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stChangeLogRecon/list.do")
	public String retrieveStChangeLogReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stChangeLogReconService.retrieveStChangeLogReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stChangeLogReconService.retrieveStChangeLogReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stChangeLogRecon/list";
	}

	/**
	 * 변경분수집 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stChangeLogRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogRecon/form.do")
	public String addStChangeLogReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stChangeLogReconVO", new StChangeLogReconVO());
		return "st/stChangeLogRecon/form";
	}

	/**
	 * 변경분수집 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stChangeLogRecon/regist.do", method = RequestMethod.POST)
	public String addStChangeLogRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StChangeLogReconVO stChangeLogReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stChangeLogReconVO", stChangeLogReconVO);
			return "st/stChangeLogRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stChangeLogReconVO.setRegId(loginVO.getUserId());
		stChangeLogReconVO.setUpdId(loginVO.getUserId());

		stChangeLogReconService.registStChangeLogRecon(stChangeLogReconVO);
		status.setComplete();
		return "forward:/st/stChangeLogRecon/list.do";
	}

	/**
	 * 변경분수집 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stChangeLogRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogRecon/detail.do")
	public String updateStChangeLogReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StChangeLogReconVO vo = new StChangeLogReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 stChangeLogReconVO
		model.addAttribute(retrieveStChangeLogRecon(vo, searchVO));
		return "st/stChangeLogRecon/form";
	}

	/**
	 * 변경분수집 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stChangeLogReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public StChangeLogReconVO retrieveStChangeLogRecon(StChangeLogReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stChangeLogReconService.retrieveStChangeLogRecon(vo);
	}

	/**
	 * 변경분수집 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogRecon/modify.do")
	public String updateStChangeLogRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StChangeLogReconVO stChangeLogReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stChangeLogReconVO", stChangeLogReconVO);
			return "st/stChangeLogRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stChangeLogReconVO.setUpdId(loginVO.getUserId());

		stChangeLogReconService.modifyStChangeLogRecon(stChangeLogReconVO);
		status.setComplete();
		return "forward:/st/stChangeLogRecon/list.do";
	}

	/**
	 * 변경분수집 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogRecon/remove.do")
	public String deleteStChangeLogRecon(StChangeLogReconVO stChangeLogReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StChangeLogRecon : " + stChangeLogReconVO.getReconDt());
		stChangeLogReconService.removeStChangeLogRecon(stChangeLogReconVO);
		status.setComplete();
		return "forward:/st/stChangeLogRecon/list.do";
	}

}
