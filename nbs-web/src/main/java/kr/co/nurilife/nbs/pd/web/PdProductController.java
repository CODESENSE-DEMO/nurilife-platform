package kr.co.nurilife.nbs.pd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pd.service.PdProductService;
import kr.co.nurilife.nbs.pd.service.PdProductVO;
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
 * @Class Name : PdProductController.java
 * @Description : 상품 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.21     박지영         최초생성
 * @ 2019.08.23     최동욱         CSR-2019-0176 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PdProductController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdProductController.class);

	/** PdProductService */
	@Resource(name = "pdProductService")
	private PdProductService pdProductService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상품 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pd/pdProductList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/pdProductList.do")
	public String selectPdProductList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pdProductService.selectPdProductList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pdProductService.selectPdProductListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pd/pdProductList";
	}

	/**
	 * 상품 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdProductRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdProductView.do", method = RequestMethod.GET)
	public String addPdProductView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pdProductVO", new PdProductVO());
		return "pd/pdProductRegister";
	}

	/**
	 * 상품을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdProductList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdProduct.do", method = RequestMethod.POST)
	public String addPdProduct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdProductVO pdProductVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdProductVO", pdProductVO);
			return "pd/pdProductRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdProductVO.setRegId(loginVO.getUserId());
		pdProductVO.setUpdId(loginVO.getUserId());

		pdProductService.insertPdProduct(pdProductVO);
		status.setComplete();
		return "forward:/pd/pdProductList.do";
	}

	/**
	 * 상품 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdProductRegister"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdProductView.do")
	public String updatePdProductView(@RequestParam("sel_prodCd") String prodCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PdProductVO vo = new PdProductVO();
		vo.setProdCd(prodCd);
		// 변수명은 CoC 에 따라 pdProductVO
		model.addAttribute(selectPdProduct(vo, searchVO));
		return "pd/pdProductRegister";
	}

	/**
	 * 상품을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdProductVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pdProductVO") - 조회한 정보
	 * @exception Exception
	 */
	public PdProductVO selectPdProduct(PdProductVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pdProductService.selectPdProduct(vo);
	}

	/**
	 * 상품을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdProductList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdProduct.do")
	public String updatePdProduct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdProductVO pdProductVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdProductVO", pdProductVO);
			return "pd/pdProductRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdProductVO.setUpdId(loginVO.getUserId());

		pdProductService.updatePdProduct(pdProductVO);
		status.setComplete();
		return "forward:/pd/pdProductList.do";
	}

	/**
	 * 상품을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdProductList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/deletePdProduct.do")
	public String deletePdProduct(PdProductVO pdProductVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PdProduct : " + pdProductVO.getProdCd());
		pdProductService.deletePdProduct(pdProductVO);
		status.setComplete();
		return "forward:/pd/pdProductList.do";
	}

}
