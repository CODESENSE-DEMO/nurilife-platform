package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScLoginLogHistService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogHistVO;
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
 * @Class Name : ScLoginLogHistController.java
 * @Description : 로그인기록 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     박지영         최초생성
 * @ 2023.08.11     김성훈         CSR-2023-0030 운영 오류 수정
 * @ 2023.10.22     김성훈         CSR-2023-0268 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScLoginLogHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogHistController.class);

	/** ScLoginLogHistService */
	@Resource(name = "scLoginLogHistService")
	private ScLoginLogHistService scLoginLogHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 로그인기록 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scLoginLogHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scLoginLogHist/list.do")
	public String retrieveScLoginLogHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scLoginLogHistService.retrieveScLoginLogHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scLoginLogHistService.retrieveScLoginLogHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scLoginLogHist/list";
	}

	/**
	 * 로그인기록 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scLoginLogHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogHist/form.do")
	public String addScLoginLogHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scLoginLogHistVO", new ScLoginLogHistVO());
		return "sc/scLoginLogHist/form";
	}

	/**
	 * 로그인기록 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scLoginLogHist/regist.do", method = RequestMethod.POST)
	public String addScLoginLogHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScLoginLogHistVO scLoginLogHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scLoginLogHistVO", scLoginLogHistVO);
			return "sc/scLoginLogHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scLoginLogHistVO.setRegId(loginVO.getUserId());
		scLoginLogHistVO.setUpdId(loginVO.getUserId());

		scLoginLogHistService.registScLoginLogHist(scLoginLogHistVO);
		status.setComplete();
		return "forward:/sc/scLoginLogHist/list.do";
	}

	/**
	 * 로그인기록 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scLoginLogHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogHist/detail.do")
	public String updateScLoginLogHistView(@RequestParam("sel_loginLogNo") String loginLogNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScLoginLogHistVO vo = new ScLoginLogHistVO();
		vo.setLoginLogNo(loginLogNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 scLoginLogHistVO
		model.addAttribute(retrieveScLoginLogHist(vo, searchVO));
		return "sc/scLoginLogHist/form";
	}

	/**
	 * 로그인기록 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scLoginLogHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScLoginLogHistVO retrieveScLoginLogHist(ScLoginLogHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scLoginLogHistService.retrieveScLoginLogHist(vo);
	}

	/**
	 * 로그인기록 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogHist/modify.do")
	public String updateScLoginLogHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScLoginLogHistVO scLoginLogHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scLoginLogHistVO", scLoginLogHistVO);
			return "sc/scLoginLogHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scLoginLogHistVO.setUpdId(loginVO.getUserId());

		scLoginLogHistService.modifyScLoginLogHist(scLoginLogHistVO);
		status.setComplete();
		return "forward:/sc/scLoginLogHist/list.do";
	}

	/**
	 * 로그인기록 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scLoginLogHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scLoginLogHist/remove.do")
	public String deleteScLoginLogHist(ScLoginLogHistVO scLoginLogHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScLoginLogHist : " + scLoginLogHistVO.getLoginLogNo());
		scLoginLogHistService.removeScLoginLogHist(scLoginLogHistVO);
		status.setComplete();
		return "forward:/sc/scLoginLogHist/list.do";
	}

}
