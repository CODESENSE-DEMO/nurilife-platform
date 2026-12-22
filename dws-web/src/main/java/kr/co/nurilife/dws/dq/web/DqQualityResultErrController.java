package kr.co.nurilife.dws.dq.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dq.service.DqQualityResultErrService;
import kr.co.nurilife.dws.dq.service.DqQualityResultErrVO;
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
 * @Class Name : DqQualityResultErrController.java
 * @Description : 품질점검결과 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     한승우         최초생성
 * @ 2019.05.07     서준호         CSR-2019-0271 차세대 전환 대응
 * @ 2021.04.05     황보람         CSR-2021-0720 검색조건 기본값 변경
 * @ 2022.01.09     서준호         CSR-2022-0570 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DqQualityResultErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultErrController.class);

	/** DqQualityResultErrService */
	@Resource(name = "dqQualityResultErrService")
	private DqQualityResultErrService dqQualityResultErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 품질점검결과 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dq/dqQualityResultErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityResultErr/list.do")
	public String retrieveDqQualityResultErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dqQualityResultErrService.retrieveDqQualityResultErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dqQualityResultErrService.retrieveDqQualityResultErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dq/dqQualityResultErr/list";
	}

	/**
	 * 품질점검결과 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityResultErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultErr/form.do")
	public String addDqQualityResultErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dqQualityResultErrVO", new DqQualityResultErrVO());
		return "dq/dqQualityResultErr/form";
	}

	/**
	 * 품질점검결과 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dq/dqQualityResultErr/regist.do", method = RequestMethod.POST)
	public String addDqQualityResultErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityResultErrVO dqQualityResultErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityResultErrVO", dqQualityResultErrVO);
			return "dq/dqQualityResultErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityResultErrVO.setRegId(loginVO.getUserId());
		dqQualityResultErrVO.setUpdId(loginVO.getUserId());

		dqQualityResultErrService.registDqQualityResultErr(dqQualityResultErrVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultErr/list.do";
	}

	/**
	 * 품질점검결과 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dq/dqQualityResultErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultErr/detail.do")
	public String updateDqQualityResultErrView(@RequestParam("sel_dqResultNo") String dqResultNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DqQualityResultErrVO vo = new DqQualityResultErrVO();
		vo.setDqResultNo(dqResultNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 dqQualityResultErrVO
		model.addAttribute(retrieveDqQualityResultErr(vo, searchVO));
		return "dq/dqQualityResultErr/form";
	}

	/**
	 * 품질점검결과 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dqQualityResultErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public DqQualityResultErrVO retrieveDqQualityResultErr(DqQualityResultErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dqQualityResultErrService.retrieveDqQualityResultErr(vo);
	}

	/**
	 * 품질점검결과 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultErr/modify.do")
	public String updateDqQualityResultErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DqQualityResultErrVO dqQualityResultErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dqQualityResultErrVO", dqQualityResultErrVO);
			return "dq/dqQualityResultErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dqQualityResultErrVO.setUpdId(loginVO.getUserId());

		dqQualityResultErrService.modifyDqQualityResultErr(dqQualityResultErrVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultErr/list.do";
	}

	/**
	 * 품질점검결과 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dq/dqQualityResultErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dq/dqQualityResultErr/remove.do")
	public String deleteDqQualityResultErr(DqQualityResultErrVO dqQualityResultErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DqQualityResultErr : " + dqQualityResultErrVO.getDqResultNo());
		dqQualityResultErrService.removeDqQualityResultErr(dqQualityResultErrVO);
		status.setComplete();
		return "forward:/dq/dqQualityResultErr/list.do";
	}

}
