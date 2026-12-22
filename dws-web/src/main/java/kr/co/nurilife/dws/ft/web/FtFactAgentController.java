package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactAgentService;
import kr.co.nurilife.dws.ft.service.FtFactAgentVO;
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
 * @Class Name : FtFactAgentController.java
 * @Description : 설계사실적팩트 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     윤태식         최초생성
 * @ 2021.03.24     정수진         CSR-2021-0848 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactAgentController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactAgentController.class);

	/** FtFactAgentService */
	@Resource(name = "ftFactAgentService")
	private FtFactAgentService ftFactAgentService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 설계사실적팩트 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactAgent/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactAgent/list.do")
	public String retrieveFtFactAgentList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactAgentService.retrieveFtFactAgentList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactAgentService.retrieveFtFactAgentListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactAgent/list";
	}

	/**
	 * 설계사실적팩트 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactAgent/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgent/form.do")
	public String addFtFactAgentView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactAgentVO", new FtFactAgentVO());
		return "ft/ftFactAgent/form";
	}

	/**
	 * 설계사실적팩트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgent/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactAgent/regist.do", method = RequestMethod.POST)
	public String addFtFactAgent(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactAgentVO ftFactAgentVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactAgentVO", ftFactAgentVO);
			return "ft/ftFactAgent/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactAgentVO.setRegId(loginVO.getUserId());
		ftFactAgentVO.setUpdId(loginVO.getUserId());

		ftFactAgentService.registFtFactAgent(ftFactAgentVO);
		status.setComplete();
		return "forward:/ft/ftFactAgent/list.do";
	}

	/**
	 * 설계사실적팩트 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactAgent/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgent/detail.do")
	public String updateFtFactAgentView(@RequestParam("sel_factAgentNo") String factAgentNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactAgentVO vo = new FtFactAgentVO();
		vo.setFactAgentNo(factAgentNo);
		// 변수명은 CoC 에 따라 ftFactAgentVO
		model.addAttribute(retrieveFtFactAgent(vo, searchVO));
		return "ft/ftFactAgent/form";
	}

	/**
	 * 설계사실적팩트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactAgentVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactAgentVO retrieveFtFactAgent(FtFactAgentVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactAgentService.retrieveFtFactAgent(vo);
	}

	/**
	 * 설계사실적팩트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgent/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgent/modify.do")
	public String updateFtFactAgent(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactAgentVO ftFactAgentVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactAgentVO", ftFactAgentVO);
			return "ft/ftFactAgent/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactAgentVO.setUpdId(loginVO.getUserId());

		ftFactAgentService.modifyFtFactAgent(ftFactAgentVO);
		status.setComplete();
		return "forward:/ft/ftFactAgent/list.do";
	}

	/**
	 * 설계사실적팩트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgent/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgent/remove.do")
	public String deleteFtFactAgent(FtFactAgentVO ftFactAgentVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactAgent : " + ftFactAgentVO.getFactAgentNo());
		ftFactAgentService.removeFtFactAgent(ftFactAgentVO);
		status.setComplete();
		return "forward:/ft/ftFactAgent/list.do";
	}

}
