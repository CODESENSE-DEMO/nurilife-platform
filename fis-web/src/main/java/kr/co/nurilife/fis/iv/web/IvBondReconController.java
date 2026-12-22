package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvBondReconService;
import kr.co.nurilife.fis.iv.service.IvBondReconVO;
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
 * @Class Name : IvBondReconController.java
 * @Description : 채권투자 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     이정민         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvBondReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondReconController.class);

	/** IvBondReconService */
	@Resource(name = "ivBondReconService")
	private IvBondReconService ivBondReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 채권투자 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivBondReconList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivBondReconList.do")
	public String selectIvBondReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivBondReconService.selectIvBondReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivBondReconService.selectIvBondReconListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivBondReconList";
	}

	/**
	 * 채권투자 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivBondReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvBondReconView.do")
	public String addIvBondReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivBondReconVO", new IvBondReconVO());
		return "iv/ivBondReconRegister";
	}

	/**
	 * 채권투자 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondReconList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvBondRecon.do", method = RequestMethod.POST)
	public String addIvBondRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvBondReconVO ivBondReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivBondReconVO", ivBondReconVO);
			return "iv/ivBondReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivBondReconVO.setRegId(loginVO.getUserId());
		ivBondReconVO.setUpdId(loginVO.getUserId());

		ivBondReconService.insertIvBondRecon(ivBondReconVO);
		status.setComplete();
		return "forward:/iv/ivBondReconList.do";
	}

	/**
	 * 채권투자 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivBondReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvBondReconView.do")
	public String updateIvBondReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvBondReconVO vo = new IvBondReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 ivBondReconVO
		model.addAttribute(selectIvBondRecon(vo, searchVO));
		return "iv/ivBondReconRegister";
	}

	/**
	 * 채권투자 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivBondReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvBondReconVO selectIvBondRecon(IvBondReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivBondReconService.selectIvBondRecon(vo);
	}

	/**
	 * 채권투자 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvBondRecon.do")
	public String updateIvBondRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvBondReconVO ivBondReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivBondReconVO", ivBondReconVO);
			return "iv/ivBondReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivBondReconVO.setUpdId(loginVO.getUserId());

		ivBondReconService.updateIvBondRecon(ivBondReconVO);
		status.setComplete();
		return "forward:/iv/ivBondReconList.do";
	}

	/**
	 * 채권투자 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvBondRecon.do")
	public String deleteIvBondRecon(IvBondReconVO ivBondReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvBondRecon : " + ivBondReconVO.getReconDt());
		ivBondReconService.deleteIvBondRecon(ivBondReconVO);
		status.setComplete();
		return "forward:/iv/ivBondReconList.do";
	}

}
