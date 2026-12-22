package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdNoticeHistService;
import kr.co.nurilife.cpt.bd.service.BdNoticeHistVO;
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
 * @Class Name : BdNoticeHistController.java
 * @Description : 공지사항 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     박지영         최초생성
 * @ 2020.07.11     오지은         CSR-2020-0270 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdNoticeHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeHistController.class);

	/** BdNoticeHistService */
	@Resource(name = "bdNoticeHistService")
	private BdNoticeHistService bdNoticeHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 공지사항 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdNoticeHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdNoticeHist/list.do")
	public String retrieveBdNoticeHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdNoticeHistService.retrieveBdNoticeHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdNoticeHistService.retrieveBdNoticeHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdNoticeHist/list";
	}

	/**
	 * 공지사항 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdNoticeHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeHist/form.do")
	public String addBdNoticeHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdNoticeHistVO", new BdNoticeHistVO());
		return "bd/bdNoticeHist/form";
	}

	/**
	 * 공지사항 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdNoticeHist/regist.do", method = RequestMethod.POST)
	public String addBdNoticeHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdNoticeHistVO bdNoticeHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdNoticeHistVO", bdNoticeHistVO);
			return "bd/bdNoticeHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdNoticeHistVO.setRegId(loginVO.getUserId());
		bdNoticeHistVO.setUpdId(loginVO.getUserId());

		bdNoticeHistService.registBdNoticeHist(bdNoticeHistVO);
		status.setComplete();
		return "forward:/bd/bdNoticeHist/list.do";
	}

	/**
	 * 공지사항 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdNoticeHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeHist/detail.do")
	public String updateBdNoticeHistView(@RequestParam("sel_noticeNo") String noticeNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdNoticeHistVO vo = new BdNoticeHistVO();
		vo.setNoticeNo(noticeNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 bdNoticeHistVO
		model.addAttribute(retrieveBdNoticeHist(vo, searchVO));
		return "bd/bdNoticeHist/form";
	}

	/**
	 * 공지사항 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdNoticeHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdNoticeHistVO retrieveBdNoticeHist(BdNoticeHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdNoticeHistService.retrieveBdNoticeHist(vo);
	}

	/**
	 * 공지사항 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeHist/modify.do")
	public String updateBdNoticeHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdNoticeHistVO bdNoticeHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdNoticeHistVO", bdNoticeHistVO);
			return "bd/bdNoticeHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdNoticeHistVO.setUpdId(loginVO.getUserId());

		bdNoticeHistService.modifyBdNoticeHist(bdNoticeHistVO);
		status.setComplete();
		return "forward:/bd/bdNoticeHist/list.do";
	}

	/**
	 * 공지사항 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeHist/remove.do")
	public String deleteBdNoticeHist(BdNoticeHistVO bdNoticeHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdNoticeHist : " + bdNoticeHistVO.getNoticeNo());
		bdNoticeHistService.removeBdNoticeHist(bdNoticeHistVO);
		status.setComplete();
		return "forward:/bd/bdNoticeHist/list.do";
	}

}
