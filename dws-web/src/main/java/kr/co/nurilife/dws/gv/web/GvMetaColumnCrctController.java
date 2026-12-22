package kr.co.nurilife.dws.gv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvMetaColumnCrctService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnCrctVO;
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
 * @Class Name : GvMetaColumnCrctController.java
 * @Description : 컬럼메타 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     신미경         최초생성
 * @ 2019.09.16     강민호         CSR-2019-0732 성능 개선(인덱스 힌트 추가)
 * @ 2020.06.04     임재현         CSR-2020-0130 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvMetaColumnCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvMetaColumnCrctController.class);

	/** GvMetaColumnCrctService */
	@Resource(name = "gvMetaColumnCrctService")
	private GvMetaColumnCrctService gvMetaColumnCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 컬럼메타 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gv/gvMetaColumnCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvMetaColumnCrct/list.do")
	public String retrieveGvMetaColumnCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = gvMetaColumnCrctService.retrieveGvMetaColumnCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = gvMetaColumnCrctService.retrieveGvMetaColumnCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gv/gvMetaColumnCrct/list";
	}

	/**
	 * 컬럼메타 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvMetaColumnCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnCrct/form.do")
	public String addGvMetaColumnCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("gvMetaColumnCrctVO", new GvMetaColumnCrctVO());
		return "gv/gvMetaColumnCrct/form";
	}

	/**
	 * 컬럼메타 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvMetaColumnCrct/regist.do", method = RequestMethod.POST)
	public String addGvMetaColumnCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvMetaColumnCrctVO gvMetaColumnCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvMetaColumnCrctVO", gvMetaColumnCrctVO);
			return "gv/gvMetaColumnCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvMetaColumnCrctVO.setRegId(loginVO.getUserId());
		gvMetaColumnCrctVO.setUpdId(loginVO.getUserId());

		gvMetaColumnCrctService.registGvMetaColumnCrct(gvMetaColumnCrctVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnCrct/list.do";
	}

	/**
	 * 컬럼메타 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvMetaColumnCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnCrct/detail.do")
	public String updateGvMetaColumnCrctView(@RequestParam("sel_metaNo") String metaNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GvMetaColumnCrctVO vo = new GvMetaColumnCrctVO();
		vo.setMetaNo(metaNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 gvMetaColumnCrctVO
		model.addAttribute(retrieveGvMetaColumnCrct(vo, searchVO));
		return "gv/gvMetaColumnCrct/form";
	}

	/**
	 * 컬럼메타 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("gvMetaColumnCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public GvMetaColumnCrctVO retrieveGvMetaColumnCrct(GvMetaColumnCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return gvMetaColumnCrctService.retrieveGvMetaColumnCrct(vo);
	}

	/**
	 * 컬럼메타 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnCrct/modify.do")
	public String updateGvMetaColumnCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvMetaColumnCrctVO gvMetaColumnCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvMetaColumnCrctVO", gvMetaColumnCrctVO);
			return "gv/gvMetaColumnCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvMetaColumnCrctVO.setUpdId(loginVO.getUserId());

		gvMetaColumnCrctService.modifyGvMetaColumnCrct(gvMetaColumnCrctVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnCrct/list.do";
	}

	/**
	 * 컬럼메타 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnCrct/remove.do")
	public String deleteGvMetaColumnCrct(GvMetaColumnCrctVO gvMetaColumnCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GvMetaColumnCrct : " + gvMetaColumnCrctVO.getMetaNo());
		gvMetaColumnCrctService.removeGvMetaColumnCrct(gvMetaColumnCrctVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnCrct/list.do";
	}

}
