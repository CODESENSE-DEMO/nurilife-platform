package kr.co.nurilife.dws.gv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvAccessGrantNotiService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantNotiVO;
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
 * @Class Name : GvAccessGrantNotiController.java
 * @Description : 데이터권한 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     조은비         최초생성
 * @ 2018.09.20     정수진         CSR-2018-0393 상품 개정 반영
 * @ 2019.12.17     한승우         CSR-2019-0368 개인정보 마스킹 적용
 * @ 2022.06.18     조은비         CSR-2022-0107 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvAccessGrantNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantNotiController.class);

	/** GvAccessGrantNotiService */
	@Resource(name = "gvAccessGrantNotiService")
	private GvAccessGrantNotiService gvAccessGrantNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 데이터권한 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gv/gvAccessGrantNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvAccessGrantNoti/list.do")
	public String retrieveGvAccessGrantNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = gvAccessGrantNotiService.retrieveGvAccessGrantNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = gvAccessGrantNotiService.retrieveGvAccessGrantNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gv/gvAccessGrantNoti/list";
	}

	/**
	 * 데이터권한 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvAccessGrantNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantNoti/form.do")
	public String addGvAccessGrantNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("gvAccessGrantNotiVO", new GvAccessGrantNotiVO());
		return "gv/gvAccessGrantNoti/form";
	}

	/**
	 * 데이터권한 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvAccessGrantNoti/regist.do", method = RequestMethod.POST)
	public String addGvAccessGrantNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvAccessGrantNotiVO gvAccessGrantNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvAccessGrantNotiVO", gvAccessGrantNotiVO);
			return "gv/gvAccessGrantNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvAccessGrantNotiVO.setRegId(loginVO.getUserId());
		gvAccessGrantNotiVO.setUpdId(loginVO.getUserId());

		gvAccessGrantNotiService.registGvAccessGrantNoti(gvAccessGrantNotiVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantNoti/list.do";
	}

	/**
	 * 데이터권한 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvAccessGrantNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantNoti/detail.do")
	public String updateGvAccessGrantNotiView(@RequestParam("sel_grantNo") String grantNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GvAccessGrantNotiVO vo = new GvAccessGrantNotiVO();
		vo.setGrantNo(grantNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 gvAccessGrantNotiVO
		model.addAttribute(retrieveGvAccessGrantNoti(vo, searchVO));
		return "gv/gvAccessGrantNoti/form";
	}

	/**
	 * 데이터권한 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("gvAccessGrantNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public GvAccessGrantNotiVO retrieveGvAccessGrantNoti(GvAccessGrantNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return gvAccessGrantNotiService.retrieveGvAccessGrantNoti(vo);
	}

	/**
	 * 데이터권한 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantNoti/modify.do")
	public String updateGvAccessGrantNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvAccessGrantNotiVO gvAccessGrantNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvAccessGrantNotiVO", gvAccessGrantNotiVO);
			return "gv/gvAccessGrantNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvAccessGrantNotiVO.setUpdId(loginVO.getUserId());

		gvAccessGrantNotiService.modifyGvAccessGrantNoti(gvAccessGrantNotiVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantNoti/list.do";
	}

	/**
	 * 데이터권한 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantNoti/remove.do")
	public String deleteGvAccessGrantNoti(GvAccessGrantNotiVO gvAccessGrantNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GvAccessGrantNoti : " + gvAccessGrantNotiVO.getGrantNo());
		gvAccessGrantNotiService.removeGvAccessGrantNoti(gvAccessGrantNotiVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantNoti/list.do";
	}

}
