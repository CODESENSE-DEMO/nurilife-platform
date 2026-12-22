package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbDeviceErrService;
import kr.co.nurilife.cpt.mb.service.MbDeviceErrVO;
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
 * @Class Name : MbDeviceErrController.java
 * @Description : 등록기기 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     한승우         최초생성
 * @ 2023.02.06     장혜린         CSR-2023-0817 개인정보 마스킹 적용
 * @ 2024.09.09     정수진         CSR-2024-0577 페이징 오류 수정
 * @ 2024.12.19     황보람         CSR-2024-0444 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbDeviceErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceErrController.class);

	/** MbDeviceErrService */
	@Resource(name = "mbDeviceErrService")
	private MbDeviceErrService mbDeviceErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 등록기기 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbDeviceErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbDeviceErr/list.do")
	public String retrieveMbDeviceErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbDeviceErrService.retrieveMbDeviceErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbDeviceErrService.retrieveMbDeviceErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbDeviceErr/list";
	}

	/**
	 * 등록기기 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbDeviceErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceErr/form.do")
	public String addMbDeviceErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbDeviceErrVO", new MbDeviceErrVO());
		return "mb/mbDeviceErr/form";
	}

	/**
	 * 등록기기 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbDeviceErr/regist.do", method = RequestMethod.POST)
	public String addMbDeviceErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbDeviceErrVO mbDeviceErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbDeviceErrVO", mbDeviceErrVO);
			return "mb/mbDeviceErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbDeviceErrVO.setRegId(loginVO.getUserId());
		mbDeviceErrVO.setUpdId(loginVO.getUserId());

		mbDeviceErrService.registMbDeviceErr(mbDeviceErrVO);
		status.setComplete();
		return "forward:/mb/mbDeviceErr/list.do";
	}

	/**
	 * 등록기기 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbDeviceErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceErr/detail.do")
	public String updateMbDeviceErrView(@RequestParam("sel_deviceNo") String deviceNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbDeviceErrVO vo = new MbDeviceErrVO();
		vo.setDeviceNo(deviceNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 mbDeviceErrVO
		model.addAttribute(retrieveMbDeviceErr(vo, searchVO));
		return "mb/mbDeviceErr/form";
	}

	/**
	 * 등록기기 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbDeviceErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbDeviceErrVO retrieveMbDeviceErr(MbDeviceErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbDeviceErrService.retrieveMbDeviceErr(vo);
	}

	/**
	 * 등록기기 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceErr/modify.do")
	public String updateMbDeviceErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbDeviceErrVO mbDeviceErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbDeviceErrVO", mbDeviceErrVO);
			return "mb/mbDeviceErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbDeviceErrVO.setUpdId(loginVO.getUserId());

		mbDeviceErrService.modifyMbDeviceErr(mbDeviceErrVO);
		status.setComplete();
		return "forward:/mb/mbDeviceErr/list.do";
	}

	/**
	 * 등록기기 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceErr/remove.do")
	public String deleteMbDeviceErr(MbDeviceErrVO mbDeviceErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbDeviceErr : " + mbDeviceErrVO.getDeviceNo());
		mbDeviceErrService.removeMbDeviceErr(mbDeviceErrVO);
		status.setComplete();
		return "forward:/mb/mbDeviceErr/list.do";
	}

}
