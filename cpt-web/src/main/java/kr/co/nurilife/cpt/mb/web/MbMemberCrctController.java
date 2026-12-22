package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbMemberCrctService;
import kr.co.nurilife.cpt.mb.service.MbMemberCrctVO;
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
 * @Class Name : MbMemberCrctController.java
 * @Description : 포털회원 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     오지은         최초생성
 * @ 2021.03.16     박지영         CSR-2021-0848 차세대 전환 대응
 * @ 2021.09.27     서준호         CSR-2021-0741 권한 체크 추가
 * @ 2023.06.11     오지은         CSR-2023-0514 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbMemberCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbMemberCrctController.class);

	/** MbMemberCrctService */
	@Resource(name = "mbMemberCrctService")
	private MbMemberCrctService mbMemberCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 포털회원 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbMemberCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbMemberCrct/list.do")
	public String retrieveMbMemberCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbMemberCrctService.retrieveMbMemberCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbMemberCrctService.retrieveMbMemberCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbMemberCrct/list";
	}

	/**
	 * 포털회원 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbMemberCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberCrct/form.do")
	public String addMbMemberCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbMemberCrctVO", new MbMemberCrctVO());
		return "mb/mbMemberCrct/form";
	}

	/**
	 * 포털회원 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbMemberCrct/regist.do", method = RequestMethod.POST)
	public String addMbMemberCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbMemberCrctVO mbMemberCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbMemberCrctVO", mbMemberCrctVO);
			return "mb/mbMemberCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbMemberCrctVO.setRegId(loginVO.getUserId());
		mbMemberCrctVO.setUpdId(loginVO.getUserId());

		mbMemberCrctService.registMbMemberCrct(mbMemberCrctVO);
		status.setComplete();
		return "forward:/mb/mbMemberCrct/list.do";
	}

	/**
	 * 포털회원 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbMemberCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberCrct/detail.do")
	public String updateMbMemberCrctView(@RequestParam("sel_memberNo") String memberNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbMemberCrctVO vo = new MbMemberCrctVO();
		vo.setMemberNo(memberNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 mbMemberCrctVO
		model.addAttribute(retrieveMbMemberCrct(vo, searchVO));
		return "mb/mbMemberCrct/form";
	}

	/**
	 * 포털회원 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbMemberCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbMemberCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbMemberCrctVO retrieveMbMemberCrct(MbMemberCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbMemberCrctService.retrieveMbMemberCrct(vo);
	}

	/**
	 * 포털회원 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberCrct/modify.do")
	public String updateMbMemberCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbMemberCrctVO mbMemberCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbMemberCrctVO", mbMemberCrctVO);
			return "mb/mbMemberCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbMemberCrctVO.setUpdId(loginVO.getUserId());

		mbMemberCrctService.modifyMbMemberCrct(mbMemberCrctVO);
		status.setComplete();
		return "forward:/mb/mbMemberCrct/list.do";
	}

	/**
	 * 포털회원 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbMemberCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbMemberCrct/remove.do")
	public String deleteMbMemberCrct(MbMemberCrctVO mbMemberCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbMemberCrct : " + mbMemberCrctVO.getMemberNo());
		mbMemberCrctService.removeMbMemberCrct(mbMemberCrctVO);
		status.setComplete();
		return "forward:/mb/mbMemberCrct/list.do";
	}

}
