package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfCommissionReconService;
import kr.co.nurilife.sfa.pf.service.PfCommissionReconVO;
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
 * @Class Name : PfCommissionReconController.java
 * @Description : 모집수수료 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     서준호         최초생성
 * @ 2020.10.20     임재현         CSR-2020-0122 페이징 오류 수정
 * @ 2023.03.08     서준호         CSR-2023-0882 상품 개정 반영
 * @ 2023.09.10     오지은         CSR-2023-0317 권한 체크 추가
 * @ 2024.12.09     황보람         CSR-2024-0893 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfCommissionReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionReconController.class);

	/** PfCommissionReconService */
	@Resource(name = "pfCommissionReconService")
	private PfCommissionReconService pfCommissionReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 모집수수료 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfCommissionRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfCommissionRecon/list.do")
	public String retrievePfCommissionReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfCommissionReconService.retrievePfCommissionReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfCommissionReconService.retrievePfCommissionReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfCommissionRecon/list";
	}

	/**
	 * 모집수수료 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfCommissionRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionRecon/form.do")
	public String addPfCommissionReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfCommissionReconVO", new PfCommissionReconVO());
		return "pf/pfCommissionRecon/form";
	}

	/**
	 * 모집수수료 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfCommissionRecon/regist.do", method = RequestMethod.POST)
	public String addPfCommissionRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfCommissionReconVO pfCommissionReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfCommissionReconVO", pfCommissionReconVO);
			return "pf/pfCommissionRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfCommissionReconVO.setRegId(loginVO.getUserId());
		pfCommissionReconVO.setUpdId(loginVO.getUserId());

		pfCommissionReconService.registPfCommissionRecon(pfCommissionReconVO);
		status.setComplete();
		return "forward:/pf/pfCommissionRecon/list.do";
	}

	/**
	 * 모집수수료 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfCommissionRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionRecon/detail.do")
	public String updatePfCommissionReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfCommissionReconVO vo = new PfCommissionReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 pfCommissionReconVO
		model.addAttribute(retrievePfCommissionRecon(vo, searchVO));
		return "pf/pfCommissionRecon/form";
	}

	/**
	 * 모집수수료 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfCommissionReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfCommissionReconVO retrievePfCommissionRecon(PfCommissionReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfCommissionReconService.retrievePfCommissionRecon(vo);
	}

	/**
	 * 모집수수료 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionRecon/modify.do")
	public String updatePfCommissionRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfCommissionReconVO pfCommissionReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfCommissionReconVO", pfCommissionReconVO);
			return "pf/pfCommissionRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfCommissionReconVO.setUpdId(loginVO.getUserId());

		pfCommissionReconService.modifyPfCommissionRecon(pfCommissionReconVO);
		status.setComplete();
		return "forward:/pf/pfCommissionRecon/list.do";
	}

	/**
	 * 모집수수료 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionRecon/remove.do")
	public String deletePfCommissionRecon(PfCommissionReconVO pfCommissionReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfCommissionRecon : " + pfCommissionReconVO.getReconDt());
		pfCommissionReconService.removePfCommissionRecon(pfCommissionReconVO);
		status.setComplete();
		return "forward:/pf/pfCommissionRecon/list.do";
	}

}
