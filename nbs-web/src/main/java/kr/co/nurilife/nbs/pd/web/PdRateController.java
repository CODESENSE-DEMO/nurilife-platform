package kr.co.nurilife.nbs.pd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pd.service.PdRateService;
import kr.co.nurilife.nbs.pd.service.PdRateVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : PdRateController.java
 * @Description : 보험료율 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.15     오지은         최초생성
 * @ 2022.02.01     이정민         CSR-2022-0495 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PdRateController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdRateController.class);

	/** PdRateService */
	@Resource(name = "pdRateService")
	private PdRateService pdRateService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험료율 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pd/pdRateList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/pdRateList.do")
	public String selectPdRateList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pdRateService.selectPdRateList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pdRateService.selectPdRateListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pd/pdRateList";
	}

	/**
	 * 보험료율 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdRateRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdRateView.do", method = RequestMethod.GET)
	public String addPdRateView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pdRateVO", new PdRateVO());
		return "pd/pdRateRegister";
	}

	/**
	 * 보험료율을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdRateList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdRate.do", method = RequestMethod.POST)
	public String addPdRate(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdRateVO pdRateVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdRateVO", pdRateVO);
			return "pd/pdRateRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdRateVO.setRegId(loginVO.getUserId());
		pdRateVO.setUpdId(loginVO.getUserId());

		pdRateService.insertPdRate(pdRateVO);
		status.setComplete();
		return "forward:/pd/pdRateList.do";
	}

	/**
	 * 보험료율 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdRateRegister"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdRateView.do")
	public String updatePdRateView(@RequestParam("sel_prodCd") String prodCd, @RequestParam("sel_sexCd") String sexCd, @RequestParam("sel_insAge") String insAge, @RequestParam("sel_payTermYy") String payTermYy, @RequestParam("sel_insTermYy") String insTermYy, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PdRateVO vo = new PdRateVO();
		vo.setProdCd(prodCd);
		vo.setSexCd(sexCd);
		vo.setInsAge(insAge);
		vo.setPayTermYy(payTermYy);
		vo.setInsTermYy(insTermYy);
		// 변수명은 CoC 에 따라 pdRateVO
		model.addAttribute(selectPdRate(vo, searchVO));
		return "pd/pdRateRegister";
	}

	/**
	 * 보험료율을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdRateVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pdRateVO") - 조회한 정보
	 * @exception Exception
	 */
	public PdRateVO selectPdRate(PdRateVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pdRateService.selectPdRate(vo);
	}

	/**
	 * 보험료율을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdRateList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdRate.do")
	public String updatePdRate(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdRateVO pdRateVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdRateVO", pdRateVO);
			return "pd/pdRateRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdRateVO.setUpdId(loginVO.getUserId());

		pdRateService.updatePdRate(pdRateVO);
		status.setComplete();
		return "forward:/pd/pdRateList.do";
	}

	/**
	 * 보험료율을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdRateList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/deletePdRate.do")
	public String deletePdRate(PdRateVO pdRateVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PdRate : " + pdRateVO.getProdCd());
		pdRateService.deletePdRate(pdRateVO);
		status.setComplete();
		return "forward:/pd/pdRateList.do";
	}

}
