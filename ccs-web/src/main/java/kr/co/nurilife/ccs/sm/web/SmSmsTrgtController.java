package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmSmsTrgtService;
import kr.co.nurilife.ccs.sm.service.SmSmsTrgtVO;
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
 * @Class Name : SmSmsTrgtController.java
 * @Description : 문자발송 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.23     조은비         최초생성
 * @ 2015.09.11     장혜린         CSR-2015-0657 개인정보 마스킹 적용
 * @ 2015.09.12     오지은         CSR-2015-0844 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmSmsTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmSmsTrgtController.class);

	/** SmSmsTrgtService */
	@Resource(name = "smSmsTrgtService")
	private SmSmsTrgtService smSmsTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 문자발송 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smSmsTrgtList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smSmsTrgtList.do")
	public String selectSmSmsTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smSmsTrgtService.selectSmSmsTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smSmsTrgtService.selectSmSmsTrgtListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smSmsTrgtList";
	}

	/**
	 * 문자발송 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smSmsTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmSmsTrgtView.do")
	public String addSmSmsTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smSmsTrgtVO", new SmSmsTrgtVO());
		return "sm/smSmsTrgtRegister";
	}

	/**
	 * 문자발송 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmSmsTrgt.do", method = RequestMethod.POST)
	public String addSmSmsTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmSmsTrgtVO smSmsTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smSmsTrgtVO", smSmsTrgtVO);
			return "sm/smSmsTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smSmsTrgtVO.setRegId(loginVO.getUserId());
		smSmsTrgtVO.setUpdId(loginVO.getUserId());

		smSmsTrgtService.insertSmSmsTrgt(smSmsTrgtVO);
		status.setComplete();
		return "forward:/sm/smSmsTrgtList.do";
	}

	/**
	 * 문자발송 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smSmsTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmSmsTrgtView.do")
	public String updateSmSmsTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmSmsTrgtVO vo = new SmSmsTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 smSmsTrgtVO
		model.addAttribute(selectSmSmsTrgt(vo, searchVO));
		return "sm/smSmsTrgtRegister";
	}

	/**
	 * 문자발송 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smSmsTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmSmsTrgtVO selectSmSmsTrgt(SmSmsTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smSmsTrgtService.selectSmSmsTrgt(vo);
	}

	/**
	 * 문자발송 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmSmsTrgt.do")
	public String updateSmSmsTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmSmsTrgtVO smSmsTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smSmsTrgtVO", smSmsTrgtVO);
			return "sm/smSmsTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smSmsTrgtVO.setUpdId(loginVO.getUserId());

		smSmsTrgtService.updateSmSmsTrgt(smSmsTrgtVO);
		status.setComplete();
		return "forward:/sm/smSmsTrgtList.do";
	}

	/**
	 * 문자발송 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmSmsTrgt.do")
	public String deleteSmSmsTrgt(SmSmsTrgtVO smSmsTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmSmsTrgt : " + smSmsTrgtVO.getExtrDt());
		smSmsTrgtService.deleteSmSmsTrgt(smSmsTrgtVO);
		status.setComplete();
		return "forward:/sm/smSmsTrgtList.do";
	}

}
