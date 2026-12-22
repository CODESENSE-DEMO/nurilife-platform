package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbDeviceTrgtService;
import kr.co.nurilife.cpt.mb.service.MbDeviceTrgtVO;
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
 * @Class Name : MbDeviceTrgtController.java
 * @Description : 등록기기 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     정수진         최초생성
 * @ 2021.10.28     정수진         CSR-2021-0015 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbDeviceTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceTrgtController.class);

	/** MbDeviceTrgtService */
	@Resource(name = "mbDeviceTrgtService")
	private MbDeviceTrgtService mbDeviceTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 등록기기 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbDeviceTrgt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbDeviceTrgt/list.do")
	public String retrieveMbDeviceTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbDeviceTrgtService.retrieveMbDeviceTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbDeviceTrgtService.retrieveMbDeviceTrgtListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbDeviceTrgt/list";
	}

	/**
	 * 등록기기 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbDeviceTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceTrgt/form.do")
	public String addMbDeviceTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbDeviceTrgtVO", new MbDeviceTrgtVO());
		return "mb/mbDeviceTrgt/form";
	}

	/**
	 * 등록기기 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbDeviceTrgt/regist.do", method = RequestMethod.POST)
	public String addMbDeviceTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbDeviceTrgtVO mbDeviceTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbDeviceTrgtVO", mbDeviceTrgtVO);
			return "mb/mbDeviceTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbDeviceTrgtVO.setRegId(loginVO.getUserId());
		mbDeviceTrgtVO.setUpdId(loginVO.getUserId());

		mbDeviceTrgtService.registMbDeviceTrgt(mbDeviceTrgtVO);
		status.setComplete();
		return "forward:/mb/mbDeviceTrgt/list.do";
	}

	/**
	 * 등록기기 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbDeviceTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceTrgt/detail.do")
	public String updateMbDeviceTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbDeviceTrgtVO vo = new MbDeviceTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 mbDeviceTrgtVO
		model.addAttribute(retrieveMbDeviceTrgt(vo, searchVO));
		return "mb/mbDeviceTrgt/form";
	}

	/**
	 * 등록기기 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbDeviceTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbDeviceTrgtVO retrieveMbDeviceTrgt(MbDeviceTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbDeviceTrgtService.retrieveMbDeviceTrgt(vo);
	}

	/**
	 * 등록기기 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceTrgt/modify.do")
	public String updateMbDeviceTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbDeviceTrgtVO mbDeviceTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbDeviceTrgtVO", mbDeviceTrgtVO);
			return "mb/mbDeviceTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbDeviceTrgtVO.setUpdId(loginVO.getUserId());

		mbDeviceTrgtService.modifyMbDeviceTrgt(mbDeviceTrgtVO);
		status.setComplete();
		return "forward:/mb/mbDeviceTrgt/list.do";
	}

	/**
	 * 등록기기 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceTrgt/remove.do")
	public String deleteMbDeviceTrgt(MbDeviceTrgtVO mbDeviceTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbDeviceTrgt : " + mbDeviceTrgtVO.getExtrDt());
		mbDeviceTrgtService.removeMbDeviceTrgt(mbDeviceTrgtVO);
		status.setComplete();
		return "forward:/mb/mbDeviceTrgt/list.do";
	}

}
