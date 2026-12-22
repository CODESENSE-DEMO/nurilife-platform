package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdNoticeAprvService;
import kr.co.nurilife.cpt.bd.service.BdNoticeAprvVO;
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
 * @Class Name : BdNoticeAprvController.java
 * @Description : 공지사항 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     강민호         최초생성
 * @ 2020.07.18     한승우         CSR-2020-0340 정렬순서 변경
 * @ 2023.01.26     권혁진         CSR-2023-0410 상품 개정 반영
 * @ 2023.09.17     박지영         CSR-2023-0837 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdNoticeAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeAprvController.class);

	/** BdNoticeAprvService */
	@Resource(name = "bdNoticeAprvService")
	private BdNoticeAprvService bdNoticeAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 공지사항 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdNoticeAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdNoticeAprv/list.do")
	public String retrieveBdNoticeAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdNoticeAprvService.retrieveBdNoticeAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdNoticeAprvService.retrieveBdNoticeAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdNoticeAprv/list";
	}

	/**
	 * 공지사항 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdNoticeAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeAprv/form.do")
	public String addBdNoticeAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdNoticeAprvVO", new BdNoticeAprvVO());
		return "bd/bdNoticeAprv/form";
	}

	/**
	 * 공지사항 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdNoticeAprv/regist.do", method = RequestMethod.POST)
	public String addBdNoticeAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdNoticeAprvVO bdNoticeAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdNoticeAprvVO", bdNoticeAprvVO);
			return "bd/bdNoticeAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdNoticeAprvVO.setRegId(loginVO.getUserId());
		bdNoticeAprvVO.setUpdId(loginVO.getUserId());

		bdNoticeAprvService.registBdNoticeAprv(bdNoticeAprvVO);
		status.setComplete();
		return "forward:/bd/bdNoticeAprv/list.do";
	}

	/**
	 * 공지사항 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdNoticeAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeAprv/detail.do")
	public String updateBdNoticeAprvView(@RequestParam("sel_noticeNo") String noticeNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdNoticeAprvVO vo = new BdNoticeAprvVO();
		vo.setNoticeNo(noticeNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 bdNoticeAprvVO
		model.addAttribute(retrieveBdNoticeAprv(vo, searchVO));
		return "bd/bdNoticeAprv/form";
	}

	/**
	 * 공지사항 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdNoticeAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdNoticeAprvVO retrieveBdNoticeAprv(BdNoticeAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdNoticeAprvService.retrieveBdNoticeAprv(vo);
	}

	/**
	 * 공지사항 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeAprv/modify.do")
	public String updateBdNoticeAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdNoticeAprvVO bdNoticeAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdNoticeAprvVO", bdNoticeAprvVO);
			return "bd/bdNoticeAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdNoticeAprvVO.setUpdId(loginVO.getUserId());

		bdNoticeAprvService.modifyBdNoticeAprv(bdNoticeAprvVO);
		status.setComplete();
		return "forward:/bd/bdNoticeAprv/list.do";
	}

	/**
	 * 공지사항 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeAprv/remove.do")
	public String deleteBdNoticeAprv(BdNoticeAprvVO bdNoticeAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdNoticeAprv : " + bdNoticeAprvVO.getNoticeNo());
		bdNoticeAprvService.removeBdNoticeAprv(bdNoticeAprvVO);
		status.setComplete();
		return "forward:/bd/bdNoticeAprv/list.do";
	}

}
