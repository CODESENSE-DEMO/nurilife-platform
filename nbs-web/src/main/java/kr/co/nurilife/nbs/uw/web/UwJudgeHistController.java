package kr.co.nurilife.nbs.uw.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.uw.service.UwJudgeHistService;
import kr.co.nurilife.nbs.uw.service.UwJudgeHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : UwJudgeHistController.java
 * @Description : 심사이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.20     김성훈         최초생성
 * @ 2012.06.13     서준호         CSR-2012-0148 컬럼 추가에 따른 수정
 * @ 2013.02.22     김성훈         CSR-2013-0425 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2011.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class UwJudgeHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwJudgeHistController.class);

	/** UwJudgeHistService */
	@Resource(name = "uwJudgeHistService")
	private UwJudgeHistService uwJudgeHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 심사이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "uw/uwJudgeHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/uwJudgeHistList.do")
	public String selectUwJudgeHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = uwJudgeHistService.selectUwJudgeHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = uwJudgeHistService.selectUwJudgeHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "uw/uwJudgeHistList";
	}

	/**
	 * 심사이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwJudgeHistRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwJudgeHistView.do", method = RequestMethod.GET)
	public String addUwJudgeHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("uwJudgeHistVO", new UwJudgeHistVO());
		return "uw/uwJudgeHistRegister";
	}

	/**
	 * 심사이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwJudgeHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwJudgeHist.do", method = RequestMethod.POST)
	public String addUwJudgeHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwJudgeHistVO uwJudgeHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwJudgeHistVO", uwJudgeHistVO);
			return "uw/uwJudgeHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwJudgeHistVO.setRegId(loginVO.getUserId());
		uwJudgeHistVO.setUpdId(loginVO.getUserId());

		uwJudgeHistService.insertUwJudgeHist(uwJudgeHistVO);
		status.setComplete();
		return "forward:/uw/uwJudgeHistList.do";
	}

	/**
	 * 심사이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwJudgeHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwJudgeHistView.do")
	public String updateUwJudgeHistView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_judgeSeq") String judgeSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		UwJudgeHistVO vo = new UwJudgeHistVO();
		vo.setContNo(contNo);
		vo.setJudgeSeq(judgeSeq);
		// 변수명은 CoC 에 따라 uwJudgeHistVO
		model.addAttribute(selectUwJudgeHist(vo, searchVO));
		return "uw/uwJudgeHistRegister";
	}

	/**
	 * 심사이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwJudgeHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("uwJudgeHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public UwJudgeHistVO selectUwJudgeHist(UwJudgeHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return uwJudgeHistService.selectUwJudgeHist(vo);
	}

	/**
	 * 심사이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwJudgeHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwJudgeHist.do")
	public String updateUwJudgeHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwJudgeHistVO uwJudgeHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwJudgeHistVO", uwJudgeHistVO);
			return "uw/uwJudgeHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwJudgeHistVO.setUpdId(loginVO.getUserId());

		uwJudgeHistService.updateUwJudgeHist(uwJudgeHistVO);
		status.setComplete();
		return "forward:/uw/uwJudgeHistList.do";
	}

	/**
	 * 심사이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwJudgeHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/deleteUwJudgeHist.do")
	public String deleteUwJudgeHist(UwJudgeHistVO uwJudgeHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete UwJudgeHist : " + uwJudgeHistVO.getContNo());
		uwJudgeHistService.deleteUwJudgeHist(uwJudgeHistVO);
		status.setComplete();
		return "forward:/uw/uwJudgeHistList.do";
	}

}
