package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcVisitService;
import kr.co.nurilife.sfa.ac.service.AcVisitVO;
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
 * @Class Name : AcVisitController.java
 * @Description : 방문활동 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     박지영         최초생성
 * @ 2019.09.19     한승우         CSR-2019-0210 성능 개선(인덱스 힌트 추가)
 * @ 2019.11.04     신미경         CSR-2019-0854 권한 체크 추가
 * @ 2022.05.15     황보람         CSR-2022-0838 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcVisitController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcVisitController.class);

	/** AcVisitService */
	@Resource(name = "acVisitService")
	private AcVisitService acVisitService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 방문활동 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acVisit/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acVisit/list.do")
	public String retrieveAcVisitList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acVisitService.retrieveAcVisitList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acVisitService.retrieveAcVisitListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acVisit/list";
	}

	/**
	 * 방문활동 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acVisit/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisit/form.do")
	public String addAcVisitView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acVisitVO", new AcVisitVO());
		return "ac/acVisit/form";
	}

	/**
	 * 방문활동을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisit/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acVisit/regist.do", method = RequestMethod.POST)
	public String addAcVisit(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcVisitVO acVisitVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acVisitVO", acVisitVO);
			return "ac/acVisit/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acVisitVO.setRegId(loginVO.getUserId());
		acVisitVO.setUpdId(loginVO.getUserId());

		acVisitService.registAcVisit(acVisitVO);
		status.setComplete();
		return "forward:/ac/acVisit/list.do";
	}

	/**
	 * 방문활동 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acVisit/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisit/detail.do")
	public String updateAcVisitView(@RequestParam("sel_visitNo") String visitNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcVisitVO vo = new AcVisitVO();
		vo.setVisitNo(visitNo);
		// 변수명은 CoC 에 따라 acVisitVO
		model.addAttribute(retrieveAcVisit(vo, searchVO));
		return "ac/acVisit/form";
	}

	/**
	 * 방문활동을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acVisitVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcVisitVO retrieveAcVisit(AcVisitVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acVisitService.retrieveAcVisit(vo);
	}

	/**
	 * 방문활동을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisit/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisit/modify.do")
	public String updateAcVisit(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcVisitVO acVisitVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acVisitVO", acVisitVO);
			return "ac/acVisit/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acVisitVO.setUpdId(loginVO.getUserId());

		acVisitService.modifyAcVisit(acVisitVO);
		status.setComplete();
		return "forward:/ac/acVisit/list.do";
	}

	/**
	 * 방문활동을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisit/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisit/remove.do")
	public String deleteAcVisit(AcVisitVO acVisitVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcVisit : " + acVisitVO.getVisitNo());
		acVisitService.removeAcVisit(acVisitVO);
		status.setComplete();
		return "forward:/ac/acVisit/list.do";
	}

}
