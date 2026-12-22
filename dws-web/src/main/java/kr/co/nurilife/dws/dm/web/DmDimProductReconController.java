package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimProductReconService;
import kr.co.nurilife.dws.dm.service.DmDimProductReconVO;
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
 * @Class Name : DmDimProductReconController.java
 * @Description : 상품차원 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     김성훈         최초생성
 * @ 2018.11.13     정수진         CSR-2018-0030 운영 오류 수정
 * @ 2019.04.01     한승우         CSR-2019-0300 페이징 오류 수정
 * @ 2023.08.21     한승우         CSR-2023-0716 불필요 로그 정리
 * @ 2024.10.23     임재현         CSR-2024-0724 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimProductReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimProductReconController.class);

	/** DmDimProductReconService */
	@Resource(name = "dmDimProductReconService")
	private DmDimProductReconService dmDimProductReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상품차원 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimProductRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimProductRecon/list.do")
	public String retrieveDmDimProductReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimProductReconService.retrieveDmDimProductReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimProductReconService.retrieveDmDimProductReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimProductRecon/list";
	}

	/**
	 * 상품차원 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimProductRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductRecon/form.do")
	public String addDmDimProductReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimProductReconVO", new DmDimProductReconVO());
		return "dm/dmDimProductRecon/form";
	}

	/**
	 * 상품차원 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimProductRecon/regist.do", method = RequestMethod.POST)
	public String addDmDimProductRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimProductReconVO dmDimProductReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimProductReconVO", dmDimProductReconVO);
			return "dm/dmDimProductRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimProductReconVO.setRegId(loginVO.getUserId());
		dmDimProductReconVO.setUpdId(loginVO.getUserId());

		dmDimProductReconService.registDmDimProductRecon(dmDimProductReconVO);
		status.setComplete();
		return "forward:/dm/dmDimProductRecon/list.do";
	}

	/**
	 * 상품차원 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimProductRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductRecon/detail.do")
	public String updateDmDimProductReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimProductReconVO vo = new DmDimProductReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 dmDimProductReconVO
		model.addAttribute(retrieveDmDimProductRecon(vo, searchVO));
		return "dm/dmDimProductRecon/form";
	}

	/**
	 * 상품차원 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimProductReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimProductReconVO retrieveDmDimProductRecon(DmDimProductReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimProductReconService.retrieveDmDimProductRecon(vo);
	}

	/**
	 * 상품차원 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductRecon/modify.do")
	public String updateDmDimProductRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimProductReconVO dmDimProductReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimProductReconVO", dmDimProductReconVO);
			return "dm/dmDimProductRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimProductReconVO.setUpdId(loginVO.getUserId());

		dmDimProductReconService.modifyDmDimProductRecon(dmDimProductReconVO);
		status.setComplete();
		return "forward:/dm/dmDimProductRecon/list.do";
	}

	/**
	 * 상품차원 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimProductRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimProductRecon/remove.do")
	public String deleteDmDimProductRecon(DmDimProductReconVO dmDimProductReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimProductRecon : " + dmDimProductReconVO.getReconDt());
		dmDimProductReconService.removeDmDimProductRecon(dmDimProductReconVO);
		status.setComplete();
		return "forward:/dm/dmDimProductRecon/list.do";
	}

}
