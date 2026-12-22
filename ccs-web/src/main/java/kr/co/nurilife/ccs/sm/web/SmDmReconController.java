package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmDmReconService;
import kr.co.nurilife.ccs.sm.service.SmDmReconVO;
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
 * @Class Name : SmDmReconController.java
 * @Description : 우편발송 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     김성훈         최초생성
 * @ 2014.12.27     정수진         CSR-2014-0605 컬럼 추가에 따른 수정
 * @ 2021.10.28     최동욱         CSR-2021-0559 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmDmReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmReconController.class);

	/** SmDmReconService */
	@Resource(name = "smDmReconService")
	private SmDmReconService smDmReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 우편발송 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smDmReconList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smDmReconList.do")
	public String selectSmDmReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smDmReconService.selectSmDmReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smDmReconService.selectSmDmReconListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smDmReconList";
	}

	/**
	 * 우편발송 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smDmReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmDmReconView.do")
	public String addSmDmReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smDmReconVO", new SmDmReconVO());
		return "sm/smDmReconRegister";
	}

	/**
	 * 우편발송 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmReconList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmDmRecon.do", method = RequestMethod.POST)
	public String addSmDmRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmDmReconVO smDmReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smDmReconVO", smDmReconVO);
			return "sm/smDmReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smDmReconVO.setRegId(loginVO.getUserId());
		smDmReconVO.setUpdId(loginVO.getUserId());

		smDmReconService.insertSmDmRecon(smDmReconVO);
		status.setComplete();
		return "forward:/sm/smDmReconList.do";
	}

	/**
	 * 우편발송 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smDmReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmDmReconView.do")
	public String updateSmDmReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmDmReconVO vo = new SmDmReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 smDmReconVO
		model.addAttribute(selectSmDmRecon(vo, searchVO));
		return "sm/smDmReconRegister";
	}

	/**
	 * 우편발송 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smDmReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmDmReconVO selectSmDmRecon(SmDmReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smDmReconService.selectSmDmRecon(vo);
	}

	/**
	 * 우편발송 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmDmRecon.do")
	public String updateSmDmRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmDmReconVO smDmReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smDmReconVO", smDmReconVO);
			return "sm/smDmReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smDmReconVO.setUpdId(loginVO.getUserId());

		smDmReconService.updateSmDmRecon(smDmReconVO);
		status.setComplete();
		return "forward:/sm/smDmReconList.do";
	}

	/**
	 * 우편발송 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmDmRecon.do")
	public String deleteSmDmRecon(SmDmReconVO smDmReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmDmRecon : " + smDmReconVO.getReconDt());
		smDmReconService.deleteSmDmRecon(smDmReconVO);
		status.setComplete();
		return "forward:/sm/smDmReconList.do";
	}

}
