package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactAgentHistService;
import kr.co.nurilife.dws.ft.service.FtFactAgentHistVO;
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
 * @Class Name : FtFactAgentHistController.java
 * @Description : 설계사실적팩트 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     장혜린         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactAgentHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactAgentHistController.class);

	/** FtFactAgentHistService */
	@Resource(name = "ftFactAgentHistService")
	private FtFactAgentHistService ftFactAgentHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 설계사실적팩트 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactAgentHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactAgentHist/list.do")
	public String retrieveFtFactAgentHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactAgentHistService.retrieveFtFactAgentHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactAgentHistService.retrieveFtFactAgentHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactAgentHist/list";
	}

	/**
	 * 설계사실적팩트 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactAgentHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentHist/form.do")
	public String addFtFactAgentHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactAgentHistVO", new FtFactAgentHistVO());
		return "ft/ftFactAgentHist/form";
	}

	/**
	 * 설계사실적팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactAgentHist/regist.do", method = RequestMethod.POST)
	public String addFtFactAgentHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactAgentHistVO ftFactAgentHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactAgentHistVO", ftFactAgentHistVO);
			return "ft/ftFactAgentHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactAgentHistVO.setRegId(loginVO.getUserId());
		ftFactAgentHistVO.setUpdId(loginVO.getUserId());

		ftFactAgentHistService.registFtFactAgentHist(ftFactAgentHistVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentHist/list.do";
	}

	/**
	 * 설계사실적팩트 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactAgentHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentHist/detail.do")
	public String updateFtFactAgentHistView(@RequestParam("sel_factAgentNo") String factAgentNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactAgentHistVO vo = new FtFactAgentHistVO();
		vo.setFactAgentNo(factAgentNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ftFactAgentHistVO
		model.addAttribute(retrieveFtFactAgentHist(vo, searchVO));
		return "ft/ftFactAgentHist/form";
	}

	/**
	 * 설계사실적팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactAgentHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactAgentHistVO retrieveFtFactAgentHist(FtFactAgentHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactAgentHistService.retrieveFtFactAgentHist(vo);
	}

	/**
	 * 설계사실적팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentHist/modify.do")
	public String updateFtFactAgentHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactAgentHistVO ftFactAgentHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactAgentHistVO", ftFactAgentHistVO);
			return "ft/ftFactAgentHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactAgentHistVO.setUpdId(loginVO.getUserId());

		ftFactAgentHistService.modifyFtFactAgentHist(ftFactAgentHistVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentHist/list.do";
	}

	/**
	 * 설계사실적팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactAgentHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactAgentHist/remove.do")
	public String deleteFtFactAgentHist(FtFactAgentHistVO ftFactAgentHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactAgentHist : " + ftFactAgentHistVO.getFactAgentNo());
		ftFactAgentHistService.removeFtFactAgentHist(ftFactAgentHistVO);
		status.setComplete();
		return "forward:/ft/ftFactAgentHist/list.do";
	}

}
