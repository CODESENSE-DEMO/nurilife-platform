package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvBondHistService;
import kr.co.nurilife.fis.iv.service.IvBondHistVO;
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
 * @Class Name : IvBondHistController.java
 * @Description : 채권투자 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     장혜린         최초생성
 * @ 2021.03.01     박지영         CSR-2021-0399 권한 체크 추가
 * @ 2023.03.08     한승우         CSR-2023-0470 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvBondHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondHistController.class);

	/** IvBondHistService */
	@Resource(name = "ivBondHistService")
	private IvBondHistService ivBondHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 채권투자 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivBondHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivBondHistList.do")
	public String selectIvBondHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivBondHistService.selectIvBondHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivBondHistService.selectIvBondHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivBondHistList";
	}

	/**
	 * 채권투자 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivBondHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvBondHistView.do")
	public String addIvBondHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivBondHistVO", new IvBondHistVO());
		return "iv/ivBondHistRegister";
	}

	/**
	 * 채권투자 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvBondHist.do", method = RequestMethod.POST)
	public String addIvBondHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvBondHistVO ivBondHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivBondHistVO", ivBondHistVO);
			return "iv/ivBondHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivBondHistVO.setRegId(loginVO.getUserId());
		ivBondHistVO.setUpdId(loginVO.getUserId());

		ivBondHistService.insertIvBondHist(ivBondHistVO);
		status.setComplete();
		return "forward:/iv/ivBondHistList.do";
	}

	/**
	 * 채권투자 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivBondHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvBondHistView.do")
	public String updateIvBondHistView(@RequestParam("sel_bondNo") String bondNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvBondHistVO vo = new IvBondHistVO();
		vo.setBondNo(bondNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ivBondHistVO
		model.addAttribute(selectIvBondHist(vo, searchVO));
		return "iv/ivBondHistRegister";
	}

	/**
	 * 채권투자 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivBondHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvBondHistVO selectIvBondHist(IvBondHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivBondHistService.selectIvBondHist(vo);
	}

	/**
	 * 채권투자 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvBondHist.do")
	public String updateIvBondHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvBondHistVO ivBondHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivBondHistVO", ivBondHistVO);
			return "iv/ivBondHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivBondHistVO.setUpdId(loginVO.getUserId());

		ivBondHistService.updateIvBondHist(ivBondHistVO);
		status.setComplete();
		return "forward:/iv/ivBondHistList.do";
	}

	/**
	 * 채권투자 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvBondHist.do")
	public String deleteIvBondHist(IvBondHistVO ivBondHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvBondHist : " + ivBondHistVO.getBondNo());
		ivBondHistService.deleteIvBondHist(ivBondHistVO);
		status.setComplete();
		return "forward:/iv/ivBondHistList.do";
	}

}
