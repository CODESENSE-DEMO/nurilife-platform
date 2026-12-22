package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpRegulatoryAprvService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryAprvVO;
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
 * @Class Name : RpRegulatoryAprvController.java
 * @Description : 감독보고 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     황보람         최초생성
 * @ 2021.10.16     조은비         CSR-2021-0805 컬럼 추가에 따른 수정
 * @ 2023.08.22     강민호         CSR-2023-0116 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpRegulatoryAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryAprvController.class);

	/** RpRegulatoryAprvService */
	@Resource(name = "rpRegulatoryAprvService")
	private RpRegulatoryAprvService rpRegulatoryAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 감독보고 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpRegulatoryAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpRegulatoryAprv/list.do")
	public String retrieveRpRegulatoryAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpRegulatoryAprvService.retrieveRpRegulatoryAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpRegulatoryAprvService.retrieveRpRegulatoryAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpRegulatoryAprv/list";
	}

	/**
	 * 감독보고 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpRegulatoryAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryAprv/form.do")
	public String addRpRegulatoryAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpRegulatoryAprvVO", new RpRegulatoryAprvVO());
		return "rp/rpRegulatoryAprv/form";
	}

	/**
	 * 감독보고 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpRegulatoryAprv/regist.do", method = RequestMethod.POST)
	public String addRpRegulatoryAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpRegulatoryAprvVO rpRegulatoryAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpRegulatoryAprvVO", rpRegulatoryAprvVO);
			return "rp/rpRegulatoryAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpRegulatoryAprvVO.setRegId(loginVO.getUserId());
		rpRegulatoryAprvVO.setUpdId(loginVO.getUserId());

		rpRegulatoryAprvService.registRpRegulatoryAprv(rpRegulatoryAprvVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryAprv/list.do";
	}

	/**
	 * 감독보고 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpRegulatoryAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryAprv/detail.do")
	public String updateRpRegulatoryAprvView(@RequestParam("sel_regReportNo") String regReportNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpRegulatoryAprvVO vo = new RpRegulatoryAprvVO();
		vo.setRegReportNo(regReportNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 rpRegulatoryAprvVO
		model.addAttribute(retrieveRpRegulatoryAprv(vo, searchVO));
		return "rp/rpRegulatoryAprv/form";
	}

	/**
	 * 감독보고 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpRegulatoryAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpRegulatoryAprvVO retrieveRpRegulatoryAprv(RpRegulatoryAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpRegulatoryAprvService.retrieveRpRegulatoryAprv(vo);
	}

	/**
	 * 감독보고 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryAprv/modify.do")
	public String updateRpRegulatoryAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpRegulatoryAprvVO rpRegulatoryAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpRegulatoryAprvVO", rpRegulatoryAprvVO);
			return "rp/rpRegulatoryAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpRegulatoryAprvVO.setUpdId(loginVO.getUserId());

		rpRegulatoryAprvService.modifyRpRegulatoryAprv(rpRegulatoryAprvVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryAprv/list.do";
	}

	/**
	 * 감독보고 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryAprv/remove.do")
	public String deleteRpRegulatoryAprv(RpRegulatoryAprvVO rpRegulatoryAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpRegulatoryAprv : " + rpRegulatoryAprvVO.getRegReportNo());
		rpRegulatoryAprvService.removeRpRegulatoryAprv(rpRegulatoryAprvVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryAprv/list.do";
	}

}
