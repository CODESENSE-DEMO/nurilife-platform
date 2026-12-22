package kr.co.nurilife.dws.gv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvAccessGrantAprvService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantAprvVO;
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
 * @Class Name : GvAccessGrantAprvController.java
 * @Description : 데이터권한 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     임재현         최초생성
 * @ 2018.05.25     권혁진         CSR-2018-0734 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvAccessGrantAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantAprvController.class);

	/** GvAccessGrantAprvService */
	@Resource(name = "gvAccessGrantAprvService")
	private GvAccessGrantAprvService gvAccessGrantAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 데이터권한 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gv/gvAccessGrantAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvAccessGrantAprv/list.do")
	public String retrieveGvAccessGrantAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = gvAccessGrantAprvService.retrieveGvAccessGrantAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = gvAccessGrantAprvService.retrieveGvAccessGrantAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gv/gvAccessGrantAprv/list";
	}

	/**
	 * 데이터권한 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvAccessGrantAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantAprv/form.do")
	public String addGvAccessGrantAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("gvAccessGrantAprvVO", new GvAccessGrantAprvVO());
		return "gv/gvAccessGrantAprv/form";
	}

	/**
	 * 데이터권한 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvAccessGrantAprv/regist.do", method = RequestMethod.POST)
	public String addGvAccessGrantAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvAccessGrantAprvVO gvAccessGrantAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvAccessGrantAprvVO", gvAccessGrantAprvVO);
			return "gv/gvAccessGrantAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvAccessGrantAprvVO.setRegId(loginVO.getUserId());
		gvAccessGrantAprvVO.setUpdId(loginVO.getUserId());

		gvAccessGrantAprvService.registGvAccessGrantAprv(gvAccessGrantAprvVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantAprv/list.do";
	}

	/**
	 * 데이터권한 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvAccessGrantAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantAprv/detail.do")
	public String updateGvAccessGrantAprvView(@RequestParam("sel_grantNo") String grantNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GvAccessGrantAprvVO vo = new GvAccessGrantAprvVO();
		vo.setGrantNo(grantNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 gvAccessGrantAprvVO
		model.addAttribute(retrieveGvAccessGrantAprv(vo, searchVO));
		return "gv/gvAccessGrantAprv/form";
	}

	/**
	 * 데이터권한 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("gvAccessGrantAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public GvAccessGrantAprvVO retrieveGvAccessGrantAprv(GvAccessGrantAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return gvAccessGrantAprvService.retrieveGvAccessGrantAprv(vo);
	}

	/**
	 * 데이터권한 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantAprv/modify.do")
	public String updateGvAccessGrantAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvAccessGrantAprvVO gvAccessGrantAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvAccessGrantAprvVO", gvAccessGrantAprvVO);
			return "gv/gvAccessGrantAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvAccessGrantAprvVO.setUpdId(loginVO.getUserId());

		gvAccessGrantAprvService.modifyGvAccessGrantAprv(gvAccessGrantAprvVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantAprv/list.do";
	}

	/**
	 * 데이터권한 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantAprv/remove.do")
	public String deleteGvAccessGrantAprv(GvAccessGrantAprvVO gvAccessGrantAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GvAccessGrantAprv : " + gvAccessGrantAprvVO.getGrantNo());
		gvAccessGrantAprvService.removeGvAccessGrantAprv(gvAccessGrantAprvVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantAprv/list.do";
	}

}
