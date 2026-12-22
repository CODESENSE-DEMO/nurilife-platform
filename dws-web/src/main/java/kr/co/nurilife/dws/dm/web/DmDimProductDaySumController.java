package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimProductDaySumService;
import kr.co.nurilife.dws.dm.service.DmDimProductDaySumVO;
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
 * @Class Name : DmDimProductDaySumController.java
 * @Description : 상품차원 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     서준호         최초생성
 * @ 2020.11.17     서준호         CSR-2020-0654 조회조건 추가
 * @ 2021.08.27     권혁진         CSR-2021-0655 불필요 로그 정리
 * @ 2024.09.25     황보람         CSR-2024-0821 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimProductDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimProductDaySumController.class);

	/** DmDimProductDaySumService */
	@Resource(name = "dmDimProductDaySumService")
	private DmDimProductDaySumService dmDimProductDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상품차원 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimProductDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimProductDaySum/list.do")
	public String retrieveDmDimProductDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimProductDaySumService.retrieveDmDimProductDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimProductDaySumService.retrieveDmDimProductDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimProductDaySum/list";
	}

	/**
	 * 상품차원 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimProductDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductDaySum/form.do")
	public String addDmDimProductDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimProductDaySumVO", new DmDimProductDaySumVO());
		return "dm/dmDimProductDaySum/form";
	}

	/**
	 * 상품차원 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimProductDaySum/regist.do", method = RequestMethod.POST)
	public String addDmDimProductDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimProductDaySumVO dmDimProductDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimProductDaySumVO", dmDimProductDaySumVO);
			return "dm/dmDimProductDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimProductDaySumVO.setRegId(loginVO.getUserId());
		dmDimProductDaySumVO.setUpdId(loginVO.getUserId());

		dmDimProductDaySumService.registDmDimProductDaySum(dmDimProductDaySumVO);
		status.setComplete();
		return "forward:/dm/dmDimProductDaySum/list.do";
	}

	/**
	 * 상품차원 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimProductDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductDaySum/detail.do")
	public String updateDmDimProductDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_prodCatCd") String prodCatCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimProductDaySumVO vo = new DmDimProductDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setProdCatCd(prodCatCd);
		// 변수명은 CoC 에 따라 dmDimProductDaySumVO
		model.addAttribute(retrieveDmDimProductDaySum(vo, searchVO));
		return "dm/dmDimProductDaySum/form";
	}

	/**
	 * 상품차원 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimProductDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimProductDaySumVO retrieveDmDimProductDaySum(DmDimProductDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimProductDaySumService.retrieveDmDimProductDaySum(vo);
	}

	/**
	 * 상품차원 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductDaySum/modify.do")
	public String updateDmDimProductDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimProductDaySumVO dmDimProductDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimProductDaySumVO", dmDimProductDaySumVO);
			return "dm/dmDimProductDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimProductDaySumVO.setUpdId(loginVO.getUserId());

		dmDimProductDaySumService.modifyDmDimProductDaySum(dmDimProductDaySumVO);
		status.setComplete();
		return "forward:/dm/dmDimProductDaySum/list.do";
	}

	/**
	 * 상품차원 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductDaySum/remove.do")
	public String deleteDmDimProductDaySum(DmDimProductDaySumVO dmDimProductDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimProductDaySum : " + dmDimProductDaySumVO.getSumDt());
		dmDimProductDaySumService.removeDmDimProductDaySum(dmDimProductDaySumVO);
		status.setComplete();
		return "forward:/dm/dmDimProductDaySum/list.do";
	}

}
