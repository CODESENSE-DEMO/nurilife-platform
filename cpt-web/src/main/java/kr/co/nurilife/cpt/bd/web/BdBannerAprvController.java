package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdBannerAprvService;
import kr.co.nurilife.cpt.bd.service.BdBannerAprvVO;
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
 * @Class Name : BdBannerAprvController.java
 * @Description : 배너 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     오지은         최초생성
 * @ 2021.05.01     최동욱         CSR-2021-0881 페이징 오류 수정
 * @ 2023.06.11     장혜린         CSR-2023-0374 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdBannerAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdBannerAprvController.class);

	/** BdBannerAprvService */
	@Resource(name = "bdBannerAprvService")
	private BdBannerAprvService bdBannerAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 배너 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdBannerAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdBannerAprv/list.do")
	public String retrieveBdBannerAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdBannerAprvService.retrieveBdBannerAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdBannerAprvService.retrieveBdBannerAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdBannerAprv/list";
	}

	/**
	 * 배너 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdBannerAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerAprv/form.do")
	public String addBdBannerAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdBannerAprvVO", new BdBannerAprvVO());
		return "bd/bdBannerAprv/form";
	}

	/**
	 * 배너 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdBannerAprv/regist.do", method = RequestMethod.POST)
	public String addBdBannerAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdBannerAprvVO bdBannerAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdBannerAprvVO", bdBannerAprvVO);
			return "bd/bdBannerAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdBannerAprvVO.setRegId(loginVO.getUserId());
		bdBannerAprvVO.setUpdId(loginVO.getUserId());

		bdBannerAprvService.registBdBannerAprv(bdBannerAprvVO);
		status.setComplete();
		return "forward:/bd/bdBannerAprv/list.do";
	}

	/**
	 * 배너 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdBannerAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerAprv/detail.do")
	public String updateBdBannerAprvView(@RequestParam("sel_bannerNo") String bannerNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdBannerAprvVO vo = new BdBannerAprvVO();
		vo.setBannerNo(bannerNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 bdBannerAprvVO
		model.addAttribute(retrieveBdBannerAprv(vo, searchVO));
		return "bd/bdBannerAprv/form";
	}

	/**
	 * 배너 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdBannerAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdBannerAprvVO retrieveBdBannerAprv(BdBannerAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdBannerAprvService.retrieveBdBannerAprv(vo);
	}

	/**
	 * 배너 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerAprv/modify.do")
	public String updateBdBannerAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdBannerAprvVO bdBannerAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdBannerAprvVO", bdBannerAprvVO);
			return "bd/bdBannerAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdBannerAprvVO.setUpdId(loginVO.getUserId());

		bdBannerAprvService.modifyBdBannerAprv(bdBannerAprvVO);
		status.setComplete();
		return "forward:/bd/bdBannerAprv/list.do";
	}

	/**
	 * 배너 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdBannerAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdBannerAprv/remove.do")
	public String deleteBdBannerAprv(BdBannerAprvVO bdBannerAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdBannerAprv : " + bdBannerAprvVO.getBannerNo());
		bdBannerAprvService.removeBdBannerAprv(bdBannerAprvVO);
		status.setComplete();
		return "forward:/bd/bdBannerAprv/list.do";
	}

}
