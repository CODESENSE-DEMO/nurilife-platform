package kr.co.nurilife.cpt.py.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.py.service.PyOnlinePayDaySumService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayDaySumVO;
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
 * @Class Name : PyOnlinePayDaySumController.java
 * @Description : 온라인납입 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     임재현         최초생성
 * @ 2019.03.26     강민호         CSR-2019-0098 정렬순서 변경
 * @ 2021.01.23     임재현         CSR-2021-0818 컬럼 추가에 따른 수정
 * @ 2021.06.11     강민호         CSR-2021-0421 예외처리 보완
 * @ 2021.10.26     강민호         CSR-2021-0205 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PyOnlinePayDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyOnlinePayDaySumController.class);

	/** PyOnlinePayDaySumService */
	@Resource(name = "pyOnlinePayDaySumService")
	private PyOnlinePayDaySumService pyOnlinePayDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 온라인납입 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "py/pyOnlinePayDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyOnlinePayDaySum/list.do")
	public String retrievePyOnlinePayDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pyOnlinePayDaySumService.retrievePyOnlinePayDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pyOnlinePayDaySumService.retrievePyOnlinePayDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "py/pyOnlinePayDaySum/list";
	}

	/**
	 * 온라인납입 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyOnlinePayDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayDaySum/form.do")
	public String addPyOnlinePayDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pyOnlinePayDaySumVO", new PyOnlinePayDaySumVO());
		return "py/pyOnlinePayDaySum/form";
	}

	/**
	 * 온라인납입 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/py/pyOnlinePayDaySum/regist.do", method = RequestMethod.POST)
	public String addPyOnlinePayDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyOnlinePayDaySumVO pyOnlinePayDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyOnlinePayDaySumVO", pyOnlinePayDaySumVO);
			return "py/pyOnlinePayDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyOnlinePayDaySumVO.setRegId(loginVO.getUserId());
		pyOnlinePayDaySumVO.setUpdId(loginVO.getUserId());

		pyOnlinePayDaySumService.registPyOnlinePayDaySum(pyOnlinePayDaySumVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayDaySum/list.do";
	}

	/**
	 * 온라인납입 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "py/pyOnlinePayDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayDaySum/detail.do")
	public String updatePyOnlinePayDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_payMethodCd") String payMethodCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PyOnlinePayDaySumVO vo = new PyOnlinePayDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setPayMethodCd(payMethodCd);
		// 변수명은 CoC 에 따라 pyOnlinePayDaySumVO
		model.addAttribute(retrievePyOnlinePayDaySum(vo, searchVO));
		return "py/pyOnlinePayDaySum/form";
	}

	/**
	 * 온라인납입 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pyOnlinePayDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public PyOnlinePayDaySumVO retrievePyOnlinePayDaySum(PyOnlinePayDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pyOnlinePayDaySumService.retrievePyOnlinePayDaySum(vo);
	}

	/**
	 * 온라인납입 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayDaySum/modify.do")
	public String updatePyOnlinePayDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PyOnlinePayDaySumVO pyOnlinePayDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pyOnlinePayDaySumVO", pyOnlinePayDaySumVO);
			return "py/pyOnlinePayDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pyOnlinePayDaySumVO.setUpdId(loginVO.getUserId());

		pyOnlinePayDaySumService.modifyPyOnlinePayDaySum(pyOnlinePayDaySumVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayDaySum/list.do";
	}

	/**
	 * 온라인납입 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/py/pyOnlinePayDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/py/pyOnlinePayDaySum/remove.do")
	public String deletePyOnlinePayDaySum(PyOnlinePayDaySumVO pyOnlinePayDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PyOnlinePayDaySum : " + pyOnlinePayDaySumVO.getSumDt());
		pyOnlinePayDaySumService.removePyOnlinePayDaySum(pyOnlinePayDaySumVO);
		status.setComplete();
		return "forward:/py/pyOnlinePayDaySum/list.do";
	}

}
