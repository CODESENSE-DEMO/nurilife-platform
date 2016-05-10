package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaPolicyReissueService;
import kr.co.nurilife.nbs.pa.service.PaPolicyReissueVO;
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
 * @Class Name : PaPolicyReissueController.java
 * @Description : 증권재발행 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.03     최동욱         최초생성
 * @ 2019.09.27     강민호         CSR-2019-0811 상품 개정 반영
 * @ 2021.01.14     강민호         CSR-2021-0302 성능 개선(인덱스 힌트 추가)
 * @ 2024.05.08     최동욱         CSR-2024-0520 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2016.05.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaPolicyReissueController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaPolicyReissueController.class);

	/** PaPolicyReissueService */
	@Resource(name = "paPolicyReissueService")
	private PaPolicyReissueService paPolicyReissueService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 증권재발행 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paPolicyReissue/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paPolicyReissue/list.do")
	public String retrievePaPolicyReissueList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paPolicyReissueService.retrievePaPolicyReissueList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paPolicyReissueService.retrievePaPolicyReissueListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paPolicyReissue/list";
	}

	/**
	 * 증권재발행 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paPolicyReissue/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paPolicyReissue/form.do", method = RequestMethod.GET)
	public String addPaPolicyReissueView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paPolicyReissueVO", new PaPolicyReissueVO());
		return "pa/paPolicyReissue/form";
	}

	/**
	 * 증권재발행을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paPolicyReissue/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paPolicyReissue/regist.do", method = RequestMethod.POST)
	public String addPaPolicyReissue(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaPolicyReissueVO paPolicyReissueVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paPolicyReissueVO", paPolicyReissueVO);
			return "pa/paPolicyReissue/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paPolicyReissueVO.setRegId(loginVO.getUserId());
		paPolicyReissueVO.setUpdId(loginVO.getUserId());

		paPolicyReissueService.registPaPolicyReissue(paPolicyReissueVO);
		status.setComplete();
		return "forward:/pa/paPolicyReissue/list.do";
	}

	/**
	 * 증권재발행 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paPolicyReissue/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paPolicyReissue/detail.do")
	public String updatePaPolicyReissueView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_reissueSeq") String reissueSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaPolicyReissueVO vo = new PaPolicyReissueVO();
		vo.setContNo(contNo);
		vo.setReissueSeq(reissueSeq);
		// 변수명은 CoC 에 따라 paPolicyReissueVO
		model.addAttribute(retrievePaPolicyReissue(vo, searchVO));
		return "pa/paPolicyReissue/form";
	}

	/**
	 * 증권재발행을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaPolicyReissueVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paPolicyReissueVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaPolicyReissueVO retrievePaPolicyReissue(PaPolicyReissueVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paPolicyReissueService.retrievePaPolicyReissue(vo);
	}

	/**
	 * 증권재발행을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paPolicyReissue/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paPolicyReissue/modify.do")
	public String updatePaPolicyReissue(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaPolicyReissueVO paPolicyReissueVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paPolicyReissueVO", paPolicyReissueVO);
			return "pa/paPolicyReissue/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paPolicyReissueVO.setUpdId(loginVO.getUserId());

		paPolicyReissueService.modifyPaPolicyReissue(paPolicyReissueVO);
		status.setComplete();
		return "forward:/pa/paPolicyReissue/list.do";
	}

	/**
	 * 증권재발행을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paPolicyReissue/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paPolicyReissue/remove.do")
	public String deletePaPolicyReissue(PaPolicyReissueVO paPolicyReissueVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaPolicyReissue : " + paPolicyReissueVO.getContNo());
		paPolicyReissueService.removePaPolicyReissue(paPolicyReissueVO);
		status.setComplete();
		return "forward:/pa/paPolicyReissue/list.do";
	}

}
