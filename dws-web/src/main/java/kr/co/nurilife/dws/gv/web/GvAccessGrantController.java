package kr.co.nurilife.dws.gv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvAccessGrantService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantVO;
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
 * @Class Name : GvAccessGrantController.java
 * @Description : 데이터권한 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     김성훈         최초생성
 * @ 2018.01.23     김성훈         CSR-2018-0217 금감원 지적사항 반영
 * @ 2020.07.09     권혁진         CSR-2020-0437 성능 개선(인덱스 힌트 추가)
 * @ 2021.04.21     정수진         CSR-2021-0605 예외처리 보완
 * @ 2022.06.08     김성훈         CSR-2022-0372 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvAccessGrantController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantController.class);

	/** GvAccessGrantService */
	@Resource(name = "gvAccessGrantService")
	private GvAccessGrantService gvAccessGrantService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 데이터권한 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gv/gvAccessGrant/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvAccessGrant/list.do")
	public String retrieveGvAccessGrantList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = gvAccessGrantService.retrieveGvAccessGrantList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = gvAccessGrantService.retrieveGvAccessGrantListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gv/gvAccessGrant/list";
	}

	/**
	 * 데이터권한 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvAccessGrant/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrant/form.do")
	public String addGvAccessGrantView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("gvAccessGrantVO", new GvAccessGrantVO());
		return "gv/gvAccessGrant/form";
	}

	/**
	 * 데이터권한을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrant/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvAccessGrant/regist.do", method = RequestMethod.POST)
	public String addGvAccessGrant(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvAccessGrantVO gvAccessGrantVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvAccessGrantVO", gvAccessGrantVO);
			return "gv/gvAccessGrant/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvAccessGrantVO.setRegId(loginVO.getUserId());
		gvAccessGrantVO.setUpdId(loginVO.getUserId());

		gvAccessGrantService.registGvAccessGrant(gvAccessGrantVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrant/list.do";
	}

	/**
	 * 데이터권한 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvAccessGrant/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrant/detail.do")
	public String updateGvAccessGrantView(@RequestParam("sel_grantNo") String grantNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GvAccessGrantVO vo = new GvAccessGrantVO();
		vo.setGrantNo(grantNo);
		// 변수명은 CoC 에 따라 gvAccessGrantVO
		model.addAttribute(retrieveGvAccessGrant(vo, searchVO));
		return "gv/gvAccessGrant/form";
	}

	/**
	 * 데이터권한을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("gvAccessGrantVO") - 조회한 정보
	 * @exception Exception
	 */
	public GvAccessGrantVO retrieveGvAccessGrant(GvAccessGrantVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return gvAccessGrantService.retrieveGvAccessGrant(vo);
	}

	/**
	 * 데이터권한을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrant/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrant/modify.do")
	public String updateGvAccessGrant(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvAccessGrantVO gvAccessGrantVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvAccessGrantVO", gvAccessGrantVO);
			return "gv/gvAccessGrant/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvAccessGrantVO.setUpdId(loginVO.getUserId());

		gvAccessGrantService.modifyGvAccessGrant(gvAccessGrantVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrant/list.do";
	}

	/**
	 * 데이터권한을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrant/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrant/remove.do")
	public String deleteGvAccessGrant(GvAccessGrantVO gvAccessGrantVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GvAccessGrant : " + gvAccessGrantVO.getGrantNo());
		gvAccessGrantService.removeGvAccessGrant(gvAccessGrantVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrant/list.do";
	}

}
