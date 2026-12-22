package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdNoticeCrctService;
import kr.co.nurilife.cpt.bd.service.BdNoticeCrctVO;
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
 * @Class Name : BdNoticeCrctController.java
 * @Description : 공지사항 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     황보람         최초생성
 * @ 2021.09.10     최동욱         CSR-2021-0043 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdNoticeCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeCrctController.class);

	/** BdNoticeCrctService */
	@Resource(name = "bdNoticeCrctService")
	private BdNoticeCrctService bdNoticeCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 공지사항 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdNoticeCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdNoticeCrct/list.do")
	public String retrieveBdNoticeCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdNoticeCrctService.retrieveBdNoticeCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdNoticeCrctService.retrieveBdNoticeCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdNoticeCrct/list";
	}

	/**
	 * 공지사항 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdNoticeCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeCrct/form.do")
	public String addBdNoticeCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdNoticeCrctVO", new BdNoticeCrctVO());
		return "bd/bdNoticeCrct/form";
	}

	/**
	 * 공지사항 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdNoticeCrct/regist.do", method = RequestMethod.POST)
	public String addBdNoticeCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdNoticeCrctVO bdNoticeCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdNoticeCrctVO", bdNoticeCrctVO);
			return "bd/bdNoticeCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdNoticeCrctVO.setRegId(loginVO.getUserId());
		bdNoticeCrctVO.setUpdId(loginVO.getUserId());

		bdNoticeCrctService.registBdNoticeCrct(bdNoticeCrctVO);
		status.setComplete();
		return "forward:/bd/bdNoticeCrct/list.do";
	}

	/**
	 * 공지사항 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdNoticeCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeCrct/detail.do")
	public String updateBdNoticeCrctView(@RequestParam("sel_noticeNo") String noticeNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdNoticeCrctVO vo = new BdNoticeCrctVO();
		vo.setNoticeNo(noticeNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 bdNoticeCrctVO
		model.addAttribute(retrieveBdNoticeCrct(vo, searchVO));
		return "bd/bdNoticeCrct/form";
	}

	/**
	 * 공지사항 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdNoticeCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdNoticeCrctVO retrieveBdNoticeCrct(BdNoticeCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdNoticeCrctService.retrieveBdNoticeCrct(vo);
	}

	/**
	 * 공지사항 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeCrct/modify.do")
	public String updateBdNoticeCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdNoticeCrctVO bdNoticeCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdNoticeCrctVO", bdNoticeCrctVO);
			return "bd/bdNoticeCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdNoticeCrctVO.setUpdId(loginVO.getUserId());

		bdNoticeCrctService.modifyBdNoticeCrct(bdNoticeCrctVO);
		status.setComplete();
		return "forward:/bd/bdNoticeCrct/list.do";
	}

	/**
	 * 공지사항 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeCrct/remove.do")
	public String deleteBdNoticeCrct(BdNoticeCrctVO bdNoticeCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdNoticeCrct : " + bdNoticeCrctVO.getNoticeNo());
		bdNoticeCrctService.removeBdNoticeCrct(bdNoticeCrctVO);
		status.setComplete();
		return "forward:/bd/bdNoticeCrct/list.do";
	}

}
