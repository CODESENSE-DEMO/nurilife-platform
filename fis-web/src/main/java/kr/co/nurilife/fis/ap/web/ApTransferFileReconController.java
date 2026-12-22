package kr.co.nurilife.fis.ap.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ap.service.ApTransferFileReconService;
import kr.co.nurilife.fis.ap.service.ApTransferFileReconVO;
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
 * @Class Name : ApTransferFileReconController.java
 * @Description : 이체파일 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     권혁진         최초생성
 * @ 2019.08.19     김성훈         CSR-2019-0387 예외처리 보완
 * @ 2021.05.22     김성훈         CSR-2021-0841 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ApTransferFileReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApTransferFileReconController.class);

	/** ApTransferFileReconService */
	@Resource(name = "apTransferFileReconService")
	private ApTransferFileReconService apTransferFileReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이체파일 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ap/apTransferFileReconList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/apTransferFileReconList.do")
	public String selectApTransferFileReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = apTransferFileReconService.selectApTransferFileReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = apTransferFileReconService.selectApTransferFileReconListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ap/apTransferFileReconList";
	}

	/**
	 * 이체파일 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apTransferFileReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/addApTransferFileReconView.do")
	public String addApTransferFileReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("apTransferFileReconVO", new ApTransferFileReconVO());
		return "ap/apTransferFileReconRegister";
	}

	/**
	 * 이체파일 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileReconList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ap/addApTransferFileRecon.do", method = RequestMethod.POST)
	public String addApTransferFileRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApTransferFileReconVO apTransferFileReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apTransferFileReconVO", apTransferFileReconVO);
			return "ap/apTransferFileReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apTransferFileReconVO.setRegId(loginVO.getUserId());
		apTransferFileReconVO.setUpdId(loginVO.getUserId());

		apTransferFileReconService.insertApTransferFileRecon(apTransferFileReconVO);
		status.setComplete();
		return "forward:/ap/apTransferFileReconList.do";
	}

	/**
	 * 이체파일 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ap/apTransferFileReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApTransferFileReconView.do")
	public String updateApTransferFileReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ApTransferFileReconVO vo = new ApTransferFileReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 apTransferFileReconVO
		model.addAttribute(selectApTransferFileRecon(vo, searchVO));
		return "ap/apTransferFileReconRegister";
	}

	/**
	 * 이체파일 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("apTransferFileReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public ApTransferFileReconVO selectApTransferFileRecon(ApTransferFileReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return apTransferFileReconService.selectApTransferFileRecon(vo);
	}

	/**
	 * 이체파일 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/updateApTransferFileRecon.do")
	public String updateApTransferFileRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ApTransferFileReconVO apTransferFileReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("apTransferFileReconVO", apTransferFileReconVO);
			return "ap/apTransferFileReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		apTransferFileReconVO.setUpdId(loginVO.getUserId());

		apTransferFileReconService.updateApTransferFileRecon(apTransferFileReconVO);
		status.setComplete();
		return "forward:/ap/apTransferFileReconList.do";
	}

	/**
	 * 이체파일 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ap/apTransferFileReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ap/deleteApTransferFileRecon.do")
	public String deleteApTransferFileRecon(ApTransferFileReconVO apTransferFileReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ApTransferFileRecon : " + apTransferFileReconVO.getReconDt());
		apTransferFileReconService.deleteApTransferFileRecon(apTransferFileReconVO);
		status.setComplete();
		return "forward:/ap/apTransferFileReconList.do";
	}

}
