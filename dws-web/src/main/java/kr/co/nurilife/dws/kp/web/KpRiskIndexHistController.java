package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpRiskIndexHistService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexHistVO;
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
 * @Class Name : KpRiskIndexHistController.java
 * @Description : 리스크지표 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     권혁진         최초생성
 * @ 2019.05.18     장혜린         CSR-2019-0599 권한 체크 추가
 * @ 2023.10.06     김성훈         CSR-2023-0374 금감원 지적사항 반영
 * @ 2024.02.21     강민호         CSR-2024-0004 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpRiskIndexHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexHistController.class);

	/** KpRiskIndexHistService */
	@Resource(name = "kpRiskIndexHistService")
	private KpRiskIndexHistService kpRiskIndexHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 리스크지표 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpRiskIndexHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpRiskIndexHist/list.do")
	public String retrieveKpRiskIndexHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpRiskIndexHistService.retrieveKpRiskIndexHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpRiskIndexHistService.retrieveKpRiskIndexHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpRiskIndexHist/list";
	}

	/**
	 * 리스크지표 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpRiskIndexHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexHist/form.do")
	public String addKpRiskIndexHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpRiskIndexHistVO", new KpRiskIndexHistVO());
		return "kp/kpRiskIndexHist/form";
	}

	/**
	 * 리스크지표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpRiskIndexHist/regist.do", method = RequestMethod.POST)
	public String addKpRiskIndexHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpRiskIndexHistVO kpRiskIndexHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpRiskIndexHistVO", kpRiskIndexHistVO);
			return "kp/kpRiskIndexHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpRiskIndexHistVO.setRegId(loginVO.getUserId());
		kpRiskIndexHistVO.setUpdId(loginVO.getUserId());

		kpRiskIndexHistService.registKpRiskIndexHist(kpRiskIndexHistVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexHist/list.do";
	}

	/**
	 * 리스크지표 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpRiskIndexHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexHist/detail.do")
	public String updateKpRiskIndexHistView(@RequestParam("sel_riskNo") String riskNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpRiskIndexHistVO vo = new KpRiskIndexHistVO();
		vo.setRiskNo(riskNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 kpRiskIndexHistVO
		model.addAttribute(retrieveKpRiskIndexHist(vo, searchVO));
		return "kp/kpRiskIndexHist/form";
	}

	/**
	 * 리스크지표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpRiskIndexHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpRiskIndexHistVO retrieveKpRiskIndexHist(KpRiskIndexHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpRiskIndexHistService.retrieveKpRiskIndexHist(vo);
	}

	/**
	 * 리스크지표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexHist/modify.do")
	public String updateKpRiskIndexHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpRiskIndexHistVO kpRiskIndexHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpRiskIndexHistVO", kpRiskIndexHistVO);
			return "kp/kpRiskIndexHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpRiskIndexHistVO.setUpdId(loginVO.getUserId());

		kpRiskIndexHistService.modifyKpRiskIndexHist(kpRiskIndexHistVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexHist/list.do";
	}

	/**
	 * 리스크지표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpRiskIndexHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpRiskIndexHist/remove.do")
	public String deleteKpRiskIndexHist(KpRiskIndexHistVO kpRiskIndexHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpRiskIndexHist : " + kpRiskIndexHistVO.getRiskNo());
		kpRiskIndexHistService.removeKpRiskIndexHist(kpRiskIndexHistVO);
		status.setComplete();
		return "forward:/kp/kpRiskIndexHist/list.do";
	}

}
