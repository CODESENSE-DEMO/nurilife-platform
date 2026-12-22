package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdBannerHistService;
import kr.co.nurilife.cpt.bd.service.BdBannerHistVO;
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
 * @Class Name : BdBannerHistController.java
 * @Description : 배너 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     박지영         최초생성
 * @ 2019.04.11     윤태식         CSR-2019-0400 불필요 로그 정리
 * @ 2020.01.04     오지은         CSR-2020-0726 상품 개정 반영
 * @ 2024.12.20     권혁진         CSR-2024-0605 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdBannerHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdBannerHistController.class);

	/** BdBannerHistService */
	@Resource(name = "bdBannerHistService")
	private BdBannerHistService bdBannerHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 배너 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdBannerHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdBannerHist/list.do")
	public String retrieveBdBannerHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdBannerHistService.retrieveBdBannerHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdBannerHistService.retrieveBdBannerHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdBannerHist/list";
	}

	/**
	 * 배너 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdBannerHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerHist/form.do")
	public String addBdBannerHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdBannerHistVO", new BdBannerHistVO());
		return "bd/bdBannerHist/form";
	}

	/**
	 * 배너 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdBannerHist/regist.do", method = RequestMethod.POST)
	public String addBdBannerHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdBannerHistVO bdBannerHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdBannerHistVO", bdBannerHistVO);
			return "bd/bdBannerHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdBannerHistVO.setRegId(loginVO.getUserId());
		bdBannerHistVO.setUpdId(loginVO.getUserId());

		bdBannerHistService.registBdBannerHist(bdBannerHistVO);
		status.setComplete();
		return "forward:/bd/bdBannerHist/list.do";
	}

	/**
	 * 배너 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdBannerHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerHist/detail.do")
	public String updateBdBannerHistView(@RequestParam("sel_bannerNo") String bannerNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdBannerHistVO vo = new BdBannerHistVO();
		vo.setBannerNo(bannerNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 bdBannerHistVO
		model.addAttribute(retrieveBdBannerHist(vo, searchVO));
		return "bd/bdBannerHist/form";
	}

	/**
	 * 배너 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdBannerHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdBannerHistVO retrieveBdBannerHist(BdBannerHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdBannerHistService.retrieveBdBannerHist(vo);
	}

	/**
	 * 배너 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerHist/modify.do")
	public String updateBdBannerHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdBannerHistVO bdBannerHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdBannerHistVO", bdBannerHistVO);
			return "bd/bdBannerHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdBannerHistVO.setUpdId(loginVO.getUserId());

		bdBannerHistService.modifyBdBannerHist(bdBannerHistVO);
		status.setComplete();
		return "forward:/bd/bdBannerHist/list.do";
	}

	/**
	 * 배너 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerHist/remove.do")
	public String deleteBdBannerHist(BdBannerHistVO bdBannerHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdBannerHist : " + bdBannerHistVO.getBannerNo());
		bdBannerHistService.removeBdBannerHist(bdBannerHistVO);
		status.setComplete();
		return "forward:/bd/bdBannerHist/list.do";
	}

}
