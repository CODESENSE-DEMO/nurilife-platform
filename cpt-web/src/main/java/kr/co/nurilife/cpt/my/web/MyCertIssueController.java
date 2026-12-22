package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyCertIssueService;
import kr.co.nurilife.cpt.my.service.MyCertIssueVO;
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
 * @Class Name : MyCertIssueController.java
 * @Description : 증명서발급 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     조은비         최초생성
 * @ 2022.07.22     정수진         CSR-2022-0166 불필요 로그 정리
 * @ 2023.04.07     정수진         CSR-2023-0614 신규 상품 대응
 * @ 2024.04.06     강민호         CSR-2024-0602 운영 오류 수정
 * @ 2024.11.19     황보람         CSR-2024-0893 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyCertIssueController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueController.class);

	/** MyCertIssueService */
	@Resource(name = "myCertIssueService")
	private MyCertIssueService myCertIssueService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 증명서발급 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/myCertIssue/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myCertIssue/list.do")
	public String retrieveMyCertIssueList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = myCertIssueService.retrieveMyCertIssueList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = myCertIssueService.retrieveMyCertIssueListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/myCertIssue/list";
	}

	/**
	 * 증명서발급 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myCertIssue/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssue/form.do")
	public String addMyCertIssueView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("myCertIssueVO", new MyCertIssueVO());
		return "my/myCertIssue/form";
	}

	/**
	 * 증명서발급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssue/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myCertIssue/regist.do", method = RequestMethod.POST)
	public String addMyCertIssue(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyCertIssueVO myCertIssueVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myCertIssueVO", myCertIssueVO);
			return "my/myCertIssue/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myCertIssueVO.setRegId(loginVO.getUserId());
		myCertIssueVO.setUpdId(loginVO.getUserId());

		myCertIssueService.registMyCertIssue(myCertIssueVO);
		status.setComplete();
		return "forward:/my/myCertIssue/list.do";
	}

	/**
	 * 증명서발급 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myCertIssue/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssue/detail.do")
	public String updateMyCertIssueView(@RequestParam("sel_certNo") String certNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MyCertIssueVO vo = new MyCertIssueVO();
		vo.setCertNo(certNo);
		// 변수명은 CoC 에 따라 myCertIssueVO
		model.addAttribute(retrieveMyCertIssue(vo, searchVO));
		return "my/myCertIssue/form";
	}

	/**
	 * 증명서발급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("myCertIssueVO") - 조회한 정보
	 * @exception Exception
	 */
	public MyCertIssueVO retrieveMyCertIssue(MyCertIssueVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return myCertIssueService.retrieveMyCertIssue(vo);
	}

	/**
	 * 증명서발급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssue/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssue/modify.do")
	public String updateMyCertIssue(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyCertIssueVO myCertIssueVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myCertIssueVO", myCertIssueVO);
			return "my/myCertIssue/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myCertIssueVO.setUpdId(loginVO.getUserId());

		myCertIssueService.modifyMyCertIssue(myCertIssueVO);
		status.setComplete();
		return "forward:/my/myCertIssue/list.do";
	}

	/**
	 * 증명서발급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssue/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssue/remove.do")
	public String deleteMyCertIssue(MyCertIssueVO myCertIssueVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MyCertIssue : " + myCertIssueVO.getCertNo());
		myCertIssueService.removeMyCertIssue(myCertIssueVO);
		status.setComplete();
		return "forward:/my/myCertIssue/list.do";
	}

}
