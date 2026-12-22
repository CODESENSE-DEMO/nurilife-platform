package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimOrgCrctService;
import kr.co.nurilife.dws.dm.service.DmDimOrgCrctVO;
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
 * @Class Name : DmDimOrgCrctController.java
 * @Description : 조직차원 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     최동욱         최초생성
 * @ 2020.05.21     서준호         CSR-2020-0307 조회조건 추가
 * @ 2023.02.07     한승우         CSR-2023-0850 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimOrgCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimOrgCrctController.class);

	/** DmDimOrgCrctService */
	@Resource(name = "dmDimOrgCrctService")
	private DmDimOrgCrctService dmDimOrgCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 조직차원 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimOrgCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimOrgCrct/list.do")
	public String retrieveDmDimOrgCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimOrgCrctService.retrieveDmDimOrgCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimOrgCrctService.retrieveDmDimOrgCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimOrgCrct/list";
	}

	/**
	 * 조직차원 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimOrgCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgCrct/form.do")
	public String addDmDimOrgCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimOrgCrctVO", new DmDimOrgCrctVO());
		return "dm/dmDimOrgCrct/form";
	}

	/**
	 * 조직차원 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimOrgCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimOrgCrct/regist.do", method = RequestMethod.POST)
	public String addDmDimOrgCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimOrgCrctVO dmDimOrgCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimOrgCrctVO", dmDimOrgCrctVO);
			return "dm/dmDimOrgCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimOrgCrctVO.setRegId(loginVO.getUserId());
		dmDimOrgCrctVO.setUpdId(loginVO.getUserId());

		dmDimOrgCrctService.registDmDimOrgCrct(dmDimOrgCrctVO);
		status.setComplete();
		return "forward:/dm/dmDimOrgCrct/list.do";
	}

	/**
	 * 조직차원 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimOrgCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgCrct/detail.do")
	public String updateDmDimOrgCrctView(@RequestParam("sel_orgKey") String orgKey, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimOrgCrctVO vo = new DmDimOrgCrctVO();
		vo.setOrgKey(orgKey);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 dmDimOrgCrctVO
		model.addAttribute(retrieveDmDimOrgCrct(vo, searchVO));
		return "dm/dmDimOrgCrct/form";
	}

	/**
	 * 조직차원 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimOrgCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimOrgCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimOrgCrctVO retrieveDmDimOrgCrct(DmDimOrgCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimOrgCrctService.retrieveDmDimOrgCrct(vo);
	}

	/**
	 * 조직차원 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimOrgCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgCrct/modify.do")
	public String updateDmDimOrgCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimOrgCrctVO dmDimOrgCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimOrgCrctVO", dmDimOrgCrctVO);
			return "dm/dmDimOrgCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimOrgCrctVO.setUpdId(loginVO.getUserId());

		dmDimOrgCrctService.modifyDmDimOrgCrct(dmDimOrgCrctVO);
		status.setComplete();
		return "forward:/dm/dmDimOrgCrct/list.do";
	}

	/**
	 * 조직차원 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimOrgCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgCrct/remove.do")
	public String deleteDmDimOrgCrct(DmDimOrgCrctVO dmDimOrgCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimOrgCrct : " + dmDimOrgCrctVO.getOrgKey());
		dmDimOrgCrctService.removeDmDimOrgCrct(dmDimOrgCrctVO);
		status.setComplete();
		return "forward:/dm/dmDimOrgCrct/list.do";
	}

}
