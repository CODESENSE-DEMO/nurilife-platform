package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqAtchService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqAtchVO;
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
 * @Class Name : RqSurrenderReqAtchController.java
 * @Description : 해약신청 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     권혁진         최초생성
 * @ 2020.02.24     황보람         CSR-2020-0239 운영 오류 수정
 * @ 2020.07.14     서준호         CSR-2020-0456 성능 개선(인덱스 힌트 추가)
 * @ 2021.01.06     황보람         CSR-2021-0650 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqSurrenderReqAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqAtchController.class);

	/** RqSurrenderReqAtchService */
	@Resource(name = "rqSurrenderReqAtchService")
	private RqSurrenderReqAtchService rqSurrenderReqAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해약신청 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqSurrenderReqAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqSurrenderReqAtch/list.do")
	public String retrieveRqSurrenderReqAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqSurrenderReqAtchService.retrieveRqSurrenderReqAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqSurrenderReqAtchService.retrieveRqSurrenderReqAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqSurrenderReqAtch/list";
	}

	/**
	 * 해약신청 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqSurrenderReqAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqAtch/form.do")
	public String addRqSurrenderReqAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqSurrenderReqAtchVO", new RqSurrenderReqAtchVO());
		return "rq/rqSurrenderReqAtch/form";
	}

	/**
	 * 해약신청 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqSurrenderReqAtch/regist.do", method = RequestMethod.POST)
	public String addRqSurrenderReqAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqSurrenderReqAtchVO rqSurrenderReqAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqSurrenderReqAtchVO", rqSurrenderReqAtchVO);
			return "rq/rqSurrenderReqAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqSurrenderReqAtchVO.setRegId(loginVO.getUserId());
		rqSurrenderReqAtchVO.setUpdId(loginVO.getUserId());

		rqSurrenderReqAtchService.registRqSurrenderReqAtch(rqSurrenderReqAtchVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqAtch/list.do";
	}

	/**
	 * 해약신청 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqSurrenderReqAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqAtch/detail.do")
	public String updateRqSurrenderReqAtchView(@RequestParam("sel_surrReqNo") String surrReqNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqSurrenderReqAtchVO vo = new RqSurrenderReqAtchVO();
		vo.setSurrReqNo(surrReqNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 rqSurrenderReqAtchVO
		model.addAttribute(retrieveRqSurrenderReqAtch(vo, searchVO));
		return "rq/rqSurrenderReqAtch/form";
	}

	/**
	 * 해약신청 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqSurrenderReqAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqSurrenderReqAtchVO retrieveRqSurrenderReqAtch(RqSurrenderReqAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqSurrenderReqAtchService.retrieveRqSurrenderReqAtch(vo);
	}

	/**
	 * 해약신청 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqAtch/modify.do")
	public String updateRqSurrenderReqAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqSurrenderReqAtchVO rqSurrenderReqAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqSurrenderReqAtchVO", rqSurrenderReqAtchVO);
			return "rq/rqSurrenderReqAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqSurrenderReqAtchVO.setUpdId(loginVO.getUserId());

		rqSurrenderReqAtchService.modifyRqSurrenderReqAtch(rqSurrenderReqAtchVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqAtch/list.do";
	}

	/**
	 * 해약신청 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqAtch/remove.do")
	public String deleteRqSurrenderReqAtch(RqSurrenderReqAtchVO rqSurrenderReqAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqSurrenderReqAtch : " + rqSurrenderReqAtchVO.getSurrReqNo());
		rqSurrenderReqAtchService.removeRqSurrenderReqAtch(rqSurrenderReqAtchVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqAtch/list.do";
	}

}
