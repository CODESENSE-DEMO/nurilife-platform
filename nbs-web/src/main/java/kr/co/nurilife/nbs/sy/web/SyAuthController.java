package kr.co.nurilife.nbs.sy.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.sy.service.SyAuthService;
import kr.co.nurilife.nbs.sy.service.SyAuthVO;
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
 * @Class Name : SyAuthController.java
 * @Description : 권한 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.19     장혜린         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SyAuthController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyAuthController.class);

	/** SyAuthService */
	@Resource(name = "syAuthService")
	private SyAuthService syAuthService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 권한 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sy/syAuthList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/syAuthList.do")
	public String selectSyAuthList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = syAuthService.selectSyAuthList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = syAuthService.selectSyAuthListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sy/syAuthList";
	}

	/**
	 * 권한 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syAuthRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyAuthView.do", method = RequestMethod.GET)
	public String addSyAuthView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("syAuthVO", new SyAuthVO());
		return "sy/syAuthRegister";
	}

	/**
	 * 권한을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syAuthList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyAuth.do", method = RequestMethod.POST)
	public String addSyAuth(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyAuthVO syAuthVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syAuthVO", syAuthVO);
			return "sy/syAuthRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syAuthVO.setRegId(loginVO.getUserId());
		syAuthVO.setUpdId(loginVO.getUserId());

		syAuthService.insertSyAuth(syAuthVO);
		status.setComplete();
		return "forward:/sy/syAuthList.do";
	}

	/**
	 * 권한 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syAuthRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyAuthView.do")
	public String updateSyAuthView(@RequestParam("sel_authCd") String authCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SyAuthVO vo = new SyAuthVO();
		vo.setAuthCd(authCd);
		// 변수명은 CoC 에 따라 syAuthVO
		model.addAttribute(selectSyAuth(vo, searchVO));
		return "sy/syAuthRegister";
	}

	/**
	 * 권한을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyAuthVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("syAuthVO") - 조회한 정보
	 * @exception Exception
	 */
	public SyAuthVO selectSyAuth(SyAuthVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return syAuthService.selectSyAuth(vo);
	}

	/**
	 * 권한을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syAuthList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyAuth.do")
	public String updateSyAuth(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyAuthVO syAuthVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syAuthVO", syAuthVO);
			return "sy/syAuthRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syAuthVO.setUpdId(loginVO.getUserId());

		syAuthService.updateSyAuth(syAuthVO);
		status.setComplete();
		return "forward:/sy/syAuthList.do";
	}

	/**
	 * 권한을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syAuthList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/deleteSyAuth.do")
	public String deleteSyAuth(SyAuthVO syAuthVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SyAuth : " + syAuthVO.getAuthCd());
		syAuthService.deleteSyAuth(syAuthVO);
		status.setComplete();
		return "forward:/sy/syAuthList.do";
	}

}
