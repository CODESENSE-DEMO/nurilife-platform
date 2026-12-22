package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcScheduleDaySumService;
import kr.co.nurilife.sfa.ac.service.AcScheduleDaySumVO;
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
 * @Class Name : AcScheduleDaySumController.java
 * @Description : 영업일정 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     임재현         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcScheduleDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleDaySumController.class);

	/** AcScheduleDaySumService */
	@Resource(name = "acScheduleDaySumService")
	private AcScheduleDaySumService acScheduleDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 영업일정 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acScheduleDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acScheduleDaySum/list.do")
	public String retrieveAcScheduleDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acScheduleDaySumService.retrieveAcScheduleDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acScheduleDaySumService.retrieveAcScheduleDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acScheduleDaySum/list";
	}

	/**
	 * 영업일정 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acScheduleDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleDaySum/form.do")
	public String addAcScheduleDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acScheduleDaySumVO", new AcScheduleDaySumVO());
		return "ac/acScheduleDaySum/form";
	}

	/**
	 * 영업일정 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acScheduleDaySum/regist.do", method = RequestMethod.POST)
	public String addAcScheduleDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcScheduleDaySumVO acScheduleDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acScheduleDaySumVO", acScheduleDaySumVO);
			return "ac/acScheduleDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acScheduleDaySumVO.setRegId(loginVO.getUserId());
		acScheduleDaySumVO.setUpdId(loginVO.getUserId());

		acScheduleDaySumService.registAcScheduleDaySum(acScheduleDaySumVO);
		status.setComplete();
		return "forward:/ac/acScheduleDaySum/list.do";
	}

	/**
	 * 영업일정 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acScheduleDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleDaySum/detail.do")
	public String updateAcScheduleDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_scheduleTypeCd") String scheduleTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcScheduleDaySumVO vo = new AcScheduleDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setScheduleTypeCd(scheduleTypeCd);
		// 변수명은 CoC 에 따라 acScheduleDaySumVO
		model.addAttribute(retrieveAcScheduleDaySum(vo, searchVO));
		return "ac/acScheduleDaySum/form";
	}

	/**
	 * 영업일정 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acScheduleDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcScheduleDaySumVO retrieveAcScheduleDaySum(AcScheduleDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acScheduleDaySumService.retrieveAcScheduleDaySum(vo);
	}

	/**
	 * 영업일정 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleDaySum/modify.do")
	public String updateAcScheduleDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcScheduleDaySumVO acScheduleDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acScheduleDaySumVO", acScheduleDaySumVO);
			return "ac/acScheduleDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acScheduleDaySumVO.setUpdId(loginVO.getUserId());

		acScheduleDaySumService.modifyAcScheduleDaySum(acScheduleDaySumVO);
		status.setComplete();
		return "forward:/ac/acScheduleDaySum/list.do";
	}

	/**
	 * 영업일정 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleDaySum/remove.do")
	public String deleteAcScheduleDaySum(AcScheduleDaySumVO acScheduleDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcScheduleDaySum : " + acScheduleDaySumVO.getSumDt());
		acScheduleDaySumService.removeAcScheduleDaySum(acScheduleDaySumVO);
		status.setComplete();
		return "forward:/ac/acScheduleDaySum/list.do";
	}

}
