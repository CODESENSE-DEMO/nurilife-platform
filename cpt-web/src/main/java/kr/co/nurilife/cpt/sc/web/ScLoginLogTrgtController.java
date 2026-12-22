package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScLoginLogTrgtService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogTrgtVO;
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
 * @Class Name : ScLoginLogTrgtController.java
 * @Description : 로그인기록 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     최동욱         최초생성
 * @ 2019.10.01     윤태식         CSR-2019-0729 페이징 오류 수정
 * @ 2021.03.06     장혜린         CSR-2021-0199 신규 상품 대응
 * @ 2022.01.26     정수진         CSR-2022-0120 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScLoginLogTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogTrgtController.class);

	/** ScLoginLogTrgtService */
	@Resource(name = "scLoginLogTrgtService")
	private ScLoginLogTrgtService scLoginLogTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 로그인기록 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scLoginLogTrgt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scLoginLogTrgt/list.do")
	public String retrieveScLoginLogTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scLoginLogTrgtService.retrieveScLoginLogTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scLoginLogTrgtService.retrieveScLoginLogTrgtListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scLoginLogTrgt/list";
	}

	/**
	 * 로그인기록 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scLoginLogTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogTrgt/form.do")
	public String addScLoginLogTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scLoginLogTrgtVO", new ScLoginLogTrgtVO());
		return "sc/scLoginLogTrgt/form";
	}

	/**
	 * 로그인기록 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scLoginLogTrgt/regist.do", method = RequestMethod.POST)
	public String addScLoginLogTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScLoginLogTrgtVO scLoginLogTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scLoginLogTrgtVO", scLoginLogTrgtVO);
			return "sc/scLoginLogTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scLoginLogTrgtVO.setRegId(loginVO.getUserId());
		scLoginLogTrgtVO.setUpdId(loginVO.getUserId());

		scLoginLogTrgtService.registScLoginLogTrgt(scLoginLogTrgtVO);
		status.setComplete();
		return "forward:/sc/scLoginLogTrgt/list.do";
	}

	/**
	 * 로그인기록 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scLoginLogTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogTrgt/detail.do")
	public String updateScLoginLogTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScLoginLogTrgtVO vo = new ScLoginLogTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 scLoginLogTrgtVO
		model.addAttribute(retrieveScLoginLogTrgt(vo, searchVO));
		return "sc/scLoginLogTrgt/form";
	}

	/**
	 * 로그인기록 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scLoginLogTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScLoginLogTrgtVO retrieveScLoginLogTrgt(ScLoginLogTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scLoginLogTrgtService.retrieveScLoginLogTrgt(vo);
	}

	/**
	 * 로그인기록 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogTrgt/modify.do")
	public String updateScLoginLogTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScLoginLogTrgtVO scLoginLogTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scLoginLogTrgtVO", scLoginLogTrgtVO);
			return "sc/scLoginLogTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scLoginLogTrgtVO.setUpdId(loginVO.getUserId());

		scLoginLogTrgtService.modifyScLoginLogTrgt(scLoginLogTrgtVO);
		status.setComplete();
		return "forward:/sc/scLoginLogTrgt/list.do";
	}

	/**
	 * 로그인기록 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogTrgt/remove.do")
	public String deleteScLoginLogTrgt(ScLoginLogTrgtVO scLoginLogTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScLoginLogTrgt : " + scLoginLogTrgtVO.getExtrDt());
		scLoginLogTrgtService.removeScLoginLogTrgt(scLoginLogTrgtVO);
		status.setComplete();
		return "forward:/sc/scLoginLogTrgt/list.do";
	}

}
