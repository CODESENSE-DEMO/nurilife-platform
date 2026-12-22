package kr.co.nurilife.dws.dq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityRuleHistService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleHistVO;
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
 * @Class Name : DqQualityRuleHistController.java
 * @Description : 품질규칙 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     정수진         최초생성
 * @ 2018.02.07     최동욱         CSR-2018-0636 페이징 오류 수정
 * @ 2019.03.27     장혜린         CSR-2019-0316 검색조건 기본값 변경
 * @ 2020.03.10     정수진         CSR-2020-0283 차세대 전환 대응
 * @ 2023.05.06     윤태식         CSR-2023-0613 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityRuleHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityRuleHistController.class);

	/** DqQualityRuleHistService */
	@Resource(name = "dqQualityRuleHistService")
	private DqQualityRuleHistService dqQualityRuleHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 품질규칙 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dq/dqQualityRuleHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityRuleHist/list.do")
	public String retrieveDqQualityRuleHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dqQualityRuleHistService.retrieveDqQualityRuleHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dqQualityRuleHistService.retrieveDqQualityRuleHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dq/dqQualityRuleHist/list";
	}

	/**
	 * 품질규칙 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityRuleHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleHist/form.do")
	public String addDqQualityRuleHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dqQualityRuleHistVO", new DqQualityRuleHistVO());
		return "dq/dqQualityRuleHist/form";
	}

	/**
	 * 품질규칙 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityRuleHist/regist.do", method = RequestMethod.POST)
	public String addDqQualityRuleHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityRuleHistVO dqQualityRuleHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityRuleHistVO", dqQualityRuleHistVO);
			return "dq/dqQualityRuleHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityRuleHistVO.setRegId(loginVO.getUserId());
		dqQualityRuleHistVO.setUpdId(loginVO.getUserId());

		dqQualityRuleHistService.registDqQualityRuleHist(dqQualityRuleHistVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleHist/list.do";
	}

	/**
	 * 품질규칙 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityRuleHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleHist/detail.do")
	public String updateDqQualityRuleHistView(@RequestParam("sel_dqRuleNo") String dqRuleNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DqQualityRuleHistVO vo = new DqQualityRuleHistVO();
		vo.setDqRuleNo(dqRuleNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 dqQualityRuleHistVO
		model.addAttribute(retrieveDqQualityRuleHist(vo, searchVO));
		return "dq/dqQualityRuleHist/form";
	}

	/**
	 * 품질규칙 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dqQualityRuleHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public DqQualityRuleHistVO retrieveDqQualityRuleHist(DqQualityRuleHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dqQualityRuleHistService.retrieveDqQualityRuleHist(vo);
	}

	/**
	 * 품질규칙 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleHist/modify.do")
	public String updateDqQualityRuleHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityRuleHistVO dqQualityRuleHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityRuleHistVO", dqQualityRuleHistVO);
			return "dq/dqQualityRuleHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityRuleHistVO.setUpdId(loginVO.getUserId());

		dqQualityRuleHistService.modifyDqQualityRuleHist(dqQualityRuleHistVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleHist/list.do";
	}

	/**
	 * 품질규칙 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleHist/remove.do")
	public String deleteDqQualityRuleHist(DqQualityRuleHistVO dqQualityRuleHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DqQualityRuleHist : " + dqQualityRuleHistVO.getDqRuleNo());
		dqQualityRuleHistService.removeDqQualityRuleHist(dqQualityRuleHistVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleHist/list.do";
	}

}
