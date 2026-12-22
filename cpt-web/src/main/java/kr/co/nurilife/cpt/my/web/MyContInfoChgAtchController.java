package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyContInfoChgAtchService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgAtchVO;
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
 * @Class Name : MyContInfoChgAtchController.java
 * @Description : 계약정보변경 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     장혜린         최초생성
 * @ 2023.02.16     권혁진         CSR-2023-0515 불필요 로그 정리
 * @ 2024.08.06     강민호         CSR-2024-0520 권한 체크 추가
 * @ 2024.09.23     오지은         CSR-2024-0185 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyContInfoChgAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgAtchController.class);

	/** MyContInfoChgAtchService */
	@Resource(name = "myContInfoChgAtchService")
	private MyContInfoChgAtchService myContInfoChgAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약정보변경 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/myContInfoChgAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myContInfoChgAtch/list.do")
	public String retrieveMyContInfoChgAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = myContInfoChgAtchService.retrieveMyContInfoChgAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = myContInfoChgAtchService.retrieveMyContInfoChgAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/myContInfoChgAtch/list";
	}

	/**
	 * 계약정보변경 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myContInfoChgAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgAtch/form.do")
	public String addMyContInfoChgAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("myContInfoChgAtchVO", new MyContInfoChgAtchVO());
		return "my/myContInfoChgAtch/form";
	}

	/**
	 * 계약정보변경 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myContInfoChgAtch/regist.do", method = RequestMethod.POST)
	public String addMyContInfoChgAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyContInfoChgAtchVO myContInfoChgAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myContInfoChgAtchVO", myContInfoChgAtchVO);
			return "my/myContInfoChgAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myContInfoChgAtchVO.setRegId(loginVO.getUserId());
		myContInfoChgAtchVO.setUpdId(loginVO.getUserId());

		myContInfoChgAtchService.registMyContInfoChgAtch(myContInfoChgAtchVO);
		status.setComplete();
		return "forward:/my/myContInfoChgAtch/list.do";
	}

	/**
	 * 계약정보변경 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myContInfoChgAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgAtch/detail.do")
	public String updateMyContInfoChgAtchView(@RequestParam("sel_chgReqNo") String chgReqNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MyContInfoChgAtchVO vo = new MyContInfoChgAtchVO();
		vo.setChgReqNo(chgReqNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 myContInfoChgAtchVO
		model.addAttribute(retrieveMyContInfoChgAtch(vo, searchVO));
		return "my/myContInfoChgAtch/form";
	}

	/**
	 * 계약정보변경 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("myContInfoChgAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public MyContInfoChgAtchVO retrieveMyContInfoChgAtch(MyContInfoChgAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return myContInfoChgAtchService.retrieveMyContInfoChgAtch(vo);
	}

	/**
	 * 계약정보변경 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgAtch/modify.do")
	public String updateMyContInfoChgAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyContInfoChgAtchVO myContInfoChgAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myContInfoChgAtchVO", myContInfoChgAtchVO);
			return "my/myContInfoChgAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myContInfoChgAtchVO.setUpdId(loginVO.getUserId());

		myContInfoChgAtchService.modifyMyContInfoChgAtch(myContInfoChgAtchVO);
		status.setComplete();
		return "forward:/my/myContInfoChgAtch/list.do";
	}

	/**
	 * 계약정보변경 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgAtch/remove.do")
	public String deleteMyContInfoChgAtch(MyContInfoChgAtchVO myContInfoChgAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MyContInfoChgAtch : " + myContInfoChgAtchVO.getChgReqNo());
		myContInfoChgAtchService.removeMyContInfoChgAtch(myContInfoChgAtchVO);
		status.setComplete();
		return "forward:/my/myContInfoChgAtch/list.do";
	}

}
