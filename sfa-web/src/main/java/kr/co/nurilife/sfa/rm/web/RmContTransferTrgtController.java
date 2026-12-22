package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmContTransferTrgtService;
import kr.co.nurilife.sfa.rm.service.RmContTransferTrgtVO;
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
 * @Class Name : RmContTransferTrgtController.java
 * @Description : 계약이관 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     최동욱         최초생성
 * @ 2021.07.28     조은비         CSR-2021-0513 금감원 지적사항 반영
 * @ 2022.12.07     한승우         CSR-2022-0676 개인정보 마스킹 적용
 * @ 2023.09.09     정수진         CSR-2023-0425 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmContTransferTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferTrgtController.class);

	/** RmContTransferTrgtService */
	@Resource(name = "rmContTransferTrgtService")
	private RmContTransferTrgtService rmContTransferTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약이관 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmContTransferTrgt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmContTransferTrgt/list.do")
	public String retrieveRmContTransferTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmContTransferTrgtService.retrieveRmContTransferTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmContTransferTrgtService.retrieveRmContTransferTrgtListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmContTransferTrgt/list";
	}

	/**
	 * 계약이관 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmContTransferTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferTrgt/form.do")
	public String addRmContTransferTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmContTransferTrgtVO", new RmContTransferTrgtVO());
		return "rm/rmContTransferTrgt/form";
	}

	/**
	 * 계약이관 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmContTransferTrgt/regist.do", method = RequestMethod.POST)
	public String addRmContTransferTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmContTransferTrgtVO rmContTransferTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmContTransferTrgtVO", rmContTransferTrgtVO);
			return "rm/rmContTransferTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmContTransferTrgtVO.setRegId(loginVO.getUserId());
		rmContTransferTrgtVO.setUpdId(loginVO.getUserId());

		rmContTransferTrgtService.registRmContTransferTrgt(rmContTransferTrgtVO);
		status.setComplete();
		return "forward:/rm/rmContTransferTrgt/list.do";
	}

	/**
	 * 계약이관 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmContTransferTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferTrgt/detail.do")
	public String updateRmContTransferTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmContTransferTrgtVO vo = new RmContTransferTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 rmContTransferTrgtVO
		model.addAttribute(retrieveRmContTransferTrgt(vo, searchVO));
		return "rm/rmContTransferTrgt/form";
	}

	/**
	 * 계약이관 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmContTransferTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmContTransferTrgtVO retrieveRmContTransferTrgt(RmContTransferTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmContTransferTrgtService.retrieveRmContTransferTrgt(vo);
	}

	/**
	 * 계약이관 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferTrgt/modify.do")
	public String updateRmContTransferTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmContTransferTrgtVO rmContTransferTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmContTransferTrgtVO", rmContTransferTrgtVO);
			return "rm/rmContTransferTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmContTransferTrgtVO.setUpdId(loginVO.getUserId());

		rmContTransferTrgtService.modifyRmContTransferTrgt(rmContTransferTrgtVO);
		status.setComplete();
		return "forward:/rm/rmContTransferTrgt/list.do";
	}

	/**
	 * 계약이관 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransferTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransferTrgt/remove.do")
	public String deleteRmContTransferTrgt(RmContTransferTrgtVO rmContTransferTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmContTransferTrgt : " + rmContTransferTrgtVO.getExtrDt());
		rmContTransferTrgtService.removeRmContTransferTrgt(rmContTransferTrgtVO);
		status.setComplete();
		return "forward:/rm/rmContTransferTrgt/list.do";
	}

}
