package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdFaqAprvService;
import kr.co.nurilife.cpt.bd.service.BdFaqAprvVO;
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
 * @Class Name : BdFaqAprvController.java
 * @Description : 자주묻는질문 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     오지은         최초생성
 * @ 2021.01.03     오지은         CSR-2021-0675 개인정보 마스킹 적용
 * @ 2021.08.13     한승우         CSR-2021-0231 컬럼 추가에 따른 수정
 * @ 2024.06.05     최동욱         CSR-2024-0063 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdFaqAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdFaqAprvController.class);

	/** BdFaqAprvService */
	@Resource(name = "bdFaqAprvService")
	private BdFaqAprvService bdFaqAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자주묻는질문 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdFaqAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdFaqAprv/list.do")
	public String retrieveBdFaqAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdFaqAprvService.retrieveBdFaqAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdFaqAprvService.retrieveBdFaqAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdFaqAprv/list";
	}

	/**
	 * 자주묻는질문 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdFaqAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqAprv/form.do")
	public String addBdFaqAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdFaqAprvVO", new BdFaqAprvVO());
		return "bd/bdFaqAprv/form";
	}

	/**
	 * 자주묻는질문 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdFaqAprv/regist.do", method = RequestMethod.POST)
	public String addBdFaqAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdFaqAprvVO bdFaqAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdFaqAprvVO", bdFaqAprvVO);
			return "bd/bdFaqAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdFaqAprvVO.setRegId(loginVO.getUserId());
		bdFaqAprvVO.setUpdId(loginVO.getUserId());

		bdFaqAprvService.registBdFaqAprv(bdFaqAprvVO);
		status.setComplete();
		return "forward:/bd/bdFaqAprv/list.do";
	}

	/**
	 * 자주묻는질문 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdFaqAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqAprv/detail.do")
	public String updateBdFaqAprvView(@RequestParam("sel_faqNo") String faqNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdFaqAprvVO vo = new BdFaqAprvVO();
		vo.setFaqNo(faqNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 bdFaqAprvVO
		model.addAttribute(retrieveBdFaqAprv(vo, searchVO));
		return "bd/bdFaqAprv/form";
	}

	/**
	 * 자주묻는질문 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdFaqAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdFaqAprvVO retrieveBdFaqAprv(BdFaqAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdFaqAprvService.retrieveBdFaqAprv(vo);
	}

	/**
	 * 자주묻는질문 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqAprv/modify.do")
	public String updateBdFaqAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdFaqAprvVO bdFaqAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdFaqAprvVO", bdFaqAprvVO);
			return "bd/bdFaqAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdFaqAprvVO.setUpdId(loginVO.getUserId());

		bdFaqAprvService.modifyBdFaqAprv(bdFaqAprvVO);
		status.setComplete();
		return "forward:/bd/bdFaqAprv/list.do";
	}

	/**
	 * 자주묻는질문 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaqAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqAprv/remove.do")
	public String deleteBdFaqAprv(BdFaqAprvVO bdFaqAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdFaqAprv : " + bdFaqAprvVO.getFaqNo());
		bdFaqAprvService.removeBdFaqAprv(bdFaqAprvVO);
		status.setComplete();
		return "forward:/bd/bdFaqAprv/list.do";
	}

}
