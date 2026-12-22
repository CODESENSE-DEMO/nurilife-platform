package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmContTransferService;
import kr.co.nurilife.sfa.rm.service.RmContTransferVO;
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
 * @Class Name : RmContTransferController.java
 * @Description : 계약이관 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     서준호         최초생성
 * @ 2018.11.01     정수진         CSR-2018-0586 개인정보 마스킹 적용
 * @ 2020.06.02     신미경         CSR-2020-0396 예외처리 보완
 * @ 2022.07.19     조은비         CSR-2022-0093 정렬순서 변경
 * @ 2022.11.21     황보람         CSR-2022-0468 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmContTransferController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferController.class);

	/** RmContTransferService */
	@Resource(name = "rmContTransferService")
	private RmContTransferService rmContTransferService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약이관 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmContTransfer/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmContTransfer/list.do")
	public String retrieveRmContTransferList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmContTransferService.retrieveRmContTransferList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmContTransferService.retrieveRmContTransferListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmContTransfer/list";
	}

	/**
	 * 계약이관 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmContTransfer/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransfer/form.do")
	public String addRmContTransferView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmContTransferVO", new RmContTransferVO());
		return "rm/rmContTransfer/form";
	}

	/**
	 * 계약이관을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransfer/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmContTransfer/regist.do", method = RequestMethod.POST)
	public String addRmContTransfer(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmContTransferVO rmContTransferVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmContTransferVO", rmContTransferVO);
			return "rm/rmContTransfer/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmContTransferVO.setRegId(loginVO.getUserId());
		rmContTransferVO.setUpdId(loginVO.getUserId());

		rmContTransferService.registRmContTransfer(rmContTransferVO);
		status.setComplete();
		return "forward:/rm/rmContTransfer/list.do";
	}

	/**
	 * 계약이관 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmContTransfer/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransfer/detail.do")
	public String updateRmContTransferView(@RequestParam("sel_contTransferNo") String contTransferNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmContTransferVO vo = new RmContTransferVO();
		vo.setContTransferNo(contTransferNo);
		// 변수명은 CoC 에 따라 rmContTransferVO
		model.addAttribute(retrieveRmContTransfer(vo, searchVO));
		return "rm/rmContTransfer/form";
	}

	/**
	 * 계약이관을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmContTransferVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmContTransferVO retrieveRmContTransfer(RmContTransferVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmContTransferService.retrieveRmContTransfer(vo);
	}

	/**
	 * 계약이관을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransfer/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransfer/modify.do")
	public String updateRmContTransfer(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmContTransferVO rmContTransferVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmContTransferVO", rmContTransferVO);
			return "rm/rmContTransfer/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmContTransferVO.setUpdId(loginVO.getUserId());

		rmContTransferService.modifyRmContTransfer(rmContTransferVO);
		status.setComplete();
		return "forward:/rm/rmContTransfer/list.do";
	}

	/**
	 * 계약이관을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmContTransfer/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmContTransfer/remove.do")
	public String deleteRmContTransfer(RmContTransferVO rmContTransferVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmContTransfer : " + rmContTransferVO.getContTransferNo());
		rmContTransferService.removeRmContTransfer(rmContTransferVO);
		status.setComplete();
		return "forward:/rm/rmContTransfer/list.do";
	}

}
