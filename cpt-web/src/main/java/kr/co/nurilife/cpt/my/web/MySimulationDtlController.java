package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MySimulationDtlService;
import kr.co.nurilife.cpt.my.service.MySimulationDtlVO;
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
 * @Class Name : MySimulationDtlController.java
 * @Description : 해약환급금조회 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     윤태식         최초생성
 * @ 2022.02.25     권혁진         CSR-2022-0563 예외처리 보완
 * @ 2022.09.20     강민호         CSR-2022-0224 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MySimulationDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationDtlController.class);

	/** MySimulationDtlService */
	@Resource(name = "mySimulationDtlService")
	private MySimulationDtlService mySimulationDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해약환급금조회 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/mySimulationDtl/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/mySimulationDtl/list.do")
	public String retrieveMySimulationDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mySimulationDtlService.retrieveMySimulationDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mySimulationDtlService.retrieveMySimulationDtlListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/mySimulationDtl/list";
	}

	/**
	 * 해약환급금조회 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/mySimulationDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationDtl/form.do")
	public String addMySimulationDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mySimulationDtlVO", new MySimulationDtlVO());
		return "my/mySimulationDtl/form";
	}

	/**
	 * 해약환급금조회 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/mySimulationDtl/regist.do", method = RequestMethod.POST)
	public String addMySimulationDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MySimulationDtlVO mySimulationDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mySimulationDtlVO", mySimulationDtlVO);
			return "my/mySimulationDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mySimulationDtlVO.setRegId(loginVO.getUserId());
		mySimulationDtlVO.setUpdId(loginVO.getUserId());

		mySimulationDtlService.registMySimulationDtl(mySimulationDtlVO);
		status.setComplete();
		return "forward:/my/mySimulationDtl/list.do";
	}

	/**
	 * 해약환급금조회 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/mySimulationDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationDtl/detail.do")
	public String updateMySimulationDtlView(@RequestParam("sel_simulNo") String simulNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MySimulationDtlVO vo = new MySimulationDtlVO();
		vo.setSimulNo(simulNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 mySimulationDtlVO
		model.addAttribute(retrieveMySimulationDtl(vo, searchVO));
		return "my/mySimulationDtl/form";
	}

	/**
	 * 해약환급금조회 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mySimulationDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public MySimulationDtlVO retrieveMySimulationDtl(MySimulationDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mySimulationDtlService.retrieveMySimulationDtl(vo);
	}

	/**
	 * 해약환급금조회 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationDtl/modify.do")
	public String updateMySimulationDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MySimulationDtlVO mySimulationDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mySimulationDtlVO", mySimulationDtlVO);
			return "my/mySimulationDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mySimulationDtlVO.setUpdId(loginVO.getUserId());

		mySimulationDtlService.modifyMySimulationDtl(mySimulationDtlVO);
		status.setComplete();
		return "forward:/my/mySimulationDtl/list.do";
	}

	/**
	 * 해약환급금조회 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/mySimulationDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/mySimulationDtl/remove.do")
	public String deleteMySimulationDtl(MySimulationDtlVO mySimulationDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MySimulationDtl : " + mySimulationDtlVO.getSimulNo());
		mySimulationDtlService.removeMySimulationDtl(mySimulationDtlVO);
		status.setComplete();
		return "forward:/my/mySimulationDtl/list.do";
	}

}
