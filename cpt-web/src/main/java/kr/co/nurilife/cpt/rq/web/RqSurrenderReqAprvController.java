package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqAprvService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqAprvVO;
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
 * @Class Name : RqSurrenderReqAprvController.java
 * @Description : 해약신청 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     장혜린         최초생성
 * @ 2022.11.05     권혁진         CSR-2022-0493 예외처리 보완
 * @ 2024.02.26     한승우         CSR-2024-0066 정렬순서 변경
 * @ 2024.05.14     한승우         CSR-2024-0227 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqSurrenderReqAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqAprvController.class);

	/** RqSurrenderReqAprvService */
	@Resource(name = "rqSurrenderReqAprvService")
	private RqSurrenderReqAprvService rqSurrenderReqAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해약신청 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqSurrenderReqAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqSurrenderReqAprv/list.do")
	public String retrieveRqSurrenderReqAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqSurrenderReqAprvService.retrieveRqSurrenderReqAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqSurrenderReqAprvService.retrieveRqSurrenderReqAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqSurrenderReqAprv/list";
	}

	/**
	 * 해약신청 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqSurrenderReqAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqAprv/form.do")
	public String addRqSurrenderReqAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqSurrenderReqAprvVO", new RqSurrenderReqAprvVO());
		return "rq/rqSurrenderReqAprv/form";
	}

	/**
	 * 해약신청 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqSurrenderReqAprv/regist.do", method = RequestMethod.POST)
	public String addRqSurrenderReqAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqSurrenderReqAprvVO rqSurrenderReqAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqSurrenderReqAprvVO", rqSurrenderReqAprvVO);
			return "rq/rqSurrenderReqAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqSurrenderReqAprvVO.setRegId(loginVO.getUserId());
		rqSurrenderReqAprvVO.setUpdId(loginVO.getUserId());

		rqSurrenderReqAprvService.registRqSurrenderReqAprv(rqSurrenderReqAprvVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqAprv/list.do";
	}

	/**
	 * 해약신청 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqSurrenderReqAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqAprv/detail.do")
	public String updateRqSurrenderReqAprvView(@RequestParam("sel_surrReqNo") String surrReqNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqSurrenderReqAprvVO vo = new RqSurrenderReqAprvVO();
		vo.setSurrReqNo(surrReqNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 rqSurrenderReqAprvVO
		model.addAttribute(retrieveRqSurrenderReqAprv(vo, searchVO));
		return "rq/rqSurrenderReqAprv/form";
	}

	/**
	 * 해약신청 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqSurrenderReqAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqSurrenderReqAprvVO retrieveRqSurrenderReqAprv(RqSurrenderReqAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqSurrenderReqAprvService.retrieveRqSurrenderReqAprv(vo);
	}

	/**
	 * 해약신청 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqAprv/modify.do")
	public String updateRqSurrenderReqAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqSurrenderReqAprvVO rqSurrenderReqAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqSurrenderReqAprvVO", rqSurrenderReqAprvVO);
			return "rq/rqSurrenderReqAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqSurrenderReqAprvVO.setUpdId(loginVO.getUserId());

		rqSurrenderReqAprvService.modifyRqSurrenderReqAprv(rqSurrenderReqAprvVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqAprv/list.do";
	}

	/**
	 * 해약신청 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqAprv/remove.do")
	public String deleteRqSurrenderReqAprv(RqSurrenderReqAprvVO rqSurrenderReqAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqSurrenderReqAprv : " + rqSurrenderReqAprvVO.getSurrReqNo());
		rqSurrenderReqAprvService.removeRqSurrenderReqAprv(rqSurrenderReqAprvVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqAprv/list.do";
	}

}
