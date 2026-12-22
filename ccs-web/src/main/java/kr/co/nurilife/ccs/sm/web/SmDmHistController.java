package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmDmHistService;
import kr.co.nurilife.ccs.sm.service.SmDmHistVO;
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
 * @Class Name : SmDmHistController.java
 * @Description : 우편발송 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     윤태식         최초생성
 * @ 2014.12.06     권혁진         CSR-2014-0829 성능 개선(인덱스 힌트 추가)
 * @ 2017.05.09     강민호         CSR-2017-0199 컬럼 추가에 따른 수정
 * @ 2018.03.28     정수진         CSR-2018-0644 조회조건 추가
 * @ 2024.10.02     서준호         CSR-2024-0478 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmDmHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmHistController.class);

	/** SmDmHistService */
	@Resource(name = "smDmHistService")
	private SmDmHistService smDmHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 우편발송 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smDmHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smDmHistList.do")
	public String selectSmDmHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smDmHistService.selectSmDmHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smDmHistService.selectSmDmHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smDmHistList";
	}

	/**
	 * 우편발송 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smDmHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmDmHistView.do")
	public String addSmDmHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smDmHistVO", new SmDmHistVO());
		return "sm/smDmHistRegister";
	}

	/**
	 * 우편발송 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmDmHist.do", method = RequestMethod.POST)
	public String addSmDmHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmDmHistVO smDmHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smDmHistVO", smDmHistVO);
			return "sm/smDmHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smDmHistVO.setRegId(loginVO.getUserId());
		smDmHistVO.setUpdId(loginVO.getUserId());

		smDmHistService.insertSmDmHist(smDmHistVO);
		status.setComplete();
		return "forward:/sm/smDmHistList.do";
	}

	/**
	 * 우편발송 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smDmHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmDmHistView.do")
	public String updateSmDmHistView(@RequestParam("sel_dmNo") String dmNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmDmHistVO vo = new SmDmHistVO();
		vo.setDmNo(dmNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 smDmHistVO
		model.addAttribute(selectSmDmHist(vo, searchVO));
		return "sm/smDmHistRegister";
	}

	/**
	 * 우편발송 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smDmHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmDmHistVO selectSmDmHist(SmDmHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smDmHistService.selectSmDmHist(vo);
	}

	/**
	 * 우편발송 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmDmHist.do")
	public String updateSmDmHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmDmHistVO smDmHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smDmHistVO", smDmHistVO);
			return "sm/smDmHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smDmHistVO.setUpdId(loginVO.getUserId());

		smDmHistService.updateSmDmHist(smDmHistVO);
		status.setComplete();
		return "forward:/sm/smDmHistList.do";
	}

	/**
	 * 우편발송 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmDmHist.do")
	public String deleteSmDmHist(SmDmHistVO smDmHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmDmHist : " + smDmHistVO.getDmNo());
		smDmHistService.deleteSmDmHist(smDmHistVO);
		status.setComplete();
		return "forward:/sm/smDmHistList.do";
	}

}
