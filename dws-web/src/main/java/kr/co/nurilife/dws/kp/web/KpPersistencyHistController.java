package kr.co.nurilife.dws.kp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.kp.service.KpPersistencyHistService;
import kr.co.nurilife.dws.kp.service.KpPersistencyHistVO;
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
 * @Class Name : KpPersistencyHistController.java
 * @Description : 유지율지표 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     신미경         최초생성
 * @ 2018.10.14     임재현         CSR-2018-0194 성능 개선(인덱스 힌트 추가)
 * @ 2024.01.04     장혜린         CSR-2024-0453 신규 상품 대응
 * @ 2024.06.06     조은비         CSR-2024-0292 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class KpPersistencyHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyHistController.class);

	/** KpPersistencyHistService */
	@Resource(name = "kpPersistencyHistService")
	private KpPersistencyHistService kpPersistencyHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 유지율지표 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "kp/kpPersistencyHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpPersistencyHist/list.do")
	public String retrieveKpPersistencyHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = kpPersistencyHistService.retrieveKpPersistencyHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = kpPersistencyHistService.retrieveKpPersistencyHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "kp/kpPersistencyHist/list";
	}

	/**
	 * 유지율지표 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpPersistencyHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyHist/form.do")
	public String addKpPersistencyHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("kpPersistencyHistVO", new KpPersistencyHistVO());
		return "kp/kpPersistencyHist/form";
	}

	/**
	 * 유지율지표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/kp/kpPersistencyHist/regist.do", method = RequestMethod.POST)
	public String addKpPersistencyHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpPersistencyHistVO kpPersistencyHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpPersistencyHistVO", kpPersistencyHistVO);
			return "kp/kpPersistencyHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpPersistencyHistVO.setRegId(loginVO.getUserId());
		kpPersistencyHistVO.setUpdId(loginVO.getUserId());

		kpPersistencyHistService.registKpPersistencyHist(kpPersistencyHistVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyHist/list.do";
	}

	/**
	 * 유지율지표 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "kp/kpPersistencyHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyHist/detail.do")
	public String updateKpPersistencyHistView(@RequestParam("sel_persistNo") String persistNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		KpPersistencyHistVO vo = new KpPersistencyHistVO();
		vo.setPersistNo(persistNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 kpPersistencyHistVO
		model.addAttribute(retrieveKpPersistencyHist(vo, searchVO));
		return "kp/kpPersistencyHist/form";
	}

	/**
	 * 유지율지표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("kpPersistencyHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public KpPersistencyHistVO retrieveKpPersistencyHist(KpPersistencyHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return kpPersistencyHistService.retrieveKpPersistencyHist(vo);
	}

	/**
	 * 유지율지표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyHist/modify.do")
	public String updateKpPersistencyHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, KpPersistencyHistVO kpPersistencyHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("kpPersistencyHistVO", kpPersistencyHistVO);
			return "kp/kpPersistencyHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		kpPersistencyHistVO.setUpdId(loginVO.getUserId());

		kpPersistencyHistService.modifyKpPersistencyHist(kpPersistencyHistVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyHist/list.do";
	}

	/**
	 * 유지율지표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/kp/kpPersistencyHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/kp/kpPersistencyHist/remove.do")
	public String deleteKpPersistencyHist(KpPersistencyHistVO kpPersistencyHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete KpPersistencyHist : " + kpPersistencyHistVO.getPersistNo());
		kpPersistencyHistService.removeKpPersistencyHist(kpPersistencyHistVO);
		status.setComplete();
		return "forward:/kp/kpPersistencyHist/list.do";
	}

}
