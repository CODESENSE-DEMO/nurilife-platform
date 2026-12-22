package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsIbnrAprvService;
import kr.co.nurilife.fis.rs.service.RsIbnrAprvVO;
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
 * @Class Name : RsIbnrAprvController.java
 * @Description : 미보고발생손해액 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     한승우         최초생성
 * @ 2014.12.26     임재현         CSR-2014-0124 운영 오류 수정
 * @ 2022.03.15     장혜린         CSR-2022-0282 컬럼 추가에 따른 수정
 * @ 2023.06.20     황보람         CSR-2023-0250 컬럼 추가에 따른 수정
 * @ 2023.11.24     오지은         CSR-2023-0474 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsIbnrAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrAprvController.class);

	/** RsIbnrAprvService */
	@Resource(name = "rsIbnrAprvService")
	private RsIbnrAprvService rsIbnrAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 미보고발생손해액 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsIbnrAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsIbnrAprvList.do")
	public String selectRsIbnrAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsIbnrAprvService.selectRsIbnrAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsIbnrAprvService.selectRsIbnrAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsIbnrAprvList";
	}

	/**
	 * 미보고발생손해액 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsIbnrAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsIbnrAprvView.do")
	public String addRsIbnrAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsIbnrAprvVO", new RsIbnrAprvVO());
		return "rs/rsIbnrAprvRegister";
	}

	/**
	 * 미보고발생손해액 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsIbnrAprv.do", method = RequestMethod.POST)
	public String addRsIbnrAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsIbnrAprvVO rsIbnrAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsIbnrAprvVO", rsIbnrAprvVO);
			return "rs/rsIbnrAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsIbnrAprvVO.setRegId(loginVO.getUserId());
		rsIbnrAprvVO.setUpdId(loginVO.getUserId());

		rsIbnrAprvService.insertRsIbnrAprv(rsIbnrAprvVO);
		status.setComplete();
		return "forward:/rs/rsIbnrAprvList.do";
	}

	/**
	 * 미보고발생손해액 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsIbnrAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsIbnrAprvView.do")
	public String updateRsIbnrAprvView(@RequestParam("sel_ibnrNo") String ibnrNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsIbnrAprvVO vo = new RsIbnrAprvVO();
		vo.setIbnrNo(ibnrNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 rsIbnrAprvVO
		model.addAttribute(selectRsIbnrAprv(vo, searchVO));
		return "rs/rsIbnrAprvRegister";
	}

	/**
	 * 미보고발생손해액 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsIbnrAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsIbnrAprvVO selectRsIbnrAprv(RsIbnrAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsIbnrAprvService.selectRsIbnrAprv(vo);
	}

	/**
	 * 미보고발생손해액 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsIbnrAprv.do")
	public String updateRsIbnrAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsIbnrAprvVO rsIbnrAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsIbnrAprvVO", rsIbnrAprvVO);
			return "rs/rsIbnrAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsIbnrAprvVO.setUpdId(loginVO.getUserId());

		rsIbnrAprvService.updateRsIbnrAprv(rsIbnrAprvVO);
		status.setComplete();
		return "forward:/rs/rsIbnrAprvList.do";
	}

	/**
	 * 미보고발생손해액 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsIbnrAprv.do")
	public String deleteRsIbnrAprv(RsIbnrAprvVO rsIbnrAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsIbnrAprv : " + rsIbnrAprvVO.getIbnrNo());
		rsIbnrAprvService.deleteRsIbnrAprv(rsIbnrAprvVO);
		status.setComplete();
		return "forward:/rs/rsIbnrAprvList.do";
	}

}
