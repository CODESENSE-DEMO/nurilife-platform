package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmDmDaySumService;
import kr.co.nurilife.ccs.sm.service.SmDmDaySumVO;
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
 * @Class Name : SmDmDaySumController.java
 * @Description : 우편발송 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     황보람         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmDmDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmDaySumController.class);

	/** SmDmDaySumService */
	@Resource(name = "smDmDaySumService")
	private SmDmDaySumService smDmDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 우편발송 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smDmDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smDmDaySumList.do")
	public String selectSmDmDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smDmDaySumService.selectSmDmDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smDmDaySumService.selectSmDmDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smDmDaySumList";
	}

	/**
	 * 우편발송 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smDmDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmDmDaySumView.do")
	public String addSmDmDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smDmDaySumVO", new SmDmDaySumVO());
		return "sm/smDmDaySumRegister";
	}

	/**
	 * 우편발송 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmDmDaySum.do", method = RequestMethod.POST)
	public String addSmDmDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmDmDaySumVO smDmDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smDmDaySumVO", smDmDaySumVO);
			return "sm/smDmDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smDmDaySumVO.setRegId(loginVO.getUserId());
		smDmDaySumVO.setUpdId(loginVO.getUserId());

		smDmDaySumService.insertSmDmDaySum(smDmDaySumVO);
		status.setComplete();
		return "forward:/sm/smDmDaySumList.do";
	}

	/**
	 * 우편발송 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smDmDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmDmDaySumView.do")
	public String updateSmDmDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_dmTypeCd") String dmTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmDmDaySumVO vo = new SmDmDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setDmTypeCd(dmTypeCd);
		// 변수명은 CoC 에 따라 smDmDaySumVO
		model.addAttribute(selectSmDmDaySum(vo, searchVO));
		return "sm/smDmDaySumRegister";
	}

	/**
	 * 우편발송 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smDmDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmDmDaySumVO selectSmDmDaySum(SmDmDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smDmDaySumService.selectSmDmDaySum(vo);
	}

	/**
	 * 우편발송 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmDmDaySum.do")
	public String updateSmDmDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmDmDaySumVO smDmDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smDmDaySumVO", smDmDaySumVO);
			return "sm/smDmDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smDmDaySumVO.setUpdId(loginVO.getUserId());

		smDmDaySumService.updateSmDmDaySum(smDmDaySumVO);
		status.setComplete();
		return "forward:/sm/smDmDaySumList.do";
	}

	/**
	 * 우편발송 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmDmDaySum.do")
	public String deleteSmDmDaySum(SmDmDaySumVO smDmDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmDmDaySum : " + smDmDaySumVO.getSumDt());
		smDmDaySumService.deleteSmDmDaySum(smDmDaySumVO);
		status.setComplete();
		return "forward:/sm/smDmDaySumList.do";
	}

}
