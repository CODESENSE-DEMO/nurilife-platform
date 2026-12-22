package kr.co.nurilife.dws.dq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityResultHistService;
import kr.co.nurilife.dws.dq.service.DqQualityResultHistVO;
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
 * @Class Name : DqQualityResultHistController.java
 * @Description : 품질점검결과 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     오지은         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityResultHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultHistController.class);

	/** DqQualityResultHistService */
	@Resource(name = "dqQualityResultHistService")
	private DqQualityResultHistService dqQualityResultHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 품질점검결과 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dq/dqQualityResultHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityResultHist/list.do")
	public String retrieveDqQualityResultHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dqQualityResultHistService.retrieveDqQualityResultHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dqQualityResultHistService.retrieveDqQualityResultHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dq/dqQualityResultHist/list";
	}

	/**
	 * 품질점검결과 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityResultHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultHist/form.do")
	public String addDqQualityResultHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dqQualityResultHistVO", new DqQualityResultHistVO());
		return "dq/dqQualityResultHist/form";
	}

	/**
	 * 품질점검결과 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityResultHist/regist.do", method = RequestMethod.POST)
	public String addDqQualityResultHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityResultHistVO dqQualityResultHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityResultHistVO", dqQualityResultHistVO);
			return "dq/dqQualityResultHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityResultHistVO.setRegId(loginVO.getUserId());
		dqQualityResultHistVO.setUpdId(loginVO.getUserId());

		dqQualityResultHistService.registDqQualityResultHist(dqQualityResultHistVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultHist/list.do";
	}

	/**
	 * 품질점검결과 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityResultHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultHist/detail.do")
	public String updateDqQualityResultHistView(@RequestParam("sel_dqResultNo") String dqResultNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DqQualityResultHistVO vo = new DqQualityResultHistVO();
		vo.setDqResultNo(dqResultNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 dqQualityResultHistVO
		model.addAttribute(retrieveDqQualityResultHist(vo, searchVO));
		return "dq/dqQualityResultHist/form";
	}

	/**
	 * 품질점검결과 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dqQualityResultHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public DqQualityResultHistVO retrieveDqQualityResultHist(DqQualityResultHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dqQualityResultHistService.retrieveDqQualityResultHist(vo);
	}

	/**
	 * 품질점검결과 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultHist/modify.do")
	public String updateDqQualityResultHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityResultHistVO dqQualityResultHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityResultHistVO", dqQualityResultHistVO);
			return "dq/dqQualityResultHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityResultHistVO.setUpdId(loginVO.getUserId());

		dqQualityResultHistService.modifyDqQualityResultHist(dqQualityResultHistVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultHist/list.do";
	}

	/**
	 * 품질점검결과 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultHist/remove.do")
	public String deleteDqQualityResultHist(DqQualityResultHistVO dqQualityResultHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DqQualityResultHist : " + dqQualityResultHistVO.getDqResultNo());
		dqQualityResultHistService.removeDqQualityResultHist(dqQualityResultHistVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultHist/list.do";
	}

}
