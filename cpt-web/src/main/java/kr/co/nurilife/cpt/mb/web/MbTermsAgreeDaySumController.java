package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeDaySumService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeDaySumVO;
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
 * @Class Name : MbTermsAgreeDaySumController.java
 * @Description : 약관동의 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.02     최동욱         최초생성
 * @ 2022.01.24     권혁진         CSR-2022-0814 성능 개선(인덱스 힌트 추가)
 * @ 2022.12.25     신미경         CSR-2022-0285 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbTermsAgreeDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeDaySumController.class);

	/** MbTermsAgreeDaySumService */
	@Resource(name = "mbTermsAgreeDaySumService")
	private MbTermsAgreeDaySumService mbTermsAgreeDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 약관동의 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbTermsAgreeDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbTermsAgreeDaySum/list.do")
	public String retrieveMbTermsAgreeDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbTermsAgreeDaySumService.retrieveMbTermsAgreeDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbTermsAgreeDaySumService.retrieveMbTermsAgreeDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbTermsAgreeDaySum/list";
	}

	/**
	 * 약관동의 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbTermsAgreeDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeDaySum/form.do")
	public String addMbTermsAgreeDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbTermsAgreeDaySumVO", new MbTermsAgreeDaySumVO());
		return "mb/mbTermsAgreeDaySum/form";
	}

	/**
	 * 약관동의 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbTermsAgreeDaySum/regist.do", method = RequestMethod.POST)
	public String addMbTermsAgreeDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbTermsAgreeDaySumVO mbTermsAgreeDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbTermsAgreeDaySumVO", mbTermsAgreeDaySumVO);
			return "mb/mbTermsAgreeDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbTermsAgreeDaySumVO.setRegId(loginVO.getUserId());
		mbTermsAgreeDaySumVO.setUpdId(loginVO.getUserId());

		mbTermsAgreeDaySumService.registMbTermsAgreeDaySum(mbTermsAgreeDaySumVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeDaySum/list.do";
	}

	/**
	 * 약관동의 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbTermsAgreeDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeDaySum/detail.do")
	public String updateMbTermsAgreeDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_channelCd") String channelCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbTermsAgreeDaySumVO vo = new MbTermsAgreeDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setChannelCd(channelCd);
		// 변수명은 CoC 에 따라 mbTermsAgreeDaySumVO
		model.addAttribute(retrieveMbTermsAgreeDaySum(vo, searchVO));
		return "mb/mbTermsAgreeDaySum/form";
	}

	/**
	 * 약관동의 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbTermsAgreeDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbTermsAgreeDaySumVO retrieveMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbTermsAgreeDaySumService.retrieveMbTermsAgreeDaySum(vo);
	}

	/**
	 * 약관동의 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeDaySum/modify.do")
	public String updateMbTermsAgreeDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbTermsAgreeDaySumVO mbTermsAgreeDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbTermsAgreeDaySumVO", mbTermsAgreeDaySumVO);
			return "mb/mbTermsAgreeDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbTermsAgreeDaySumVO.setUpdId(loginVO.getUserId());

		mbTermsAgreeDaySumService.modifyMbTermsAgreeDaySum(mbTermsAgreeDaySumVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeDaySum/list.do";
	}

	/**
	 * 약관동의 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbTermsAgreeDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbTermsAgreeDaySum/remove.do")
	public String deleteMbTermsAgreeDaySum(MbTermsAgreeDaySumVO mbTermsAgreeDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbTermsAgreeDaySum : " + mbTermsAgreeDaySumVO.getSumDt());
		mbTermsAgreeDaySumService.removeMbTermsAgreeDaySum(mbTermsAgreeDaySumVO);
		status.setComplete();
		return "forward:/mb/mbTermsAgreeDaySum/list.do";
	}

}
