package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsIbnrHistService;
import kr.co.nurilife.fis.rs.service.RsIbnrHistVO;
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
 * @Class Name : RsIbnrHistController.java
 * @Description : 미보고발생손해액 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     신미경         최초생성
 * @ 2017.03.15     신미경         CSR-2017-0777 성능 개선(인덱스 힌트 추가)
 * @ 2023.04.01     임재현         CSR-2023-0259 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsIbnrHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrHistController.class);

	/** RsIbnrHistService */
	@Resource(name = "rsIbnrHistService")
	private RsIbnrHistService rsIbnrHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 미보고발생손해액 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsIbnrHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsIbnrHistList.do")
	public String selectRsIbnrHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsIbnrHistService.selectRsIbnrHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsIbnrHistService.selectRsIbnrHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsIbnrHistList";
	}

	/**
	 * 미보고발생손해액 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsIbnrHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsIbnrHistView.do")
	public String addRsIbnrHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsIbnrHistVO", new RsIbnrHistVO());
		return "rs/rsIbnrHistRegister";
	}

	/**
	 * 미보고발생손해액 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsIbnrHist.do", method = RequestMethod.POST)
	public String addRsIbnrHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsIbnrHistVO rsIbnrHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsIbnrHistVO", rsIbnrHistVO);
			return "rs/rsIbnrHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsIbnrHistVO.setRegId(loginVO.getUserId());
		rsIbnrHistVO.setUpdId(loginVO.getUserId());

		rsIbnrHistService.insertRsIbnrHist(rsIbnrHistVO);
		status.setComplete();
		return "forward:/rs/rsIbnrHistList.do";
	}

	/**
	 * 미보고발생손해액 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsIbnrHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsIbnrHistView.do")
	public String updateRsIbnrHistView(@RequestParam("sel_ibnrNo") String ibnrNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsIbnrHistVO vo = new RsIbnrHistVO();
		vo.setIbnrNo(ibnrNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rsIbnrHistVO
		model.addAttribute(selectRsIbnrHist(vo, searchVO));
		return "rs/rsIbnrHistRegister";
	}

	/**
	 * 미보고발생손해액 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsIbnrHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsIbnrHistVO selectRsIbnrHist(RsIbnrHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsIbnrHistService.selectRsIbnrHist(vo);
	}

	/**
	 * 미보고발생손해액 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsIbnrHist.do")
	public String updateRsIbnrHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsIbnrHistVO rsIbnrHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsIbnrHistVO", rsIbnrHistVO);
			return "rs/rsIbnrHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsIbnrHistVO.setUpdId(loginVO.getUserId());

		rsIbnrHistService.updateRsIbnrHist(rsIbnrHistVO);
		status.setComplete();
		return "forward:/rs/rsIbnrHistList.do";
	}

	/**
	 * 미보고발생손해액 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsIbnrHist.do")
	public String deleteRsIbnrHist(RsIbnrHistVO rsIbnrHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsIbnrHist : " + rsIbnrHistVO.getIbnrNo());
		rsIbnrHistService.deleteRsIbnrHist(rsIbnrHistVO);
		status.setComplete();
		return "forward:/rs/rsIbnrHistList.do";
	}

}
