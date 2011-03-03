package kr.co.nurilife.nbs.pd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pd.service.PdRiderService;
import kr.co.nurilife.nbs.pd.service.PdRiderVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : PdRiderController.java
 * @Description : 특약 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.05     박지영         최초생성
 * @ 2012.05.05     최동욱         CSR-2012-0473 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PdRiderController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdRiderController.class);

	/** PdRiderService */
	@Resource(name = "pdRiderService")
	private PdRiderService pdRiderService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 특약 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pd/pdRiderList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/pdRiderList.do")
	public String selectPdRiderList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pdRiderService.selectPdRiderList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pdRiderService.selectPdRiderListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pd/pdRiderList";
	}

	/**
	 * 특약 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdRiderRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdRiderView.do", method = RequestMethod.GET)
	public String addPdRiderView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pdRiderVO", new PdRiderVO());
		return "pd/pdRiderRegister";
	}

	/**
	 * 특약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdRiderList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdRider.do", method = RequestMethod.POST)
	public String addPdRider(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdRiderVO pdRiderVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdRiderVO", pdRiderVO);
			return "pd/pdRiderRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdRiderVO.setRegId(loginVO.getUserId());
		pdRiderVO.setUpdId(loginVO.getUserId());

		pdRiderService.insertPdRider(pdRiderVO);
		status.setComplete();
		return "forward:/pd/pdRiderList.do";
	}

	/**
	 * 특약 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdRiderRegister"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdRiderView.do")
	public String updatePdRiderView(@RequestParam("sel_riderCd") String riderCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PdRiderVO vo = new PdRiderVO();
		vo.setRiderCd(riderCd);
		// 변수명은 CoC 에 따라 pdRiderVO
		model.addAttribute(selectPdRider(vo, searchVO));
		return "pd/pdRiderRegister";
	}

	/**
	 * 특약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdRiderVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pdRiderVO") - 조회한 정보
	 * @exception Exception
	 */
	public PdRiderVO selectPdRider(PdRiderVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pdRiderService.selectPdRider(vo);
	}

	/**
	 * 특약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdRiderList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdRider.do")
	public String updatePdRider(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdRiderVO pdRiderVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdRiderVO", pdRiderVO);
			return "pd/pdRiderRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdRiderVO.setUpdId(loginVO.getUserId());

		pdRiderService.updatePdRider(pdRiderVO);
		status.setComplete();
		return "forward:/pd/pdRiderList.do";
	}

	/**
	 * 특약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdRiderList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/deletePdRider.do")
	public String deletePdRider(PdRiderVO pdRiderVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PdRider : " + pdRiderVO.getRiderCd());
		pdRiderService.deletePdRider(pdRiderVO);
		status.setComplete();
		return "forward:/pd/pdRiderList.do";
	}

}
