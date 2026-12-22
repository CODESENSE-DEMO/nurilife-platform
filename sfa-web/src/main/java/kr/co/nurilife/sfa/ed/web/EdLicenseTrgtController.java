package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdLicenseTrgtService;
import kr.co.nurilife.sfa.ed.service.EdLicenseTrgtVO;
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
 * @Class Name : EdLicenseTrgtController.java
 * @Description : 판매자격 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     신미경         최초생성
 * @ 2017.02.13     조은비         CSR-2017-0599 금감원 지적사항 반영
 * @ 2018.03.21     신미경         CSR-2018-0615 개인정보 마스킹 적용
 * @ 2021.12.08     권혁진         CSR-2021-0083 운영 오류 수정
 * @ 2022.02.11     윤태식         CSR-2022-0435 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdLicenseTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseTrgtController.class);

	/** EdLicenseTrgtService */
	@Resource(name = "edLicenseTrgtService")
	private EdLicenseTrgtService edLicenseTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 판매자격 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edLicenseTrgt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edLicenseTrgt/list.do")
	public String retrieveEdLicenseTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edLicenseTrgtService.retrieveEdLicenseTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edLicenseTrgtService.retrieveEdLicenseTrgtListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edLicenseTrgt/list";
	}

	/**
	 * 판매자격 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edLicenseTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseTrgt/form.do")
	public String addEdLicenseTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edLicenseTrgtVO", new EdLicenseTrgtVO());
		return "ed/edLicenseTrgt/form";
	}

	/**
	 * 판매자격 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edLicenseTrgt/regist.do", method = RequestMethod.POST)
	public String addEdLicenseTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdLicenseTrgtVO edLicenseTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edLicenseTrgtVO", edLicenseTrgtVO);
			return "ed/edLicenseTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edLicenseTrgtVO.setRegId(loginVO.getUserId());
		edLicenseTrgtVO.setUpdId(loginVO.getUserId());

		edLicenseTrgtService.registEdLicenseTrgt(edLicenseTrgtVO);
		status.setComplete();
		return "forward:/ed/edLicenseTrgt/list.do";
	}

	/**
	 * 판매자격 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edLicenseTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseTrgt/detail.do")
	public String updateEdLicenseTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdLicenseTrgtVO vo = new EdLicenseTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 edLicenseTrgtVO
		model.addAttribute(retrieveEdLicenseTrgt(vo, searchVO));
		return "ed/edLicenseTrgt/form";
	}

	/**
	 * 판매자격 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edLicenseTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdLicenseTrgtVO retrieveEdLicenseTrgt(EdLicenseTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edLicenseTrgtService.retrieveEdLicenseTrgt(vo);
	}

	/**
	 * 판매자격 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseTrgt/modify.do")
	public String updateEdLicenseTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdLicenseTrgtVO edLicenseTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edLicenseTrgtVO", edLicenseTrgtVO);
			return "ed/edLicenseTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edLicenseTrgtVO.setUpdId(loginVO.getUserId());

		edLicenseTrgtService.modifyEdLicenseTrgt(edLicenseTrgtVO);
		status.setComplete();
		return "forward:/ed/edLicenseTrgt/list.do";
	}

	/**
	 * 판매자격 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseTrgt/remove.do")
	public String deleteEdLicenseTrgt(EdLicenseTrgtVO edLicenseTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdLicenseTrgt : " + edLicenseTrgtVO.getExtrDt());
		edLicenseTrgtService.removeEdLicenseTrgt(edLicenseTrgtVO);
		status.setComplete();
		return "forward:/ed/edLicenseTrgt/list.do";
	}

}
