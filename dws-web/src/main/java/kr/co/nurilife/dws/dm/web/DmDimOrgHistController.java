package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimOrgHistService;
import kr.co.nurilife.dws.dm.service.DmDimOrgHistVO;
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
 * @Class Name : DmDimOrgHistController.java
 * @Description : 조직차원 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     황보람         최초생성
 * @ 2020.10.01     한승우         CSR-2020-0368 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimOrgHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimOrgHistController.class);

	/** DmDimOrgHistService */
	@Resource(name = "dmDimOrgHistService")
	private DmDimOrgHistService dmDimOrgHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 조직차원 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimOrgHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimOrgHist/list.do")
	public String retrieveDmDimOrgHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimOrgHistService.retrieveDmDimOrgHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimOrgHistService.retrieveDmDimOrgHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimOrgHist/list";
	}

	/**
	 * 조직차원 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimOrgHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgHist/form.do")
	public String addDmDimOrgHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimOrgHistVO", new DmDimOrgHistVO());
		return "dm/dmDimOrgHist/form";
	}

	/**
	 * 조직차원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimOrgHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimOrgHist/regist.do", method = RequestMethod.POST)
	public String addDmDimOrgHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimOrgHistVO dmDimOrgHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimOrgHistVO", dmDimOrgHistVO);
			return "dm/dmDimOrgHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimOrgHistVO.setRegId(loginVO.getUserId());
		dmDimOrgHistVO.setUpdId(loginVO.getUserId());

		dmDimOrgHistService.registDmDimOrgHist(dmDimOrgHistVO);
		status.setComplete();
		return "forward:/dm/dmDimOrgHist/list.do";
	}

	/**
	 * 조직차원 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimOrgHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgHist/detail.do")
	public String updateDmDimOrgHistView(@RequestParam("sel_orgKey") String orgKey, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimOrgHistVO vo = new DmDimOrgHistVO();
		vo.setOrgKey(orgKey);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 dmDimOrgHistVO
		model.addAttribute(retrieveDmDimOrgHist(vo, searchVO));
		return "dm/dmDimOrgHist/form";
	}

	/**
	 * 조직차원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimOrgHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimOrgHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimOrgHistVO retrieveDmDimOrgHist(DmDimOrgHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimOrgHistService.retrieveDmDimOrgHist(vo);
	}

	/**
	 * 조직차원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimOrgHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgHist/modify.do")
	public String updateDmDimOrgHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimOrgHistVO dmDimOrgHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimOrgHistVO", dmDimOrgHistVO);
			return "dm/dmDimOrgHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimOrgHistVO.setUpdId(loginVO.getUserId());

		dmDimOrgHistService.modifyDmDimOrgHist(dmDimOrgHistVO);
		status.setComplete();
		return "forward:/dm/dmDimOrgHist/list.do";
	}

	/**
	 * 조직차원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimOrgHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgHist/remove.do")
	public String deleteDmDimOrgHist(DmDimOrgHistVO dmDimOrgHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimOrgHist : " + dmDimOrgHistVO.getOrgKey());
		dmDimOrgHistService.removeDmDimOrgHist(dmDimOrgHistVO);
		status.setComplete();
		return "forward:/dm/dmDimOrgHist/list.do";
	}

}
