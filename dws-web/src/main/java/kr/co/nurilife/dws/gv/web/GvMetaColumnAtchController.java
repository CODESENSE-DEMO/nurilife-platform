package kr.co.nurilife.dws.gv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvMetaColumnAtchService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnAtchVO;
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
 * @Class Name : GvMetaColumnAtchController.java
 * @Description : 컬럼메타 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     강민호         최초생성
 * @ 2020.10.18     오지은         CSR-2020-0004 금감원 지적사항 반영
 * @ 2020.12.26     황보람         CSR-2020-0501 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvMetaColumnAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvMetaColumnAtchController.class);

	/** GvMetaColumnAtchService */
	@Resource(name = "gvMetaColumnAtchService")
	private GvMetaColumnAtchService gvMetaColumnAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 컬럼메타 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gv/gvMetaColumnAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvMetaColumnAtch/list.do")
	public String retrieveGvMetaColumnAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = gvMetaColumnAtchService.retrieveGvMetaColumnAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = gvMetaColumnAtchService.retrieveGvMetaColumnAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gv/gvMetaColumnAtch/list";
	}

	/**
	 * 컬럼메타 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvMetaColumnAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnAtch/form.do")
	public String addGvMetaColumnAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("gvMetaColumnAtchVO", new GvMetaColumnAtchVO());
		return "gv/gvMetaColumnAtch/form";
	}

	/**
	 * 컬럼메타 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvMetaColumnAtch/regist.do", method = RequestMethod.POST)
	public String addGvMetaColumnAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvMetaColumnAtchVO gvMetaColumnAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvMetaColumnAtchVO", gvMetaColumnAtchVO);
			return "gv/gvMetaColumnAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvMetaColumnAtchVO.setRegId(loginVO.getUserId());
		gvMetaColumnAtchVO.setUpdId(loginVO.getUserId());

		gvMetaColumnAtchService.registGvMetaColumnAtch(gvMetaColumnAtchVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnAtch/list.do";
	}

	/**
	 * 컬럼메타 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvMetaColumnAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnAtch/detail.do")
	public String updateGvMetaColumnAtchView(@RequestParam("sel_metaNo") String metaNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GvMetaColumnAtchVO vo = new GvMetaColumnAtchVO();
		vo.setMetaNo(metaNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 gvMetaColumnAtchVO
		model.addAttribute(retrieveGvMetaColumnAtch(vo, searchVO));
		return "gv/gvMetaColumnAtch/form";
	}

	/**
	 * 컬럼메타 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("gvMetaColumnAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public GvMetaColumnAtchVO retrieveGvMetaColumnAtch(GvMetaColumnAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return gvMetaColumnAtchService.retrieveGvMetaColumnAtch(vo);
	}

	/**
	 * 컬럼메타 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnAtch/modify.do")
	public String updateGvMetaColumnAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvMetaColumnAtchVO gvMetaColumnAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvMetaColumnAtchVO", gvMetaColumnAtchVO);
			return "gv/gvMetaColumnAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvMetaColumnAtchVO.setUpdId(loginVO.getUserId());

		gvMetaColumnAtchService.modifyGvMetaColumnAtch(gvMetaColumnAtchVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnAtch/list.do";
	}

	/**
	 * 컬럼메타 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnAtch/remove.do")
	public String deleteGvMetaColumnAtch(GvMetaColumnAtchVO gvMetaColumnAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GvMetaColumnAtch : " + gvMetaColumnAtchVO.getMetaNo());
		gvMetaColumnAtchService.removeGvMetaColumnAtch(gvMetaColumnAtchVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnAtch/list.do";
	}

}
