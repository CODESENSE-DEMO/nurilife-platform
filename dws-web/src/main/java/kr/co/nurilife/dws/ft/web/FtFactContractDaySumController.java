package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactContractDaySumService;
import kr.co.nurilife.dws.ft.service.FtFactContractDaySumVO;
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
 * @Class Name : FtFactContractDaySumController.java
 * @Description : 계약팩트 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     서준호         최초생성
 * @ 2019.02.16     황보람         CSR-2019-0397 예외처리 보완
 * @ 2019.05.06     장혜린         CSR-2019-0739 성능 개선(인덱스 힌트 추가)
 * @ 2019.09.12     강민호         CSR-2019-0063 컬럼 추가에 따른 수정
 * @ 2020.04.28     신미경         CSR-2020-0583 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactContractDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactContractDaySumController.class);

	/** FtFactContractDaySumService */
	@Resource(name = "ftFactContractDaySumService")
	private FtFactContractDaySumService ftFactContractDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약팩트 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactContractDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactContractDaySum/list.do")
	public String retrieveFtFactContractDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactContractDaySumService.retrieveFtFactContractDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactContractDaySumService.retrieveFtFactContractDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactContractDaySum/list";
	}

	/**
	 * 계약팩트 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactContractDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractDaySum/form.do")
	public String addFtFactContractDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactContractDaySumVO", new FtFactContractDaySumVO());
		return "ft/ftFactContractDaySum/form";
	}

	/**
	 * 계약팩트 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactContractDaySum/regist.do", method = RequestMethod.POST)
	public String addFtFactContractDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactContractDaySumVO ftFactContractDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactContractDaySumVO", ftFactContractDaySumVO);
			return "ft/ftFactContractDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactContractDaySumVO.setRegId(loginVO.getUserId());
		ftFactContractDaySumVO.setUpdId(loginVO.getUserId());

		ftFactContractDaySumService.registFtFactContractDaySum(ftFactContractDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactContractDaySum/list.do";
	}

	/**
	 * 계약팩트 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactContractDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractDaySum/detail.do")
	public String updateFtFactContractDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactContractDaySumVO vo = new FtFactContractDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 ftFactContractDaySumVO
		model.addAttribute(retrieveFtFactContractDaySum(vo, searchVO));
		return "ft/ftFactContractDaySum/form";
	}

	/**
	 * 계약팩트 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactContractDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactContractDaySumVO retrieveFtFactContractDaySum(FtFactContractDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactContractDaySumService.retrieveFtFactContractDaySum(vo);
	}

	/**
	 * 계약팩트 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractDaySum/modify.do")
	public String updateFtFactContractDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactContractDaySumVO ftFactContractDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactContractDaySumVO", ftFactContractDaySumVO);
			return "ft/ftFactContractDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactContractDaySumVO.setUpdId(loginVO.getUserId());

		ftFactContractDaySumService.modifyFtFactContractDaySum(ftFactContractDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactContractDaySum/list.do";
	}

	/**
	 * 계약팩트 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactContractDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactContractDaySum/remove.do")
	public String deleteFtFactContractDaySum(FtFactContractDaySumVO ftFactContractDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactContractDaySum : " + ftFactContractDaySumVO.getSumDt());
		ftFactContractDaySumService.removeFtFactContractDaySum(ftFactContractDaySumVO);
		status.setComplete();
		return "forward:/ft/ftFactContractDaySum/list.do";
	}

}
