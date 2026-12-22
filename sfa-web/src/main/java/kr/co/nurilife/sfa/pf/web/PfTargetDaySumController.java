package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfTargetDaySumService;
import kr.co.nurilife.sfa.pf.service.PfTargetDaySumVO;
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
 * @Class Name : PfTargetDaySumController.java
 * @Description : 영업목표 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.16     김성훈         최초생성
 * @ 2018.05.09     강민호         CSR-2018-0714 성능 개선(인덱스 힌트 추가)
 * @ 2024.02.03     장혜린         CSR-2024-0811 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfTargetDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetDaySumController.class);

	/** PfTargetDaySumService */
	@Resource(name = "pfTargetDaySumService")
	private PfTargetDaySumService pfTargetDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 영업목표 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfTargetDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfTargetDaySum/list.do")
	public String retrievePfTargetDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfTargetDaySumService.retrievePfTargetDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfTargetDaySumService.retrievePfTargetDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfTargetDaySum/list";
	}

	/**
	 * 영업목표 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfTargetDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetDaySum/form.do")
	public String addPfTargetDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfTargetDaySumVO", new PfTargetDaySumVO());
		return "pf/pfTargetDaySum/form";
	}

	/**
	 * 영업목표 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfTargetDaySum/regist.do", method = RequestMethod.POST)
	public String addPfTargetDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfTargetDaySumVO pfTargetDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfTargetDaySumVO", pfTargetDaySumVO);
			return "pf/pfTargetDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfTargetDaySumVO.setRegId(loginVO.getUserId());
		pfTargetDaySumVO.setUpdId(loginVO.getUserId());

		pfTargetDaySumService.registPfTargetDaySum(pfTargetDaySumVO);
		status.setComplete();
		return "forward:/pf/pfTargetDaySum/list.do";
	}

	/**
	 * 영업목표 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfTargetDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetDaySum/detail.do")
	public String updatePfTargetDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_targetTypeCd") String targetTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfTargetDaySumVO vo = new PfTargetDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setTargetTypeCd(targetTypeCd);
		// 변수명은 CoC 에 따라 pfTargetDaySumVO
		model.addAttribute(retrievePfTargetDaySum(vo, searchVO));
		return "pf/pfTargetDaySum/form";
	}

	/**
	 * 영업목표 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfTargetDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfTargetDaySumVO retrievePfTargetDaySum(PfTargetDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfTargetDaySumService.retrievePfTargetDaySum(vo);
	}

	/**
	 * 영업목표 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetDaySum/modify.do")
	public String updatePfTargetDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfTargetDaySumVO pfTargetDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfTargetDaySumVO", pfTargetDaySumVO);
			return "pf/pfTargetDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfTargetDaySumVO.setUpdId(loginVO.getUserId());

		pfTargetDaySumService.modifyPfTargetDaySum(pfTargetDaySumVO);
		status.setComplete();
		return "forward:/pf/pfTargetDaySum/list.do";
	}

	/**
	 * 영업목표 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetDaySum/remove.do")
	public String deletePfTargetDaySum(PfTargetDaySumVO pfTargetDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfTargetDaySum : " + pfTargetDaySumVO.getSumDt());
		pfTargetDaySumService.removePfTargetDaySum(pfTargetDaySumVO);
		status.setComplete();
		return "forward:/pf/pfTargetDaySum/list.do";
	}

}
