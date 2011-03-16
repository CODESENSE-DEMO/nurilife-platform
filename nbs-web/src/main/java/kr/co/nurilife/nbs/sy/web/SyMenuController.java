package kr.co.nurilife.nbs.sy.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.sy.service.SyMenuService;
import kr.co.nurilife.nbs.sy.service.SyMenuVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : SyMenuController.java
 * @Description : 메뉴 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     강민호         최초생성
 * @ 2017.04.25     임재현         CSR-2017-0716 신규 상품 대응
 * @ 2018.03.14     최동욱         CSR-2018-0130 컬럼 추가에 따른 수정
 * @ 2021.12.14     한승우         CSR-2021-0200 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SyMenuController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyMenuController.class);

	/** SyMenuService */
	@Resource(name = "syMenuService")
	private SyMenuService syMenuService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 메뉴 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sy/syMenuList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/syMenuList.do")
	public String selectSyMenuList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = syMenuService.selectSyMenuList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = syMenuService.selectSyMenuListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sy/syMenuList";
	}

	/**
	 * 메뉴 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syMenuRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyMenuView.do", method = RequestMethod.GET)
	public String addSyMenuView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("syMenuVO", new SyMenuVO());
		return "sy/syMenuRegister";
	}

	/**
	 * 메뉴을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syMenuList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyMenu.do", method = RequestMethod.POST)
	public String addSyMenu(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyMenuVO syMenuVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syMenuVO", syMenuVO);
			return "sy/syMenuRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syMenuVO.setRegId(loginVO.getUserId());
		syMenuVO.setUpdId(loginVO.getUserId());

		syMenuService.insertSyMenu(syMenuVO);
		status.setComplete();
		return "forward:/sy/syMenuList.do";
	}

	/**
	 * 메뉴 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syMenuRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyMenuView.do")
	public String updateSyMenuView(@RequestParam("sel_menuNo") String menuNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SyMenuVO vo = new SyMenuVO();
		vo.setMenuNo(menuNo);
		// 변수명은 CoC 에 따라 syMenuVO
		model.addAttribute(selectSyMenu(vo, searchVO));
		return "sy/syMenuRegister";
	}

	/**
	 * 메뉴을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyMenuVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("syMenuVO") - 조회한 정보
	 * @exception Exception
	 */
	public SyMenuVO selectSyMenu(SyMenuVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return syMenuService.selectSyMenu(vo);
	}

	/**
	 * 메뉴을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syMenuList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyMenu.do")
	public String updateSyMenu(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyMenuVO syMenuVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syMenuVO", syMenuVO);
			return "sy/syMenuRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syMenuVO.setUpdId(loginVO.getUserId());

		syMenuService.updateSyMenu(syMenuVO);
		status.setComplete();
		return "forward:/sy/syMenuList.do";
	}

	/**
	 * 메뉴을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syMenuList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/deleteSyMenu.do")
	public String deleteSyMenu(SyMenuVO syMenuVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SyMenu : " + syMenuVO.getMenuNo());
		syMenuService.deleteSyMenu(syMenuVO);
		status.setComplete();
		return "forward:/sy/syMenuList.do";
	}

}
