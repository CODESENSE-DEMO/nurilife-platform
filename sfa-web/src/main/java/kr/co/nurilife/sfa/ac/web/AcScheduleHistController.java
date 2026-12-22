package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcScheduleHistService;
import kr.co.nurilife.sfa.ac.service.AcScheduleHistVO;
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
 * @Class Name : AcScheduleHistController.java
 * @Description : 영업일정 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     권혁진         최초생성
 * @ 2016.06.07     이정민         CSR-2016-0130 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcScheduleHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleHistController.class);

	/** AcScheduleHistService */
	@Resource(name = "acScheduleHistService")
	private AcScheduleHistService acScheduleHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 영업일정 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acScheduleHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acScheduleHist/list.do")
	public String retrieveAcScheduleHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acScheduleHistService.retrieveAcScheduleHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acScheduleHistService.retrieveAcScheduleHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acScheduleHist/list";
	}

	/**
	 * 영업일정 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acScheduleHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleHist/form.do")
	public String addAcScheduleHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acScheduleHistVO", new AcScheduleHistVO());
		return "ac/acScheduleHist/form";
	}

	/**
	 * 영업일정 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acScheduleHist/regist.do", method = RequestMethod.POST)
	public String addAcScheduleHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcScheduleHistVO acScheduleHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acScheduleHistVO", acScheduleHistVO);
			return "ac/acScheduleHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acScheduleHistVO.setRegId(loginVO.getUserId());
		acScheduleHistVO.setUpdId(loginVO.getUserId());

		acScheduleHistService.registAcScheduleHist(acScheduleHistVO);
		status.setComplete();
		return "forward:/ac/acScheduleHist/list.do";
	}

	/**
	 * 영업일정 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acScheduleHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleHist/detail.do")
	public String updateAcScheduleHistView(@RequestParam("sel_scheduleNo") String scheduleNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcScheduleHistVO vo = new AcScheduleHistVO();
		vo.setScheduleNo(scheduleNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 acScheduleHistVO
		model.addAttribute(retrieveAcScheduleHist(vo, searchVO));
		return "ac/acScheduleHist/form";
	}

	/**
	 * 영업일정 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acScheduleHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcScheduleHistVO retrieveAcScheduleHist(AcScheduleHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acScheduleHistService.retrieveAcScheduleHist(vo);
	}

	/**
	 * 영업일정 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleHist/modify.do")
	public String updateAcScheduleHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcScheduleHistVO acScheduleHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acScheduleHistVO", acScheduleHistVO);
			return "ac/acScheduleHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acScheduleHistVO.setUpdId(loginVO.getUserId());

		acScheduleHistService.modifyAcScheduleHist(acScheduleHistVO);
		status.setComplete();
		return "forward:/ac/acScheduleHist/list.do";
	}

	/**
	 * 영업일정 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleHist/remove.do")
	public String deleteAcScheduleHist(AcScheduleHistVO acScheduleHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcScheduleHist : " + acScheduleHistVO.getScheduleNo());
		acScheduleHistService.removeAcScheduleHist(acScheduleHistVO);
		status.setComplete();
		return "forward:/ac/acScheduleHist/list.do";
	}

}
