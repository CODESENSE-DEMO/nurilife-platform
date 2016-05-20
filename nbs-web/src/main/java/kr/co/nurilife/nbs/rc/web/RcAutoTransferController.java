package kr.co.nurilife.nbs.rc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.rc.service.RcAutoTransferService;
import kr.co.nurilife.nbs.rc.service.RcAutoTransferVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : RcAutoTransferController.java
 * @Description : 자동이체 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.23     신미경         최초생성
 * @ 2021.09.04     서준호         CSR-2021-0588 컬럼 추가에 따른 수정
 * @ 2023.04.01     장혜린         CSR-2023-0111 금감원 지적사항 반영
 * @ 2024.12.01     오지은         CSR-2024-0195 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2016.05.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RcAutoTransferController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RcAutoTransferController.class);

	/** RcAutoTransferService */
	@Resource(name = "rcAutoTransferService")
	private RcAutoTransferService rcAutoTransferService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자동이체 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rc/rcAutoTransfer/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rc/rcAutoTransfer/list.do")
	public String retrieveRcAutoTransferList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rcAutoTransferService.retrieveRcAutoTransferList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rcAutoTransferService.retrieveRcAutoTransferListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rc/rcAutoTransfer/list";
	}

	/**
	 * 자동이체 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rc/rcAutoTransfer/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rc/rcAutoTransfer/form.do", method = RequestMethod.GET)
	public String addRcAutoTransferView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rcAutoTransferVO", new RcAutoTransferVO());
		return "rc/rcAutoTransfer/form";
	}

	/**
	 * 자동이체을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rc/rcAutoTransfer/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rc/rcAutoTransfer/regist.do", method = RequestMethod.POST)
	public String addRcAutoTransfer(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RcAutoTransferVO rcAutoTransferVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rcAutoTransferVO", rcAutoTransferVO);
			return "rc/rcAutoTransfer/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rcAutoTransferVO.setRegId(loginVO.getUserId());
		rcAutoTransferVO.setUpdId(loginVO.getUserId());

		rcAutoTransferService.registRcAutoTransfer(rcAutoTransferVO);
		status.setComplete();
		return "forward:/rc/rcAutoTransfer/list.do";
	}

	/**
	 * 자동이체 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rc/rcAutoTransfer/form"
	 * @exception Exception
	 */
	@RequestMapping("/rc/rcAutoTransfer/detail.do")
	public String updateRcAutoTransferView(@RequestParam("sel_contNo") String contNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RcAutoTransferVO vo = new RcAutoTransferVO();
		vo.setContNo(contNo);
		// 변수명은 CoC 에 따라 rcAutoTransferVO
		model.addAttribute(retrieveRcAutoTransfer(vo, searchVO));
		return "rc/rcAutoTransfer/form";
	}

	/**
	 * 자동이체을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RcAutoTransferVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rcAutoTransferVO") - 조회한 정보
	 * @exception Exception
	 */
	public RcAutoTransferVO retrieveRcAutoTransfer(RcAutoTransferVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rcAutoTransferService.retrieveRcAutoTransfer(vo);
	}

	/**
	 * 자동이체을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rc/rcAutoTransfer/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rc/rcAutoTransfer/modify.do")
	public String updateRcAutoTransfer(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RcAutoTransferVO rcAutoTransferVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rcAutoTransferVO", rcAutoTransferVO);
			return "rc/rcAutoTransfer/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rcAutoTransferVO.setUpdId(loginVO.getUserId());

		rcAutoTransferService.modifyRcAutoTransfer(rcAutoTransferVO);
		status.setComplete();
		return "forward:/rc/rcAutoTransfer/list.do";
	}

	/**
	 * 자동이체을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rc/rcAutoTransfer/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rc/rcAutoTransfer/remove.do")
	public String deleteRcAutoTransfer(RcAutoTransferVO rcAutoTransferVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RcAutoTransfer : " + rcAutoTransferVO.getContNo());
		rcAutoTransferService.removeRcAutoTransfer(rcAutoTransferVO);
		status.setComplete();
		return "forward:/rc/rcAutoTransfer/list.do";
	}

}
