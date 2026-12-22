package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdLeadTrgtService;
import kr.co.nurilife.sfa.ld.service.LdLeadTrgtVO;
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
 * @Class Name : LdLeadTrgtController.java
 * @Description : 가망고객 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     정수진         최초생성
 * @ 2017.02.28     박지영         CSR-2017-0249 성능 개선(인덱스 힌트 추가)
 * @ 2018.10.08     한승우         CSR-2018-0063 불필요 로그 정리
 * @ 2022.11.27     한승우         CSR-2022-0578 상품 개정 반영
 * @ 2024.07.28     강민호         CSR-2024-0717 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdLeadTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadTrgtController.class);

	/** LdLeadTrgtService */
	@Resource(name = "ldLeadTrgtService")
	private LdLeadTrgtService ldLeadTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가망고객 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldLeadTrgt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldLeadTrgt/list.do")
	public String retrieveLdLeadTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldLeadTrgtService.retrieveLdLeadTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldLeadTrgtService.retrieveLdLeadTrgtListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldLeadTrgt/list";
	}

	/**
	 * 가망고객 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldLeadTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadTrgt/form.do")
	public String addLdLeadTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldLeadTrgtVO", new LdLeadTrgtVO());
		return "ld/ldLeadTrgt/form";
	}

	/**
	 * 가망고객 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldLeadTrgt/regist.do", method = RequestMethod.POST)
	public String addLdLeadTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdLeadTrgtVO ldLeadTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldLeadTrgtVO", ldLeadTrgtVO);
			return "ld/ldLeadTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldLeadTrgtVO.setRegId(loginVO.getUserId());
		ldLeadTrgtVO.setUpdId(loginVO.getUserId());

		ldLeadTrgtService.registLdLeadTrgt(ldLeadTrgtVO);
		status.setComplete();
		return "forward:/ld/ldLeadTrgt/list.do";
	}

	/**
	 * 가망고객 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldLeadTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadTrgt/detail.do")
	public String updateLdLeadTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdLeadTrgtVO vo = new LdLeadTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 ldLeadTrgtVO
		model.addAttribute(retrieveLdLeadTrgt(vo, searchVO));
		return "ld/ldLeadTrgt/form";
	}

	/**
	 * 가망고객 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldLeadTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdLeadTrgtVO retrieveLdLeadTrgt(LdLeadTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldLeadTrgtService.retrieveLdLeadTrgt(vo);
	}

	/**
	 * 가망고객 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadTrgt/modify.do")
	public String updateLdLeadTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdLeadTrgtVO ldLeadTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldLeadTrgtVO", ldLeadTrgtVO);
			return "ld/ldLeadTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldLeadTrgtVO.setUpdId(loginVO.getUserId());

		ldLeadTrgtService.modifyLdLeadTrgt(ldLeadTrgtVO);
		status.setComplete();
		return "forward:/ld/ldLeadTrgt/list.do";
	}

	/**
	 * 가망고객 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadTrgt/remove.do")
	public String deleteLdLeadTrgt(LdLeadTrgtVO ldLeadTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdLeadTrgt : " + ldLeadTrgtVO.getExtrDt());
		ldLeadTrgtService.removeLdLeadTrgt(ldLeadTrgtVO);
		status.setComplete();
		return "forward:/ld/ldLeadTrgt/list.do";
	}

}
