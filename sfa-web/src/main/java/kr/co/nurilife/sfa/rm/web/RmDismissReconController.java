package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmDismissReconService;
import kr.co.nurilife.sfa.rm.service.RmDismissReconVO;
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
 * @Class Name : RmDismissReconController.java
 * @Description : 해촉 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     강민호         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmDismissReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmDismissReconController.class);

	/** RmDismissReconService */
	@Resource(name = "rmDismissReconService")
	private RmDismissReconService rmDismissReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해촉 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmDismissRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmDismissRecon/list.do")
	public String retrieveRmDismissReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmDismissReconService.retrieveRmDismissReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmDismissReconService.retrieveRmDismissReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmDismissRecon/list";
	}

	/**
	 * 해촉 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmDismissRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissRecon/form.do")
	public String addRmDismissReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmDismissReconVO", new RmDismissReconVO());
		return "rm/rmDismissRecon/form";
	}

	/**
	 * 해촉 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismissRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmDismissRecon/regist.do", method = RequestMethod.POST)
	public String addRmDismissRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmDismissReconVO rmDismissReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmDismissReconVO", rmDismissReconVO);
			return "rm/rmDismissRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmDismissReconVO.setRegId(loginVO.getUserId());
		rmDismissReconVO.setUpdId(loginVO.getUserId());

		rmDismissReconService.registRmDismissRecon(rmDismissReconVO);
		status.setComplete();
		return "forward:/rm/rmDismissRecon/list.do";
	}

	/**
	 * 해촉 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmDismissRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissRecon/detail.do")
	public String updateRmDismissReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmDismissReconVO vo = new RmDismissReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 rmDismissReconVO
		model.addAttribute(retrieveRmDismissRecon(vo, searchVO));
		return "rm/rmDismissRecon/form";
	}

	/**
	 * 해촉 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmDismissReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmDismissReconVO retrieveRmDismissRecon(RmDismissReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmDismissReconService.retrieveRmDismissRecon(vo);
	}

	/**
	 * 해촉 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismissRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissRecon/modify.do")
	public String updateRmDismissRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmDismissReconVO rmDismissReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmDismissReconVO", rmDismissReconVO);
			return "rm/rmDismissRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmDismissReconVO.setUpdId(loginVO.getUserId());

		rmDismissReconService.modifyRmDismissRecon(rmDismissReconVO);
		status.setComplete();
		return "forward:/rm/rmDismissRecon/list.do";
	}

	/**
	 * 해촉 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismissRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismissRecon/remove.do")
	public String deleteRmDismissRecon(RmDismissReconVO rmDismissReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmDismissRecon : " + rmDismissReconVO.getReconDt());
		rmDismissReconService.removeRmDismissRecon(rmDismissReconVO);
		status.setComplete();
		return "forward:/rm/rmDismissRecon/list.do";
	}

}
