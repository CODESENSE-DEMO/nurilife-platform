package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimCustomerService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerVO;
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
 * @Class Name : DmDimCustomerController.java
 * @Description : 고객차원 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     신미경         최초생성
 * @ 2018.01.01     강민호         CSR-2018-0195 권한 체크 추가
 * @ 2020.05.15     임재현         CSR-2020-0127 상품 개정 반영
 * @ 2023.08.25     강민호         CSR-2023-0798 불필요 로그 정리
 * @ 2024.09.14     황보람         CSR-2024-0274 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimCustomerController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimCustomerController.class);

	/** DmDimCustomerService */
	@Resource(name = "dmDimCustomerService")
	private DmDimCustomerService dmDimCustomerService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객차원 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimCustomer/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimCustomer/list.do")
	public String retrieveDmDimCustomerList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimCustomerService.retrieveDmDimCustomerList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimCustomerService.retrieveDmDimCustomerListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimCustomer/list";
	}

	/**
	 * 고객차원 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimCustomer/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomer/form.do")
	public String addDmDimCustomerView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimCustomerVO", new DmDimCustomerVO());
		return "dm/dmDimCustomer/form";
	}

	/**
	 * 고객차원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomer/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimCustomer/regist.do", method = RequestMethod.POST)
	public String addDmDimCustomer(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimCustomerVO dmDimCustomerVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimCustomerVO", dmDimCustomerVO);
			return "dm/dmDimCustomer/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimCustomerVO.setRegId(loginVO.getUserId());
		dmDimCustomerVO.setUpdId(loginVO.getUserId());

		dmDimCustomerService.registDmDimCustomer(dmDimCustomerVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomer/list.do";
	}

	/**
	 * 고객차원 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimCustomer/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomer/detail.do")
	public String updateDmDimCustomerView(@RequestParam("sel_custKey") String custKey, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimCustomerVO vo = new DmDimCustomerVO();
		vo.setCustKey(custKey);
		// 변수명은 CoC 에 따라 dmDimCustomerVO
		model.addAttribute(retrieveDmDimCustomer(vo, searchVO));
		return "dm/dmDimCustomer/form";
	}

	/**
	 * 고객차원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimCustomerVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimCustomerVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimCustomerVO retrieveDmDimCustomer(DmDimCustomerVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimCustomerService.retrieveDmDimCustomer(vo);
	}

	/**
	 * 고객차원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomer/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomer/modify.do")
	public String updateDmDimCustomer(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimCustomerVO dmDimCustomerVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimCustomerVO", dmDimCustomerVO);
			return "dm/dmDimCustomer/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimCustomerVO.setUpdId(loginVO.getUserId());

		dmDimCustomerService.modifyDmDimCustomer(dmDimCustomerVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomer/list.do";
	}

	/**
	 * 고객차원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomer/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomer/remove.do")
	public String deleteDmDimCustomer(DmDimCustomerVO dmDimCustomerVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimCustomer : " + dmDimCustomerVO.getCustKey());
		dmDimCustomerService.removeDmDimCustomer(dmDimCustomerVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomer/list.do";
	}

}
