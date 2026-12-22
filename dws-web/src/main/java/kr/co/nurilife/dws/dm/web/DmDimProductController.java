package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimProductService;
import kr.co.nurilife.dws.dm.service.DmDimProductVO;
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
 * @Class Name : DmDimProductController.java
 * @Description : 상품차원 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     강민호         최초생성
 * @ 2019.04.02     장혜린         CSR-2019-0644 운영 오류 수정
 * @ 2019.04.10     박지영         CSR-2019-0005 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimProductController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimProductController.class);

	/** DmDimProductService */
	@Resource(name = "dmDimProductService")
	private DmDimProductService dmDimProductService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상품차원 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimProduct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimProduct/list.do")
	public String retrieveDmDimProductList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimProductService.retrieveDmDimProductList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimProductService.retrieveDmDimProductListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimProduct/list";
	}

	/**
	 * 상품차원 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimProduct/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProduct/form.do")
	public String addDmDimProductView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimProductVO", new DmDimProductVO());
		return "dm/dmDimProduct/form";
	}

	/**
	 * 상품차원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProduct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimProduct/regist.do", method = RequestMethod.POST)
	public String addDmDimProduct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimProductVO dmDimProductVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimProductVO", dmDimProductVO);
			return "dm/dmDimProduct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimProductVO.setRegId(loginVO.getUserId());
		dmDimProductVO.setUpdId(loginVO.getUserId());

		dmDimProductService.registDmDimProduct(dmDimProductVO);
		status.setComplete();
		return "forward:/dm/dmDimProduct/list.do";
	}

	/**
	 * 상품차원 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimProduct/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProduct/detail.do")
	public String updateDmDimProductView(@RequestParam("sel_prodKey") String prodKey, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimProductVO vo = new DmDimProductVO();
		vo.setProdKey(prodKey);
		// 변수명은 CoC 에 따라 dmDimProductVO
		model.addAttribute(retrieveDmDimProduct(vo, searchVO));
		return "dm/dmDimProduct/form";
	}

	/**
	 * 상품차원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimProductVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimProductVO retrieveDmDimProduct(DmDimProductVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimProductService.retrieveDmDimProduct(vo);
	}

	/**
	 * 상품차원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProduct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProduct/modify.do")
	public String updateDmDimProduct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimProductVO dmDimProductVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimProductVO", dmDimProductVO);
			return "dm/dmDimProduct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimProductVO.setUpdId(loginVO.getUserId());

		dmDimProductService.modifyDmDimProduct(dmDimProductVO);
		status.setComplete();
		return "forward:/dm/dmDimProduct/list.do";
	}

	/**
	 * 상품차원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProduct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProduct/remove.do")
	public String deleteDmDimProduct(DmDimProductVO dmDimProductVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimProduct : " + dmDimProductVO.getProdKey());
		dmDimProductService.removeDmDimProduct(dmDimProductVO);
		status.setComplete();
		return "forward:/dm/dmDimProduct/list.do";
	}

}
