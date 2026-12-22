package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbDeviceNotiService;
import kr.co.nurilife.cpt.mb.service.MbDeviceNotiVO;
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
 * @Class Name : MbDeviceNotiController.java
 * @Description : 등록기기 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     조은비         최초생성
 * @ 2022.05.27     박지영         CSR-2022-0851 불필요 로그 정리
 * @ 2023.01.10     이정민         CSR-2023-0182 금감원 지적사항 반영
 * @ 2023.03.13     정수진         CSR-2023-0069 상품 개정 반영
 * @ 2024.03.02     정수진         CSR-2024-0889 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbDeviceNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceNotiController.class);

	/** MbDeviceNotiService */
	@Resource(name = "mbDeviceNotiService")
	private MbDeviceNotiService mbDeviceNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 등록기기 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbDeviceNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbDeviceNoti/list.do")
	public String retrieveMbDeviceNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbDeviceNotiService.retrieveMbDeviceNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbDeviceNotiService.retrieveMbDeviceNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbDeviceNoti/list";
	}

	/**
	 * 등록기기 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbDeviceNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceNoti/form.do")
	public String addMbDeviceNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbDeviceNotiVO", new MbDeviceNotiVO());
		return "mb/mbDeviceNoti/form";
	}

	/**
	 * 등록기기 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbDeviceNoti/regist.do", method = RequestMethod.POST)
	public String addMbDeviceNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbDeviceNotiVO mbDeviceNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbDeviceNotiVO", mbDeviceNotiVO);
			return "mb/mbDeviceNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbDeviceNotiVO.setRegId(loginVO.getUserId());
		mbDeviceNotiVO.setUpdId(loginVO.getUserId());

		mbDeviceNotiService.registMbDeviceNoti(mbDeviceNotiVO);
		status.setComplete();
		return "forward:/mb/mbDeviceNoti/list.do";
	}

	/**
	 * 등록기기 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbDeviceNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceNoti/detail.do")
	public String updateMbDeviceNotiView(@RequestParam("sel_deviceNo") String deviceNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbDeviceNotiVO vo = new MbDeviceNotiVO();
		vo.setDeviceNo(deviceNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 mbDeviceNotiVO
		model.addAttribute(retrieveMbDeviceNoti(vo, searchVO));
		return "mb/mbDeviceNoti/form";
	}

	/**
	 * 등록기기 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbDeviceNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbDeviceNotiVO retrieveMbDeviceNoti(MbDeviceNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbDeviceNotiService.retrieveMbDeviceNoti(vo);
	}

	/**
	 * 등록기기 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceNoti/modify.do")
	public String updateMbDeviceNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbDeviceNotiVO mbDeviceNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbDeviceNotiVO", mbDeviceNotiVO);
			return "mb/mbDeviceNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbDeviceNotiVO.setUpdId(loginVO.getUserId());

		mbDeviceNotiService.modifyMbDeviceNoti(mbDeviceNotiVO);
		status.setComplete();
		return "forward:/mb/mbDeviceNoti/list.do";
	}

	/**
	 * 등록기기 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceNoti/remove.do")
	public String deleteMbDeviceNoti(MbDeviceNotiVO mbDeviceNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbDeviceNoti : " + mbDeviceNotiVO.getDeviceNo());
		mbDeviceNotiService.removeMbDeviceNoti(mbDeviceNotiVO);
		status.setComplete();
		return "forward:/mb/mbDeviceNoti/list.do";
	}

}
