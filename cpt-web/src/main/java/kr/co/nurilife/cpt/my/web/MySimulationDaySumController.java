package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MySimulationDaySumService;
import kr.co.nurilife.cpt.my.service.MySimulationDaySumVO;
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
 * @Class Name : MySimulationDaySumController.java
 * @Description : 해약환급금조회 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     황보람         최초생성
 * @ 2019.12.24     한승우         CSR-2019-0886 정렬순서 변경
 * @ 2024.01.11     강민호         CSR-2024-0504 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MySimulationDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationDaySumController.class);

	/** MySimulationDaySumService */
	@Resource(name = "mySimulationDaySumService")
	private MySimulationDaySumService mySimulationDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해약환급금조회 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/mySimulationDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/mySimulationDaySum/list.do")
	public String retrieveMySimulationDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mySimulationDaySumService.retrieveMySimulationDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mySimulationDaySumService.retrieveMySimulationDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/mySimulationDaySum/list";
	}

	/**
	 * 해약환급금조회 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/mySimulationDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationDaySum/form.do")
	public String addMySimulationDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mySimulationDaySumVO", new MySimulationDaySumVO());
		return "my/mySimulationDaySum/form";
	}

	/**
	 * 해약환급금조회 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/mySimulationDaySum/regist.do", method = RequestMethod.POST)
	public String addMySimulationDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MySimulationDaySumVO mySimulationDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mySimulationDaySumVO", mySimulationDaySumVO);
			return "my/mySimulationDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mySimulationDaySumVO.setRegId(loginVO.getUserId());
		mySimulationDaySumVO.setUpdId(loginVO.getUserId());

		mySimulationDaySumService.registMySimulationDaySum(mySimulationDaySumVO);
		status.setComplete();
		return "forward:/my/mySimulationDaySum/list.do";
	}

	/**
	 * 해약환급금조회 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/mySimulationDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationDaySum/detail.do")
	public String updateMySimulationDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MySimulationDaySumVO vo = new MySimulationDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 mySimulationDaySumVO
		model.addAttribute(retrieveMySimulationDaySum(vo, searchVO));
		return "my/mySimulationDaySum/form";
	}

	/**
	 * 해약환급금조회 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mySimulationDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public MySimulationDaySumVO retrieveMySimulationDaySum(MySimulationDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mySimulationDaySumService.retrieveMySimulationDaySum(vo);
	}

	/**
	 * 해약환급금조회 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationDaySum/modify.do")
	public String updateMySimulationDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MySimulationDaySumVO mySimulationDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mySimulationDaySumVO", mySimulationDaySumVO);
			return "my/mySimulationDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mySimulationDaySumVO.setUpdId(loginVO.getUserId());

		mySimulationDaySumService.modifyMySimulationDaySum(mySimulationDaySumVO);
		status.setComplete();
		return "forward:/my/mySimulationDaySum/list.do";
	}

	/**
	 * 해약환급금조회 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationDaySum/remove.do")
	public String deleteMySimulationDaySum(MySimulationDaySumVO mySimulationDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MySimulationDaySum : " + mySimulationDaySumVO.getSumDt());
		mySimulationDaySumService.removeMySimulationDaySum(mySimulationDaySumVO);
		status.setComplete();
		return "forward:/my/mySimulationDaySum/list.do";
	}

}
