package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactContractReconService;
import kr.co.nurilife.dws.ft.service.FtFactContractReconVO;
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
 * @Class Name : FtFactContractReconController.java
 * @Description : 계약팩트 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     조은비         최초생성
 * @ 2018.09.02     임재현         CSR-2018-0780 페이징 오류 수정
 * @ 2022.01.05     신미경         CSR-2022-0664 신규 상품 대응
 * @ 2022.04.25     오지은         CSR-2022-0599 화면 항목 변경
 * @ 2024.07.14     서준호         CSR-2024-0667 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactContractReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactContractReconController.class);

	/** FtFactContractReconService */
	@Resource(name = "ftFactContractReconService")
	private FtFactContractReconService ftFactContractReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약팩트 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactContractRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactContractRecon/list.do")
	public String retrieveFtFactContractReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactContractReconService.retrieveFtFactContractReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactContractReconService.retrieveFtFactContractReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactContractRecon/list";
	}

	/**
	 * 계약팩트 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactContractRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractRecon/form.do")
	public String addFtFactContractReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactContractReconVO", new FtFactContractReconVO());
		return "ft/ftFactContractRecon/form";
	}

	/**
	 * 계약팩트 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactContractRecon/regist.do", method = RequestMethod.POST)
	public String addFtFactContractRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactContractReconVO ftFactContractReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactContractReconVO", ftFactContractReconVO);
			return "ft/ftFactContractRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactContractReconVO.setRegId(loginVO.getUserId());
		ftFactContractReconVO.setUpdId(loginVO.getUserId());

		ftFactContractReconService.registFtFactContractRecon(ftFactContractReconVO);
		status.setComplete();
		return "forward:/ft/ftFactContractRecon/list.do";
	}

	/**
	 * 계약팩트 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactContractRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractRecon/detail.do")
	public String updateFtFactContractReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactContractReconVO vo = new FtFactContractReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 ftFactContractReconVO
		model.addAttribute(retrieveFtFactContractRecon(vo, searchVO));
		return "ft/ftFactContractRecon/form";
	}

	/**
	 * 계약팩트 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactContractReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactContractReconVO retrieveFtFactContractRecon(FtFactContractReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactContractReconService.retrieveFtFactContractRecon(vo);
	}

	/**
	 * 계약팩트 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractRecon/modify.do")
	public String updateFtFactContractRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactContractReconVO ftFactContractReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactContractReconVO", ftFactContractReconVO);
			return "ft/ftFactContractRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactContractReconVO.setUpdId(loginVO.getUserId());

		ftFactContractReconService.modifyFtFactContractRecon(ftFactContractReconVO);
		status.setComplete();
		return "forward:/ft/ftFactContractRecon/list.do";
	}

	/**
	 * 계약팩트 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractRecon/remove.do")
	public String deleteFtFactContractRecon(FtFactContractReconVO ftFactContractReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactContractRecon : " + ftFactContractReconVO.getReconDt());
		ftFactContractReconService.removeFtFactContractRecon(ftFactContractReconVO);
		status.setComplete();
		return "forward:/ft/ftFactContractRecon/list.do";
	}

}
