package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmRecruitService;
import kr.co.nurilife.sfa.rm.service.RmRecruitVO;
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
 * @Class Name : RmRecruitController.java
 * @Description : 위촉 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     박지영         최초생성
 * @ 2016.07.19     조은비         CSR-2016-0439 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmRecruitController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitController.class);

	/** RmRecruitService */
	@Resource(name = "rmRecruitService")
	private RmRecruitService rmRecruitService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 위촉 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmRecruit/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmRecruit/list.do")
	public String retrieveRmRecruitList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmRecruitService.retrieveRmRecruitList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmRecruitService.retrieveRmRecruitListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmRecruit/list";
	}

	/**
	 * 위촉 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmRecruit/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruit/form.do")
	public String addRmRecruitView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmRecruitVO", new RmRecruitVO());
		return "rm/rmRecruit/form";
	}

	/**
	 * 위촉을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruit/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmRecruit/regist.do", method = RequestMethod.POST)
	public String addRmRecruit(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmRecruitVO rmRecruitVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmRecruitVO", rmRecruitVO);
			return "rm/rmRecruit/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmRecruitVO.setRegId(loginVO.getUserId());
		rmRecruitVO.setUpdId(loginVO.getUserId());

		rmRecruitService.registRmRecruit(rmRecruitVO);
		status.setComplete();
		return "forward:/rm/rmRecruit/list.do";
	}

	/**
	 * 위촉 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmRecruit/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruit/detail.do")
	public String updateRmRecruitView(@RequestParam("sel_recruitNo") String recruitNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmRecruitVO vo = new RmRecruitVO();
		vo.setRecruitNo(recruitNo);
		// 변수명은 CoC 에 따라 rmRecruitVO
		model.addAttribute(retrieveRmRecruit(vo, searchVO));
		return "rm/rmRecruit/form";
	}

	/**
	 * 위촉을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmRecruitVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmRecruitVO retrieveRmRecruit(RmRecruitVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmRecruitService.retrieveRmRecruit(vo);
	}

	/**
	 * 위촉을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruit/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruit/modify.do")
	public String updateRmRecruit(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmRecruitVO rmRecruitVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmRecruitVO", rmRecruitVO);
			return "rm/rmRecruit/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmRecruitVO.setUpdId(loginVO.getUserId());

		rmRecruitService.modifyRmRecruit(rmRecruitVO);
		status.setComplete();
		return "forward:/rm/rmRecruit/list.do";
	}

	/**
	 * 위촉을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruit/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruit/remove.do")
	public String deleteRmRecruit(RmRecruitVO rmRecruitVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmRecruit : " + rmRecruitVO.getRecruitNo());
		rmRecruitService.removeRmRecruit(rmRecruitVO);
		status.setComplete();
		return "forward:/rm/rmRecruit/list.do";
	}

}
