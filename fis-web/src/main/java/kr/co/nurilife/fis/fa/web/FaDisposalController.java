package kr.co.nurilife.fis.fa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaDisposalService;
import kr.co.nurilife.fis.fa.service.FaDisposalVO;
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
 * @Class Name : FaDisposalController.java
 * @Description : 자산처분 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     이정민         최초생성
 * @ 2018.11.14     한승우         CSR-2018-0090 운영 오류 수정
 * @ 2020.07.19     박지영         CSR-2020-0167 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaDisposalController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalController.class);

	/** FaDisposalService */
	@Resource(name = "faDisposalService")
	private FaDisposalService faDisposalService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자산처분 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "fa/faDisposalList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/faDisposalList.do")
	public String selectFaDisposalList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = faDisposalService.selectFaDisposalList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = faDisposalService.selectFaDisposalListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "fa/faDisposalList";
	}

	/**
	 * 자산처분 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faDisposalRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/addFaDisposalView.do")
	public String addFaDisposalView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("faDisposalVO", new FaDisposalVO());
		return "fa/faDisposalRegister";
	}

	/**
	 * 자산처분을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/addFaDisposal.do", method = RequestMethod.POST)
	public String addFaDisposal(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaDisposalVO faDisposalVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faDisposalVO", faDisposalVO);
			return "fa/faDisposalRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faDisposalVO.setRegId(loginVO.getUserId());
		faDisposalVO.setUpdId(loginVO.getUserId());

		faDisposalService.insertFaDisposal(faDisposalVO);
		status.setComplete();
		return "forward:/fa/faDisposalList.do";
	}

	/**
	 * 자산처분 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faDisposalRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaDisposalView.do")
	public String updateFaDisposalView(@RequestParam("sel_disposalNo") String disposalNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FaDisposalVO vo = new FaDisposalVO();
		vo.setDisposalNo(disposalNo);
		// 변수명은 CoC 에 따라 faDisposalVO
		model.addAttribute(selectFaDisposal(vo, searchVO));
		return "fa/faDisposalRegister";
	}

	/**
	 * 자산처분을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("faDisposalVO") - 조회한 정보
	 * @exception Exception
	 */
	public FaDisposalVO selectFaDisposal(FaDisposalVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return faDisposalService.selectFaDisposal(vo);
	}

	/**
	 * 자산처분을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaDisposal.do")
	public String updateFaDisposal(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaDisposalVO faDisposalVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faDisposalVO", faDisposalVO);
			return "fa/faDisposalRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faDisposalVO.setUpdId(loginVO.getUserId());

		faDisposalService.updateFaDisposal(faDisposalVO);
		status.setComplete();
		return "forward:/fa/faDisposalList.do";
	}

	/**
	 * 자산처분을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/deleteFaDisposal.do")
	public String deleteFaDisposal(FaDisposalVO faDisposalVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FaDisposal : " + faDisposalVO.getDisposalNo());
		faDisposalService.deleteFaDisposal(faDisposalVO);
		status.setComplete();
		return "forward:/fa/faDisposalList.do";
	}

}
