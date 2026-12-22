package kr.co.nurilife.dws.gv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvMetaColumnService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnVO;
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
 * @Class Name : GvMetaColumnController.java
 * @Description : 컬럼메타 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     최동욱         최초생성
 * @ 2018.10.17     임재현         CSR-2018-0344 조회조건 추가
 * @ 2021.03.23     조은비         CSR-2021-0814 정렬순서 변경
 * @ 2023.03.23     황보람         CSR-2023-0596 불필요 로그 정리
 * @ 2024.12.19     장혜린         CSR-2024-0351 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvMetaColumnController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvMetaColumnController.class);

	/** GvMetaColumnService */
	@Resource(name = "gvMetaColumnService")
	private GvMetaColumnService gvMetaColumnService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 컬럼메타 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gv/gvMetaColumn/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvMetaColumn/list.do")
	public String retrieveGvMetaColumnList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = gvMetaColumnService.retrieveGvMetaColumnList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = gvMetaColumnService.retrieveGvMetaColumnListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gv/gvMetaColumn/list";
	}

	/**
	 * 컬럼메타 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvMetaColumn/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumn/form.do")
	public String addGvMetaColumnView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("gvMetaColumnVO", new GvMetaColumnVO());
		return "gv/gvMetaColumn/form";
	}

	/**
	 * 컬럼메타을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumn/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvMetaColumn/regist.do", method = RequestMethod.POST)
	public String addGvMetaColumn(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvMetaColumnVO gvMetaColumnVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvMetaColumnVO", gvMetaColumnVO);
			return "gv/gvMetaColumn/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvMetaColumnVO.setRegId(loginVO.getUserId());
		gvMetaColumnVO.setUpdId(loginVO.getUserId());

		gvMetaColumnService.registGvMetaColumn(gvMetaColumnVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumn/list.do";
	}

	/**
	 * 컬럼메타 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvMetaColumn/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumn/detail.do")
	public String updateGvMetaColumnView(@RequestParam("sel_metaNo") String metaNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GvMetaColumnVO vo = new GvMetaColumnVO();
		vo.setMetaNo(metaNo);
		// 변수명은 CoC 에 따라 gvMetaColumnVO
		model.addAttribute(retrieveGvMetaColumn(vo, searchVO));
		return "gv/gvMetaColumn/form";
	}

	/**
	 * 컬럼메타을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("gvMetaColumnVO") - 조회한 정보
	 * @exception Exception
	 */
	public GvMetaColumnVO retrieveGvMetaColumn(GvMetaColumnVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return gvMetaColumnService.retrieveGvMetaColumn(vo);
	}

	/**
	 * 컬럼메타을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumn/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumn/modify.do")
	public String updateGvMetaColumn(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvMetaColumnVO gvMetaColumnVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvMetaColumnVO", gvMetaColumnVO);
			return "gv/gvMetaColumn/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvMetaColumnVO.setUpdId(loginVO.getUserId());

		gvMetaColumnService.modifyGvMetaColumn(gvMetaColumnVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumn/list.do";
	}

	/**
	 * 컬럼메타을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumn/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumn/remove.do")
	public String deleteGvMetaColumn(GvMetaColumnVO gvMetaColumnVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GvMetaColumn : " + gvMetaColumnVO.getMetaNo());
		gvMetaColumnService.removeGvMetaColumn(gvMetaColumnVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumn/list.do";
	}

}
