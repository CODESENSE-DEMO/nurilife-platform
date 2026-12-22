package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmSmsDaySumService;
import kr.co.nurilife.ccs.sm.service.SmSmsDaySumVO;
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
 * @Class Name : SmSmsDaySumController.java
 * @Description : 문자발송 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     권혁진         최초생성
 * @ 2015.01.12     김성훈         CSR-2015-0788 화면 항목 변경
 * @ 2019.09.15     김성훈         CSR-2019-0533 운영 오류 수정
 * @ 2023.09.08     조은비         CSR-2023-0353 신규 상품 대응
 * @ 2024.03.09     오지은         CSR-2024-0311 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmSmsDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmSmsDaySumController.class);

	/** SmSmsDaySumService */
	@Resource(name = "smSmsDaySumService")
	private SmSmsDaySumService smSmsDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 문자발송 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smSmsDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smSmsDaySumList.do")
	public String selectSmSmsDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smSmsDaySumService.selectSmSmsDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smSmsDaySumService.selectSmSmsDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smSmsDaySumList";
	}

	/**
	 * 문자발송 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smSmsDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmSmsDaySumView.do")
	public String addSmSmsDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smSmsDaySumVO", new SmSmsDaySumVO());
		return "sm/smSmsDaySumRegister";
	}

	/**
	 * 문자발송 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmSmsDaySum.do", method = RequestMethod.POST)
	public String addSmSmsDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmSmsDaySumVO smSmsDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smSmsDaySumVO", smSmsDaySumVO);
			return "sm/smSmsDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smSmsDaySumVO.setRegId(loginVO.getUserId());
		smSmsDaySumVO.setUpdId(loginVO.getUserId());

		smSmsDaySumService.insertSmSmsDaySum(smSmsDaySumVO);
		status.setComplete();
		return "forward:/sm/smSmsDaySumList.do";
	}

	/**
	 * 문자발송 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smSmsDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmSmsDaySumView.do")
	public String updateSmSmsDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_msgTypeCd") String msgTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmSmsDaySumVO vo = new SmSmsDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setMsgTypeCd(msgTypeCd);
		// 변수명은 CoC 에 따라 smSmsDaySumVO
		model.addAttribute(selectSmSmsDaySum(vo, searchVO));
		return "sm/smSmsDaySumRegister";
	}

	/**
	 * 문자발송 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smSmsDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmSmsDaySumVO selectSmSmsDaySum(SmSmsDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smSmsDaySumService.selectSmSmsDaySum(vo);
	}

	/**
	 * 문자발송 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmSmsDaySum.do")
	public String updateSmSmsDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmSmsDaySumVO smSmsDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smSmsDaySumVO", smSmsDaySumVO);
			return "sm/smSmsDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smSmsDaySumVO.setUpdId(loginVO.getUserId());

		smSmsDaySumService.updateSmSmsDaySum(smSmsDaySumVO);
		status.setComplete();
		return "forward:/sm/smSmsDaySumList.do";
	}

	/**
	 * 문자발송 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smSmsDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmSmsDaySum.do")
	public String deleteSmSmsDaySum(SmSmsDaySumVO smSmsDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmSmsDaySum : " + smSmsDaySumVO.getSumDt());
		smSmsDaySumService.deleteSmSmsDaySum(smSmsDaySumVO);
		status.setComplete();
		return "forward:/sm/smSmsDaySumList.do";
	}

}
