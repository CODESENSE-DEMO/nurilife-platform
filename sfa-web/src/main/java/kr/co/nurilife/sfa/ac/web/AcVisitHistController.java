package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcVisitHistService;
import kr.co.nurilife.sfa.ac.service.AcVisitHistVO;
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
 * @Class Name : AcVisitHistController.java
 * @Description : 방문활동 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     임재현         최초생성
 * @ 2021.06.12     신미경         CSR-2021-0055 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcVisitHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcVisitHistController.class);

	/** AcVisitHistService */
	@Resource(name = "acVisitHistService")
	private AcVisitHistService acVisitHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 방문활동 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acVisitHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acVisitHist/list.do")
	public String retrieveAcVisitHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acVisitHistService.retrieveAcVisitHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acVisitHistService.retrieveAcVisitHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acVisitHist/list";
	}

	/**
	 * 방문활동 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acVisitHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitHist/form.do")
	public String addAcVisitHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acVisitHistVO", new AcVisitHistVO());
		return "ac/acVisitHist/form";
	}

	/**
	 * 방문활동 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisitHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acVisitHist/regist.do", method = RequestMethod.POST)
	public String addAcVisitHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcVisitHistVO acVisitHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acVisitHistVO", acVisitHistVO);
			return "ac/acVisitHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acVisitHistVO.setRegId(loginVO.getUserId());
		acVisitHistVO.setUpdId(loginVO.getUserId());

		acVisitHistService.registAcVisitHist(acVisitHistVO);
		status.setComplete();
		return "forward:/ac/acVisitHist/list.do";
	}

	/**
	 * 방문활동 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acVisitHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitHist/detail.do")
	public String updateAcVisitHistView(@RequestParam("sel_visitNo") String visitNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcVisitHistVO vo = new AcVisitHistVO();
		vo.setVisitNo(visitNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 acVisitHistVO
		model.addAttribute(retrieveAcVisitHist(vo, searchVO));
		return "ac/acVisitHist/form";
	}

	/**
	 * 방문활동 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acVisitHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcVisitHistVO retrieveAcVisitHist(AcVisitHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acVisitHistService.retrieveAcVisitHist(vo);
	}

	/**
	 * 방문활동 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisitHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitHist/modify.do")
	public String updateAcVisitHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcVisitHistVO acVisitHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acVisitHistVO", acVisitHistVO);
			return "ac/acVisitHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acVisitHistVO.setUpdId(loginVO.getUserId());

		acVisitHistService.modifyAcVisitHist(acVisitHistVO);
		status.setComplete();
		return "forward:/ac/acVisitHist/list.do";
	}

	/**
	 * 방문활동 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisitHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitHist/remove.do")
	public String deleteAcVisitHist(AcVisitHistVO acVisitHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcVisitHist : " + acVisitHistVO.getVisitNo());
		acVisitHistService.removeAcVisitHist(acVisitHistVO);
		status.setComplete();
		return "forward:/ac/acVisitHist/list.do";
	}

}
