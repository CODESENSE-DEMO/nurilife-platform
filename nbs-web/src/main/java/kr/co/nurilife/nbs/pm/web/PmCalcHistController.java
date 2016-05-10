package kr.co.nurilife.nbs.pm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pm.service.PmCalcHistService;
import kr.co.nurilife.nbs.pm.service.PmCalcHistVO;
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
 * @Class Name : PmCalcHistController.java
 * @Description : 보험료계산이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.02     한승우         최초생성
 * @ 2017.01.13     권혁진         CSR-2017-0453 예외처리 보완
 * @ 2020.03.26     임재현         CSR-2020-0075 화면 항목 변경
 * @ 2022.03.02     임재현         CSR-2022-0321 불필요 로그 정리
 * @ 2023.10.01     장혜린         CSR-2023-0078 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PmCalcHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PmCalcHistController.class);

	/** PmCalcHistService */
	@Resource(name = "pmCalcHistService")
	private PmCalcHistService pmCalcHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험료계산이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pm/pmCalcHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pm/pmCalcHist/list.do")
	public String retrievePmCalcHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pmCalcHistService.retrievePmCalcHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pmCalcHistService.retrievePmCalcHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pm/pmCalcHist/list";
	}

	/**
	 * 보험료계산이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pm/pmCalcHist/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pm/pmCalcHist/form.do", method = RequestMethod.GET)
	public String addPmCalcHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pmCalcHistVO", new PmCalcHistVO());
		return "pm/pmCalcHist/form";
	}

	/**
	 * 보험료계산이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pm/pmCalcHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pm/pmCalcHist/regist.do", method = RequestMethod.POST)
	public String addPmCalcHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PmCalcHistVO pmCalcHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pmCalcHistVO", pmCalcHistVO);
			return "pm/pmCalcHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pmCalcHistVO.setRegId(loginVO.getUserId());
		pmCalcHistVO.setUpdId(loginVO.getUserId());

		pmCalcHistService.registPmCalcHist(pmCalcHistVO);
		status.setComplete();
		return "forward:/pm/pmCalcHist/list.do";
	}

	/**
	 * 보험료계산이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pm/pmCalcHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/pm/pmCalcHist/detail.do")
	public String updatePmCalcHistView(@RequestParam("sel_calcSeq") String calcSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PmCalcHistVO vo = new PmCalcHistVO();
		vo.setCalcSeq(calcSeq);
		// 변수명은 CoC 에 따라 pmCalcHistVO
		model.addAttribute(retrievePmCalcHist(vo, searchVO));
		return "pm/pmCalcHist/form";
	}

	/**
	 * 보험료계산이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PmCalcHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pmCalcHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public PmCalcHistVO retrievePmCalcHist(PmCalcHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pmCalcHistService.retrievePmCalcHist(vo);
	}

	/**
	 * 보험료계산이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pm/pmCalcHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pm/pmCalcHist/modify.do")
	public String updatePmCalcHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PmCalcHistVO pmCalcHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pmCalcHistVO", pmCalcHistVO);
			return "pm/pmCalcHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pmCalcHistVO.setUpdId(loginVO.getUserId());

		pmCalcHistService.modifyPmCalcHist(pmCalcHistVO);
		status.setComplete();
		return "forward:/pm/pmCalcHist/list.do";
	}

	/**
	 * 보험료계산이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pm/pmCalcHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pm/pmCalcHist/remove.do")
	public String deletePmCalcHist(PmCalcHistVO pmCalcHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PmCalcHist : " + pmCalcHistVO.getCalcSeq());
		pmCalcHistService.removePmCalcHist(pmCalcHistVO);
		status.setComplete();
		return "forward:/pm/pmCalcHist/list.do";
	}

}
