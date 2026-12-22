package kr.co.nurilife.fis.ap.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApPayReqHistService;
import kr.co.nurilife.fis.ap.service.ApPayReqHistVO;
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
 * @Class Name : ApPayReqHistController.java
 * @Description : 지급요청 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     최동욱         최초생성
 * @ 2013.01.26     한승우         CSR-2013-0354 예외처리 보완
 * @ 2019.08.15     장혜린         CSR-2019-0192 조회조건 추가
 * @ 2020.01.24     윤태식         CSR-2020-0174 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApPayReqHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApPayReqHistController.class);

	/** ApPayReqHistService */
	@Resource(name = "apPayReqHistService")
	private ApPayReqHistService apPayReqHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 지급요청 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ap/apPayReqHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/apPayReqHistList.do")
	public String selectApPayReqHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = apPayReqHistService.selectApPayReqHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = apPayReqHistService.selectApPayReqHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ap/apPayReqHistList";
	}

	/**
	 * 지급요청 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apPayReqHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/addApPayReqHistView.do")
	public String addApPayReqHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("apPayReqHistVO", new ApPayReqHistVO());
		return "ap/apPayReqHistRegister";
	}

	/**
	 * 지급요청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apPayReqHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/addApPayReqHist.do", method = RequestMethod.POST)
	public String addApPayReqHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApPayReqHistVO apPayReqHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apPayReqHistVO", apPayReqHistVO);
			return "ap/apPayReqHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apPayReqHistVO.setRegId(loginVO.getUserId());
		apPayReqHistVO.setUpdId(loginVO.getUserId());

		apPayReqHistService.insertApPayReqHist(apPayReqHistVO);
		status.setComplete();
		return "forward:/ap/apPayReqHistList.do";
	}

	/**
	 * 지급요청 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apPayReqHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApPayReqHistView.do")
	public String updateApPayReqHistView(@RequestParam("sel_payReqNo") String payReqNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ApPayReqHistVO vo = new ApPayReqHistVO();
		vo.setPayReqNo(payReqNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 apPayReqHistVO
		model.addAttribute(selectApPayReqHist(vo, searchVO));
		return "ap/apPayReqHistRegister";
	}

	/**
	 * 지급요청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("apPayReqHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public ApPayReqHistVO selectApPayReqHist(ApPayReqHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return apPayReqHistService.selectApPayReqHist(vo);
	}

	/**
	 * 지급요청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apPayReqHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApPayReqHist.do")
	public String updateApPayReqHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApPayReqHistVO apPayReqHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apPayReqHistVO", apPayReqHistVO);
			return "ap/apPayReqHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apPayReqHistVO.setUpdId(loginVO.getUserId());

		apPayReqHistService.updateApPayReqHist(apPayReqHistVO);
		status.setComplete();
		return "forward:/ap/apPayReqHistList.do";
	}

	/**
	 * 지급요청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apPayReqHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/deleteApPayReqHist.do")
	public String deleteApPayReqHist(ApPayReqHistVO apPayReqHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ApPayReqHist : " + apPayReqHistVO.getPayReqNo());
		apPayReqHistService.deleteApPayReqHist(apPayReqHistVO);
		status.setComplete();
		return "forward:/ap/apPayReqHistList.do";
	}

}
