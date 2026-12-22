package kr.co.nurilife.fis.fa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaDisposalAtchService;
import kr.co.nurilife.fis.fa.service.FaDisposalAtchVO;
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
 * @Class Name : FaDisposalAtchController.java
 * @Description : 자산처분 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     김성훈         최초생성
 * @ 2019.09.27     권혁진         CSR-2019-0538 금감원 지적사항 반영
 * @ 2021.12.05     강민호         CSR-2021-0333 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaDisposalAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalAtchController.class);

	/** FaDisposalAtchService */
	@Resource(name = "faDisposalAtchService")
	private FaDisposalAtchService faDisposalAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자산처분 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "fa/faDisposalAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/faDisposalAtchList.do")
	public String selectFaDisposalAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = faDisposalAtchService.selectFaDisposalAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = faDisposalAtchService.selectFaDisposalAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "fa/faDisposalAtchList";
	}

	/**
	 * 자산처분 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faDisposalAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/addFaDisposalAtchView.do")
	public String addFaDisposalAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("faDisposalAtchVO", new FaDisposalAtchVO());
		return "fa/faDisposalAtchRegister";
	}

	/**
	 * 자산처분 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/addFaDisposalAtch.do", method = RequestMethod.POST)
	public String addFaDisposalAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaDisposalAtchVO faDisposalAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faDisposalAtchVO", faDisposalAtchVO);
			return "fa/faDisposalAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faDisposalAtchVO.setRegId(loginVO.getUserId());
		faDisposalAtchVO.setUpdId(loginVO.getUserId());

		faDisposalAtchService.insertFaDisposalAtch(faDisposalAtchVO);
		status.setComplete();
		return "forward:/fa/faDisposalAtchList.do";
	}

	/**
	 * 자산처분 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faDisposalAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaDisposalAtchView.do")
	public String updateFaDisposalAtchView(@RequestParam("sel_disposalNo") String disposalNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FaDisposalAtchVO vo = new FaDisposalAtchVO();
		vo.setDisposalNo(disposalNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 faDisposalAtchVO
		model.addAttribute(selectFaDisposalAtch(vo, searchVO));
		return "fa/faDisposalAtchRegister";
	}

	/**
	 * 자산처분 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("faDisposalAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public FaDisposalAtchVO selectFaDisposalAtch(FaDisposalAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return faDisposalAtchService.selectFaDisposalAtch(vo);
	}

	/**
	 * 자산처분 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaDisposalAtch.do")
	public String updateFaDisposalAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaDisposalAtchVO faDisposalAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faDisposalAtchVO", faDisposalAtchVO);
			return "fa/faDisposalAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faDisposalAtchVO.setUpdId(loginVO.getUserId());

		faDisposalAtchService.updateFaDisposalAtch(faDisposalAtchVO);
		status.setComplete();
		return "forward:/fa/faDisposalAtchList.do";
	}

	/**
	 * 자산처분 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faDisposalAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/deleteFaDisposalAtch.do")
	public String deleteFaDisposalAtch(FaDisposalAtchVO faDisposalAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FaDisposalAtch : " + faDisposalAtchVO.getDisposalNo());
		faDisposalAtchService.deleteFaDisposalAtch(faDisposalAtchVO);
		status.setComplete();
		return "forward:/fa/faDisposalAtchList.do";
	}

}
