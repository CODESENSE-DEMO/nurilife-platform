package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvBondService;
import kr.co.nurilife.fis.iv.service.IvBondVO;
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
 * @Class Name : IvBondController.java
 * @Description : 채권투자 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     정수진         최초생성
 * @ 2015.01.23     신미경         CSR-2015-0486 화면 항목 변경
 * @ 2019.11.25     최동욱         CSR-2019-0534 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvBondController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondController.class);

	/** IvBondService */
	@Resource(name = "ivBondService")
	private IvBondService ivBondService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 채권투자 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivBondList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivBondList.do")
	public String selectIvBondList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivBondService.selectIvBondList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivBondService.selectIvBondListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivBondList";
	}

	/**
	 * 채권투자 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivBondRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvBondView.do")
	public String addIvBondView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivBondVO", new IvBondVO());
		return "iv/ivBondRegister";
	}

	/**
	 * 채권투자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvBond.do", method = RequestMethod.POST)
	public String addIvBond(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvBondVO ivBondVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivBondVO", ivBondVO);
			return "iv/ivBondRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivBondVO.setRegId(loginVO.getUserId());
		ivBondVO.setUpdId(loginVO.getUserId());

		ivBondService.insertIvBond(ivBondVO);
		status.setComplete();
		return "forward:/iv/ivBondList.do";
	}

	/**
	 * 채권투자 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivBondRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvBondView.do")
	public String updateIvBondView(@RequestParam("sel_bondNo") String bondNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvBondVO vo = new IvBondVO();
		vo.setBondNo(bondNo);
		// 변수명은 CoC 에 따라 ivBondVO
		model.addAttribute(selectIvBond(vo, searchVO));
		return "iv/ivBondRegister";
	}

	/**
	 * 채권투자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivBondVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvBondVO selectIvBond(IvBondVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivBondService.selectIvBond(vo);
	}

	/**
	 * 채권투자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvBond.do")
	public String updateIvBond(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvBondVO ivBondVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivBondVO", ivBondVO);
			return "iv/ivBondRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivBondVO.setUpdId(loginVO.getUserId());

		ivBondService.updateIvBond(ivBondVO);
		status.setComplete();
		return "forward:/iv/ivBondList.do";
	}

	/**
	 * 채권투자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivBondList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvBond.do")
	public String deleteIvBond(IvBondVO ivBondVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvBond : " + ivBondVO.getBondNo());
		ivBondService.deleteIvBond(ivBondVO);
		status.setComplete();
		return "forward:/iv/ivBondList.do";
	}

}
