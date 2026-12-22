package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimCustomerCrctService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerCrctVO;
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
 * @Class Name : DmDimCustomerCrctController.java
 * @Description : 고객차원 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     임재현         최초생성
 * @ 2018.08.18     조은비         CSR-2018-0207 권한 체크 추가
 * @ 2019.05.28     장혜린         CSR-2019-0655 예외처리 보완
 * @ 2019.09.27     서준호         CSR-2019-0441 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimCustomerCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimCustomerCrctController.class);

	/** DmDimCustomerCrctService */
	@Resource(name = "dmDimCustomerCrctService")
	private DmDimCustomerCrctService dmDimCustomerCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객차원 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimCustomerCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimCustomerCrct/list.do")
	public String retrieveDmDimCustomerCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimCustomerCrctService.retrieveDmDimCustomerCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimCustomerCrctService.retrieveDmDimCustomerCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimCustomerCrct/list";
	}

	/**
	 * 고객차원 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimCustomerCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerCrct/form.do")
	public String addDmDimCustomerCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimCustomerCrctVO", new DmDimCustomerCrctVO());
		return "dm/dmDimCustomerCrct/form";
	}

	/**
	 * 고객차원 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomerCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimCustomerCrct/regist.do", method = RequestMethod.POST)
	public String addDmDimCustomerCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimCustomerCrctVO dmDimCustomerCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimCustomerCrctVO", dmDimCustomerCrctVO);
			return "dm/dmDimCustomerCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimCustomerCrctVO.setRegId(loginVO.getUserId());
		dmDimCustomerCrctVO.setUpdId(loginVO.getUserId());

		dmDimCustomerCrctService.registDmDimCustomerCrct(dmDimCustomerCrctVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomerCrct/list.do";
	}

	/**
	 * 고객차원 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimCustomerCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerCrct/detail.do")
	public String updateDmDimCustomerCrctView(@RequestParam("sel_custKey") String custKey, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimCustomerCrctVO vo = new DmDimCustomerCrctVO();
		vo.setCustKey(custKey);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 dmDimCustomerCrctVO
		model.addAttribute(retrieveDmDimCustomerCrct(vo, searchVO));
		return "dm/dmDimCustomerCrct/form";
	}

	/**
	 * 고객차원 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimCustomerCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimCustomerCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimCustomerCrctVO retrieveDmDimCustomerCrct(DmDimCustomerCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimCustomerCrctService.retrieveDmDimCustomerCrct(vo);
	}

	/**
	 * 고객차원 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomerCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerCrct/modify.do")
	public String updateDmDimCustomerCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimCustomerCrctVO dmDimCustomerCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimCustomerCrctVO", dmDimCustomerCrctVO);
			return "dm/dmDimCustomerCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimCustomerCrctVO.setUpdId(loginVO.getUserId());

		dmDimCustomerCrctService.modifyDmDimCustomerCrct(dmDimCustomerCrctVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomerCrct/list.do";
	}

	/**
	 * 고객차원 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomerCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerCrct/remove.do")
	public String deleteDmDimCustomerCrct(DmDimCustomerCrctVO dmDimCustomerCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimCustomerCrct : " + dmDimCustomerCrctVO.getCustKey());
		dmDimCustomerCrctService.removeDmDimCustomerCrct(dmDimCustomerCrctVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomerCrct/list.do";
	}

}
