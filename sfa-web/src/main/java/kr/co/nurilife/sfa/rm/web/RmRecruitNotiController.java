package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmRecruitNotiService;
import kr.co.nurilife.sfa.rm.service.RmRecruitNotiVO;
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
 * @Class Name : RmRecruitNotiController.java
 * @Description : 위촉 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     황보람         최초생성
 * @ 2022.09.13     임재현         CSR-2022-0833 불필요 로그 정리
 * @ 2023.03.25     김성훈         CSR-2023-0334 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmRecruitNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitNotiController.class);

	/** RmRecruitNotiService */
	@Resource(name = "rmRecruitNotiService")
	private RmRecruitNotiService rmRecruitNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 위촉 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmRecruitNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmRecruitNoti/list.do")
	public String retrieveRmRecruitNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmRecruitNotiService.retrieveRmRecruitNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmRecruitNotiService.retrieveRmRecruitNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmRecruitNoti/list";
	}

	/**
	 * 위촉 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmRecruitNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitNoti/form.do")
	public String addRmRecruitNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmRecruitNotiVO", new RmRecruitNotiVO());
		return "rm/rmRecruitNoti/form";
	}

	/**
	 * 위촉 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmRecruitNoti/regist.do", method = RequestMethod.POST)
	public String addRmRecruitNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmRecruitNotiVO rmRecruitNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmRecruitNotiVO", rmRecruitNotiVO);
			return "rm/rmRecruitNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmRecruitNotiVO.setRegId(loginVO.getUserId());
		rmRecruitNotiVO.setUpdId(loginVO.getUserId());

		rmRecruitNotiService.registRmRecruitNoti(rmRecruitNotiVO);
		status.setComplete();
		return "forward:/rm/rmRecruitNoti/list.do";
	}

	/**
	 * 위촉 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmRecruitNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitNoti/detail.do")
	public String updateRmRecruitNotiView(@RequestParam("sel_recruitNo") String recruitNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmRecruitNotiVO vo = new RmRecruitNotiVO();
		vo.setRecruitNo(recruitNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 rmRecruitNotiVO
		model.addAttribute(retrieveRmRecruitNoti(vo, searchVO));
		return "rm/rmRecruitNoti/form";
	}

	/**
	 * 위촉 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmRecruitNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmRecruitNotiVO retrieveRmRecruitNoti(RmRecruitNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmRecruitNotiService.retrieveRmRecruitNoti(vo);
	}

	/**
	 * 위촉 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitNoti/modify.do")
	public String updateRmRecruitNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmRecruitNotiVO rmRecruitNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmRecruitNotiVO", rmRecruitNotiVO);
			return "rm/rmRecruitNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmRecruitNotiVO.setUpdId(loginVO.getUserId());

		rmRecruitNotiService.modifyRmRecruitNoti(rmRecruitNotiVO);
		status.setComplete();
		return "forward:/rm/rmRecruitNoti/list.do";
	}

	/**
	 * 위촉 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmRecruitNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmRecruitNoti/remove.do")
	public String deleteRmRecruitNoti(RmRecruitNotiVO rmRecruitNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmRecruitNoti : " + rmRecruitNotiVO.getRecruitNo());
		rmRecruitNotiService.removeRmRecruitNoti(rmRecruitNotiVO);
		status.setComplete();
		return "forward:/rm/rmRecruitNoti/list.do";
	}

}
