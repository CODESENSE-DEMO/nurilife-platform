package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdBannerDaySumService;
import kr.co.nurilife.cpt.bd.service.BdBannerDaySumVO;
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
 * @Class Name : BdBannerDaySumController.java
 * @Description : 배너 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     한승우         최초생성
 * @ 2019.02.08     이정민         CSR-2019-0526 페이징 오류 수정
 * @ 2021.02.16     한승우         CSR-2021-0681 조회조건 추가
 * @ 2021.07.15     한승우         CSR-2021-0583 신규 상품 대응
 * @ 2022.09.27     박지영         CSR-2022-0392 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdBannerDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdBannerDaySumController.class);

	/** BdBannerDaySumService */
	@Resource(name = "bdBannerDaySumService")
	private BdBannerDaySumService bdBannerDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 배너 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdBannerDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdBannerDaySum/list.do")
	public String retrieveBdBannerDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdBannerDaySumService.retrieveBdBannerDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdBannerDaySumService.retrieveBdBannerDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdBannerDaySum/list";
	}

	/**
	 * 배너 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdBannerDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerDaySum/form.do")
	public String addBdBannerDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdBannerDaySumVO", new BdBannerDaySumVO());
		return "bd/bdBannerDaySum/form";
	}

	/**
	 * 배너 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdBannerDaySum/regist.do", method = RequestMethod.POST)
	public String addBdBannerDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdBannerDaySumVO bdBannerDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdBannerDaySumVO", bdBannerDaySumVO);
			return "bd/bdBannerDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdBannerDaySumVO.setRegId(loginVO.getUserId());
		bdBannerDaySumVO.setUpdId(loginVO.getUserId());

		bdBannerDaySumService.registBdBannerDaySum(bdBannerDaySumVO);
		status.setComplete();
		return "forward:/bd/bdBannerDaySum/list.do";
	}

	/**
	 * 배너 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdBannerDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerDaySum/detail.do")
	public String updateBdBannerDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_positionCd") String positionCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdBannerDaySumVO vo = new BdBannerDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setPositionCd(positionCd);
		// 변수명은 CoC 에 따라 bdBannerDaySumVO
		model.addAttribute(retrieveBdBannerDaySum(vo, searchVO));
		return "bd/bdBannerDaySum/form";
	}

	/**
	 * 배너 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdBannerDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdBannerDaySumVO retrieveBdBannerDaySum(BdBannerDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdBannerDaySumService.retrieveBdBannerDaySum(vo);
	}

	/**
	 * 배너 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerDaySum/modify.do")
	public String updateBdBannerDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdBannerDaySumVO bdBannerDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdBannerDaySumVO", bdBannerDaySumVO);
			return "bd/bdBannerDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdBannerDaySumVO.setUpdId(loginVO.getUserId());

		bdBannerDaySumService.modifyBdBannerDaySum(bdBannerDaySumVO);
		status.setComplete();
		return "forward:/bd/bdBannerDaySum/list.do";
	}

	/**
	 * 배너 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerDaySum/remove.do")
	public String deleteBdBannerDaySum(BdBannerDaySumVO bdBannerDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdBannerDaySum : " + bdBannerDaySumVO.getSumDt());
		bdBannerDaySumService.removeBdBannerDaySum(bdBannerDaySumVO);
		status.setComplete();
		return "forward:/bd/bdBannerDaySum/list.do";
	}

}
