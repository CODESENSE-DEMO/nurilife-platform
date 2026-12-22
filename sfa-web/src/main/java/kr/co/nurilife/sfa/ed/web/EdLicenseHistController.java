package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdLicenseHistService;
import kr.co.nurilife.sfa.ed.service.EdLicenseHistVO;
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
 * @Class Name : EdLicenseHistController.java
 * @Description : 판매자격 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     김성훈         최초생성
 * @ 2017.07.13     신미경         CSR-2017-0168 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdLicenseHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseHistController.class);

	/** EdLicenseHistService */
	@Resource(name = "edLicenseHistService")
	private EdLicenseHistService edLicenseHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 판매자격 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edLicenseHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edLicenseHist/list.do")
	public String retrieveEdLicenseHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edLicenseHistService.retrieveEdLicenseHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edLicenseHistService.retrieveEdLicenseHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edLicenseHist/list";
	}

	/**
	 * 판매자격 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edLicenseHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseHist/form.do")
	public String addEdLicenseHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edLicenseHistVO", new EdLicenseHistVO());
		return "ed/edLicenseHist/form";
	}

	/**
	 * 판매자격 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edLicenseHist/regist.do", method = RequestMethod.POST)
	public String addEdLicenseHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdLicenseHistVO edLicenseHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edLicenseHistVO", edLicenseHistVO);
			return "ed/edLicenseHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edLicenseHistVO.setRegId(loginVO.getUserId());
		edLicenseHistVO.setUpdId(loginVO.getUserId());

		edLicenseHistService.registEdLicenseHist(edLicenseHistVO);
		status.setComplete();
		return "forward:/ed/edLicenseHist/list.do";
	}

	/**
	 * 판매자격 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edLicenseHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseHist/detail.do")
	public String updateEdLicenseHistView(@RequestParam("sel_licenseNo") String licenseNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdLicenseHistVO vo = new EdLicenseHistVO();
		vo.setLicenseNo(licenseNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 edLicenseHistVO
		model.addAttribute(retrieveEdLicenseHist(vo, searchVO));
		return "ed/edLicenseHist/form";
	}

	/**
	 * 판매자격 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edLicenseHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdLicenseHistVO retrieveEdLicenseHist(EdLicenseHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edLicenseHistService.retrieveEdLicenseHist(vo);
	}

	/**
	 * 판매자격 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseHist/modify.do")
	public String updateEdLicenseHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdLicenseHistVO edLicenseHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edLicenseHistVO", edLicenseHistVO);
			return "ed/edLicenseHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edLicenseHistVO.setUpdId(loginVO.getUserId());

		edLicenseHistService.modifyEdLicenseHist(edLicenseHistVO);
		status.setComplete();
		return "forward:/ed/edLicenseHist/list.do";
	}

	/**
	 * 판매자격 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseHist/remove.do")
	public String deleteEdLicenseHist(EdLicenseHistVO edLicenseHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdLicenseHist : " + edLicenseHistVO.getLicenseNo());
		edLicenseHistService.removeEdLicenseHist(edLicenseHistVO);
		status.setComplete();
		return "forward:/ed/edLicenseHist/list.do";
	}

}
