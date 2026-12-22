package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimCustomerHistService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerHistVO;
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
 * @Class Name : DmDimCustomerHistController.java
 * @Description : 고객차원 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     오지은         최초생성
 * @ 2023.10.15     황보람         CSR-2023-0154 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimCustomerHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimCustomerHistController.class);

	/** DmDimCustomerHistService */
	@Resource(name = "dmDimCustomerHistService")
	private DmDimCustomerHistService dmDimCustomerHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객차원 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimCustomerHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimCustomerHist/list.do")
	public String retrieveDmDimCustomerHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimCustomerHistService.retrieveDmDimCustomerHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimCustomerHistService.retrieveDmDimCustomerHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimCustomerHist/list";
	}

	/**
	 * 고객차원 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimCustomerHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerHist/form.do")
	public String addDmDimCustomerHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimCustomerHistVO", new DmDimCustomerHistVO());
		return "dm/dmDimCustomerHist/form";
	}

	/**
	 * 고객차원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomerHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimCustomerHist/regist.do", method = RequestMethod.POST)
	public String addDmDimCustomerHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimCustomerHistVO dmDimCustomerHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimCustomerHistVO", dmDimCustomerHistVO);
			return "dm/dmDimCustomerHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimCustomerHistVO.setRegId(loginVO.getUserId());
		dmDimCustomerHistVO.setUpdId(loginVO.getUserId());

		dmDimCustomerHistService.registDmDimCustomerHist(dmDimCustomerHistVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomerHist/list.do";
	}

	/**
	 * 고객차원 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimCustomerHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerHist/detail.do")
	public String updateDmDimCustomerHistView(@RequestParam("sel_custKey") String custKey, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimCustomerHistVO vo = new DmDimCustomerHistVO();
		vo.setCustKey(custKey);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 dmDimCustomerHistVO
		model.addAttribute(retrieveDmDimCustomerHist(vo, searchVO));
		return "dm/dmDimCustomerHist/form";
	}

	/**
	 * 고객차원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimCustomerHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimCustomerHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimCustomerHistVO retrieveDmDimCustomerHist(DmDimCustomerHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimCustomerHistService.retrieveDmDimCustomerHist(vo);
	}

	/**
	 * 고객차원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomerHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerHist/modify.do")
	public String updateDmDimCustomerHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimCustomerHistVO dmDimCustomerHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimCustomerHistVO", dmDimCustomerHistVO);
			return "dm/dmDimCustomerHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimCustomerHistVO.setUpdId(loginVO.getUserId());

		dmDimCustomerHistService.modifyDmDimCustomerHist(dmDimCustomerHistVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomerHist/list.do";
	}

	/**
	 * 고객차원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomerHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerHist/remove.do")
	public String deleteDmDimCustomerHist(DmDimCustomerHistVO dmDimCustomerHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimCustomerHist : " + dmDimCustomerHistVO.getCustKey());
		dmDimCustomerHistService.removeDmDimCustomerHist(dmDimCustomerHistVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomerHist/list.do";
	}

}
