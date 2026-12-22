package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmDismissHistService;
import kr.co.nurilife.sfa.rm.service.RmDismissHistVO;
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
 * @Class Name : RmDismissHistController.java
 * @Description : 해촉 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     조은비         최초생성
 * @ 2017.06.10     윤태식         CSR-2017-0669 검색조건 기본값 변경
 * @ 2021.08.24     정수진         CSR-2021-0179 신규 상품 대응
 * @ 2022.12.11     윤태식         CSR-2022-0100 성능 개선(인덱스 힌트 추가)
 * @ 2023.06.07     장혜린         CSR-2023-0210 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmDismissHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmDismissHistController.class);

	/** RmDismissHistService */
	@Resource(name = "rmDismissHistService")
	private RmDismissHistService rmDismissHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해촉 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmDismissHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmDismissHist/list.do")
	public String retrieveRmDismissHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmDismissHistService.retrieveRmDismissHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmDismissHistService.retrieveRmDismissHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmDismissHist/list";
	}

	/**
	 * 해촉 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmDismissHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissHist/form.do")
	public String addRmDismissHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmDismissHistVO", new RmDismissHistVO());
		return "rm/rmDismissHist/form";
	}

	/**
	 * 해촉 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismissHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmDismissHist/regist.do", method = RequestMethod.POST)
	public String addRmDismissHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmDismissHistVO rmDismissHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmDismissHistVO", rmDismissHistVO);
			return "rm/rmDismissHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmDismissHistVO.setRegId(loginVO.getUserId());
		rmDismissHistVO.setUpdId(loginVO.getUserId());

		rmDismissHistService.registRmDismissHist(rmDismissHistVO);
		status.setComplete();
		return "forward:/rm/rmDismissHist/list.do";
	}

	/**
	 * 해촉 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmDismissHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissHist/detail.do")
	public String updateRmDismissHistView(@RequestParam("sel_dismissNo") String dismissNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmDismissHistVO vo = new RmDismissHistVO();
		vo.setDismissNo(dismissNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rmDismissHistVO
		model.addAttribute(retrieveRmDismissHist(vo, searchVO));
		return "rm/rmDismissHist/form";
	}

	/**
	 * 해촉 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmDismissHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmDismissHistVO retrieveRmDismissHist(RmDismissHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmDismissHistService.retrieveRmDismissHist(vo);
	}

	/**
	 * 해촉 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismissHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissHist/modify.do")
	public String updateRmDismissHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmDismissHistVO rmDismissHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmDismissHistVO", rmDismissHistVO);
			return "rm/rmDismissHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmDismissHistVO.setUpdId(loginVO.getUserId());

		rmDismissHistService.modifyRmDismissHist(rmDismissHistVO);
		status.setComplete();
		return "forward:/rm/rmDismissHist/list.do";
	}

	/**
	 * 해촉 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismissHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissHist/remove.do")
	public String deleteRmDismissHist(RmDismissHistVO rmDismissHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmDismissHist : " + rmDismissHistVO.getDismissNo());
		rmDismissHistService.removeRmDismissHist(rmDismissHistVO);
		status.setComplete();
		return "forward:/rm/rmDismissHist/list.do";
	}

}
