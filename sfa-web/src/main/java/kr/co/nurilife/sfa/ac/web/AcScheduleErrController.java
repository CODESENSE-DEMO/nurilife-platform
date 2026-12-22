package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcScheduleErrService;
import kr.co.nurilife.sfa.ac.service.AcScheduleErrVO;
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
 * @Class Name : AcScheduleErrController.java
 * @Description : 영업일정 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     한승우         최초생성
 * @ 2021.06.13     서준호         CSR-2021-0177 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcScheduleErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleErrController.class);

	/** AcScheduleErrService */
	@Resource(name = "acScheduleErrService")
	private AcScheduleErrService acScheduleErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 영업일정 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acScheduleErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acScheduleErr/list.do")
	public String retrieveAcScheduleErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acScheduleErrService.retrieveAcScheduleErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acScheduleErrService.retrieveAcScheduleErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acScheduleErr/list";
	}

	/**
	 * 영업일정 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acScheduleErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleErr/form.do")
	public String addAcScheduleErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acScheduleErrVO", new AcScheduleErrVO());
		return "ac/acScheduleErr/form";
	}

	/**
	 * 영업일정 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acScheduleErr/regist.do", method = RequestMethod.POST)
	public String addAcScheduleErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcScheduleErrVO acScheduleErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acScheduleErrVO", acScheduleErrVO);
			return "ac/acScheduleErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acScheduleErrVO.setRegId(loginVO.getUserId());
		acScheduleErrVO.setUpdId(loginVO.getUserId());

		acScheduleErrService.registAcScheduleErr(acScheduleErrVO);
		status.setComplete();
		return "forward:/ac/acScheduleErr/list.do";
	}

	/**
	 * 영업일정 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acScheduleErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleErr/detail.do")
	public String updateAcScheduleErrView(@RequestParam("sel_scheduleNo") String scheduleNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcScheduleErrVO vo = new AcScheduleErrVO();
		vo.setScheduleNo(scheduleNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 acScheduleErrVO
		model.addAttribute(retrieveAcScheduleErr(vo, searchVO));
		return "ac/acScheduleErr/form";
	}

	/**
	 * 영업일정 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acScheduleErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcScheduleErrVO retrieveAcScheduleErr(AcScheduleErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acScheduleErrService.retrieveAcScheduleErr(vo);
	}

	/**
	 * 영업일정 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleErr/modify.do")
	public String updateAcScheduleErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcScheduleErrVO acScheduleErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acScheduleErrVO", acScheduleErrVO);
			return "ac/acScheduleErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acScheduleErrVO.setUpdId(loginVO.getUserId());

		acScheduleErrService.modifyAcScheduleErr(acScheduleErrVO);
		status.setComplete();
		return "forward:/ac/acScheduleErr/list.do";
	}

	/**
	 * 영업일정 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleErr/remove.do")
	public String deleteAcScheduleErr(AcScheduleErrVO acScheduleErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcScheduleErr : " + acScheduleErrVO.getScheduleNo());
		acScheduleErrService.removeAcScheduleErr(acScheduleErrVO);
		status.setComplete();
		return "forward:/ac/acScheduleErr/list.do";
	}

}
