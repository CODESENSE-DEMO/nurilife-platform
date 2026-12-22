package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StChangeLogHistService;
import kr.co.nurilife.dws.st.service.StChangeLogHistVO;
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
 * @Class Name : StChangeLogHistController.java
 * @Description : 변경분수집 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     신미경         최초생성
 * @ 2019.08.15     강민호         CSR-2019-0002 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StChangeLogHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StChangeLogHistController.class);

	/** StChangeLogHistService */
	@Resource(name = "stChangeLogHistService")
	private StChangeLogHistService stChangeLogHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 변경분수집 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stChangeLogHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stChangeLogHist/list.do")
	public String retrieveStChangeLogHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stChangeLogHistService.retrieveStChangeLogHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stChangeLogHistService.retrieveStChangeLogHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stChangeLogHist/list";
	}

	/**
	 * 변경분수집 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stChangeLogHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogHist/form.do")
	public String addStChangeLogHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stChangeLogHistVO", new StChangeLogHistVO());
		return "st/stChangeLogHist/form";
	}

	/**
	 * 변경분수집 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stChangeLogHist/regist.do", method = RequestMethod.POST)
	public String addStChangeLogHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StChangeLogHistVO stChangeLogHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stChangeLogHistVO", stChangeLogHistVO);
			return "st/stChangeLogHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stChangeLogHistVO.setRegId(loginVO.getUserId());
		stChangeLogHistVO.setUpdId(loginVO.getUserId());

		stChangeLogHistService.registStChangeLogHist(stChangeLogHistVO);
		status.setComplete();
		return "forward:/st/stChangeLogHist/list.do";
	}

	/**
	 * 변경분수집 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stChangeLogHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogHist/detail.do")
	public String updateStChangeLogHistView(@RequestParam("sel_changeLogNo") String changeLogNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StChangeLogHistVO vo = new StChangeLogHistVO();
		vo.setChangeLogNo(changeLogNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 stChangeLogHistVO
		model.addAttribute(retrieveStChangeLogHist(vo, searchVO));
		return "st/stChangeLogHist/form";
	}

	/**
	 * 변경분수집 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stChangeLogHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public StChangeLogHistVO retrieveStChangeLogHist(StChangeLogHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stChangeLogHistService.retrieveStChangeLogHist(vo);
	}

	/**
	 * 변경분수집 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogHist/modify.do")
	public String updateStChangeLogHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StChangeLogHistVO stChangeLogHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stChangeLogHistVO", stChangeLogHistVO);
			return "st/stChangeLogHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stChangeLogHistVO.setUpdId(loginVO.getUserId());

		stChangeLogHistService.modifyStChangeLogHist(stChangeLogHistVO);
		status.setComplete();
		return "forward:/st/stChangeLogHist/list.do";
	}

	/**
	 * 변경분수집 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stChangeLogHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stChangeLogHist/remove.do")
	public String deleteStChangeLogHist(StChangeLogHistVO stChangeLogHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StChangeLogHist : " + stChangeLogHistVO.getChangeLogNo());
		stChangeLogHistService.removeStChangeLogHist(stChangeLogHistVO);
		status.setComplete();
		return "forward:/st/stChangeLogHist/list.do";
	}

}
