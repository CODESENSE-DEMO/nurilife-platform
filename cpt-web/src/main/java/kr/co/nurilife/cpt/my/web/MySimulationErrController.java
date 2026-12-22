package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MySimulationErrService;
import kr.co.nurilife.cpt.my.service.MySimulationErrVO;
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
 * @Class Name : MySimulationErrController.java
 * @Description : 해약환급금조회 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     강민호         최초생성
 * @ 2021.05.08     강민호         CSR-2021-0028 화면 항목 변경
 * @ 2024.06.10     정수진         CSR-2024-0404 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MySimulationErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationErrController.class);

	/** MySimulationErrService */
	@Resource(name = "mySimulationErrService")
	private MySimulationErrService mySimulationErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해약환급금조회 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/mySimulationErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/mySimulationErr/list.do")
	public String retrieveMySimulationErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mySimulationErrService.retrieveMySimulationErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mySimulationErrService.retrieveMySimulationErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/mySimulationErr/list";
	}

	/**
	 * 해약환급금조회 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/mySimulationErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationErr/form.do")
	public String addMySimulationErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mySimulationErrVO", new MySimulationErrVO());
		return "my/mySimulationErr/form";
	}

	/**
	 * 해약환급금조회 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/mySimulationErr/regist.do", method = RequestMethod.POST)
	public String addMySimulationErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MySimulationErrVO mySimulationErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mySimulationErrVO", mySimulationErrVO);
			return "my/mySimulationErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mySimulationErrVO.setRegId(loginVO.getUserId());
		mySimulationErrVO.setUpdId(loginVO.getUserId());

		mySimulationErrService.registMySimulationErr(mySimulationErrVO);
		status.setComplete();
		return "forward:/my/mySimulationErr/list.do";
	}

	/**
	 * 해약환급금조회 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/mySimulationErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationErr/detail.do")
	public String updateMySimulationErrView(@RequestParam("sel_simulNo") String simulNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MySimulationErrVO vo = new MySimulationErrVO();
		vo.setSimulNo(simulNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 mySimulationErrVO
		model.addAttribute(retrieveMySimulationErr(vo, searchVO));
		return "my/mySimulationErr/form";
	}

	/**
	 * 해약환급금조회 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mySimulationErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public MySimulationErrVO retrieveMySimulationErr(MySimulationErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mySimulationErrService.retrieveMySimulationErr(vo);
	}

	/**
	 * 해약환급금조회 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationErr/modify.do")
	public String updateMySimulationErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MySimulationErrVO mySimulationErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mySimulationErrVO", mySimulationErrVO);
			return "my/mySimulationErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mySimulationErrVO.setUpdId(loginVO.getUserId());

		mySimulationErrService.modifyMySimulationErr(mySimulationErrVO);
		status.setComplete();
		return "forward:/my/mySimulationErr/list.do";
	}

	/**
	 * 해약환급금조회 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationErr/remove.do")
	public String deleteMySimulationErr(MySimulationErrVO mySimulationErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MySimulationErr : " + mySimulationErrVO.getSimulNo());
		mySimulationErrService.removeMySimulationErr(mySimulationErrVO);
		status.setComplete();
		return "forward:/my/mySimulationErr/list.do";
	}

}
