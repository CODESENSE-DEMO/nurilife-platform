package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyCertIssueAtchService;
import kr.co.nurilife.cpt.my.service.MyCertIssueAtchVO;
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
 * @Class Name : MyCertIssueAtchController.java
 * @Description : 증명서발급 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     강민호         최초생성
 * @ 2022.11.04     임재현         CSR-2022-0566 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyCertIssueAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueAtchController.class);

	/** MyCertIssueAtchService */
	@Resource(name = "myCertIssueAtchService")
	private MyCertIssueAtchService myCertIssueAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 증명서발급 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/myCertIssueAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myCertIssueAtch/list.do")
	public String retrieveMyCertIssueAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = myCertIssueAtchService.retrieveMyCertIssueAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = myCertIssueAtchService.retrieveMyCertIssueAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/myCertIssueAtch/list";
	}

	/**
	 * 증명서발급 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myCertIssueAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueAtch/form.do")
	public String addMyCertIssueAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("myCertIssueAtchVO", new MyCertIssueAtchVO());
		return "my/myCertIssueAtch/form";
	}

	/**
	 * 증명서발급 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myCertIssueAtch/regist.do", method = RequestMethod.POST)
	public String addMyCertIssueAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyCertIssueAtchVO myCertIssueAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myCertIssueAtchVO", myCertIssueAtchVO);
			return "my/myCertIssueAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myCertIssueAtchVO.setRegId(loginVO.getUserId());
		myCertIssueAtchVO.setUpdId(loginVO.getUserId());

		myCertIssueAtchService.registMyCertIssueAtch(myCertIssueAtchVO);
		status.setComplete();
		return "forward:/my/myCertIssueAtch/list.do";
	}

	/**
	 * 증명서발급 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myCertIssueAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueAtch/detail.do")
	public String updateMyCertIssueAtchView(@RequestParam("sel_certNo") String certNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MyCertIssueAtchVO vo = new MyCertIssueAtchVO();
		vo.setCertNo(certNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 myCertIssueAtchVO
		model.addAttribute(retrieveMyCertIssueAtch(vo, searchVO));
		return "my/myCertIssueAtch/form";
	}

	/**
	 * 증명서발급 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("myCertIssueAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public MyCertIssueAtchVO retrieveMyCertIssueAtch(MyCertIssueAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return myCertIssueAtchService.retrieveMyCertIssueAtch(vo);
	}

	/**
	 * 증명서발급 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueAtch/modify.do")
	public String updateMyCertIssueAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyCertIssueAtchVO myCertIssueAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myCertIssueAtchVO", myCertIssueAtchVO);
			return "my/myCertIssueAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myCertIssueAtchVO.setUpdId(loginVO.getUserId());

		myCertIssueAtchService.modifyMyCertIssueAtch(myCertIssueAtchVO);
		status.setComplete();
		return "forward:/my/myCertIssueAtch/list.do";
	}

	/**
	 * 증명서발급 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueAtch/remove.do")
	public String deleteMyCertIssueAtch(MyCertIssueAtchVO myCertIssueAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MyCertIssueAtch : " + myCertIssueAtchVO.getCertNo());
		myCertIssueAtchService.removeMyCertIssueAtch(myCertIssueAtchVO);
		status.setComplete();
		return "forward:/my/myCertIssueAtch/list.do";
	}

}
