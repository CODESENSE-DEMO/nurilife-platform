package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseReconService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseReconVO;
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
 * @Class Name : LdDbPurchaseReconController.java
 * @Description : DB구매 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     신미경         최초생성
 * @ 2018.04.18     김성훈         CSR-2018-0608 정렬순서 변경
 * @ 2022.07.06     한승우         CSR-2022-0280 성능 개선(인덱스 힌트 추가)
 * @ 2022.07.25     임재현         CSR-2022-0216 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdDbPurchaseReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseReconController.class);

	/** LdDbPurchaseReconService */
	@Resource(name = "ldDbPurchaseReconService")
	private LdDbPurchaseReconService ldDbPurchaseReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * DB구매 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldDbPurchaseRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldDbPurchaseRecon/list.do")
	public String retrieveLdDbPurchaseReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldDbPurchaseReconService.retrieveLdDbPurchaseReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldDbPurchaseReconService.retrieveLdDbPurchaseReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldDbPurchaseRecon/list";
	}

	/**
	 * DB구매 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldDbPurchaseRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseRecon/form.do")
	public String addLdDbPurchaseReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldDbPurchaseReconVO", new LdDbPurchaseReconVO());
		return "ld/ldDbPurchaseRecon/form";
	}

	/**
	 * DB구매 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldDbPurchaseRecon/regist.do", method = RequestMethod.POST)
	public String addLdDbPurchaseRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdDbPurchaseReconVO ldDbPurchaseReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldDbPurchaseReconVO", ldDbPurchaseReconVO);
			return "ld/ldDbPurchaseRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldDbPurchaseReconVO.setRegId(loginVO.getUserId());
		ldDbPurchaseReconVO.setUpdId(loginVO.getUserId());

		ldDbPurchaseReconService.registLdDbPurchaseRecon(ldDbPurchaseReconVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseRecon/list.do";
	}

	/**
	 * DB구매 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldDbPurchaseRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseRecon/detail.do")
	public String updateLdDbPurchaseReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdDbPurchaseReconVO vo = new LdDbPurchaseReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 ldDbPurchaseReconVO
		model.addAttribute(retrieveLdDbPurchaseRecon(vo, searchVO));
		return "ld/ldDbPurchaseRecon/form";
	}

	/**
	 * DB구매 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldDbPurchaseReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdDbPurchaseReconVO retrieveLdDbPurchaseRecon(LdDbPurchaseReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldDbPurchaseReconService.retrieveLdDbPurchaseRecon(vo);
	}

	/**
	 * DB구매 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseRecon/modify.do")
	public String updateLdDbPurchaseRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdDbPurchaseReconVO ldDbPurchaseReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldDbPurchaseReconVO", ldDbPurchaseReconVO);
			return "ld/ldDbPurchaseRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldDbPurchaseReconVO.setUpdId(loginVO.getUserId());

		ldDbPurchaseReconService.modifyLdDbPurchaseRecon(ldDbPurchaseReconVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseRecon/list.do";
	}

	/**
	 * DB구매 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseRecon/remove.do")
	public String deleteLdDbPurchaseRecon(LdDbPurchaseReconVO ldDbPurchaseReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdDbPurchaseRecon : " + ldDbPurchaseReconVO.getReconDt());
		ldDbPurchaseReconService.removeLdDbPurchaseRecon(ldDbPurchaseReconVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseRecon/list.do";
	}

}
