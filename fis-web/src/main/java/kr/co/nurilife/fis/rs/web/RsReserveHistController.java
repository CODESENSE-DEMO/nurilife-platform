package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsReserveHistService;
import kr.co.nurilife.fis.rs.service.RsReserveHistVO;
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
 * @Class Name : RsReserveHistController.java
 * @Description : 책임준비금 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     김성훈         최초생성
 * @ 2016.05.05     윤태식         CSR-2016-0647 페이징 오류 수정
 * @ 2017.01.02     황보람         CSR-2017-0198 불필요 로그 정리
 * @ 2017.09.25     한승우         CSR-2017-0549 정렬순서 변경
 * @ 2019.12.20     권혁진         CSR-2019-0609 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsReserveHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsReserveHistController.class);

	/** RsReserveHistService */
	@Resource(name = "rsReserveHistService")
	private RsReserveHistService rsReserveHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 책임준비금 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsReserveHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsReserveHistList.do")
	public String selectRsReserveHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsReserveHistService.selectRsReserveHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsReserveHistService.selectRsReserveHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsReserveHistList";
	}

	/**
	 * 책임준비금 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsReserveHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsReserveHistView.do")
	public String addRsReserveHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsReserveHistVO", new RsReserveHistVO());
		return "rs/rsReserveHistRegister";
	}

	/**
	 * 책임준비금 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsReserveHist.do", method = RequestMethod.POST)
	public String addRsReserveHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsReserveHistVO rsReserveHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsReserveHistVO", rsReserveHistVO);
			return "rs/rsReserveHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsReserveHistVO.setRegId(loginVO.getUserId());
		rsReserveHistVO.setUpdId(loginVO.getUserId());

		rsReserveHistService.insertRsReserveHist(rsReserveHistVO);
		status.setComplete();
		return "forward:/rs/rsReserveHistList.do";
	}

	/**
	 * 책임준비금 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsReserveHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsReserveHistView.do")
	public String updateRsReserveHistView(@RequestParam("sel_reserveNo") String reserveNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsReserveHistVO vo = new RsReserveHistVO();
		vo.setReserveNo(reserveNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rsReserveHistVO
		model.addAttribute(selectRsReserveHist(vo, searchVO));
		return "rs/rsReserveHistRegister";
	}

	/**
	 * 책임준비금 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsReserveHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsReserveHistVO selectRsReserveHist(RsReserveHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsReserveHistService.selectRsReserveHist(vo);
	}

	/**
	 * 책임준비금 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsReserveHist.do")
	public String updateRsReserveHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsReserveHistVO rsReserveHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsReserveHistVO", rsReserveHistVO);
			return "rs/rsReserveHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsReserveHistVO.setUpdId(loginVO.getUserId());

		rsReserveHistService.updateRsReserveHist(rsReserveHistVO);
		status.setComplete();
		return "forward:/rs/rsReserveHistList.do";
	}

	/**
	 * 책임준비금 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsReserveHist.do")
	public String deleteRsReserveHist(RsReserveHistVO rsReserveHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsReserveHist : " + rsReserveHistVO.getReserveNo());
		rsReserveHistService.deleteRsReserveHist(rsReserveHistVO);
		status.setComplete();
		return "forward:/rs/rsReserveHistList.do";
	}

}
