package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpRegulatoryReconService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryReconVO;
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
 * @Class Name : RpRegulatoryReconController.java
 * @Description : 감독보고 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     정수진         최초생성
 * @ 2021.03.11     오지은         CSR-2021-0149 정렬순서 변경
 * @ 2021.10.02     신미경         CSR-2021-0863 조회조건 추가
 * @ 2021.10.13     임재현         CSR-2021-0820 정렬순서 변경
 * @ 2022.09.14     한승우         CSR-2022-0691 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpRegulatoryReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryReconController.class);

	/** RpRegulatoryReconService */
	@Resource(name = "rpRegulatoryReconService")
	private RpRegulatoryReconService rpRegulatoryReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 감독보고 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpRegulatoryRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpRegulatoryRecon/list.do")
	public String retrieveRpRegulatoryReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpRegulatoryReconService.retrieveRpRegulatoryReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpRegulatoryReconService.retrieveRpRegulatoryReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpRegulatoryRecon/list";
	}

	/**
	 * 감독보고 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpRegulatoryRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryRecon/form.do")
	public String addRpRegulatoryReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpRegulatoryReconVO", new RpRegulatoryReconVO());
		return "rp/rpRegulatoryRecon/form";
	}

	/**
	 * 감독보고 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpRegulatoryRecon/regist.do", method = RequestMethod.POST)
	public String addRpRegulatoryRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpRegulatoryReconVO rpRegulatoryReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpRegulatoryReconVO", rpRegulatoryReconVO);
			return "rp/rpRegulatoryRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpRegulatoryReconVO.setRegId(loginVO.getUserId());
		rpRegulatoryReconVO.setUpdId(loginVO.getUserId());

		rpRegulatoryReconService.registRpRegulatoryRecon(rpRegulatoryReconVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryRecon/list.do";
	}

	/**
	 * 감독보고 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpRegulatoryRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryRecon/detail.do")
	public String updateRpRegulatoryReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpRegulatoryReconVO vo = new RpRegulatoryReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 rpRegulatoryReconVO
		model.addAttribute(retrieveRpRegulatoryRecon(vo, searchVO));
		return "rp/rpRegulatoryRecon/form";
	}

	/**
	 * 감독보고 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpRegulatoryReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpRegulatoryReconVO retrieveRpRegulatoryRecon(RpRegulatoryReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpRegulatoryReconService.retrieveRpRegulatoryRecon(vo);
	}

	/**
	 * 감독보고 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryRecon/modify.do")
	public String updateRpRegulatoryRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpRegulatoryReconVO rpRegulatoryReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpRegulatoryReconVO", rpRegulatoryReconVO);
			return "rp/rpRegulatoryRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpRegulatoryReconVO.setUpdId(loginVO.getUserId());

		rpRegulatoryReconService.modifyRpRegulatoryRecon(rpRegulatoryReconVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryRecon/list.do";
	}

	/**
	 * 감독보고 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryRecon/remove.do")
	public String deleteRpRegulatoryRecon(RpRegulatoryReconVO rpRegulatoryReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpRegulatoryRecon : " + rpRegulatoryReconVO.getReconDt());
		rpRegulatoryReconService.removeRpRegulatoryRecon(rpRegulatoryReconVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryRecon/list.do";
	}

}
