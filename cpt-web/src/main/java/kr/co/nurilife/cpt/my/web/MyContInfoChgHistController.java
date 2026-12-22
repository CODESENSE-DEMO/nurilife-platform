package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyContInfoChgHistService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgHistVO;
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
 * @Class Name : MyContInfoChgHistController.java
 * @Description : 계약정보변경 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     강민호         최초생성
 * @ 2019.02.12     한승우         CSR-2019-0545 차세대 전환 대응
 * @ 2020.12.28     박지영         CSR-2020-0371 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyContInfoChgHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgHistController.class);

	/** MyContInfoChgHistService */
	@Resource(name = "myContInfoChgHistService")
	private MyContInfoChgHistService myContInfoChgHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 계약정보변경 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/myContInfoChgHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myContInfoChgHist/list.do")
	public String retrieveMyContInfoChgHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = myContInfoChgHistService.retrieveMyContInfoChgHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = myContInfoChgHistService.retrieveMyContInfoChgHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/myContInfoChgHist/list";
	}

	/**
	 * 계약정보변경 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myContInfoChgHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgHist/form.do")
	public String addMyContInfoChgHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("myContInfoChgHistVO", new MyContInfoChgHistVO());
		return "my/myContInfoChgHist/form";
	}

	/**
	 * 계약정보변경 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myContInfoChgHist/regist.do", method = RequestMethod.POST)
	public String addMyContInfoChgHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyContInfoChgHistVO myContInfoChgHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myContInfoChgHistVO", myContInfoChgHistVO);
			return "my/myContInfoChgHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myContInfoChgHistVO.setRegId(loginVO.getUserId());
		myContInfoChgHistVO.setUpdId(loginVO.getUserId());

		myContInfoChgHistService.registMyContInfoChgHist(myContInfoChgHistVO);
		status.setComplete();
		return "forward:/my/myContInfoChgHist/list.do";
	}

	/**
	 * 계약정보변경 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myContInfoChgHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgHist/detail.do")
	public String updateMyContInfoChgHistView(@RequestParam("sel_chgReqNo") String chgReqNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MyContInfoChgHistVO vo = new MyContInfoChgHistVO();
		vo.setChgReqNo(chgReqNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 myContInfoChgHistVO
		model.addAttribute(retrieveMyContInfoChgHist(vo, searchVO));
		return "my/myContInfoChgHist/form";
	}

	/**
	 * 계약정보변경 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("myContInfoChgHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public MyContInfoChgHistVO retrieveMyContInfoChgHist(MyContInfoChgHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return myContInfoChgHistService.retrieveMyContInfoChgHist(vo);
	}

	/**
	 * 계약정보변경 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgHist/modify.do")
	public String updateMyContInfoChgHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyContInfoChgHistVO myContInfoChgHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myContInfoChgHistVO", myContInfoChgHistVO);
			return "my/myContInfoChgHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myContInfoChgHistVO.setUpdId(loginVO.getUserId());

		myContInfoChgHistService.modifyMyContInfoChgHist(myContInfoChgHistVO);
		status.setComplete();
		return "forward:/my/myContInfoChgHist/list.do";
	}

	/**
	 * 계약정보변경 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myContInfoChgHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myContInfoChgHist/remove.do")
	public String deleteMyContInfoChgHist(MyContInfoChgHistVO myContInfoChgHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MyContInfoChgHist : " + myContInfoChgHistVO.getChgReqNo());
		myContInfoChgHistService.removeMyContInfoChgHist(myContInfoChgHistVO);
		status.setComplete();
		return "forward:/my/myContInfoChgHist/list.do";
	}

}
