package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpPersistencyReconService;
import kr.co.nurilife.dws.kp.service.KpPersistencyReconVO;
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
 * @Class Name : KpPersistencyReconController.java
 * @Description : 유지율지표 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     황보람         최초생성
 * @ 2023.12.17     신미경         CSR-2023-0505 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpPersistencyReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyReconController.class);

	/** KpPersistencyReconService */
	@Resource(name = "kpPersistencyReconService")
	private KpPersistencyReconService kpPersistencyReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 유지율지표 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpPersistencyRecon/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpPersistencyRecon/list.do")
	public String retrieveKpPersistencyReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpPersistencyReconService.retrieveKpPersistencyReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpPersistencyReconService.retrieveKpPersistencyReconListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpPersistencyRecon/list";
	}

	/**
	 * 유지율지표 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpPersistencyRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyRecon/form.do")
	public String addKpPersistencyReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpPersistencyReconVO", new KpPersistencyReconVO());
		return "kp/kpPersistencyRecon/form";
	}

	/**
	 * 유지율지표 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpPersistencyRecon/regist.do", method = RequestMethod.POST)
	public String addKpPersistencyRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpPersistencyReconVO kpPersistencyReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpPersistencyReconVO", kpPersistencyReconVO);
			return "kp/kpPersistencyRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpPersistencyReconVO.setRegId(loginVO.getUserId());
		kpPersistencyReconVO.setUpdId(loginVO.getUserId());

		kpPersistencyReconService.registKpPersistencyRecon(kpPersistencyReconVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyRecon/list.do";
	}

	/**
	 * 유지율지표 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpPersistencyRecon/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyRecon/detail.do")
	public String updateKpPersistencyReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpPersistencyReconVO vo = new KpPersistencyReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 kpPersistencyReconVO
		model.addAttribute(retrieveKpPersistencyRecon(vo, searchVO));
		return "kp/kpPersistencyRecon/form";
	}

	/**
	 * 유지율지표 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpPersistencyReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpPersistencyReconVO retrieveKpPersistencyRecon(KpPersistencyReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpPersistencyReconService.retrieveKpPersistencyRecon(vo);
	}

	/**
	 * 유지율지표 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyRecon/modify.do")
	public String updateKpPersistencyRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpPersistencyReconVO kpPersistencyReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpPersistencyReconVO", kpPersistencyReconVO);
			return "kp/kpPersistencyRecon/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpPersistencyReconVO.setUpdId(loginVO.getUserId());

		kpPersistencyReconService.modifyKpPersistencyRecon(kpPersistencyReconVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyRecon/list.do";
	}

	/**
	 * 유지율지표 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyRecon/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyRecon/remove.do")
	public String deleteKpPersistencyRecon(KpPersistencyReconVO kpPersistencyReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpPersistencyRecon : " + kpPersistencyReconVO.getReconDt());
		kpPersistencyReconService.removeKpPersistencyRecon(kpPersistencyReconVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyRecon/list.do";
	}

}
