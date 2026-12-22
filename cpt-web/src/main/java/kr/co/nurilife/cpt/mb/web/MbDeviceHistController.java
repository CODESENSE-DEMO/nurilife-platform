package kr.co.nurilife.cpt.mb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.mb.service.MbDeviceHistService;
import kr.co.nurilife.cpt.mb.service.MbDeviceHistVO;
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
 * @Class Name : MbDeviceHistController.java
 * @Description : 등록기기 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     윤태식         최초생성
 * @ 2020.01.14     권혁진         CSR-2020-0390 조회조건 추가
 * @ 2021.09.05     오지은         CSR-2021-0401 예외처리 보완
 * @ 2021.10.09     권혁진         CSR-2021-0878 차세대 전환 대응
 * @ 2022.04.08     조은비         CSR-2022-0889 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MbDeviceHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceHistController.class);

	/** MbDeviceHistService */
	@Resource(name = "mbDeviceHistService")
	private MbDeviceHistService mbDeviceHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 등록기기 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "mb/mbDeviceHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbDeviceHist/list.do")
	public String retrieveMbDeviceHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = mbDeviceHistService.retrieveMbDeviceHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = mbDeviceHistService.retrieveMbDeviceHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "mb/mbDeviceHist/list";
	}

	/**
	 * 등록기기 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbDeviceHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceHist/form.do")
	public String addMbDeviceHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("mbDeviceHistVO", new MbDeviceHistVO());
		return "mb/mbDeviceHist/form";
	}

	/**
	 * 등록기기 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/mb/mbDeviceHist/regist.do", method = RequestMethod.POST)
	public String addMbDeviceHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbDeviceHistVO mbDeviceHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbDeviceHistVO", mbDeviceHistVO);
			return "mb/mbDeviceHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbDeviceHistVO.setRegId(loginVO.getUserId());
		mbDeviceHistVO.setUpdId(loginVO.getUserId());

		mbDeviceHistService.registMbDeviceHist(mbDeviceHistVO);
		status.setComplete();
		return "forward:/mb/mbDeviceHist/list.do";
	}

	/**
	 * 등록기기 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "mb/mbDeviceHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceHist/detail.do")
	public String updateMbDeviceHistView(@RequestParam("sel_deviceNo") String deviceNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MbDeviceHistVO vo = new MbDeviceHistVO();
		vo.setDeviceNo(deviceNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 mbDeviceHistVO
		model.addAttribute(retrieveMbDeviceHist(vo, searchVO));
		return "mb/mbDeviceHist/form";
	}

	/**
	 * 등록기기 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("mbDeviceHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public MbDeviceHistVO retrieveMbDeviceHist(MbDeviceHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return mbDeviceHistService.retrieveMbDeviceHist(vo);
	}

	/**
	 * 등록기기 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceHist/modify.do")
	public String updateMbDeviceHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MbDeviceHistVO mbDeviceHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("mbDeviceHistVO", mbDeviceHistVO);
			return "mb/mbDeviceHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		mbDeviceHistVO.setUpdId(loginVO.getUserId());

		mbDeviceHistService.modifyMbDeviceHist(mbDeviceHistVO);
		status.setComplete();
		return "forward:/mb/mbDeviceHist/list.do";
	}

	/**
	 * 등록기기 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/mb/mbDeviceHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/mb/mbDeviceHist/remove.do")
	public String deleteMbDeviceHist(MbDeviceHistVO mbDeviceHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MbDeviceHist : " + mbDeviceHistVO.getDeviceNo());
		mbDeviceHistService.removeMbDeviceHist(mbDeviceHistVO);
		status.setComplete();
		return "forward:/mb/mbDeviceHist/list.do";
	}

}
