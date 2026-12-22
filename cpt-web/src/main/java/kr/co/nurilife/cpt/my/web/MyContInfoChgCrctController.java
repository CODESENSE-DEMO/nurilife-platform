package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyContInfoChgCrctService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgCrctVO;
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
 * @Class Name : MyContInfoChgCrctController.java
 * @Description : 계약정보변경 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     황보람         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyContInfoChgCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgCrctController.class);

	/** MyContInfoChgCrctService */
	@Resource(name = "myContInfoChgCrctService")
	private MyContInfoChgCrctService myContInfoChgCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약정보변경 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/myContInfoChgCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myContInfoChgCrct/list.do")
	public String retrieveMyContInfoChgCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = myContInfoChgCrctService.retrieveMyContInfoChgCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = myContInfoChgCrctService.retrieveMyContInfoChgCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/myContInfoChgCrct/list";
	}

	/**
	 * 계약정보변경 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myContInfoChgCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgCrct/form.do")
	public String addMyContInfoChgCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("myContInfoChgCrctVO", new MyContInfoChgCrctVO());
		return "my/myContInfoChgCrct/form";
	}

	/**
	 * 계약정보변경 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myContInfoChgCrct/regist.do", method = RequestMethod.POST)
	public String addMyContInfoChgCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyContInfoChgCrctVO myContInfoChgCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myContInfoChgCrctVO", myContInfoChgCrctVO);
			return "my/myContInfoChgCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myContInfoChgCrctVO.setRegId(loginVO.getUserId());
		myContInfoChgCrctVO.setUpdId(loginVO.getUserId());

		myContInfoChgCrctService.registMyContInfoChgCrct(myContInfoChgCrctVO);
		status.setComplete();
		return "forward:/my/myContInfoChgCrct/list.do";
	}

	/**
	 * 계약정보변경 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myContInfoChgCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgCrct/detail.do")
	public String updateMyContInfoChgCrctView(@RequestParam("sel_chgReqNo") String chgReqNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MyContInfoChgCrctVO vo = new MyContInfoChgCrctVO();
		vo.setChgReqNo(chgReqNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 myContInfoChgCrctVO
		model.addAttribute(retrieveMyContInfoChgCrct(vo, searchVO));
		return "my/myContInfoChgCrct/form";
	}

	/**
	 * 계약정보변경 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("myContInfoChgCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public MyContInfoChgCrctVO retrieveMyContInfoChgCrct(MyContInfoChgCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return myContInfoChgCrctService.retrieveMyContInfoChgCrct(vo);
	}

	/**
	 * 계약정보변경 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgCrct/modify.do")
	public String updateMyContInfoChgCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyContInfoChgCrctVO myContInfoChgCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myContInfoChgCrctVO", myContInfoChgCrctVO);
			return "my/myContInfoChgCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myContInfoChgCrctVO.setUpdId(loginVO.getUserId());

		myContInfoChgCrctService.modifyMyContInfoChgCrct(myContInfoChgCrctVO);
		status.setComplete();
		return "forward:/my/myContInfoChgCrct/list.do";
	}

	/**
	 * 계약정보변경 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgCrct/remove.do")
	public String deleteMyContInfoChgCrct(MyContInfoChgCrctVO myContInfoChgCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MyContInfoChgCrct : " + myContInfoChgCrctVO.getChgReqNo());
		myContInfoChgCrctService.removeMyContInfoChgCrct(myContInfoChgCrctVO);
		status.setComplete();
		return "forward:/my/myContInfoChgCrct/list.do";
	}

}
