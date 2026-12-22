package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupDaySumService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupDaySumVO;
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
 * @Class Name : WsSkillGroupDaySumController.java
 * @Description : 스킬그룹 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     권혁진         최초생성
 * @ 2015.05.05     조은비         CSR-2015-0004 페이징 오류 수정
 * @ 2020.05.25     최동욱         CSR-2020-0483 상품 개정 반영
 * @ 2020.07.02     장혜린         CSR-2020-0787 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsSkillGroupDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsSkillGroupDaySumController.class);

	/** WsSkillGroupDaySumService */
	@Resource(name = "wsSkillGroupDaySumService")
	private WsSkillGroupDaySumService wsSkillGroupDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 스킬그룹 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsSkillGroupDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsSkillGroupDaySumList.do")
	public String selectWsSkillGroupDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsSkillGroupDaySumService.selectWsSkillGroupDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsSkillGroupDaySumService.selectWsSkillGroupDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsSkillGroupDaySumList";
	}

	/**
	 * 스킬그룹 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsSkillGroupDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsSkillGroupDaySumView.do")
	public String addWsSkillGroupDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsSkillGroupDaySumVO", new WsSkillGroupDaySumVO());
		return "ws/wsSkillGroupDaySumRegister";
	}

	/**
	 * 스킬그룹 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsSkillGroupDaySum.do", method = RequestMethod.POST)
	public String addWsSkillGroupDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsSkillGroupDaySumVO wsSkillGroupDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsSkillGroupDaySumVO", wsSkillGroupDaySumVO);
			return "ws/wsSkillGroupDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsSkillGroupDaySumVO.setRegId(loginVO.getUserId());
		wsSkillGroupDaySumVO.setUpdId(loginVO.getUserId());

		wsSkillGroupDaySumService.insertWsSkillGroupDaySum(wsSkillGroupDaySumVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupDaySumList.do";
	}

	/**
	 * 스킬그룹 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsSkillGroupDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsSkillGroupDaySumView.do")
	public String updateWsSkillGroupDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_skillTypeCd") String skillTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsSkillGroupDaySumVO vo = new WsSkillGroupDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setSkillTypeCd(skillTypeCd);
		// 변수명은 CoC 에 따라 wsSkillGroupDaySumVO
		model.addAttribute(selectWsSkillGroupDaySum(vo, searchVO));
		return "ws/wsSkillGroupDaySumRegister";
	}

	/**
	 * 스킬그룹 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsSkillGroupDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsSkillGroupDaySumVO selectWsSkillGroupDaySum(WsSkillGroupDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsSkillGroupDaySumService.selectWsSkillGroupDaySum(vo);
	}

	/**
	 * 스킬그룹 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsSkillGroupDaySum.do")
	public String updateWsSkillGroupDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsSkillGroupDaySumVO wsSkillGroupDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsSkillGroupDaySumVO", wsSkillGroupDaySumVO);
			return "ws/wsSkillGroupDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsSkillGroupDaySumVO.setUpdId(loginVO.getUserId());

		wsSkillGroupDaySumService.updateWsSkillGroupDaySum(wsSkillGroupDaySumVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupDaySumList.do";
	}

	/**
	 * 스킬그룹 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsSkillGroupDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsSkillGroupDaySum.do")
	public String deleteWsSkillGroupDaySum(WsSkillGroupDaySumVO wsSkillGroupDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsSkillGroupDaySum : " + wsSkillGroupDaySumVO.getSumDt());
		wsSkillGroupDaySumService.deleteWsSkillGroupDaySum(wsSkillGroupDaySumVO);
		status.setComplete();
		return "forward:/ws/wsSkillGroupDaySumList.do";
	}

}
