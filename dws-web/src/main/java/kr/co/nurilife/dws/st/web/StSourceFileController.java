package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StSourceFileService;
import kr.co.nurilife.dws.st.service.StSourceFileVO;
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
 * @Class Name : StSourceFileController.java
 * @Description : 원천파일 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     김성훈         최초생성
 * @ 2024.05.06     한승우         CSR-2024-0397 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StSourceFileController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileController.class);

	/** StSourceFileService */
	@Resource(name = "stSourceFileService")
	private StSourceFileService stSourceFileService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 원천파일 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stSourceFile/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stSourceFile/list.do")
	public String retrieveStSourceFileList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stSourceFileService.retrieveStSourceFileList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stSourceFileService.retrieveStSourceFileListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stSourceFile/list";
	}

	/**
	 * 원천파일 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stSourceFile/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFile/form.do")
	public String addStSourceFileView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stSourceFileVO", new StSourceFileVO());
		return "st/stSourceFile/form";
	}

	/**
	 * 원천파일을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFile/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stSourceFile/regist.do", method = RequestMethod.POST)
	public String addStSourceFile(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StSourceFileVO stSourceFileVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stSourceFileVO", stSourceFileVO);
			return "st/stSourceFile/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stSourceFileVO.setRegId(loginVO.getUserId());
		stSourceFileVO.setUpdId(loginVO.getUserId());

		stSourceFileService.registStSourceFile(stSourceFileVO);
		status.setComplete();
		return "forward:/st/stSourceFile/list.do";
	}

	/**
	 * 원천파일 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stSourceFile/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFile/detail.do")
	public String updateStSourceFileView(@RequestParam("sel_srcFileNo") String srcFileNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StSourceFileVO vo = new StSourceFileVO();
		vo.setSrcFileNo(srcFileNo);
		// 변수명은 CoC 에 따라 stSourceFileVO
		model.addAttribute(retrieveStSourceFile(vo, searchVO));
		return "st/stSourceFile/form";
	}

	/**
	 * 원천파일을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stSourceFileVO") - 조회한 정보
	 * @exception Exception
	 */
	public StSourceFileVO retrieveStSourceFile(StSourceFileVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stSourceFileService.retrieveStSourceFile(vo);
	}

	/**
	 * 원천파일을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFile/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFile/modify.do")
	public String updateStSourceFile(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StSourceFileVO stSourceFileVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stSourceFileVO", stSourceFileVO);
			return "st/stSourceFile/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stSourceFileVO.setUpdId(loginVO.getUserId());

		stSourceFileService.modifyStSourceFile(stSourceFileVO);
		status.setComplete();
		return "forward:/st/stSourceFile/list.do";
	}

	/**
	 * 원천파일을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFile/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFile/remove.do")
	public String deleteStSourceFile(StSourceFileVO stSourceFileVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StSourceFile : " + stSourceFileVO.getSrcFileNo());
		stSourceFileService.removeStSourceFile(stSourceFileVO);
		status.setComplete();
		return "forward:/st/stSourceFile/list.do";
	}

}
