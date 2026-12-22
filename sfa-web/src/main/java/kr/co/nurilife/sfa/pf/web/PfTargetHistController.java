package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfTargetHistService;
import kr.co.nurilife.sfa.pf.service.PfTargetHistVO;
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
 * @Class Name : PfTargetHistController.java
 * @Description : 영업목표 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     임재현         최초생성
 * @ 2016.07.22     정수진         CSR-2016-0349 권한 체크 추가
 * @ 2017.02.26     이정민         CSR-2017-0650 성능 개선(인덱스 힌트 추가)
 * @ 2019.06.27     윤태식         CSR-2019-0134 신규 상품 대응
 * @ 2021.11.11     최동욱         CSR-2021-0217 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfTargetHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetHistController.class);

	/** PfTargetHistService */
	@Resource(name = "pfTargetHistService")
	private PfTargetHistService pfTargetHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 영업목표 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfTargetHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfTargetHist/list.do")
	public String retrievePfTargetHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfTargetHistService.retrievePfTargetHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfTargetHistService.retrievePfTargetHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfTargetHist/list";
	}

	/**
	 * 영업목표 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfTargetHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetHist/form.do")
	public String addPfTargetHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfTargetHistVO", new PfTargetHistVO());
		return "pf/pfTargetHist/form";
	}

	/**
	 * 영업목표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfTargetHist/regist.do", method = RequestMethod.POST)
	public String addPfTargetHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfTargetHistVO pfTargetHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfTargetHistVO", pfTargetHistVO);
			return "pf/pfTargetHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfTargetHistVO.setRegId(loginVO.getUserId());
		pfTargetHistVO.setUpdId(loginVO.getUserId());

		pfTargetHistService.registPfTargetHist(pfTargetHistVO);
		status.setComplete();
		return "forward:/pf/pfTargetHist/list.do";
	}

	/**
	 * 영업목표 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfTargetHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetHist/detail.do")
	public String updatePfTargetHistView(@RequestParam("sel_targetNo") String targetNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfTargetHistVO vo = new PfTargetHistVO();
		vo.setTargetNo(targetNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 pfTargetHistVO
		model.addAttribute(retrievePfTargetHist(vo, searchVO));
		return "pf/pfTargetHist/form";
	}

	/**
	 * 영업목표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfTargetHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfTargetHistVO retrievePfTargetHist(PfTargetHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfTargetHistService.retrievePfTargetHist(vo);
	}

	/**
	 * 영업목표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetHist/modify.do")
	public String updatePfTargetHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfTargetHistVO pfTargetHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfTargetHistVO", pfTargetHistVO);
			return "pf/pfTargetHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfTargetHistVO.setUpdId(loginVO.getUserId());

		pfTargetHistService.modifyPfTargetHist(pfTargetHistVO);
		status.setComplete();
		return "forward:/pf/pfTargetHist/list.do";
	}

	/**
	 * 영업목표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetHist/remove.do")
	public String deletePfTargetHist(PfTargetHistVO pfTargetHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfTargetHist : " + pfTargetHistVO.getTargetNo());
		pfTargetHistService.removePfTargetHist(pfTargetHistVO);
		status.setComplete();
		return "forward:/pf/pfTargetHist/list.do";
	}

}
