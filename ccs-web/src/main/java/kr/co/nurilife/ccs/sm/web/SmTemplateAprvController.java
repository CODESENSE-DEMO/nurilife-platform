package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmTemplateAprvService;
import kr.co.nurilife.ccs.sm.service.SmTemplateAprvVO;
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
 * @Class Name : SmTemplateAprvController.java
 * @Description : 메시지템플릿 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     김성훈         최초생성
 * @ 2016.06.04     정수진         CSR-2016-0702 금감원 지적사항 반영
 * @ 2016.10.26     한승우         CSR-2016-0262 정렬순서 변경
 * @ 2022.12.13     정수진         CSR-2022-0886 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmTemplateAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateAprvController.class);

	/** SmTemplateAprvService */
	@Resource(name = "smTemplateAprvService")
	private SmTemplateAprvService smTemplateAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 메시지템플릿 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smTemplateAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smTemplateAprvList.do")
	public String selectSmTemplateAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smTemplateAprvService.selectSmTemplateAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smTemplateAprvService.selectSmTemplateAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smTemplateAprvList";
	}

	/**
	 * 메시지템플릿 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smTemplateAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmTemplateAprvView.do")
	public String addSmTemplateAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smTemplateAprvVO", new SmTemplateAprvVO());
		return "sm/smTemplateAprvRegister";
	}

	/**
	 * 메시지템플릿 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmTemplateAprv.do", method = RequestMethod.POST)
	public String addSmTemplateAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmTemplateAprvVO smTemplateAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smTemplateAprvVO", smTemplateAprvVO);
			return "sm/smTemplateAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smTemplateAprvVO.setRegId(loginVO.getUserId());
		smTemplateAprvVO.setUpdId(loginVO.getUserId());

		smTemplateAprvService.insertSmTemplateAprv(smTemplateAprvVO);
		status.setComplete();
		return "forward:/sm/smTemplateAprvList.do";
	}

	/**
	 * 메시지템플릿 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smTemplateAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmTemplateAprvView.do")
	public String updateSmTemplateAprvView(@RequestParam("sel_templateNo") String templateNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmTemplateAprvVO vo = new SmTemplateAprvVO();
		vo.setTemplateNo(templateNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 smTemplateAprvVO
		model.addAttribute(selectSmTemplateAprv(vo, searchVO));
		return "sm/smTemplateAprvRegister";
	}

	/**
	 * 메시지템플릿 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smTemplateAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmTemplateAprvVO selectSmTemplateAprv(SmTemplateAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smTemplateAprvService.selectSmTemplateAprv(vo);
	}

	/**
	 * 메시지템플릿 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmTemplateAprv.do")
	public String updateSmTemplateAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmTemplateAprvVO smTemplateAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smTemplateAprvVO", smTemplateAprvVO);
			return "sm/smTemplateAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smTemplateAprvVO.setUpdId(loginVO.getUserId());

		smTemplateAprvService.updateSmTemplateAprv(smTemplateAprvVO);
		status.setComplete();
		return "forward:/sm/smTemplateAprvList.do";
	}

	/**
	 * 메시지템플릿 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmTemplateAprv.do")
	public String deleteSmTemplateAprv(SmTemplateAprvVO smTemplateAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmTemplateAprv : " + smTemplateAprvVO.getTemplateNo());
		smTemplateAprvService.deleteSmTemplateAprv(smTemplateAprvVO);
		status.setComplete();
		return "forward:/sm/smTemplateAprvList.do";
	}

}
