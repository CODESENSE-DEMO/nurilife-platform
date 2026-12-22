package kr.co.nurilife.dws.dq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityResultNotiService;
import kr.co.nurilife.dws.dq.service.DqQualityResultNotiVO;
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
 * @Class Name : DqQualityResultNotiController.java
 * @Description : 품질점검결과 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     강민호         최초생성
 * @ 2018.10.15     김성훈         CSR-2018-0628 금감원 지적사항 반영
 * @ 2024.11.11     정수진         CSR-2024-0474 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityResultNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultNotiController.class);

	/** DqQualityResultNotiService */
	@Resource(name = "dqQualityResultNotiService")
	private DqQualityResultNotiService dqQualityResultNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 품질점검결과 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dq/dqQualityResultNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityResultNoti/list.do")
	public String retrieveDqQualityResultNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dqQualityResultNotiService.retrieveDqQualityResultNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dqQualityResultNotiService.retrieveDqQualityResultNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dq/dqQualityResultNoti/list";
	}

	/**
	 * 품질점검결과 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityResultNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultNoti/form.do")
	public String addDqQualityResultNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dqQualityResultNotiVO", new DqQualityResultNotiVO());
		return "dq/dqQualityResultNoti/form";
	}

	/**
	 * 품질점검결과 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityResultNoti/regist.do", method = RequestMethod.POST)
	public String addDqQualityResultNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityResultNotiVO dqQualityResultNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityResultNotiVO", dqQualityResultNotiVO);
			return "dq/dqQualityResultNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityResultNotiVO.setRegId(loginVO.getUserId());
		dqQualityResultNotiVO.setUpdId(loginVO.getUserId());

		dqQualityResultNotiService.registDqQualityResultNoti(dqQualityResultNotiVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultNoti/list.do";
	}

	/**
	 * 품질점검결과 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityResultNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultNoti/detail.do")
	public String updateDqQualityResultNotiView(@RequestParam("sel_dqResultNo") String dqResultNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DqQualityResultNotiVO vo = new DqQualityResultNotiVO();
		vo.setDqResultNo(dqResultNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 dqQualityResultNotiVO
		model.addAttribute(retrieveDqQualityResultNoti(vo, searchVO));
		return "dq/dqQualityResultNoti/form";
	}

	/**
	 * 품질점검결과 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dqQualityResultNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public DqQualityResultNotiVO retrieveDqQualityResultNoti(DqQualityResultNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dqQualityResultNotiService.retrieveDqQualityResultNoti(vo);
	}

	/**
	 * 품질점검결과 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultNoti/modify.do")
	public String updateDqQualityResultNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityResultNotiVO dqQualityResultNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityResultNotiVO", dqQualityResultNotiVO);
			return "dq/dqQualityResultNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityResultNotiVO.setUpdId(loginVO.getUserId());

		dqQualityResultNotiService.modifyDqQualityResultNoti(dqQualityResultNotiVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultNoti/list.do";
	}

	/**
	 * 품질점검결과 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultNoti/remove.do")
	public String deleteDqQualityResultNoti(DqQualityResultNotiVO dqQualityResultNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DqQualityResultNoti : " + dqQualityResultNotiVO.getDqResultNo());
		dqQualityResultNotiService.removeDqQualityResultNoti(dqQualityResultNotiVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultNoti/list.do";
	}

}
