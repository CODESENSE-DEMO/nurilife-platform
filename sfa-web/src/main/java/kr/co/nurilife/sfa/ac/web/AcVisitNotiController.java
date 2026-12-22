package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcVisitNotiService;
import kr.co.nurilife.sfa.ac.service.AcVisitNotiVO;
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
 * @Class Name : AcVisitNotiController.java
 * @Description : 방문활동 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     오지은         최초생성
 * @ 2019.05.05     최동욱         CSR-2019-0250 운영 오류 수정
 * @ 2022.03.28     윤태식         CSR-2022-0881 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcVisitNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcVisitNotiController.class);

	/** AcVisitNotiService */
	@Resource(name = "acVisitNotiService")
	private AcVisitNotiService acVisitNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 방문활동 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acVisitNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acVisitNoti/list.do")
	public String retrieveAcVisitNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acVisitNotiService.retrieveAcVisitNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acVisitNotiService.retrieveAcVisitNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acVisitNoti/list";
	}

	/**
	 * 방문활동 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acVisitNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitNoti/form.do")
	public String addAcVisitNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acVisitNotiVO", new AcVisitNotiVO());
		return "ac/acVisitNoti/form";
	}

	/**
	 * 방문활동 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisitNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acVisitNoti/regist.do", method = RequestMethod.POST)
	public String addAcVisitNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcVisitNotiVO acVisitNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acVisitNotiVO", acVisitNotiVO);
			return "ac/acVisitNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acVisitNotiVO.setRegId(loginVO.getUserId());
		acVisitNotiVO.setUpdId(loginVO.getUserId());

		acVisitNotiService.registAcVisitNoti(acVisitNotiVO);
		status.setComplete();
		return "forward:/ac/acVisitNoti/list.do";
	}

	/**
	 * 방문활동 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acVisitNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitNoti/detail.do")
	public String updateAcVisitNotiView(@RequestParam("sel_visitNo") String visitNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcVisitNotiVO vo = new AcVisitNotiVO();
		vo.setVisitNo(visitNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 acVisitNotiVO
		model.addAttribute(retrieveAcVisitNoti(vo, searchVO));
		return "ac/acVisitNoti/form";
	}

	/**
	 * 방문활동 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acVisitNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcVisitNotiVO retrieveAcVisitNoti(AcVisitNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acVisitNotiService.retrieveAcVisitNoti(vo);
	}

	/**
	 * 방문활동 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisitNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitNoti/modify.do")
	public String updateAcVisitNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcVisitNotiVO acVisitNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acVisitNotiVO", acVisitNotiVO);
			return "ac/acVisitNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acVisitNotiVO.setUpdId(loginVO.getUserId());

		acVisitNotiService.modifyAcVisitNoti(acVisitNotiVO);
		status.setComplete();
		return "forward:/ac/acVisitNoti/list.do";
	}

	/**
	 * 방문활동 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acVisitNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acVisitNoti/remove.do")
	public String deleteAcVisitNoti(AcVisitNotiVO acVisitNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcVisitNoti : " + acVisitNotiVO.getVisitNo());
		acVisitNotiService.removeAcVisitNoti(acVisitNotiVO);
		status.setComplete();
		return "forward:/ac/acVisitNoti/list.do";
	}

}
