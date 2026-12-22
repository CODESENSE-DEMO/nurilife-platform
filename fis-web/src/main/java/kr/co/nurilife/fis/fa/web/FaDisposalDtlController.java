package kr.co.nurilife.fis.fa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaDisposalDtlService;
import kr.co.nurilife.fis.fa.service.FaDisposalDtlVO;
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
 * @Class Name : FaDisposalDtlController.java
 * @Description : 자산처분 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.25     오지은         최초생성
 * @ 2021.11.27     신미경         CSR-2021-0340 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaDisposalDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalDtlController.class);

	/** FaDisposalDtlService */
	@Resource(name = "faDisposalDtlService")
	private FaDisposalDtlService faDisposalDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자산처분 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "fa/faDisposalDtlList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/faDisposalDtlList.do")
	public String selectFaDisposalDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = faDisposalDtlService.selectFaDisposalDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = faDisposalDtlService.selectFaDisposalDtlListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "fa/faDisposalDtlList";
	}

	/**
	 * 자산처분 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faDisposalDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/addFaDisposalDtlView.do")
	public String addFaDisposalDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("faDisposalDtlVO", new FaDisposalDtlVO());
		return "fa/faDisposalDtlRegister";
	}

	/**
	 * 자산처분 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/addFaDisposalDtl.do", method = RequestMethod.POST)
	public String addFaDisposalDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaDisposalDtlVO faDisposalDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faDisposalDtlVO", faDisposalDtlVO);
			return "fa/faDisposalDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faDisposalDtlVO.setRegId(loginVO.getUserId());
		faDisposalDtlVO.setUpdId(loginVO.getUserId());

		faDisposalDtlService.insertFaDisposalDtl(faDisposalDtlVO);
		status.setComplete();
		return "forward:/fa/faDisposalDtlList.do";
	}

	/**
	 * 자산처분 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faDisposalDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaDisposalDtlView.do")
	public String updateFaDisposalDtlView(@RequestParam("sel_disposalNo") String disposalNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FaDisposalDtlVO vo = new FaDisposalDtlVO();
		vo.setDisposalNo(disposalNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 faDisposalDtlVO
		model.addAttribute(selectFaDisposalDtl(vo, searchVO));
		return "fa/faDisposalDtlRegister";
	}

	/**
	 * 자산처분 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("faDisposalDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public FaDisposalDtlVO selectFaDisposalDtl(FaDisposalDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return faDisposalDtlService.selectFaDisposalDtl(vo);
	}

	/**
	 * 자산처분 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaDisposalDtl.do")
	public String updateFaDisposalDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaDisposalDtlVO faDisposalDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faDisposalDtlVO", faDisposalDtlVO);
			return "fa/faDisposalDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faDisposalDtlVO.setUpdId(loginVO.getUserId());

		faDisposalDtlService.updateFaDisposalDtl(faDisposalDtlVO);
		status.setComplete();
		return "forward:/fa/faDisposalDtlList.do";
	}

	/**
	 * 자산처분 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/deleteFaDisposalDtl.do")
	public String deleteFaDisposalDtl(FaDisposalDtlVO faDisposalDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FaDisposalDtl : " + faDisposalDtlVO.getDisposalNo());
		faDisposalDtlService.deleteFaDisposalDtl(faDisposalDtlVO);
		status.setComplete();
		return "forward:/fa/faDisposalDtlList.do";
	}

}
