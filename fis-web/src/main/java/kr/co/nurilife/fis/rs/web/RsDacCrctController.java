package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsDacCrctService;
import kr.co.nurilife.fis.rs.service.RsDacCrctVO;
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
 * @Class Name : RsDacCrctController.java
 * @Description : 이연신계약비 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     한승우         최초생성
 * @ 2019.08.02     조은비         CSR-2019-0651 검색조건 기본값 변경
 * @ 2023.08.06     정수진         CSR-2023-0789 금감원 지적사항 반영
 * @ 2023.08.10     이정민         CSR-2023-0281 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsDacCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacCrctController.class);

	/** RsDacCrctService */
	@Resource(name = "rsDacCrctService")
	private RsDacCrctService rsDacCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이연신계약비 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsDacCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsDacCrctList.do")
	public String selectRsDacCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsDacCrctService.selectRsDacCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsDacCrctService.selectRsDacCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsDacCrctList";
	}

	/**
	 * 이연신계약비 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsDacCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsDacCrctView.do")
	public String addRsDacCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsDacCrctVO", new RsDacCrctVO());
		return "rs/rsDacCrctRegister";
	}

	/**
	 * 이연신계약비 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsDacCrct.do", method = RequestMethod.POST)
	public String addRsDacCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsDacCrctVO rsDacCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsDacCrctVO", rsDacCrctVO);
			return "rs/rsDacCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsDacCrctVO.setRegId(loginVO.getUserId());
		rsDacCrctVO.setUpdId(loginVO.getUserId());

		rsDacCrctService.insertRsDacCrct(rsDacCrctVO);
		status.setComplete();
		return "forward:/rs/rsDacCrctList.do";
	}

	/**
	 * 이연신계약비 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsDacCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsDacCrctView.do")
	public String updateRsDacCrctView(@RequestParam("sel_dacNo") String dacNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsDacCrctVO vo = new RsDacCrctVO();
		vo.setDacNo(dacNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 rsDacCrctVO
		model.addAttribute(selectRsDacCrct(vo, searchVO));
		return "rs/rsDacCrctRegister";
	}

	/**
	 * 이연신계약비 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsDacCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsDacCrctVO selectRsDacCrct(RsDacCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsDacCrctService.selectRsDacCrct(vo);
	}

	/**
	 * 이연신계약비 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsDacCrct.do")
	public String updateRsDacCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsDacCrctVO rsDacCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsDacCrctVO", rsDacCrctVO);
			return "rs/rsDacCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsDacCrctVO.setUpdId(loginVO.getUserId());

		rsDacCrctService.updateRsDacCrct(rsDacCrctVO);
		status.setComplete();
		return "forward:/rs/rsDacCrctList.do";
	}

	/**
	 * 이연신계약비 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsDacCrct.do")
	public String deleteRsDacCrct(RsDacCrctVO rsDacCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsDacCrct : " + rsDacCrctVO.getDacNo());
		rsDacCrctService.deleteRsDacCrct(rsDacCrctVO);
		status.setComplete();
		return "forward:/rs/rsDacCrctList.do";
	}

}
