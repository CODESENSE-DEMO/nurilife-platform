package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpPersistencyDaySumService;
import kr.co.nurilife.dws.kp.service.KpPersistencyDaySumVO;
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
 * @Class Name : KpPersistencyDaySumController.java
 * @Description : 유지율지표 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     조은비         최초생성
 * @ 2018.07.11     오지은         CSR-2018-0070 개인정보 마스킹 적용
 * @ 2019.10.18     한승우         CSR-2019-0577 성능 개선(인덱스 힌트 추가)
 * @ 2020.07.03     이정민         CSR-2020-0381 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpPersistencyDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyDaySumController.class);

	/** KpPersistencyDaySumService */
	@Resource(name = "kpPersistencyDaySumService")
	private KpPersistencyDaySumService kpPersistencyDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 유지율지표 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpPersistencyDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpPersistencyDaySum/list.do")
	public String retrieveKpPersistencyDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpPersistencyDaySumService.retrieveKpPersistencyDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpPersistencyDaySumService.retrieveKpPersistencyDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpPersistencyDaySum/list";
	}

	/**
	 * 유지율지표 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpPersistencyDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyDaySum/form.do")
	public String addKpPersistencyDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpPersistencyDaySumVO", new KpPersistencyDaySumVO());
		return "kp/kpPersistencyDaySum/form";
	}

	/**
	 * 유지율지표 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpPersistencyDaySum/regist.do", method = RequestMethod.POST)
	public String addKpPersistencyDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpPersistencyDaySumVO kpPersistencyDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpPersistencyDaySumVO", kpPersistencyDaySumVO);
			return "kp/kpPersistencyDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpPersistencyDaySumVO.setRegId(loginVO.getUserId());
		kpPersistencyDaySumVO.setUpdId(loginVO.getUserId());

		kpPersistencyDaySumService.registKpPersistencyDaySum(kpPersistencyDaySumVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyDaySum/list.do";
	}

	/**
	 * 유지율지표 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpPersistencyDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyDaySum/detail.do")
	public String updateKpPersistencyDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpPersistencyDaySumVO vo = new KpPersistencyDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 kpPersistencyDaySumVO
		model.addAttribute(retrieveKpPersistencyDaySum(vo, searchVO));
		return "kp/kpPersistencyDaySum/form";
	}

	/**
	 * 유지율지표 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpPersistencyDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpPersistencyDaySumVO retrieveKpPersistencyDaySum(KpPersistencyDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpPersistencyDaySumService.retrieveKpPersistencyDaySum(vo);
	}

	/**
	 * 유지율지표 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyDaySum/modify.do")
	public String updateKpPersistencyDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpPersistencyDaySumVO kpPersistencyDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpPersistencyDaySumVO", kpPersistencyDaySumVO);
			return "kp/kpPersistencyDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpPersistencyDaySumVO.setUpdId(loginVO.getUserId());

		kpPersistencyDaySumService.modifyKpPersistencyDaySum(kpPersistencyDaySumVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyDaySum/list.do";
	}

	/**
	 * 유지율지표 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyDaySum/remove.do")
	public String deleteKpPersistencyDaySum(KpPersistencyDaySumVO kpPersistencyDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpPersistencyDaySum : " + kpPersistencyDaySumVO.getSumDt());
		kpPersistencyDaySumService.removeKpPersistencyDaySum(kpPersistencyDaySumVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyDaySum/list.do";
	}

}
