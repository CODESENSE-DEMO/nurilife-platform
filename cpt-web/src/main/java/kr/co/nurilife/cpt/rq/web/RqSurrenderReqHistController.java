package kr.co.nurilife.cpt.rq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqHistService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqHistVO;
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
 * @Class Name : RqSurrenderReqHistController.java
 * @Description : 해약신청 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     한승우         최초생성
 * @ 2020.10.14     정수진         CSR-2020-0432 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RqSurrenderReqHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqHistController.class);

	/** RqSurrenderReqHistService */
	@Resource(name = "rqSurrenderReqHistService")
	private RqSurrenderReqHistService rqSurrenderReqHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해약신청 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rq/rqSurrenderReqHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqSurrenderReqHist/list.do")
	public String retrieveRqSurrenderReqHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rqSurrenderReqHistService.retrieveRqSurrenderReqHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rqSurrenderReqHistService.retrieveRqSurrenderReqHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rq/rqSurrenderReqHist/list";
	}

	/**
	 * 해약신청 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqSurrenderReqHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqHist/form.do")
	public String addRqSurrenderReqHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rqSurrenderReqHistVO", new RqSurrenderReqHistVO());
		return "rq/rqSurrenderReqHist/form";
	}

	/**
	 * 해약신청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rq/rqSurrenderReqHist/regist.do", method = RequestMethod.POST)
	public String addRqSurrenderReqHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqSurrenderReqHistVO rqSurrenderReqHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqSurrenderReqHistVO", rqSurrenderReqHistVO);
			return "rq/rqSurrenderReqHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqSurrenderReqHistVO.setRegId(loginVO.getUserId());
		rqSurrenderReqHistVO.setUpdId(loginVO.getUserId());

		rqSurrenderReqHistService.registRqSurrenderReqHist(rqSurrenderReqHistVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqHist/list.do";
	}

	/**
	 * 해약신청 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rq/rqSurrenderReqHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqHist/detail.do")
	public String updateRqSurrenderReqHistView(@RequestParam("sel_surrReqNo") String surrReqNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RqSurrenderReqHistVO vo = new RqSurrenderReqHistVO();
		vo.setSurrReqNo(surrReqNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rqSurrenderReqHistVO
		model.addAttribute(retrieveRqSurrenderReqHist(vo, searchVO));
		return "rq/rqSurrenderReqHist/form";
	}

	/**
	 * 해약신청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rqSurrenderReqHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RqSurrenderReqHistVO retrieveRqSurrenderReqHist(RqSurrenderReqHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rqSurrenderReqHistService.retrieveRqSurrenderReqHist(vo);
	}

	/**
	 * 해약신청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqHist/modify.do")
	public String updateRqSurrenderReqHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RqSurrenderReqHistVO rqSurrenderReqHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rqSurrenderReqHistVO", rqSurrenderReqHistVO);
			return "rq/rqSurrenderReqHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rqSurrenderReqHistVO.setUpdId(loginVO.getUserId());

		rqSurrenderReqHistService.modifyRqSurrenderReqHist(rqSurrenderReqHistVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqHist/list.do";
	}

	/**
	 * 해약신청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rq/rqSurrenderReqHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rq/rqSurrenderReqHist/remove.do")
	public String deleteRqSurrenderReqHist(RqSurrenderReqHistVO rqSurrenderReqHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RqSurrenderReqHist : " + rqSurrenderReqHistVO.getSurrReqNo());
		rqSurrenderReqHistService.removeRqSurrenderReqHist(rqSurrenderReqHistVO);
		status.setComplete();
		return "forward:/rq/rqSurrenderReqHist/list.do";
	}

}
