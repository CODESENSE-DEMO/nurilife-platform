package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsDacService;
import kr.co.nurilife.fis.rs.service.RsDacVO;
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
 * @Class Name : RsDacController.java
 * @Description : 이연신계약비 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.15     김성훈         최초생성
 * @ 2015.06.13     최동욱         CSR-2015-0690 신규 상품 대응
 * @ 2015.09.26     조은비         CSR-2015-0856 조회조건 추가
 * @ 2019.08.27     서준호         CSR-2019-0494 불필요 로그 정리
 * @ 2024.09.20     장혜린         CSR-2024-0892 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsDacController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacController.class);

	/** RsDacService */
	@Resource(name = "rsDacService")
	private RsDacService rsDacService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이연신계약비 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsDacList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsDacList.do")
	public String selectRsDacList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsDacService.selectRsDacList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsDacService.selectRsDacListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsDacList";
	}

	/**
	 * 이연신계약비 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsDacRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsDacView.do")
	public String addRsDacView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsDacVO", new RsDacVO());
		return "rs/rsDacRegister";
	}

	/**
	 * 이연신계약비을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsDac.do", method = RequestMethod.POST)
	public String addRsDac(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsDacVO rsDacVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsDacVO", rsDacVO);
			return "rs/rsDacRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsDacVO.setRegId(loginVO.getUserId());
		rsDacVO.setUpdId(loginVO.getUserId());

		rsDacService.insertRsDac(rsDacVO);
		status.setComplete();
		return "forward:/rs/rsDacList.do";
	}

	/**
	 * 이연신계약비 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsDacRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsDacView.do")
	public String updateRsDacView(@RequestParam("sel_dacNo") String dacNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsDacVO vo = new RsDacVO();
		vo.setDacNo(dacNo);
		// 변수명은 CoC 에 따라 rsDacVO
		model.addAttribute(selectRsDac(vo, searchVO));
		return "rs/rsDacRegister";
	}

	/**
	 * 이연신계약비을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsDacVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsDacVO selectRsDac(RsDacVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsDacService.selectRsDac(vo);
	}

	/**
	 * 이연신계약비을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsDac.do")
	public String updateRsDac(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsDacVO rsDacVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsDacVO", rsDacVO);
			return "rs/rsDacRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsDacVO.setUpdId(loginVO.getUserId());

		rsDacService.updateRsDac(rsDacVO);
		status.setComplete();
		return "forward:/rs/rsDacList.do";
	}

	/**
	 * 이연신계약비을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsDac.do")
	public String deleteRsDac(RsDacVO rsDacVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsDac : " + rsDacVO.getDacNo());
		rsDacService.deleteRsDac(rsDacVO);
		status.setComplete();
		return "forward:/rs/rsDacList.do";
	}

}
