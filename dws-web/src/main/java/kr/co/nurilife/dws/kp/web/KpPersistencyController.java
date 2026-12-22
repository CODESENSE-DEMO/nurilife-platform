package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpPersistencyService;
import kr.co.nurilife.dws.kp.service.KpPersistencyVO;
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
 * @Class Name : KpPersistencyController.java
 * @Description : 유지율지표 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     윤태식         최초생성
 * @ 2019.03.27     오지은         CSR-2019-0454 컬럼 추가에 따른 수정
 * @ 2019.11.01     서준호         CSR-2019-0305 성능 개선(인덱스 힌트 추가)
 * @ 2022.11.05     황보람         CSR-2022-0351 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpPersistencyController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyController.class);

	/** KpPersistencyService */
	@Resource(name = "kpPersistencyService")
	private KpPersistencyService kpPersistencyService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 유지율지표 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpPersistency/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpPersistency/list.do")
	public String retrieveKpPersistencyList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpPersistencyService.retrieveKpPersistencyList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpPersistencyService.retrieveKpPersistencyListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpPersistency/list";
	}

	/**
	 * 유지율지표 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpPersistency/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistency/form.do")
	public String addKpPersistencyView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpPersistencyVO", new KpPersistencyVO());
		return "kp/kpPersistency/form";
	}

	/**
	 * 유지율지표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistency/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpPersistency/regist.do", method = RequestMethod.POST)
	public String addKpPersistency(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpPersistencyVO kpPersistencyVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpPersistencyVO", kpPersistencyVO);
			return "kp/kpPersistency/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpPersistencyVO.setRegId(loginVO.getUserId());
		kpPersistencyVO.setUpdId(loginVO.getUserId());

		kpPersistencyService.registKpPersistency(kpPersistencyVO);
		status.setComplete();
		return "forward:/kp/kpPersistency/list.do";
	}

	/**
	 * 유지율지표 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpPersistency/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistency/detail.do")
	public String updateKpPersistencyView(@RequestParam("sel_persistNo") String persistNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpPersistencyVO vo = new KpPersistencyVO();
		vo.setPersistNo(persistNo);
		// 변수명은 CoC 에 따라 kpPersistencyVO
		model.addAttribute(retrieveKpPersistency(vo, searchVO));
		return "kp/kpPersistency/form";
	}

	/**
	 * 유지율지표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpPersistencyVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpPersistencyVO retrieveKpPersistency(KpPersistencyVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpPersistencyService.retrieveKpPersistency(vo);
	}

	/**
	 * 유지율지표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistency/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistency/modify.do")
	public String updateKpPersistency(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpPersistencyVO kpPersistencyVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpPersistencyVO", kpPersistencyVO);
			return "kp/kpPersistency/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpPersistencyVO.setUpdId(loginVO.getUserId());

		kpPersistencyService.modifyKpPersistency(kpPersistencyVO);
		status.setComplete();
		return "forward:/kp/kpPersistency/list.do";
	}

	/**
	 * 유지율지표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistency/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistency/remove.do")
	public String deleteKpPersistency(KpPersistencyVO kpPersistencyVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpPersistency : " + kpPersistencyVO.getPersistNo());
		kpPersistencyService.removeKpPersistency(kpPersistencyVO);
		status.setComplete();
		return "forward:/kp/kpPersistency/list.do";
	}

}
