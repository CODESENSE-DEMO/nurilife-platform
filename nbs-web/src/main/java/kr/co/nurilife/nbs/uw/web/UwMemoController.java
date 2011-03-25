package kr.co.nurilife.nbs.uw.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.uw.service.UwMemoService;
import kr.co.nurilife.nbs.uw.service.UwMemoVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : UwMemoController.java
 * @Description : 심사메모 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.16     오지은         최초생성
 * @ 2017.08.24     최동욱         CSR-2017-0034 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class UwMemoController {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwMemoController.class);

	/** UwMemoService */
	@Resource(name = "uwMemoService")
	private UwMemoService uwMemoService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 심사메모 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "uw/uwMemoList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/uwMemoList.do")
	public String selectUwMemoList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = uwMemoService.selectUwMemoList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = uwMemoService.selectUwMemoListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "uw/uwMemoList";
	}

	/**
	 * 심사메모 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwMemoRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwMemoView.do", method = RequestMethod.GET)
	public String addUwMemoView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("uwMemoVO", new UwMemoVO());
		return "uw/uwMemoRegister";
	}

	/**
	 * 심사메모을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwMemoList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwMemo.do", method = RequestMethod.POST)
	public String addUwMemo(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwMemoVO uwMemoVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwMemoVO", uwMemoVO);
			return "uw/uwMemoRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwMemoVO.setRegId(loginVO.getUserId());
		uwMemoVO.setUpdId(loginVO.getUserId());

		uwMemoService.insertUwMemo(uwMemoVO);
		status.setComplete();
		return "forward:/uw/uwMemoList.do";
	}

	/**
	 * 심사메모 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwMemoRegister"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwMemoView.do")
	public String updateUwMemoView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_memoSeq") String memoSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		UwMemoVO vo = new UwMemoVO();
		vo.setContNo(contNo);
		vo.setMemoSeq(memoSeq);
		// 변수명은 CoC 에 따라 uwMemoVO
		model.addAttribute(selectUwMemo(vo, searchVO));
		return "uw/uwMemoRegister";
	}

	/**
	 * 심사메모을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwMemoVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("uwMemoVO") - 조회한 정보
	 * @exception Exception
	 */
	public UwMemoVO selectUwMemo(UwMemoVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return uwMemoService.selectUwMemo(vo);
	}

	/**
	 * 심사메모을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwMemoList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwMemo.do")
	public String updateUwMemo(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwMemoVO uwMemoVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwMemoVO", uwMemoVO);
			return "uw/uwMemoRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwMemoVO.setUpdId(loginVO.getUserId());

		uwMemoService.updateUwMemo(uwMemoVO);
		status.setComplete();
		return "forward:/uw/uwMemoList.do";
	}

	/**
	 * 심사메모을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwMemoList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/deleteUwMemo.do")
	public String deleteUwMemo(UwMemoVO uwMemoVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete UwMemo : " + uwMemoVO.getContNo());
		uwMemoService.deleteUwMemo(uwMemoVO);
		status.setComplete();
		return "forward:/uw/uwMemoList.do";
	}

}
