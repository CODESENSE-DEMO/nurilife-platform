package kr.co.nurilife.fis.fa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaAssetHistService;
import kr.co.nurilife.fis.fa.service.FaAssetHistVO;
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
 * @Class Name : FaAssetHistController.java
 * @Description : 고정자산 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     신미경         최초생성
 * @ 2021.04.19     김성훈         CSR-2021-0197 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaAssetHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetHistController.class);

	/** FaAssetHistService */
	@Resource(name = "faAssetHistService")
	private FaAssetHistService faAssetHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고정자산 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "fa/faAssetHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/faAssetHistList.do")
	public String selectFaAssetHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = faAssetHistService.selectFaAssetHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = faAssetHistService.selectFaAssetHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "fa/faAssetHistList";
	}

	/**
	 * 고정자산 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faAssetHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/addFaAssetHistView.do")
	public String addFaAssetHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("faAssetHistVO", new FaAssetHistVO());
		return "fa/faAssetHistRegister";
	}

	/**
	 * 고정자산 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/addFaAssetHist.do", method = RequestMethod.POST)
	public String addFaAssetHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaAssetHistVO faAssetHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faAssetHistVO", faAssetHistVO);
			return "fa/faAssetHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faAssetHistVO.setRegId(loginVO.getUserId());
		faAssetHistVO.setUpdId(loginVO.getUserId());

		faAssetHistService.insertFaAssetHist(faAssetHistVO);
		status.setComplete();
		return "forward:/fa/faAssetHistList.do";
	}

	/**
	 * 고정자산 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faAssetHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaAssetHistView.do")
	public String updateFaAssetHistView(@RequestParam("sel_assetNo") String assetNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FaAssetHistVO vo = new FaAssetHistVO();
		vo.setAssetNo(assetNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 faAssetHistVO
		model.addAttribute(selectFaAssetHist(vo, searchVO));
		return "fa/faAssetHistRegister";
	}

	/**
	 * 고정자산 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("faAssetHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public FaAssetHistVO selectFaAssetHist(FaAssetHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return faAssetHistService.selectFaAssetHist(vo);
	}

	/**
	 * 고정자산 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaAssetHist.do")
	public String updateFaAssetHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaAssetHistVO faAssetHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faAssetHistVO", faAssetHistVO);
			return "fa/faAssetHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faAssetHistVO.setUpdId(loginVO.getUserId());

		faAssetHistService.updateFaAssetHist(faAssetHistVO);
		status.setComplete();
		return "forward:/fa/faAssetHistList.do";
	}

	/**
	 * 고정자산 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/deleteFaAssetHist.do")
	public String deleteFaAssetHist(FaAssetHistVO faAssetHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FaAssetHist : " + faAssetHistVO.getAssetNo());
		faAssetHistService.deleteFaAssetHist(faAssetHistVO);
		status.setComplete();
		return "forward:/fa/faAssetHistList.do";
	}

}
