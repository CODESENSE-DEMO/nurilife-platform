package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsReserveReconService;
import kr.co.nurilife.fis.rs.service.RsReserveReconVO;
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
 * @Class Name : RsReserveReconController.java
 * @Description : 책임준비금 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     박지영         최초생성
 * @ 2013.11.12     장혜린         CSR-2013-0204 컬럼 추가에 따른 수정
 * @ 2018.03.14     신미경         CSR-2018-0365 불필요 로그 정리
 * @ 2018.07.02     최동욱         CSR-2018-0540 페이징 오류 수정
 * @ 2022.01.27     강민호         CSR-2022-0565 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsReserveReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsReserveReconController.class);

	/** RsReserveReconService */
	@Resource(name = "rsReserveReconService")
	private RsReserveReconService rsReserveReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 책임준비금 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsReserveReconList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsReserveReconList.do")
	public String selectRsReserveReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsReserveReconService.selectRsReserveReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsReserveReconService.selectRsReserveReconListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsReserveReconList";
	}

	/**
	 * 책임준비금 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsReserveReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsReserveReconView.do")
	public String addRsReserveReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsReserveReconVO", new RsReserveReconVO());
		return "rs/rsReserveReconRegister";
	}

	/**
	 * 책임준비금 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveReconList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsReserveRecon.do", method = RequestMethod.POST)
	public String addRsReserveRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsReserveReconVO rsReserveReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsReserveReconVO", rsReserveReconVO);
			return "rs/rsReserveReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsReserveReconVO.setRegId(loginVO.getUserId());
		rsReserveReconVO.setUpdId(loginVO.getUserId());

		rsReserveReconService.insertRsReserveRecon(rsReserveReconVO);
		status.setComplete();
		return "forward:/rs/rsReserveReconList.do";
	}

	/**
	 * 책임준비금 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsReserveReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsReserveReconView.do")
	public String updateRsReserveReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsReserveReconVO vo = new RsReserveReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 rsReserveReconVO
		model.addAttribute(selectRsReserveRecon(vo, searchVO));
		return "rs/rsReserveReconRegister";
	}

	/**
	 * 책임준비금 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsReserveReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsReserveReconVO selectRsReserveRecon(RsReserveReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsReserveReconService.selectRsReserveRecon(vo);
	}

	/**
	 * 책임준비금 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsReserveRecon.do")
	public String updateRsReserveRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsReserveReconVO rsReserveReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsReserveReconVO", rsReserveReconVO);
			return "rs/rsReserveReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsReserveReconVO.setUpdId(loginVO.getUserId());

		rsReserveReconService.updateRsReserveRecon(rsReserveReconVO);
		status.setComplete();
		return "forward:/rs/rsReserveReconList.do";
	}

	/**
	 * 책임준비금 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsReserveReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsReserveRecon.do")
	public String deleteRsReserveRecon(RsReserveReconVO rsReserveReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsReserveRecon : " + rsReserveReconVO.getReconDt());
		rsReserveReconService.deleteRsReserveRecon(rsReserveReconVO);
		status.setComplete();
		return "forward:/rs/rsReserveReconList.do";
	}

}
