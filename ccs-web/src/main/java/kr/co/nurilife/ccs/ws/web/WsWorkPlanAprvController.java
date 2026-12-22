package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanAprvService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanAprvVO;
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
 * @Class Name : WsWorkPlanAprvController.java
 * @Description : 근무계획 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.23     오지은         최초생성
 * @ 2016.06.27     김성훈         CSR-2016-0035 성능 개선(인덱스 힌트 추가)
 * @ 2017.08.18     장혜린         CSR-2017-0065 불필요 로그 정리
 * @ 2021.06.11     오지은         CSR-2021-0848 금감원 지적사항 반영
 * @ 2022.01.26     이정민         CSR-2022-0155 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsWorkPlanAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanAprvController.class);

	/** WsWorkPlanAprvService */
	@Resource(name = "wsWorkPlanAprvService")
	private WsWorkPlanAprvService wsWorkPlanAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 근무계획 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsWorkPlanAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsWorkPlanAprvList.do")
	public String selectWsWorkPlanAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsWorkPlanAprvService.selectWsWorkPlanAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsWorkPlanAprvService.selectWsWorkPlanAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsWorkPlanAprvList";
	}

	/**
	 * 근무계획 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsWorkPlanAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsWorkPlanAprvView.do")
	public String addWsWorkPlanAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsWorkPlanAprvVO", new WsWorkPlanAprvVO());
		return "ws/wsWorkPlanAprvRegister";
	}

	/**
	 * 근무계획 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsWorkPlanAprv.do", method = RequestMethod.POST)
	public String addWsWorkPlanAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsWorkPlanAprvVO wsWorkPlanAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsWorkPlanAprvVO", wsWorkPlanAprvVO);
			return "ws/wsWorkPlanAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsWorkPlanAprvVO.setRegId(loginVO.getUserId());
		wsWorkPlanAprvVO.setUpdId(loginVO.getUserId());

		wsWorkPlanAprvService.insertWsWorkPlanAprv(wsWorkPlanAprvVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanAprvList.do";
	}

	/**
	 * 근무계획 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsWorkPlanAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsWorkPlanAprvView.do")
	public String updateWsWorkPlanAprvView(@RequestParam("sel_workPlanNo") String workPlanNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsWorkPlanAprvVO vo = new WsWorkPlanAprvVO();
		vo.setWorkPlanNo(workPlanNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 wsWorkPlanAprvVO
		model.addAttribute(selectWsWorkPlanAprv(vo, searchVO));
		return "ws/wsWorkPlanAprvRegister";
	}

	/**
	 * 근무계획 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsWorkPlanAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsWorkPlanAprvVO selectWsWorkPlanAprv(WsWorkPlanAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsWorkPlanAprvService.selectWsWorkPlanAprv(vo);
	}

	/**
	 * 근무계획 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsWorkPlanAprv.do")
	public String updateWsWorkPlanAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsWorkPlanAprvVO wsWorkPlanAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsWorkPlanAprvVO", wsWorkPlanAprvVO);
			return "ws/wsWorkPlanAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsWorkPlanAprvVO.setUpdId(loginVO.getUserId());

		wsWorkPlanAprvService.updateWsWorkPlanAprv(wsWorkPlanAprvVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanAprvList.do";
	}

	/**
	 * 근무계획 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsWorkPlanAprv.do")
	public String deleteWsWorkPlanAprv(WsWorkPlanAprvVO wsWorkPlanAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsWorkPlanAprv : " + wsWorkPlanAprvVO.getWorkPlanNo());
		wsWorkPlanAprvService.deleteWsWorkPlanAprv(wsWorkPlanAprvVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanAprvList.do";
	}

}
