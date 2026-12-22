package kr.co.nurilife.fis.rs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.rs.service.RsDacReconService;
import kr.co.nurilife.fis.rs.service.RsDacReconVO;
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
 * @Class Name : RsDacReconController.java
 * @Description : 이연신계약비 대사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     조은비         최초생성
 * @ 2017.06.09     박지영         CSR-2017-0141 예외처리 보완
 * @ 2017.06.19     임재현         CSR-2017-0800 신규 상품 대응
 * @ 2020.06.26     황보람         CSR-2020-0798 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RsDacReconController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacReconController.class);

	/** RsDacReconService */
	@Resource(name = "rsDacReconService")
	private RsDacReconService rsDacReconService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 이연신계약비 대사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rs/rsDacReconList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/rsDacReconList.do")
	public String selectRsDacReconList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rsDacReconService.selectRsDacReconList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rsDacReconService.selectRsDacReconListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rs/rsDacReconList";
	}

	/**
	 * 이연신계약비 대사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsDacReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/addRsDacReconView.do")
	public String addRsDacReconView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rsDacReconVO", new RsDacReconVO());
		return "rs/rsDacReconRegister";
	}

	/**
	 * 이연신계약비 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacReconList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rs/addRsDacRecon.do", method = RequestMethod.POST)
	public String addRsDacRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsDacReconVO rsDacReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsDacReconVO", rsDacReconVO);
			return "rs/rsDacReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsDacReconVO.setRegId(loginVO.getUserId());
		rsDacReconVO.setUpdId(loginVO.getUserId());

		rsDacReconService.insertRsDacRecon(rsDacReconVO);
		status.setComplete();
		return "forward:/rs/rsDacReconList.do";
	}

	/**
	 * 이연신계약비 대사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rs/rsDacReconRegister"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsDacReconView.do")
	public String updateRsDacReconView(@RequestParam("sel_reconDt") String reconDt, @RequestParam("sel_reconSeq") String reconSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RsDacReconVO vo = new RsDacReconVO();
		vo.setReconDt(reconDt);
		vo.setReconSeq(reconSeq);
		// 변수명은 CoC 에 따라 rsDacReconVO
		model.addAttribute(selectRsDacRecon(vo, searchVO));
		return "rs/rsDacReconRegister";
	}

	/**
	 * 이연신계약비 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacReconVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rsDacReconVO") - 조회한 정보
	 * @exception Exception
	 */
	public RsDacReconVO selectRsDacRecon(RsDacReconVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rsDacReconService.selectRsDacRecon(vo);
	}

	/**
	 * 이연신계약비 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/updateRsDacRecon.do")
	public String updateRsDacRecon(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RsDacReconVO rsDacReconVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rsDacReconVO", rsDacReconVO);
			return "rs/rsDacReconRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rsDacReconVO.setUpdId(loginVO.getUserId());

		rsDacReconService.updateRsDacRecon(rsDacReconVO);
		status.setComplete();
		return "forward:/rs/rsDacReconList.do";
	}

	/**
	 * 이연신계약비 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rs/rsDacReconList.do"
	 * @exception Exception
	 */
	@RequestMapping("/rs/deleteRsDacRecon.do")
	public String deleteRsDacRecon(RsDacReconVO rsDacReconVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RsDacRecon : " + rsDacReconVO.getReconDt());
		rsDacReconService.deleteRsDacRecon(rsDacReconVO);
		status.setComplete();
		return "forward:/rs/rsDacReconList.do";
	}

}
