package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimCustomerReconService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerReconVO;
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
 * @Class Name : DmDimCustomerReconController.java
 * @Description : 고객차원 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     박지영         최초생성
 * @ 2018.07.05     최동욱         CSR-2018-0024 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimCustomerReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimCustomerReconController.class);

	/** DmDimCustomerReconService */
	@Resource(name = "dmDimCustomerReconService")
	private DmDimCustomerReconService dmDimCustomerReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객차원 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimCustomerRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimCustomerRecon/list.do")
	public String retrieveDmDimCustomerReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimCustomerReconService.retrieveDmDimCustomerReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimCustomerReconService.retrieveDmDimCustomerReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimCustomerRecon/list";
	}

	/**
	 * 고객차원 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimCustomerRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerRecon/form.do")
	public String addDmDimCustomerReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimCustomerReconVO", new DmDimCustomerReconVO());
		return "dm/dmDimCustomerRecon/form";
	}

	/**
	 * 고객차원 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomerRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimCustomerRecon/regist.do", method = RequestMethod.POST)
	public String addDmDimCustomerRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimCustomerReconVO dmDimCustomerReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimCustomerReconVO", dmDimCustomerReconVO);
			return "dm/dmDimCustomerRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimCustomerReconVO.setRegId(loginVO.getUserId());
		dmDimCustomerReconVO.setUpdId(loginVO.getUserId());

		dmDimCustomerReconService.registDmDimCustomerRecon(dmDimCustomerReconVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomerRecon/list.do";
	}

	/**
	 * 고객차원 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimCustomerRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerRecon/detail.do")
	public String updateDmDimCustomerReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimCustomerReconVO vo = new DmDimCustomerReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 dmDimCustomerReconVO
		model.addAttribute(retrieveDmDimCustomerRecon(vo, searchVO));
		return "dm/dmDimCustomerRecon/form";
	}

	/**
	 * 고객차원 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimCustomerReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimCustomerReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimCustomerReconVO retrieveDmDimCustomerRecon(DmDimCustomerReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimCustomerReconService.retrieveDmDimCustomerRecon(vo);
	}

	/**
	 * 고객차원 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomerRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerRecon/modify.do")
	public String updateDmDimCustomerRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimCustomerReconVO dmDimCustomerReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimCustomerReconVO", dmDimCustomerReconVO);
			return "dm/dmDimCustomerRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimCustomerReconVO.setUpdId(loginVO.getUserId());

		dmDimCustomerReconService.modifyDmDimCustomerRecon(dmDimCustomerReconVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomerRecon/list.do";
	}

	/**
	 * 고객차원 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimCustomerRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimCustomerRecon/remove.do")
	public String deleteDmDimCustomerRecon(DmDimCustomerReconVO dmDimCustomerReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimCustomerRecon : " + dmDimCustomerReconVO.getReconDt());
		dmDimCustomerReconService.removeDmDimCustomerRecon(dmDimCustomerReconVO);
		status.setComplete();
		return "forward:/dm/dmDimCustomerRecon/list.do";
	}

}
