package kr.co.nurilife.fis.fa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaDisposalHistService;
import kr.co.nurilife.fis.fa.service.FaDisposalHistVO;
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
 * @Class Name : FaDisposalHistController.java
 * @Description : 자산처분 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     이정민         최초생성
 * @ 2016.06.18     박지영         CSR-2016-0620 신규 상품 대응
 * @ 2024.05.08     박지영         CSR-2024-0248 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaDisposalHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalHistController.class);

	/** FaDisposalHistService */
	@Resource(name = "faDisposalHistService")
	private FaDisposalHistService faDisposalHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자산처분 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "fa/faDisposalHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/faDisposalHistList.do")
	public String selectFaDisposalHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = faDisposalHistService.selectFaDisposalHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = faDisposalHistService.selectFaDisposalHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "fa/faDisposalHistList";
	}

	/**
	 * 자산처분 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faDisposalHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/addFaDisposalHistView.do")
	public String addFaDisposalHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("faDisposalHistVO", new FaDisposalHistVO());
		return "fa/faDisposalHistRegister";
	}

	/**
	 * 자산처분 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/addFaDisposalHist.do", method = RequestMethod.POST)
	public String addFaDisposalHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaDisposalHistVO faDisposalHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faDisposalHistVO", faDisposalHistVO);
			return "fa/faDisposalHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faDisposalHistVO.setRegId(loginVO.getUserId());
		faDisposalHistVO.setUpdId(loginVO.getUserId());

		faDisposalHistService.insertFaDisposalHist(faDisposalHistVO);
		status.setComplete();
		return "forward:/fa/faDisposalHistList.do";
	}

	/**
	 * 자산처분 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faDisposalHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaDisposalHistView.do")
	public String updateFaDisposalHistView(@RequestParam("sel_disposalNo") String disposalNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FaDisposalHistVO vo = new FaDisposalHistVO();
		vo.setDisposalNo(disposalNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 faDisposalHistVO
		model.addAttribute(selectFaDisposalHist(vo, searchVO));
		return "fa/faDisposalHistRegister";
	}

	/**
	 * 자산처분 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("faDisposalHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public FaDisposalHistVO selectFaDisposalHist(FaDisposalHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return faDisposalHistService.selectFaDisposalHist(vo);
	}

	/**
	 * 자산처분 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaDisposalHist.do")
	public String updateFaDisposalHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaDisposalHistVO faDisposalHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faDisposalHistVO", faDisposalHistVO);
			return "fa/faDisposalHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faDisposalHistVO.setUpdId(loginVO.getUserId());

		faDisposalHistService.updateFaDisposalHist(faDisposalHistVO);
		status.setComplete();
		return "forward:/fa/faDisposalHistList.do";
	}

	/**
	 * 자산처분 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/deleteFaDisposalHist.do")
	public String deleteFaDisposalHist(FaDisposalHistVO faDisposalHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FaDisposalHist : " + faDisposalHistVO.getDisposalNo());
		faDisposalHistService.deleteFaDisposalHist(faDisposalHistVO);
		status.setComplete();
		return "forward:/fa/faDisposalHistList.do";
	}

}
