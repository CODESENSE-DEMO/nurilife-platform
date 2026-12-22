package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyContInfoChgService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgVO;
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
 * @Class Name : MyContInfoChgController.java
 * @Description : 계약정보변경 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     정수진         최초생성
 * @ 2019.09.08     김성훈         CSR-2019-0260 예외처리 보완
 * @ 2021.05.08     강민호         CSR-2021-0043 화면 항목 변경
 * @ 2024.01.20     김성훈         CSR-2024-0239 정렬순서 변경
 * @ 2024.08.26     한승우         CSR-2024-0838 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyContInfoChgController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgController.class);

	/** MyContInfoChgService */
	@Resource(name = "myContInfoChgService")
	private MyContInfoChgService myContInfoChgService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약정보변경 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/myContInfoChg/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myContInfoChg/list.do")
	public String retrieveMyContInfoChgList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = myContInfoChgService.retrieveMyContInfoChgList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = myContInfoChgService.retrieveMyContInfoChgListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/myContInfoChg/list";
	}

	/**
	 * 계약정보변경 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myContInfoChg/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChg/form.do")
	public String addMyContInfoChgView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("myContInfoChgVO", new MyContInfoChgVO());
		return "my/myContInfoChg/form";
	}

	/**
	 * 계약정보변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myContInfoChg/regist.do", method = RequestMethod.POST)
	public String addMyContInfoChg(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyContInfoChgVO myContInfoChgVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myContInfoChgVO", myContInfoChgVO);
			return "my/myContInfoChg/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myContInfoChgVO.setRegId(loginVO.getUserId());
		myContInfoChgVO.setUpdId(loginVO.getUserId());

		myContInfoChgService.registMyContInfoChg(myContInfoChgVO);
		status.setComplete();
		return "forward:/my/myContInfoChg/list.do";
	}

	/**
	 * 계약정보변경 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myContInfoChg/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChg/detail.do")
	public String updateMyContInfoChgView(@RequestParam("sel_chgReqNo") String chgReqNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MyContInfoChgVO vo = new MyContInfoChgVO();
		vo.setChgReqNo(chgReqNo);
		// 변수명은 CoC 에 따라 myContInfoChgVO
		model.addAttribute(retrieveMyContInfoChg(vo, searchVO));
		return "my/myContInfoChg/form";
	}

	/**
	 * 계약정보변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("myContInfoChgVO") - 조회한 정보
	 * @exception Exception
	 */
	public MyContInfoChgVO retrieveMyContInfoChg(MyContInfoChgVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return myContInfoChgService.retrieveMyContInfoChg(vo);
	}

	/**
	 * 계약정보변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChg/modify.do")
	public String updateMyContInfoChg(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyContInfoChgVO myContInfoChgVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myContInfoChgVO", myContInfoChgVO);
			return "my/myContInfoChg/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myContInfoChgVO.setUpdId(loginVO.getUserId());

		myContInfoChgService.modifyMyContInfoChg(myContInfoChgVO);
		status.setComplete();
		return "forward:/my/myContInfoChg/list.do";
	}

	/**
	 * 계약정보변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChg/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChg/remove.do")
	public String deleteMyContInfoChg(MyContInfoChgVO myContInfoChgVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MyContInfoChg : " + myContInfoChgVO.getChgReqNo());
		myContInfoChgService.removeMyContInfoChg(myContInfoChgVO);
		status.setComplete();
		return "forward:/my/myContInfoChg/list.do";
	}

}
