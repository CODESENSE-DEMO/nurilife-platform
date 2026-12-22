package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvBondDaySumService;
import kr.co.nurilife.fis.iv.service.IvBondDaySumVO;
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
 * @Class Name : IvBondDaySumController.java
 * @Description : 채권투자 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.25     신미경         최초생성
 * @ 2020.02.14     신미경         CSR-2020-0368 불필요 로그 정리
 * @ 2024.09.18     임재현         CSR-2024-0705 조회조건 추가
 * @ 2024.12.15     신미경         CSR-2024-0184 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvBondDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondDaySumController.class);

	/** IvBondDaySumService */
	@Resource(name = "ivBondDaySumService")
	private IvBondDaySumService ivBondDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 채권투자 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivBondDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivBondDaySumList.do")
	public String selectIvBondDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivBondDaySumService.selectIvBondDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivBondDaySumService.selectIvBondDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivBondDaySumList";
	}

	/**
	 * 채권투자 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivBondDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvBondDaySumView.do")
	public String addIvBondDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivBondDaySumVO", new IvBondDaySumVO());
		return "iv/ivBondDaySumRegister";
	}

	/**
	 * 채권투자 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvBondDaySum.do", method = RequestMethod.POST)
	public String addIvBondDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvBondDaySumVO ivBondDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivBondDaySumVO", ivBondDaySumVO);
			return "iv/ivBondDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivBondDaySumVO.setRegId(loginVO.getUserId());
		ivBondDaySumVO.setUpdId(loginVO.getUserId());

		ivBondDaySumService.insertIvBondDaySum(ivBondDaySumVO);
		status.setComplete();
		return "forward:/iv/ivBondDaySumList.do";
	}

	/**
	 * 채권투자 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivBondDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvBondDaySumView.do")
	public String updateIvBondDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_creditGradeCd") String creditGradeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvBondDaySumVO vo = new IvBondDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setCreditGradeCd(creditGradeCd);
		// 변수명은 CoC 에 따라 ivBondDaySumVO
		model.addAttribute(selectIvBondDaySum(vo, searchVO));
		return "iv/ivBondDaySumRegister";
	}

	/**
	 * 채권투자 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivBondDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvBondDaySumVO selectIvBondDaySum(IvBondDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivBondDaySumService.selectIvBondDaySum(vo);
	}

	/**
	 * 채권투자 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvBondDaySum.do")
	public String updateIvBondDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvBondDaySumVO ivBondDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivBondDaySumVO", ivBondDaySumVO);
			return "iv/ivBondDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivBondDaySumVO.setUpdId(loginVO.getUserId());

		ivBondDaySumService.updateIvBondDaySum(ivBondDaySumVO);
		status.setComplete();
		return "forward:/iv/ivBondDaySumList.do";
	}

	/**
	 * 채권투자 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvBondDaySum.do")
	public String deleteIvBondDaySum(IvBondDaySumVO ivBondDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvBondDaySum : " + ivBondDaySumVO.getSumDt());
		ivBondDaySumService.deleteIvBondDaySum(ivBondDaySumVO);
		status.setComplete();
		return "forward:/iv/ivBondDaySumList.do";
	}

}
