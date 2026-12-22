package kr.co.nurilife.dws.gv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvMetaColumnHistService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnHistVO;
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
 * @Class Name : GvMetaColumnHistController.java
 * @Description : 컬럼메타 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     강민호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvMetaColumnHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvMetaColumnHistController.class);

	/** GvMetaColumnHistService */
	@Resource(name = "gvMetaColumnHistService")
	private GvMetaColumnHistService gvMetaColumnHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 컬럼메타 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gv/gvMetaColumnHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvMetaColumnHist/list.do")
	public String retrieveGvMetaColumnHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = gvMetaColumnHistService.retrieveGvMetaColumnHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = gvMetaColumnHistService.retrieveGvMetaColumnHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gv/gvMetaColumnHist/list";
	}

	/**
	 * 컬럼메타 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvMetaColumnHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnHist/form.do")
	public String addGvMetaColumnHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("gvMetaColumnHistVO", new GvMetaColumnHistVO());
		return "gv/gvMetaColumnHist/form";
	}

	/**
	 * 컬럼메타 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvMetaColumnHist/regist.do", method = RequestMethod.POST)
	public String addGvMetaColumnHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvMetaColumnHistVO gvMetaColumnHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvMetaColumnHistVO", gvMetaColumnHistVO);
			return "gv/gvMetaColumnHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvMetaColumnHistVO.setRegId(loginVO.getUserId());
		gvMetaColumnHistVO.setUpdId(loginVO.getUserId());

		gvMetaColumnHistService.registGvMetaColumnHist(gvMetaColumnHistVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnHist/list.do";
	}

	/**
	 * 컬럼메타 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvMetaColumnHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnHist/detail.do")
	public String updateGvMetaColumnHistView(@RequestParam("sel_metaNo") String metaNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GvMetaColumnHistVO vo = new GvMetaColumnHistVO();
		vo.setMetaNo(metaNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 gvMetaColumnHistVO
		model.addAttribute(retrieveGvMetaColumnHist(vo, searchVO));
		return "gv/gvMetaColumnHist/form";
	}

	/**
	 * 컬럼메타 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("gvMetaColumnHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public GvMetaColumnHistVO retrieveGvMetaColumnHist(GvMetaColumnHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return gvMetaColumnHistService.retrieveGvMetaColumnHist(vo);
	}

	/**
	 * 컬럼메타 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnHist/modify.do")
	public String updateGvMetaColumnHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvMetaColumnHistVO gvMetaColumnHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvMetaColumnHistVO", gvMetaColumnHistVO);
			return "gv/gvMetaColumnHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvMetaColumnHistVO.setUpdId(loginVO.getUserId());

		gvMetaColumnHistService.modifyGvMetaColumnHist(gvMetaColumnHistVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnHist/list.do";
	}

	/**
	 * 컬럼메타 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnHist/remove.do")
	public String deleteGvMetaColumnHist(GvMetaColumnHistVO gvMetaColumnHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GvMetaColumnHist : " + gvMetaColumnHistVO.getMetaNo());
		gvMetaColumnHistService.removeGvMetaColumnHist(gvMetaColumnHistVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnHist/list.do";
	}

}
