package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyCertIssueHistService;
import kr.co.nurilife.cpt.my.service.MyCertIssueHistVO;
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
 * @Class Name : MyCertIssueHistController.java
 * @Description : 증명서발급 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     장혜린         최초생성
 * @ 2024.01.06     윤태식         CSR-2024-0316 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyCertIssueHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueHistController.class);

	/** MyCertIssueHistService */
	@Resource(name = "myCertIssueHistService")
	private MyCertIssueHistService myCertIssueHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 증명서발급 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/myCertIssueHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myCertIssueHist/list.do")
	public String retrieveMyCertIssueHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = myCertIssueHistService.retrieveMyCertIssueHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = myCertIssueHistService.retrieveMyCertIssueHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/myCertIssueHist/list";
	}

	/**
	 * 증명서발급 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myCertIssueHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueHist/form.do")
	public String addMyCertIssueHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("myCertIssueHistVO", new MyCertIssueHistVO());
		return "my/myCertIssueHist/form";
	}

	/**
	 * 증명서발급 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myCertIssueHist/regist.do", method = RequestMethod.POST)
	public String addMyCertIssueHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyCertIssueHistVO myCertIssueHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myCertIssueHistVO", myCertIssueHistVO);
			return "my/myCertIssueHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myCertIssueHistVO.setRegId(loginVO.getUserId());
		myCertIssueHistVO.setUpdId(loginVO.getUserId());

		myCertIssueHistService.registMyCertIssueHist(myCertIssueHistVO);
		status.setComplete();
		return "forward:/my/myCertIssueHist/list.do";
	}

	/**
	 * 증명서발급 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myCertIssueHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueHist/detail.do")
	public String updateMyCertIssueHistView(@RequestParam("sel_certNo") String certNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MyCertIssueHistVO vo = new MyCertIssueHistVO();
		vo.setCertNo(certNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 myCertIssueHistVO
		model.addAttribute(retrieveMyCertIssueHist(vo, searchVO));
		return "my/myCertIssueHist/form";
	}

	/**
	 * 증명서발급 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("myCertIssueHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public MyCertIssueHistVO retrieveMyCertIssueHist(MyCertIssueHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return myCertIssueHistService.retrieveMyCertIssueHist(vo);
	}

	/**
	 * 증명서발급 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueHist/modify.do")
	public String updateMyCertIssueHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyCertIssueHistVO myCertIssueHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myCertIssueHistVO", myCertIssueHistVO);
			return "my/myCertIssueHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myCertIssueHistVO.setUpdId(loginVO.getUserId());

		myCertIssueHistService.modifyMyCertIssueHist(myCertIssueHistVO);
		status.setComplete();
		return "forward:/my/myCertIssueHist/list.do";
	}

	/**
	 * 증명서발급 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueHist/remove.do")
	public String deleteMyCertIssueHist(MyCertIssueHistVO myCertIssueHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MyCertIssueHist : " + myCertIssueHistVO.getCertNo());
		myCertIssueHistService.removeMyCertIssueHist(myCertIssueHistVO);
		status.setComplete();
		return "forward:/my/myCertIssueHist/list.do";
	}

}
