package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyContInfoChgNotiService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgNotiVO;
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
 * @Class Name : MyContInfoChgNotiController.java
 * @Description : 계약정보변경 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     강민호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyContInfoChgNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgNotiController.class);

	/** MyContInfoChgNotiService */
	@Resource(name = "myContInfoChgNotiService")
	private MyContInfoChgNotiService myContInfoChgNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약정보변경 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/myContInfoChgNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myContInfoChgNoti/list.do")
	public String retrieveMyContInfoChgNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = myContInfoChgNotiService.retrieveMyContInfoChgNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = myContInfoChgNotiService.retrieveMyContInfoChgNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/myContInfoChgNoti/list";
	}

	/**
	 * 계약정보변경 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myContInfoChgNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgNoti/form.do")
	public String addMyContInfoChgNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("myContInfoChgNotiVO", new MyContInfoChgNotiVO());
		return "my/myContInfoChgNoti/form";
	}

	/**
	 * 계약정보변경 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myContInfoChgNoti/regist.do", method = RequestMethod.POST)
	public String addMyContInfoChgNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyContInfoChgNotiVO myContInfoChgNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myContInfoChgNotiVO", myContInfoChgNotiVO);
			return "my/myContInfoChgNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myContInfoChgNotiVO.setRegId(loginVO.getUserId());
		myContInfoChgNotiVO.setUpdId(loginVO.getUserId());

		myContInfoChgNotiService.registMyContInfoChgNoti(myContInfoChgNotiVO);
		status.setComplete();
		return "forward:/my/myContInfoChgNoti/list.do";
	}

	/**
	 * 계약정보변경 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myContInfoChgNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgNoti/detail.do")
	public String updateMyContInfoChgNotiView(@RequestParam("sel_chgReqNo") String chgReqNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MyContInfoChgNotiVO vo = new MyContInfoChgNotiVO();
		vo.setChgReqNo(chgReqNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 myContInfoChgNotiVO
		model.addAttribute(retrieveMyContInfoChgNoti(vo, searchVO));
		return "my/myContInfoChgNoti/form";
	}

	/**
	 * 계약정보변경 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("myContInfoChgNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public MyContInfoChgNotiVO retrieveMyContInfoChgNoti(MyContInfoChgNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return myContInfoChgNotiService.retrieveMyContInfoChgNoti(vo);
	}

	/**
	 * 계약정보변경 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgNoti/modify.do")
	public String updateMyContInfoChgNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyContInfoChgNotiVO myContInfoChgNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myContInfoChgNotiVO", myContInfoChgNotiVO);
			return "my/myContInfoChgNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myContInfoChgNotiVO.setUpdId(loginVO.getUserId());

		myContInfoChgNotiService.modifyMyContInfoChgNoti(myContInfoChgNotiVO);
		status.setComplete();
		return "forward:/my/myContInfoChgNoti/list.do";
	}

	/**
	 * 계약정보변경 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgNoti/remove.do")
	public String deleteMyContInfoChgNoti(MyContInfoChgNotiVO myContInfoChgNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MyContInfoChgNoti : " + myContInfoChgNotiVO.getChgReqNo());
		myContInfoChgNotiService.removeMyContInfoChgNoti(myContInfoChgNotiVO);
		status.setComplete();
		return "forward:/my/myContInfoChgNoti/list.do";
	}

}
