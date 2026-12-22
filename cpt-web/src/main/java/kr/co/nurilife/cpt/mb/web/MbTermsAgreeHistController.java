package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeHistService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeHistVO;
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
 * @Class Name : MbTermsAgreeHistController.java
 * @Description : 약관동의 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     윤태식         최초생성
 * @ 2019.05.04     서준호         CSR-2019-0733 정렬순서 변경
 * @ 2021.04.26     황보람         CSR-2021-0361 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbTermsAgreeHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeHistController.class);

	/** MbTermsAgreeHistService */
	@Resource(name = "mbTermsAgreeHistService")
	private MbTermsAgreeHistService mbTermsAgreeHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 약관동의 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbTermsAgreeHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbTermsAgreeHist/list.do")
	public String retrieveMbTermsAgreeHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbTermsAgreeHistService.retrieveMbTermsAgreeHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbTermsAgreeHistService.retrieveMbTermsAgreeHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbTermsAgreeHist/list";
	}

	/**
	 * 약관동의 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbTermsAgreeHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeHist/form.do")
	public String addMbTermsAgreeHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbTermsAgreeHistVO", new MbTermsAgreeHistVO());
		return "mb/mbTermsAgreeHist/form";
	}

	/**
	 * 약관동의 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbTermsAgreeHist/regist.do", method = RequestMethod.POST)
	public String addMbTermsAgreeHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbTermsAgreeHistVO mbTermsAgreeHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbTermsAgreeHistVO", mbTermsAgreeHistVO);
			return "mb/mbTermsAgreeHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbTermsAgreeHistVO.setRegId(loginVO.getUserId());
		mbTermsAgreeHistVO.setUpdId(loginVO.getUserId());

		mbTermsAgreeHistService.registMbTermsAgreeHist(mbTermsAgreeHistVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeHist/list.do";
	}

	/**
	 * 약관동의 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbTermsAgreeHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeHist/detail.do")
	public String updateMbTermsAgreeHistView(@RequestParam("sel_agreeNo") String agreeNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbTermsAgreeHistVO vo = new MbTermsAgreeHistVO();
		vo.setAgreeNo(agreeNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 mbTermsAgreeHistVO
		model.addAttribute(retrieveMbTermsAgreeHist(vo, searchVO));
		return "mb/mbTermsAgreeHist/form";
	}

	/**
	 * 약관동의 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbTermsAgreeHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbTermsAgreeHistVO retrieveMbTermsAgreeHist(MbTermsAgreeHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbTermsAgreeHistService.retrieveMbTermsAgreeHist(vo);
	}

	/**
	 * 약관동의 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeHist/modify.do")
	public String updateMbTermsAgreeHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbTermsAgreeHistVO mbTermsAgreeHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbTermsAgreeHistVO", mbTermsAgreeHistVO);
			return "mb/mbTermsAgreeHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbTermsAgreeHistVO.setUpdId(loginVO.getUserId());

		mbTermsAgreeHistService.modifyMbTermsAgreeHist(mbTermsAgreeHistVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeHist/list.do";
	}

	/**
	 * 약관동의 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeHist/remove.do")
	public String deleteMbTermsAgreeHist(MbTermsAgreeHistVO mbTermsAgreeHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbTermsAgreeHist : " + mbTermsAgreeHistVO.getAgreeNo());
		mbTermsAgreeHistService.removeMbTermsAgreeHist(mbTermsAgreeHistVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeHist/list.do";
	}

}
