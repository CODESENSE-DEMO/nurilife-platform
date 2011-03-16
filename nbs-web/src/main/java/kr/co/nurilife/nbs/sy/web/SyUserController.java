package kr.co.nurilife.nbs.sy.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.sy.service.SyUserService;
import kr.co.nurilife.nbs.sy.service.SyUserVO;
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
 * @Class Name : SyUserController.java
 * @Description : 사용자 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     박지영         최초생성
 * @ 2022.03.02     황보람         CSR-2022-0603 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SyUserController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyUserController.class);

	/** SyUserService */
	@Resource(name = "syUserService")
	private SyUserService syUserService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 사용자 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sy/syUserList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/syUserList.do")
	public String selectSyUserList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = syUserService.selectSyUserList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = syUserService.selectSyUserListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sy/syUserList";
	}

	/**
	 * 사용자 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syUserRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyUserView.do", method = RequestMethod.GET)
	public String addSyUserView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("syUserVO", new SyUserVO());
		return "sy/syUserRegister";
	}

	/**
	 * 사용자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syUserList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyUser.do", method = RequestMethod.POST)
	public String addSyUser(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyUserVO syUserVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syUserVO", syUserVO);
			return "sy/syUserRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syUserVO.setRegId(loginVO.getUserId());
		syUserVO.setUpdId(loginVO.getUserId());

		syUserService.insertSyUser(syUserVO);
		status.setComplete();
		return "forward:/sy/syUserList.do";
	}

	/**
	 * 사용자 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syUserRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyUserView.do")
	public String updateSyUserView(@RequestParam("sel_userId") String userId, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SyUserVO vo = new SyUserVO();
		vo.setUserId(userId);
		// 변수명은 CoC 에 따라 syUserVO
		model.addAttribute(selectSyUser(vo, searchVO));
		return "sy/syUserRegister";
	}

	/**
	 * 사용자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyUserVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("syUserVO") - 조회한 정보
	 * @exception Exception
	 */
	public SyUserVO selectSyUser(SyUserVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return syUserService.selectSyUser(vo);
	}

	/**
	 * 사용자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syUserList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyUser.do")
	public String updateSyUser(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyUserVO syUserVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syUserVO", syUserVO);
			return "sy/syUserRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syUserVO.setUpdId(loginVO.getUserId());

		syUserService.updateSyUser(syUserVO);
		status.setComplete();
		return "forward:/sy/syUserList.do";
	}

	/**
	 * 사용자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syUserList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/deleteSyUser.do")
	public String deleteSyUser(SyUserVO syUserVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SyUser : " + syUserVO.getUserId());
		syUserService.deleteSyUser(syUserVO);
		status.setComplete();
		return "forward:/sy/syUserList.do";
	}

}
