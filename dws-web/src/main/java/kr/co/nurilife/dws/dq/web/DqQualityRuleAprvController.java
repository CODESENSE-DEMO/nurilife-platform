package kr.co.nurilife.dws.dq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityRuleAprvService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleAprvVO;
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
 * @Class Name : DqQualityRuleAprvController.java
 * @Description : 품질규칙 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     한승우         최초생성
 * @ 2022.08.03     최동욱         CSR-2022-0131 권한 체크 추가
 * @ 2023.11.12     서준호         CSR-2023-0101 신규 상품 대응
 * @ 2024.02.21     오지은         CSR-2024-0558 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityRuleAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityRuleAprvController.class);

	/** DqQualityRuleAprvService */
	@Resource(name = "dqQualityRuleAprvService")
	private DqQualityRuleAprvService dqQualityRuleAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 품질규칙 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dq/dqQualityRuleAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityRuleAprv/list.do")
	public String retrieveDqQualityRuleAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dqQualityRuleAprvService.retrieveDqQualityRuleAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dqQualityRuleAprvService.retrieveDqQualityRuleAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dq/dqQualityRuleAprv/list";
	}

	/**
	 * 품질규칙 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityRuleAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleAprv/form.do")
	public String addDqQualityRuleAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dqQualityRuleAprvVO", new DqQualityRuleAprvVO());
		return "dq/dqQualityRuleAprv/form";
	}

	/**
	 * 품질규칙 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityRuleAprv/regist.do", method = RequestMethod.POST)
	public String addDqQualityRuleAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityRuleAprvVO dqQualityRuleAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityRuleAprvVO", dqQualityRuleAprvVO);
			return "dq/dqQualityRuleAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityRuleAprvVO.setRegId(loginVO.getUserId());
		dqQualityRuleAprvVO.setUpdId(loginVO.getUserId());

		dqQualityRuleAprvService.registDqQualityRuleAprv(dqQualityRuleAprvVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleAprv/list.do";
	}

	/**
	 * 품질규칙 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityRuleAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleAprv/detail.do")
	public String updateDqQualityRuleAprvView(@RequestParam("sel_dqRuleNo") String dqRuleNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DqQualityRuleAprvVO vo = new DqQualityRuleAprvVO();
		vo.setDqRuleNo(dqRuleNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 dqQualityRuleAprvVO
		model.addAttribute(retrieveDqQualityRuleAprv(vo, searchVO));
		return "dq/dqQualityRuleAprv/form";
	}

	/**
	 * 품질규칙 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dqQualityRuleAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public DqQualityRuleAprvVO retrieveDqQualityRuleAprv(DqQualityRuleAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dqQualityRuleAprvService.retrieveDqQualityRuleAprv(vo);
	}

	/**
	 * 품질규칙 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleAprv/modify.do")
	public String updateDqQualityRuleAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityRuleAprvVO dqQualityRuleAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityRuleAprvVO", dqQualityRuleAprvVO);
			return "dq/dqQualityRuleAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityRuleAprvVO.setUpdId(loginVO.getUserId());

		dqQualityRuleAprvService.modifyDqQualityRuleAprv(dqQualityRuleAprvVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleAprv/list.do";
	}

	/**
	 * 품질규칙 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityRuleAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityRuleAprv/remove.do")
	public String deleteDqQualityRuleAprv(DqQualityRuleAprvVO dqQualityRuleAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DqQualityRuleAprv : " + dqQualityRuleAprvVO.getDqRuleNo());
		dqQualityRuleAprvService.removeDqQualityRuleAprv(dqQualityRuleAprvVO);
		status.setComplete();
		return "forward:/dq/dqQualityRuleAprv/list.do";
	}

}
