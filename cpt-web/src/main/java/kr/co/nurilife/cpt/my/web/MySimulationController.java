package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MySimulationService;
import kr.co.nurilife.cpt.my.service.MySimulationVO;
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
 * @Class Name : MySimulationController.java
 * @Description : 해약환급금조회 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     최동욱         최초생성
 * @ 2021.06.17     임재현         CSR-2021-0620 금감원 지적사항 반영
 * @ 2021.08.04     조은비         CSR-2021-0132 성능 개선(인덱스 힌트 추가)
 * @ 2024.03.24     이정민         CSR-2024-0850 금감원 지적사항 반영
 * @ 2024.11.18     한승우         CSR-2024-0486 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MySimulationController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationController.class);

	/** MySimulationService */
	@Resource(name = "mySimulationService")
	private MySimulationService mySimulationService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해약환급금조회 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/mySimulation/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/mySimulation/list.do")
	public String retrieveMySimulationList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mySimulationService.retrieveMySimulationList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mySimulationService.retrieveMySimulationListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/mySimulation/list";
	}

	/**
	 * 해약환급금조회 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/mySimulation/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulation/form.do")
	public String addMySimulationView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mySimulationVO", new MySimulationVO());
		return "my/mySimulation/form";
	}

	/**
	 * 해약환급금조회을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulation/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/mySimulation/regist.do", method = RequestMethod.POST)
	public String addMySimulation(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MySimulationVO mySimulationVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mySimulationVO", mySimulationVO);
			return "my/mySimulation/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mySimulationVO.setRegId(loginVO.getUserId());
		mySimulationVO.setUpdId(loginVO.getUserId());

		mySimulationService.registMySimulation(mySimulationVO);
		status.setComplete();
		return "forward:/my/mySimulation/list.do";
	}

	/**
	 * 해약환급금조회 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/mySimulation/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulation/detail.do")
	public String updateMySimulationView(@RequestParam("sel_simulNo") String simulNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MySimulationVO vo = new MySimulationVO();
		vo.setSimulNo(simulNo);
		// 변수명은 CoC 에 따라 mySimulationVO
		model.addAttribute(retrieveMySimulation(vo, searchVO));
		return "my/mySimulation/form";
	}

	/**
	 * 해약환급금조회을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mySimulationVO") - 조회한 정보
	 * @exception Exception
	 */
	public MySimulationVO retrieveMySimulation(MySimulationVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mySimulationService.retrieveMySimulation(vo);
	}

	/**
	 * 해약환급금조회을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulation/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulation/modify.do")
	public String updateMySimulation(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MySimulationVO mySimulationVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mySimulationVO", mySimulationVO);
			return "my/mySimulation/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mySimulationVO.setUpdId(loginVO.getUserId());

		mySimulationService.modifyMySimulation(mySimulationVO);
		status.setComplete();
		return "forward:/my/mySimulation/list.do";
	}

	/**
	 * 해약환급금조회을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulation/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulation/remove.do")
	public String deleteMySimulation(MySimulationVO mySimulationVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MySimulation : " + mySimulationVO.getSimulNo());
		mySimulationService.removeMySimulation(mySimulationVO);
		status.setComplete();
		return "forward:/my/mySimulation/list.do";
	}

}
