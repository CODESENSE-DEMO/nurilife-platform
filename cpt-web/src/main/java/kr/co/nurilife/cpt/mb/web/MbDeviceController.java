package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbDeviceService;
import kr.co.nurilife.cpt.mb.service.MbDeviceVO;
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
 * @Class Name : MbDeviceController.java
 * @Description : 등록기기 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     윤태식         최초생성
 * @ 2024.01.16     한승우         CSR-2024-0419 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbDeviceController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceController.class);

	/** MbDeviceService */
	@Resource(name = "mbDeviceService")
	private MbDeviceService mbDeviceService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 등록기기 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbDevice/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbDevice/list.do")
	public String retrieveMbDeviceList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbDeviceService.retrieveMbDeviceList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbDeviceService.retrieveMbDeviceListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbDevice/list";
	}

	/**
	 * 등록기기 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbDevice/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDevice/form.do")
	public String addMbDeviceView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbDeviceVO", new MbDeviceVO());
		return "mb/mbDevice/form";
	}

	/**
	 * 등록기기을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDevice/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbDevice/regist.do", method = RequestMethod.POST)
	public String addMbDevice(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbDeviceVO mbDeviceVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbDeviceVO", mbDeviceVO);
			return "mb/mbDevice/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbDeviceVO.setRegId(loginVO.getUserId());
		mbDeviceVO.setUpdId(loginVO.getUserId());

		mbDeviceService.registMbDevice(mbDeviceVO);
		status.setComplete();
		return "forward:/mb/mbDevice/list.do";
	}

	/**
	 * 등록기기 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbDevice/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDevice/detail.do")
	public String updateMbDeviceView(@RequestParam("sel_deviceNo") String deviceNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbDeviceVO vo = new MbDeviceVO();
		vo.setDeviceNo(deviceNo);
		// 변수명은 CoC 에 따라 mbDeviceVO
		model.addAttribute(retrieveMbDevice(vo, searchVO));
		return "mb/mbDevice/form";
	}

	/**
	 * 등록기기을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbDeviceVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbDeviceVO retrieveMbDevice(MbDeviceVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbDeviceService.retrieveMbDevice(vo);
	}

	/**
	 * 등록기기을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDevice/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDevice/modify.do")
	public String updateMbDevice(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbDeviceVO mbDeviceVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbDeviceVO", mbDeviceVO);
			return "mb/mbDevice/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbDeviceVO.setUpdId(loginVO.getUserId());

		mbDeviceService.modifyMbDevice(mbDeviceVO);
		status.setComplete();
		return "forward:/mb/mbDevice/list.do";
	}

	/**
	 * 등록기기을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDevice/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDevice/remove.do")
	public String deleteMbDevice(MbDeviceVO mbDeviceVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbDevice : " + mbDeviceVO.getDeviceNo());
		mbDeviceService.removeMbDevice(mbDeviceVO);
		status.setComplete();
		return "forward:/mb/mbDevice/list.do";
	}

}
