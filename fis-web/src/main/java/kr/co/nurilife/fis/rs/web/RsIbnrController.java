package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsIbnrService;
import kr.co.nurilife.fis.rs.service.RsIbnrVO;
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
 * @Class Name : RsIbnrController.java
 * @Description : 미보고발생손해액 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     신미경         최초생성
 * @ 2013.03.23     김성훈         CSR-2013-0862 예외처리 보완
 * @ 2019.03.19     장혜린         CSR-2019-0368 검색조건 기본값 변경
 * @ 2021.04.20     박지영         CSR-2021-0601 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsIbnrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrController.class);

	/** RsIbnrService */
	@Resource(name = "rsIbnrService")
	private RsIbnrService rsIbnrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 미보고발생손해액 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsIbnrList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsIbnrList.do")
	public String selectRsIbnrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsIbnrService.selectRsIbnrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsIbnrService.selectRsIbnrListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsIbnrList";
	}

	/**
	 * 미보고발생손해액 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsIbnrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsIbnrView.do")
	public String addRsIbnrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsIbnrVO", new RsIbnrVO());
		return "rs/rsIbnrRegister";
	}

	/**
	 * 미보고발생손해액을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsIbnr.do", method = RequestMethod.POST)
	public String addRsIbnr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsIbnrVO rsIbnrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsIbnrVO", rsIbnrVO);
			return "rs/rsIbnrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsIbnrVO.setRegId(loginVO.getUserId());
		rsIbnrVO.setUpdId(loginVO.getUserId());

		rsIbnrService.insertRsIbnr(rsIbnrVO);
		status.setComplete();
		return "forward:/rs/rsIbnrList.do";
	}

	/**
	 * 미보고발생손해액 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsIbnrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsIbnrView.do")
	public String updateRsIbnrView(@RequestParam("sel_ibnrNo") String ibnrNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsIbnrVO vo = new RsIbnrVO();
		vo.setIbnrNo(ibnrNo);
		// 변수명은 CoC 에 따라 rsIbnrVO
		model.addAttribute(selectRsIbnr(vo, searchVO));
		return "rs/rsIbnrRegister";
	}

	/**
	 * 미보고발생손해액을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsIbnrVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsIbnrVO selectRsIbnr(RsIbnrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsIbnrService.selectRsIbnr(vo);
	}

	/**
	 * 미보고발생손해액을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsIbnr.do")
	public String updateRsIbnr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsIbnrVO rsIbnrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsIbnrVO", rsIbnrVO);
			return "rs/rsIbnrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsIbnrVO.setUpdId(loginVO.getUserId());

		rsIbnrService.updateRsIbnr(rsIbnrVO);
		status.setComplete();
		return "forward:/rs/rsIbnrList.do";
	}

	/**
	 * 미보고발생손해액을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsIbnr.do")
	public String deleteRsIbnr(RsIbnrVO rsIbnrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsIbnr : " + rsIbnrVO.getIbnrNo());
		rsIbnrService.deleteRsIbnr(rsIbnrVO);
		status.setComplete();
		return "forward:/rs/rsIbnrList.do";
	}

}
