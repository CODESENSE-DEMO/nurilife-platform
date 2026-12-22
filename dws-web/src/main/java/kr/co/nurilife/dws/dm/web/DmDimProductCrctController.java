package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimProductCrctService;
import kr.co.nurilife.dws.dm.service.DmDimProductCrctVO;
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
 * @Class Name : DmDimProductCrctController.java
 * @Description : 상품차원 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     서준호         최초생성
 * @ 2024.06.08     최동욱         CSR-2024-0404 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimProductCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimProductCrctController.class);

	/** DmDimProductCrctService */
	@Resource(name = "dmDimProductCrctService")
	private DmDimProductCrctService dmDimProductCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상품차원 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimProductCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimProductCrct/list.do")
	public String retrieveDmDimProductCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimProductCrctService.retrieveDmDimProductCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimProductCrctService.retrieveDmDimProductCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimProductCrct/list";
	}

	/**
	 * 상품차원 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimProductCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductCrct/form.do")
	public String addDmDimProductCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimProductCrctVO", new DmDimProductCrctVO());
		return "dm/dmDimProductCrct/form";
	}

	/**
	 * 상품차원 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimProductCrct/regist.do", method = RequestMethod.POST)
	public String addDmDimProductCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimProductCrctVO dmDimProductCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimProductCrctVO", dmDimProductCrctVO);
			return "dm/dmDimProductCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimProductCrctVO.setRegId(loginVO.getUserId());
		dmDimProductCrctVO.setUpdId(loginVO.getUserId());

		dmDimProductCrctService.registDmDimProductCrct(dmDimProductCrctVO);
		status.setComplete();
		return "forward:/dm/dmDimProductCrct/list.do";
	}

	/**
	 * 상품차원 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimProductCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductCrct/detail.do")
	public String updateDmDimProductCrctView(@RequestParam("sel_prodKey") String prodKey, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimProductCrctVO vo = new DmDimProductCrctVO();
		vo.setProdKey(prodKey);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 dmDimProductCrctVO
		model.addAttribute(retrieveDmDimProductCrct(vo, searchVO));
		return "dm/dmDimProductCrct/form";
	}

	/**
	 * 상품차원 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimProductCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimProductCrctVO retrieveDmDimProductCrct(DmDimProductCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimProductCrctService.retrieveDmDimProductCrct(vo);
	}

	/**
	 * 상품차원 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductCrct/modify.do")
	public String updateDmDimProductCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimProductCrctVO dmDimProductCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimProductCrctVO", dmDimProductCrctVO);
			return "dm/dmDimProductCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimProductCrctVO.setUpdId(loginVO.getUserId());

		dmDimProductCrctService.modifyDmDimProductCrct(dmDimProductCrctVO);
		status.setComplete();
		return "forward:/dm/dmDimProductCrct/list.do";
	}

	/**
	 * 상품차원 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductCrct/remove.do")
	public String deleteDmDimProductCrct(DmDimProductCrctVO dmDimProductCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimProductCrct : " + dmDimProductCrctVO.getProdKey());
		dmDimProductCrctService.removeDmDimProductCrct(dmDimProductCrctVO);
		status.setComplete();
		return "forward:/dm/dmDimProductCrct/list.do";
	}

}
