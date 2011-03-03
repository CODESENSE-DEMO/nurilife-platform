package kr.co.nurilife.nbs.pd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pd.service.PdProdRiderService;
import kr.co.nurilife.nbs.pd.service.PdProdRiderVO;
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
 * @Class Name : PdProdRiderController.java
 * @Description : 상품특약매핑 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.19     정수진         최초생성
 * @ 2024.04.13     윤태식         CSR-2024-0056 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PdProdRiderController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdProdRiderController.class);

	/** PdProdRiderService */
	@Resource(name = "pdProdRiderService")
	private PdProdRiderService pdProdRiderService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상품특약매핑 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pd/pdProdRiderList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/pdProdRiderList.do")
	public String selectPdProdRiderList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pdProdRiderService.selectPdProdRiderList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pdProdRiderService.selectPdProdRiderListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pd/pdProdRiderList";
	}

	/**
	 * 상품특약매핑 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdProdRiderRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdProdRiderView.do", method = RequestMethod.GET)
	public String addPdProdRiderView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pdProdRiderVO", new PdProdRiderVO());
		return "pd/pdProdRiderRegister";
	}

	/**
	 * 상품특약매핑을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdProdRiderList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdProdRider.do", method = RequestMethod.POST)
	public String addPdProdRider(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdProdRiderVO pdProdRiderVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdProdRiderVO", pdProdRiderVO);
			return "pd/pdProdRiderRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdProdRiderVO.setRegId(loginVO.getUserId());
		pdProdRiderVO.setUpdId(loginVO.getUserId());

		pdProdRiderService.insertPdProdRider(pdProdRiderVO);
		status.setComplete();
		return "forward:/pd/pdProdRiderList.do";
	}

	/**
	 * 상품특약매핑 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdProdRiderRegister"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdProdRiderView.do")
	public String updatePdProdRiderView(@RequestParam("sel_prodCd") String prodCd, @RequestParam("sel_riderCd") String riderCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PdProdRiderVO vo = new PdProdRiderVO();
		vo.setProdCd(prodCd);
		vo.setRiderCd(riderCd);
		// 변수명은 CoC 에 따라 pdProdRiderVO
		model.addAttribute(selectPdProdRider(vo, searchVO));
		return "pd/pdProdRiderRegister";
	}

	/**
	 * 상품특약매핑을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdProdRiderVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pdProdRiderVO") - 조회한 정보
	 * @exception Exception
	 */
	public PdProdRiderVO selectPdProdRider(PdProdRiderVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pdProdRiderService.selectPdProdRider(vo);
	}

	/**
	 * 상품특약매핑을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdProdRiderList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdProdRider.do")
	public String updatePdProdRider(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdProdRiderVO pdProdRiderVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdProdRiderVO", pdProdRiderVO);
			return "pd/pdProdRiderRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdProdRiderVO.setUpdId(loginVO.getUserId());

		pdProdRiderService.updatePdProdRider(pdProdRiderVO);
		status.setComplete();
		return "forward:/pd/pdProdRiderList.do";
	}

	/**
	 * 상품특약매핑을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdProdRiderList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/deletePdProdRider.do")
	public String deletePdProdRider(PdProdRiderVO pdProdRiderVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PdProdRider : " + pdProdRiderVO.getProdCd());
		pdProdRiderService.deletePdProdRider(pdProdRiderVO);
		status.setComplete();
		return "forward:/pd/pdProdRiderList.do";
	}

}
