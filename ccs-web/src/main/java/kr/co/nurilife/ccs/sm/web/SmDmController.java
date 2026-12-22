package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmDmService;
import kr.co.nurilife.ccs.sm.service.SmDmVO;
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
 * @Class Name : SmDmController.java
 * @Description : 우편발송 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     정수진         최초생성
 * @ 2023.03.02     신미경         CSR-2023-0833 운영 오류 수정
 * @ 2023.11.23     조은비         CSR-2023-0876 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmDmController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmController.class);

	/** SmDmService */
	@Resource(name = "smDmService")
	private SmDmService smDmService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 우편발송 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smDmList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smDmList.do")
	public String selectSmDmList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smDmService.selectSmDmList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smDmService.selectSmDmListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smDmList";
	}

	/**
	 * 우편발송 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smDmRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmDmView.do")
	public String addSmDmView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smDmVO", new SmDmVO());
		return "sm/smDmRegister";
	}

	/**
	 * 우편발송을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmDm.do", method = RequestMethod.POST)
	public String addSmDm(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmDmVO smDmVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smDmVO", smDmVO);
			return "sm/smDmRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smDmVO.setRegId(loginVO.getUserId());
		smDmVO.setUpdId(loginVO.getUserId());

		smDmService.insertSmDm(smDmVO);
		status.setComplete();
		return "forward:/sm/smDmList.do";
	}

	/**
	 * 우편발송 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smDmRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmDmView.do")
	public String updateSmDmView(@RequestParam("sel_dmNo") String dmNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmDmVO vo = new SmDmVO();
		vo.setDmNo(dmNo);
		// 변수명은 CoC 에 따라 smDmVO
		model.addAttribute(selectSmDm(vo, searchVO));
		return "sm/smDmRegister";
	}

	/**
	 * 우편발송을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smDmVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmDmVO selectSmDm(SmDmVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smDmService.selectSmDm(vo);
	}

	/**
	 * 우편발송을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmDm.do")
	public String updateSmDm(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmDmVO smDmVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smDmVO", smDmVO);
			return "sm/smDmRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smDmVO.setUpdId(loginVO.getUserId());

		smDmService.updateSmDm(smDmVO);
		status.setComplete();
		return "forward:/sm/smDmList.do";
	}

	/**
	 * 우편발송을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmDm.do")
	public String deleteSmDm(SmDmVO smDmVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmDm : " + smDmVO.getDmNo());
		smDmService.deleteSmDm(smDmVO);
		status.setComplete();
		return "forward:/sm/smDmList.do";
	}

}
