package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MySimulationHistService;
import kr.co.nurilife.cpt.my.service.MySimulationHistVO;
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
 * @Class Name : MySimulationHistController.java
 * @Description : 해약환급금조회 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     이정민         최초생성
 * @ 2019.05.19     최동욱         CSR-2019-0253 정렬순서 변경
 * @ 2021.02.18     오지은         CSR-2021-0620 조회조건 추가
 * @ 2024.11.18     신미경         CSR-2024-0537 페이징 오류 수정
 * @ 2024.11.23     권혁진         CSR-2024-0648 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MySimulationHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationHistController.class);

	/** MySimulationHistService */
	@Resource(name = "mySimulationHistService")
	private MySimulationHistService mySimulationHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해약환급금조회 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/mySimulationHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/mySimulationHist/list.do")
	public String retrieveMySimulationHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mySimulationHistService.retrieveMySimulationHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mySimulationHistService.retrieveMySimulationHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/mySimulationHist/list";
	}

	/**
	 * 해약환급금조회 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/mySimulationHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationHist/form.do")
	public String addMySimulationHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mySimulationHistVO", new MySimulationHistVO());
		return "my/mySimulationHist/form";
	}

	/**
	 * 해약환급금조회 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/mySimulationHist/regist.do", method = RequestMethod.POST)
	public String addMySimulationHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MySimulationHistVO mySimulationHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mySimulationHistVO", mySimulationHistVO);
			return "my/mySimulationHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mySimulationHistVO.setRegId(loginVO.getUserId());
		mySimulationHistVO.setUpdId(loginVO.getUserId());

		mySimulationHistService.registMySimulationHist(mySimulationHistVO);
		status.setComplete();
		return "forward:/my/mySimulationHist/list.do";
	}

	/**
	 * 해약환급금조회 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/mySimulationHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationHist/detail.do")
	public String updateMySimulationHistView(@RequestParam("sel_simulNo") String simulNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MySimulationHistVO vo = new MySimulationHistVO();
		vo.setSimulNo(simulNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 mySimulationHistVO
		model.addAttribute(retrieveMySimulationHist(vo, searchVO));
		return "my/mySimulationHist/form";
	}

	/**
	 * 해약환급금조회 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mySimulationHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public MySimulationHistVO retrieveMySimulationHist(MySimulationHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mySimulationHistService.retrieveMySimulationHist(vo);
	}

	/**
	 * 해약환급금조회 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationHist/modify.do")
	public String updateMySimulationHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MySimulationHistVO mySimulationHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mySimulationHistVO", mySimulationHistVO);
			return "my/mySimulationHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mySimulationHistVO.setUpdId(loginVO.getUserId());

		mySimulationHistService.modifyMySimulationHist(mySimulationHistVO);
		status.setComplete();
		return "forward:/my/mySimulationHist/list.do";
	}

	/**
	 * 해약환급금조회 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationHist/remove.do")
	public String deleteMySimulationHist(MySimulationHistVO mySimulationHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MySimulationHist : " + mySimulationHistVO.getSimulNo());
		mySimulationHistService.removeMySimulationHist(mySimulationHistVO);
		status.setComplete();
		return "forward:/my/mySimulationHist/list.do";
	}

}
