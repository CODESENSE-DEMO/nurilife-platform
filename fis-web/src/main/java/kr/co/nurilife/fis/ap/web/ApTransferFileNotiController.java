package kr.co.nurilife.fis.ap.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApTransferFileNotiService;
import kr.co.nurilife.fis.ap.service.ApTransferFileNotiVO;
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
 * @Class Name : ApTransferFileNotiController.java
 * @Description : 이체파일 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     조은비         최초생성
 * @ 2018.03.02     서준호         CSR-2018-0642 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApTransferFileNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApTransferFileNotiController.class);

	/** ApTransferFileNotiService */
	@Resource(name = "apTransferFileNotiService")
	private ApTransferFileNotiService apTransferFileNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이체파일 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ap/apTransferFileNotiList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/apTransferFileNotiList.do")
	public String selectApTransferFileNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = apTransferFileNotiService.selectApTransferFileNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = apTransferFileNotiService.selectApTransferFileNotiListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ap/apTransferFileNotiList";
	}

	/**
	 * 이체파일 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apTransferFileNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/addApTransferFileNotiView.do")
	public String addApTransferFileNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("apTransferFileNotiVO", new ApTransferFileNotiVO());
		return "ap/apTransferFileNotiRegister";
	}

	/**
	 * 이체파일 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/addApTransferFileNoti.do", method = RequestMethod.POST)
	public String addApTransferFileNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApTransferFileNotiVO apTransferFileNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apTransferFileNotiVO", apTransferFileNotiVO);
			return "ap/apTransferFileNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apTransferFileNotiVO.setRegId(loginVO.getUserId());
		apTransferFileNotiVO.setUpdId(loginVO.getUserId());

		apTransferFileNotiService.insertApTransferFileNoti(apTransferFileNotiVO);
		status.setComplete();
		return "forward:/ap/apTransferFileNotiList.do";
	}

	/**
	 * 이체파일 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apTransferFileNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApTransferFileNotiView.do")
	public String updateApTransferFileNotiView(@RequestParam("sel_transferNo") String transferNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ApTransferFileNotiVO vo = new ApTransferFileNotiVO();
		vo.setTransferNo(transferNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 apTransferFileNotiVO
		model.addAttribute(selectApTransferFileNoti(vo, searchVO));
		return "ap/apTransferFileNotiRegister";
	}

	/**
	 * 이체파일 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("apTransferFileNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public ApTransferFileNotiVO selectApTransferFileNoti(ApTransferFileNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return apTransferFileNotiService.selectApTransferFileNoti(vo);
	}

	/**
	 * 이체파일 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApTransferFileNoti.do")
	public String updateApTransferFileNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApTransferFileNotiVO apTransferFileNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apTransferFileNotiVO", apTransferFileNotiVO);
			return "ap/apTransferFileNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apTransferFileNotiVO.setUpdId(loginVO.getUserId());

		apTransferFileNotiService.updateApTransferFileNoti(apTransferFileNotiVO);
		status.setComplete();
		return "forward:/ap/apTransferFileNotiList.do";
	}

	/**
	 * 이체파일 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/deleteApTransferFileNoti.do")
	public String deleteApTransferFileNoti(ApTransferFileNotiVO apTransferFileNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ApTransferFileNoti : " + apTransferFileNotiVO.getTransferNo());
		apTransferFileNotiService.deleteApTransferFileNoti(apTransferFileNotiVO);
		status.setComplete();
		return "forward:/ap/apTransferFileNotiList.do";
	}

}
