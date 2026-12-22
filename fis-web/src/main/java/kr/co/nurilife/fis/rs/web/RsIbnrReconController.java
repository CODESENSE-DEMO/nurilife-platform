package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsIbnrReconService;
import kr.co.nurilife.fis.rs.service.RsIbnrReconVO;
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
 * @Class Name : RsIbnrReconController.java
 * @Description : 미보고발생손해액 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     신미경         최초생성
 * @ 2015.12.13     김성훈         CSR-2015-0598 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsIbnrReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrReconController.class);

	/** RsIbnrReconService */
	@Resource(name = "rsIbnrReconService")
	private RsIbnrReconService rsIbnrReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 미보고발생손해액 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsIbnrReconList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsIbnrReconList.do")
	public String selectRsIbnrReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsIbnrReconService.selectRsIbnrReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsIbnrReconService.selectRsIbnrReconListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsIbnrReconList";
	}

	/**
	 * 미보고발생손해액 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsIbnrReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsIbnrReconView.do")
	public String addRsIbnrReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsIbnrReconVO", new RsIbnrReconVO());
		return "rs/rsIbnrReconRegister";
	}

	/**
	 * 미보고발생손해액 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrReconList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsIbnrRecon.do", method = RequestMethod.POST)
	public String addRsIbnrRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsIbnrReconVO rsIbnrReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsIbnrReconVO", rsIbnrReconVO);
			return "rs/rsIbnrReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsIbnrReconVO.setRegId(loginVO.getUserId());
		rsIbnrReconVO.setUpdId(loginVO.getUserId());

		rsIbnrReconService.insertRsIbnrRecon(rsIbnrReconVO);
		status.setComplete();
		return "forward:/rs/rsIbnrReconList.do";
	}

	/**
	 * 미보고발생손해액 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsIbnrReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsIbnrReconView.do")
	public String updateRsIbnrReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsIbnrReconVO vo = new RsIbnrReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 rsIbnrReconVO
		model.addAttribute(selectRsIbnrRecon(vo, searchVO));
		return "rs/rsIbnrReconRegister";
	}

	/**
	 * 미보고발생손해액 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsIbnrReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsIbnrReconVO selectRsIbnrRecon(RsIbnrReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsIbnrReconService.selectRsIbnrRecon(vo);
	}

	/**
	 * 미보고발생손해액 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsIbnrRecon.do")
	public String updateRsIbnrRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsIbnrReconVO rsIbnrReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsIbnrReconVO", rsIbnrReconVO);
			return "rs/rsIbnrReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsIbnrReconVO.setUpdId(loginVO.getUserId());

		rsIbnrReconService.updateRsIbnrRecon(rsIbnrReconVO);
		status.setComplete();
		return "forward:/rs/rsIbnrReconList.do";
	}

	/**
	 * 미보고발생손해액 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsIbnrReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsIbnrRecon.do")
	public String deleteRsIbnrRecon(RsIbnrReconVO rsIbnrReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsIbnrRecon : " + rsIbnrReconVO.getReconDt());
		rsIbnrReconService.deleteRsIbnrRecon(rsIbnrReconVO);
		status.setComplete();
		return "forward:/rs/rsIbnrReconList.do";
	}

}
