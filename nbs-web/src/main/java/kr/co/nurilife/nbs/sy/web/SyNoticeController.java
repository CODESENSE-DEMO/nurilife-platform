package kr.co.nurilife.nbs.sy.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.sy.service.SyNoticeService;
import kr.co.nurilife.nbs.sy.service.SyNoticeVO;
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
 * @Class Name : SyNoticeController.java
 * @Description : 공지사항 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.16     정수진         최초생성
 * @ 2019.09.06     윤태식         CSR-2019-0779 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SyNoticeController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyNoticeController.class);

	/** SyNoticeService */
	@Resource(name = "syNoticeService")
	private SyNoticeService syNoticeService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 공지사항 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sy/syNoticeList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/syNoticeList.do")
	public String selectSyNoticeList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = syNoticeService.selectSyNoticeList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = syNoticeService.selectSyNoticeListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sy/syNoticeList";
	}

	/**
	 * 공지사항 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syNoticeRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyNoticeView.do", method = RequestMethod.GET)
	public String addSyNoticeView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("syNoticeVO", new SyNoticeVO());
		return "sy/syNoticeRegister";
	}

	/**
	 * 공지사항을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syNoticeList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sy/addSyNotice.do", method = RequestMethod.POST)
	public String addSyNotice(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyNoticeVO syNoticeVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syNoticeVO", syNoticeVO);
			return "sy/syNoticeRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syNoticeVO.setRegId(loginVO.getUserId());
		syNoticeVO.setUpdId(loginVO.getUserId());

		syNoticeService.insertSyNotice(syNoticeVO);
		status.setComplete();
		return "forward:/sy/syNoticeList.do";
	}

	/**
	 * 공지사항 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sy/syNoticeRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyNoticeView.do")
	public String updateSyNoticeView(@RequestParam("sel_nttId") String nttId, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SyNoticeVO vo = new SyNoticeVO();
		vo.setNttId(nttId);
		// 변수명은 CoC 에 따라 syNoticeVO
		model.addAttribute(selectSyNotice(vo, searchVO));
		return "sy/syNoticeRegister";
	}

	/**
	 * 공지사항을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyNoticeVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("syNoticeVO") - 조회한 정보
	 * @exception Exception
	 */
	public SyNoticeVO selectSyNotice(SyNoticeVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return syNoticeService.selectSyNotice(vo);
	}

	/**
	 * 공지사항을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syNoticeList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/updateSyNotice.do")
	public String updateSyNotice(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SyNoticeVO syNoticeVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("syNoticeVO", syNoticeVO);
			return "sy/syNoticeRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		syNoticeVO.setUpdId(loginVO.getUserId());

		syNoticeService.updateSyNotice(syNoticeVO);
		status.setComplete();
		return "forward:/sy/syNoticeList.do";
	}

	/**
	 * 공지사항을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sy/syNoticeList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sy/deleteSyNotice.do")
	public String deleteSyNotice(SyNoticeVO syNoticeVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SyNotice : " + syNoticeVO.getNttId());
		syNoticeService.deleteSyNotice(syNoticeVO);
		status.setComplete();
		return "forward:/sy/syNoticeList.do";
	}

}
