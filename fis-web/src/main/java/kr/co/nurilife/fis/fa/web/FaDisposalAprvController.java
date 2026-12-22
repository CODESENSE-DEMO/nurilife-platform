package kr.co.nurilife.fis.fa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaDisposalAprvService;
import kr.co.nurilife.fis.fa.service.FaDisposalAprvVO;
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
 * @Class Name : FaDisposalAprvController.java
 * @Description : 자산처분 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.25     이정민         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaDisposalAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalAprvController.class);

	/** FaDisposalAprvService */
	@Resource(name = "faDisposalAprvService")
	private FaDisposalAprvService faDisposalAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자산처분 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "fa/faDisposalAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/faDisposalAprvList.do")
	public String selectFaDisposalAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = faDisposalAprvService.selectFaDisposalAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = faDisposalAprvService.selectFaDisposalAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "fa/faDisposalAprvList";
	}

	/**
	 * 자산처분 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faDisposalAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/addFaDisposalAprvView.do")
	public String addFaDisposalAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("faDisposalAprvVO", new FaDisposalAprvVO());
		return "fa/faDisposalAprvRegister";
	}

	/**
	 * 자산처분 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/addFaDisposalAprv.do", method = RequestMethod.POST)
	public String addFaDisposalAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaDisposalAprvVO faDisposalAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faDisposalAprvVO", faDisposalAprvVO);
			return "fa/faDisposalAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faDisposalAprvVO.setRegId(loginVO.getUserId());
		faDisposalAprvVO.setUpdId(loginVO.getUserId());

		faDisposalAprvService.insertFaDisposalAprv(faDisposalAprvVO);
		status.setComplete();
		return "forward:/fa/faDisposalAprvList.do";
	}

	/**
	 * 자산처분 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faDisposalAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaDisposalAprvView.do")
	public String updateFaDisposalAprvView(@RequestParam("sel_disposalNo") String disposalNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FaDisposalAprvVO vo = new FaDisposalAprvVO();
		vo.setDisposalNo(disposalNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 faDisposalAprvVO
		model.addAttribute(selectFaDisposalAprv(vo, searchVO));
		return "fa/faDisposalAprvRegister";
	}

	/**
	 * 자산처분 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("faDisposalAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public FaDisposalAprvVO selectFaDisposalAprv(FaDisposalAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return faDisposalAprvService.selectFaDisposalAprv(vo);
	}

	/**
	 * 자산처분 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaDisposalAprv.do")
	public String updateFaDisposalAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaDisposalAprvVO faDisposalAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faDisposalAprvVO", faDisposalAprvVO);
			return "fa/faDisposalAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faDisposalAprvVO.setUpdId(loginVO.getUserId());

		faDisposalAprvService.updateFaDisposalAprv(faDisposalAprvVO);
		status.setComplete();
		return "forward:/fa/faDisposalAprvList.do";
	}

	/**
	 * 자산처분 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/deleteFaDisposalAprv.do")
	public String deleteFaDisposalAprv(FaDisposalAprvVO faDisposalAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FaDisposalAprv : " + faDisposalAprvVO.getDisposalNo());
		faDisposalAprvService.deleteFaDisposalAprv(faDisposalAprvVO);
		status.setComplete();
		return "forward:/fa/faDisposalAprvList.do";
	}

}
