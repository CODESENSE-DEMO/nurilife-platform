package kr.co.nurilife.dws.gv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvAccessGrantTrgtService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantTrgtVO;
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
 * @Class Name : GvAccessGrantTrgtController.java
 * @Description : 데이터권한 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     장혜린         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvAccessGrantTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantTrgtController.class);

	/** GvAccessGrantTrgtService */
	@Resource(name = "gvAccessGrantTrgtService")
	private GvAccessGrantTrgtService gvAccessGrantTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 데이터권한 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gv/gvAccessGrantTrgt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvAccessGrantTrgt/list.do")
	public String retrieveGvAccessGrantTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = gvAccessGrantTrgtService.retrieveGvAccessGrantTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = gvAccessGrantTrgtService.retrieveGvAccessGrantTrgtListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gv/gvAccessGrantTrgt/list";
	}

	/**
	 * 데이터권한 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvAccessGrantTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantTrgt/form.do")
	public String addGvAccessGrantTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("gvAccessGrantTrgtVO", new GvAccessGrantTrgtVO());
		return "gv/gvAccessGrantTrgt/form";
	}

	/**
	 * 데이터권한 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvAccessGrantTrgt/regist.do", method = RequestMethod.POST)
	public String addGvAccessGrantTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvAccessGrantTrgtVO gvAccessGrantTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvAccessGrantTrgtVO", gvAccessGrantTrgtVO);
			return "gv/gvAccessGrantTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvAccessGrantTrgtVO.setRegId(loginVO.getUserId());
		gvAccessGrantTrgtVO.setUpdId(loginVO.getUserId());

		gvAccessGrantTrgtService.registGvAccessGrantTrgt(gvAccessGrantTrgtVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantTrgt/list.do";
	}

	/**
	 * 데이터권한 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvAccessGrantTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantTrgt/detail.do")
	public String updateGvAccessGrantTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GvAccessGrantTrgtVO vo = new GvAccessGrantTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 gvAccessGrantTrgtVO
		model.addAttribute(retrieveGvAccessGrantTrgt(vo, searchVO));
		return "gv/gvAccessGrantTrgt/form";
	}

	/**
	 * 데이터권한 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("gvAccessGrantTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public GvAccessGrantTrgtVO retrieveGvAccessGrantTrgt(GvAccessGrantTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return gvAccessGrantTrgtService.retrieveGvAccessGrantTrgt(vo);
	}

	/**
	 * 데이터권한 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantTrgt/modify.do")
	public String updateGvAccessGrantTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvAccessGrantTrgtVO gvAccessGrantTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvAccessGrantTrgtVO", gvAccessGrantTrgtVO);
			return "gv/gvAccessGrantTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvAccessGrantTrgtVO.setUpdId(loginVO.getUserId());

		gvAccessGrantTrgtService.modifyGvAccessGrantTrgt(gvAccessGrantTrgtVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantTrgt/list.do";
	}

	/**
	 * 데이터권한 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantTrgt/remove.do")
	public String deleteGvAccessGrantTrgt(GvAccessGrantTrgtVO gvAccessGrantTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GvAccessGrantTrgt : " + gvAccessGrantTrgtVO.getExtrDt());
		gvAccessGrantTrgtService.removeGvAccessGrantTrgt(gvAccessGrantTrgtVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantTrgt/list.do";
	}

}
