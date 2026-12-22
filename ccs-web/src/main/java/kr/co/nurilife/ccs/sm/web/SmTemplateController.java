package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmTemplateService;
import kr.co.nurilife.ccs.sm.service.SmTemplateVO;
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
 * @Class Name : SmTemplateController.java
 * @Description : 메시지템플릿 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     조은비         최초생성
 * @ 2018.09.02     서준호         CSR-2018-0790 예외처리 보완
 * @ 2019.09.19     한승우         CSR-2019-0340 차세대 전환 대응
 * @ 2020.11.28     조은비         CSR-2020-0323 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmTemplateController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateController.class);

	/** SmTemplateService */
	@Resource(name = "smTemplateService")
	private SmTemplateService smTemplateService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 메시지템플릿 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smTemplateList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smTemplateList.do")
	public String selectSmTemplateList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smTemplateService.selectSmTemplateList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smTemplateService.selectSmTemplateListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smTemplateList";
	}

	/**
	 * 메시지템플릿 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smTemplateRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmTemplateView.do")
	public String addSmTemplateView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smTemplateVO", new SmTemplateVO());
		return "sm/smTemplateRegister";
	}

	/**
	 * 메시지템플릿을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmTemplate.do", method = RequestMethod.POST)
	public String addSmTemplate(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmTemplateVO smTemplateVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smTemplateVO", smTemplateVO);
			return "sm/smTemplateRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smTemplateVO.setRegId(loginVO.getUserId());
		smTemplateVO.setUpdId(loginVO.getUserId());

		smTemplateService.insertSmTemplate(smTemplateVO);
		status.setComplete();
		return "forward:/sm/smTemplateList.do";
	}

	/**
	 * 메시지템플릿 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smTemplateRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmTemplateView.do")
	public String updateSmTemplateView(@RequestParam("sel_templateNo") String templateNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmTemplateVO vo = new SmTemplateVO();
		vo.setTemplateNo(templateNo);
		// 변수명은 CoC 에 따라 smTemplateVO
		model.addAttribute(selectSmTemplate(vo, searchVO));
		return "sm/smTemplateRegister";
	}

	/**
	 * 메시지템플릿을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smTemplateVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmTemplateVO selectSmTemplate(SmTemplateVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smTemplateService.selectSmTemplate(vo);
	}

	/**
	 * 메시지템플릿을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmTemplate.do")
	public String updateSmTemplate(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmTemplateVO smTemplateVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smTemplateVO", smTemplateVO);
			return "sm/smTemplateRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smTemplateVO.setUpdId(loginVO.getUserId());

		smTemplateService.updateSmTemplate(smTemplateVO);
		status.setComplete();
		return "forward:/sm/smTemplateList.do";
	}

	/**
	 * 메시지템플릿을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smTemplateList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmTemplate.do")
	public String deleteSmTemplate(SmTemplateVO smTemplateVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmTemplate : " + smTemplateVO.getTemplateNo());
		smTemplateService.deleteSmTemplate(smTemplateVO);
		status.setComplete();
		return "forward:/sm/smTemplateList.do";
	}

}
