package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimProductHistService;
import kr.co.nurilife.dws.dm.service.DmDimProductHistVO;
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
 * @Class Name : DmDimProductHistController.java
 * @Description : 상품차원 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     박지영         최초생성
 * @ 2019.01.05     박지영         CSR-2019-0675 예외처리 보완
 * @ 2019.12.02     오지은         CSR-2019-0115 페이징 오류 수정
 * @ 2022.03.20     서준호         CSR-2022-0585 신규 상품 대응
 * @ 2023.11.15     윤태식         CSR-2023-0652 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimProductHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimProductHistController.class);

	/** DmDimProductHistService */
	@Resource(name = "dmDimProductHistService")
	private DmDimProductHistService dmDimProductHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상품차원 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimProductHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimProductHist/list.do")
	public String retrieveDmDimProductHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimProductHistService.retrieveDmDimProductHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimProductHistService.retrieveDmDimProductHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimProductHist/list";
	}

	/**
	 * 상품차원 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimProductHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductHist/form.do")
	public String addDmDimProductHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimProductHistVO", new DmDimProductHistVO());
		return "dm/dmDimProductHist/form";
	}

	/**
	 * 상품차원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimProductHist/regist.do", method = RequestMethod.POST)
	public String addDmDimProductHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimProductHistVO dmDimProductHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimProductHistVO", dmDimProductHistVO);
			return "dm/dmDimProductHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimProductHistVO.setRegId(loginVO.getUserId());
		dmDimProductHistVO.setUpdId(loginVO.getUserId());

		dmDimProductHistService.registDmDimProductHist(dmDimProductHistVO);
		status.setComplete();
		return "forward:/dm/dmDimProductHist/list.do";
	}

	/**
	 * 상품차원 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimProductHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductHist/detail.do")
	public String updateDmDimProductHistView(@RequestParam("sel_prodKey") String prodKey, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimProductHistVO vo = new DmDimProductHistVO();
		vo.setProdKey(prodKey);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 dmDimProductHistVO
		model.addAttribute(retrieveDmDimProductHist(vo, searchVO));
		return "dm/dmDimProductHist/form";
	}

	/**
	 * 상품차원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimProductHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimProductHistVO retrieveDmDimProductHist(DmDimProductHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimProductHistService.retrieveDmDimProductHist(vo);
	}

	/**
	 * 상품차원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductHist/modify.do")
	public String updateDmDimProductHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimProductHistVO dmDimProductHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimProductHistVO", dmDimProductHistVO);
			return "dm/dmDimProductHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimProductHistVO.setUpdId(loginVO.getUserId());

		dmDimProductHistService.modifyDmDimProductHist(dmDimProductHistVO);
		status.setComplete();
		return "forward:/dm/dmDimProductHist/list.do";
	}

	/**
	 * 상품차원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductHist/remove.do")
	public String deleteDmDimProductHist(DmDimProductHistVO dmDimProductHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimProductHist : " + dmDimProductHistVO.getProdKey());
		dmDimProductHistService.removeDmDimProductHist(dmDimProductHistVO);
		status.setComplete();
		return "forward:/dm/dmDimProductHist/list.do";
	}

}
