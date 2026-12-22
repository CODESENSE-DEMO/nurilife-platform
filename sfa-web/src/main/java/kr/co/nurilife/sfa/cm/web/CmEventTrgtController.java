package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmEventTrgtService;
import kr.co.nurilife.sfa.cm.service.CmEventTrgtVO;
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
 * @Class Name : CmEventTrgtController.java
 * @Description : 고객이벤트 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     임재현         최초생성
 * @ 2017.07.22     권혁진         CSR-2017-0893 신규 상품 대응
 * @ 2019.11.26     임재현         CSR-2019-0424 금감원 지적사항 반영
 * @ 2022.03.24     강민호         CSR-2022-0124 금감원 지적사항 반영
 * @ 2022.06.21     김성훈         CSR-2022-0594 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmEventTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmEventTrgtController.class);

	/** CmEventTrgtService */
	@Resource(name = "cmEventTrgtService")
	private CmEventTrgtService cmEventTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객이벤트 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmEventTrgt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmEventTrgt/list.do")
	public String retrieveCmEventTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmEventTrgtService.retrieveCmEventTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmEventTrgtService.retrieveCmEventTrgtListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmEventTrgt/list";
	}

	/**
	 * 고객이벤트 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmEventTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventTrgt/form.do")
	public String addCmEventTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmEventTrgtVO", new CmEventTrgtVO());
		return "cm/cmEventTrgt/form";
	}

	/**
	 * 고객이벤트 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEventTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmEventTrgt/regist.do", method = RequestMethod.POST)
	public String addCmEventTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmEventTrgtVO cmEventTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmEventTrgtVO", cmEventTrgtVO);
			return "cm/cmEventTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmEventTrgtVO.setRegId(loginVO.getUserId());
		cmEventTrgtVO.setUpdId(loginVO.getUserId());

		cmEventTrgtService.registCmEventTrgt(cmEventTrgtVO);
		status.setComplete();
		return "forward:/cm/cmEventTrgt/list.do";
	}

	/**
	 * 고객이벤트 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmEventTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventTrgt/detail.do")
	public String updateCmEventTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmEventTrgtVO vo = new CmEventTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 cmEventTrgtVO
		model.addAttribute(retrieveCmEventTrgt(vo, searchVO));
		return "cm/cmEventTrgt/form";
	}

	/**
	 * 고객이벤트 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmEventTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmEventTrgtVO retrieveCmEventTrgt(CmEventTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmEventTrgtService.retrieveCmEventTrgt(vo);
	}

	/**
	 * 고객이벤트 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEventTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventTrgt/modify.do")
	public String updateCmEventTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmEventTrgtVO cmEventTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmEventTrgtVO", cmEventTrgtVO);
			return "cm/cmEventTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmEventTrgtVO.setUpdId(loginVO.getUserId());

		cmEventTrgtService.modifyCmEventTrgt(cmEventTrgtVO);
		status.setComplete();
		return "forward:/cm/cmEventTrgt/list.do";
	}

	/**
	 * 고객이벤트 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEventTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventTrgt/remove.do")
	public String deleteCmEventTrgt(CmEventTrgtVO cmEventTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmEventTrgt : " + cmEventTrgtVO.getExtrDt());
		cmEventTrgtService.removeCmEventTrgt(cmEventTrgtVO);
		status.setComplete();
		return "forward:/cm/cmEventTrgt/list.do";
	}

}
