package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcScheduleService;
import kr.co.nurilife.sfa.ac.service.AcScheduleVO;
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
 * @Class Name : AcScheduleController.java
 * @Description : 영업일정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     정수진         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcScheduleController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleController.class);

	/** AcScheduleService */
	@Resource(name = "acScheduleService")
	private AcScheduleService acScheduleService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 영업일정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acSchedule/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acSchedule/list.do")
	public String retrieveAcScheduleList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acScheduleService.retrieveAcScheduleList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acScheduleService.retrieveAcScheduleListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acSchedule/list";
	}

	/**
	 * 영업일정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acSchedule/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acSchedule/form.do")
	public String addAcScheduleView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acScheduleVO", new AcScheduleVO());
		return "ac/acSchedule/form";
	}

	/**
	 * 영업일정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acSchedule/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acSchedule/regist.do", method = RequestMethod.POST)
	public String addAcSchedule(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcScheduleVO acScheduleVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acScheduleVO", acScheduleVO);
			return "ac/acSchedule/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acScheduleVO.setRegId(loginVO.getUserId());
		acScheduleVO.setUpdId(loginVO.getUserId());

		acScheduleService.registAcSchedule(acScheduleVO);
		status.setComplete();
		return "forward:/ac/acSchedule/list.do";
	}

	/**
	 * 영업일정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acSchedule/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acSchedule/detail.do")
	public String updateAcScheduleView(@RequestParam("sel_scheduleNo") String scheduleNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcScheduleVO vo = new AcScheduleVO();
		vo.setScheduleNo(scheduleNo);
		// 변수명은 CoC 에 따라 acScheduleVO
		model.addAttribute(retrieveAcSchedule(vo, searchVO));
		return "ac/acSchedule/form";
	}

	/**
	 * 영업일정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acScheduleVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcScheduleVO retrieveAcSchedule(AcScheduleVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acScheduleService.retrieveAcSchedule(vo);
	}

	/**
	 * 영업일정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acSchedule/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acSchedule/modify.do")
	public String updateAcSchedule(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcScheduleVO acScheduleVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acScheduleVO", acScheduleVO);
			return "ac/acSchedule/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acScheduleVO.setUpdId(loginVO.getUserId());

		acScheduleService.modifyAcSchedule(acScheduleVO);
		status.setComplete();
		return "forward:/ac/acSchedule/list.do";
	}

	/**
	 * 영업일정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acSchedule/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acSchedule/remove.do")
	public String deleteAcSchedule(AcScheduleVO acScheduleVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcSchedule : " + acScheduleVO.getScheduleNo());
		acScheduleService.removeAcSchedule(acScheduleVO);
		status.setComplete();
		return "forward:/ac/acSchedule/list.do";
	}

}
