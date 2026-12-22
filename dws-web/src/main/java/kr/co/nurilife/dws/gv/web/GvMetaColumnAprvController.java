package kr.co.nurilife.dws.gv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvMetaColumnAprvService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnAprvVO;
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
 * @Class Name : GvMetaColumnAprvController.java
 * @Description : 컬럼메타 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     장혜린         최초생성
 * @ 2019.10.22     한승우         CSR-2019-0659 개인정보 마스킹 적용
 * @ 2021.01.10     김성훈         CSR-2021-0538 페이징 오류 수정
 * @ 2023.01.19     권혁진         CSR-2023-0758 페이징 오류 수정
 * @ 2023.01.24     이정민         CSR-2023-0215 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvMetaColumnAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvMetaColumnAprvController.class);

	/** GvMetaColumnAprvService */
	@Resource(name = "gvMetaColumnAprvService")
	private GvMetaColumnAprvService gvMetaColumnAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 컬럼메타 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gv/gvMetaColumnAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvMetaColumnAprv/list.do")
	public String retrieveGvMetaColumnAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = gvMetaColumnAprvService.retrieveGvMetaColumnAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = gvMetaColumnAprvService.retrieveGvMetaColumnAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gv/gvMetaColumnAprv/list";
	}

	/**
	 * 컬럼메타 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvMetaColumnAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnAprv/form.do")
	public String addGvMetaColumnAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("gvMetaColumnAprvVO", new GvMetaColumnAprvVO());
		return "gv/gvMetaColumnAprv/form";
	}

	/**
	 * 컬럼메타 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvMetaColumnAprv/regist.do", method = RequestMethod.POST)
	public String addGvMetaColumnAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvMetaColumnAprvVO gvMetaColumnAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvMetaColumnAprvVO", gvMetaColumnAprvVO);
			return "gv/gvMetaColumnAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvMetaColumnAprvVO.setRegId(loginVO.getUserId());
		gvMetaColumnAprvVO.setUpdId(loginVO.getUserId());

		gvMetaColumnAprvService.registGvMetaColumnAprv(gvMetaColumnAprvVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnAprv/list.do";
	}

	/**
	 * 컬럼메타 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvMetaColumnAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnAprv/detail.do")
	public String updateGvMetaColumnAprvView(@RequestParam("sel_metaNo") String metaNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GvMetaColumnAprvVO vo = new GvMetaColumnAprvVO();
		vo.setMetaNo(metaNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 gvMetaColumnAprvVO
		model.addAttribute(retrieveGvMetaColumnAprv(vo, searchVO));
		return "gv/gvMetaColumnAprv/form";
	}

	/**
	 * 컬럼메타 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("gvMetaColumnAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public GvMetaColumnAprvVO retrieveGvMetaColumnAprv(GvMetaColumnAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return gvMetaColumnAprvService.retrieveGvMetaColumnAprv(vo);
	}

	/**
	 * 컬럼메타 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnAprv/modify.do")
	public String updateGvMetaColumnAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvMetaColumnAprvVO gvMetaColumnAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvMetaColumnAprvVO", gvMetaColumnAprvVO);
			return "gv/gvMetaColumnAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvMetaColumnAprvVO.setUpdId(loginVO.getUserId());

		gvMetaColumnAprvService.modifyGvMetaColumnAprv(gvMetaColumnAprvVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnAprv/list.do";
	}

	/**
	 * 컬럼메타 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvMetaColumnAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvMetaColumnAprv/remove.do")
	public String deleteGvMetaColumnAprv(GvMetaColumnAprvVO gvMetaColumnAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GvMetaColumnAprv : " + gvMetaColumnAprvVO.getMetaNo());
		gvMetaColumnAprvService.removeGvMetaColumnAprv(gvMetaColumnAprvVO);
		status.setComplete();
		return "forward:/gv/gvMetaColumnAprv/list.do";
	}

}
