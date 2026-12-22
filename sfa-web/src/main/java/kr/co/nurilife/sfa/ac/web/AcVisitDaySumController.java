package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcVisitDaySumService;
import kr.co.nurilife.sfa.ac.service.AcVisitDaySumVO;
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
 * @Class Name : AcVisitDaySumController.java
 * @Description : 방문활동 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     황보람         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcVisitDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcVisitDaySumController.class);

	/** AcVisitDaySumService */
	@Resource(name = "acVisitDaySumService")
	private AcVisitDaySumService acVisitDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 방문활동 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acVisitDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acVisitDaySum/list.do")
	public String retrieveAcVisitDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acVisitDaySumService.retrieveAcVisitDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acVisitDaySumService.retrieveAcVisitDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acVisitDaySum/list";
	}

	/**
	 * 방문활동 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acVisitDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitDaySum/form.do")
	public String addAcVisitDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acVisitDaySumVO", new AcVisitDaySumVO());
		return "ac/acVisitDaySum/form";
	}

	/**
	 * 방문활동 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisitDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acVisitDaySum/regist.do", method = RequestMethod.POST)
	public String addAcVisitDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcVisitDaySumVO acVisitDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acVisitDaySumVO", acVisitDaySumVO);
			return "ac/acVisitDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acVisitDaySumVO.setRegId(loginVO.getUserId());
		acVisitDaySumVO.setUpdId(loginVO.getUserId());

		acVisitDaySumService.registAcVisitDaySum(acVisitDaySumVO);
		status.setComplete();
		return "forward:/ac/acVisitDaySum/list.do";
	}

	/**
	 * 방문활동 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acVisitDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitDaySum/detail.do")
	public String updateAcVisitDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_visitPurposeCd") String visitPurposeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcVisitDaySumVO vo = new AcVisitDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setVisitPurposeCd(visitPurposeCd);
		// 변수명은 CoC 에 따라 acVisitDaySumVO
		model.addAttribute(retrieveAcVisitDaySum(vo, searchVO));
		return "ac/acVisitDaySum/form";
	}

	/**
	 * 방문활동 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acVisitDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcVisitDaySumVO retrieveAcVisitDaySum(AcVisitDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acVisitDaySumService.retrieveAcVisitDaySum(vo);
	}

	/**
	 * 방문활동 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisitDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitDaySum/modify.do")
	public String updateAcVisitDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcVisitDaySumVO acVisitDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acVisitDaySumVO", acVisitDaySumVO);
			return "ac/acVisitDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acVisitDaySumVO.setUpdId(loginVO.getUserId());

		acVisitDaySumService.modifyAcVisitDaySum(acVisitDaySumVO);
		status.setComplete();
		return "forward:/ac/acVisitDaySum/list.do";
	}

	/**
	 * 방문활동 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisitDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitDaySum/remove.do")
	public String deleteAcVisitDaySum(AcVisitDaySumVO acVisitDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcVisitDaySum : " + acVisitDaySumVO.getSumDt());
		acVisitDaySumService.removeAcVisitDaySum(acVisitDaySumVO);
		status.setComplete();
		return "forward:/ac/acVisitDaySum/list.do";
	}

}
