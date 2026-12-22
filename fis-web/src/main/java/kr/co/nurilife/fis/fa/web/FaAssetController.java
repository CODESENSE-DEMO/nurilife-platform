package kr.co.nurilife.fis.fa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaAssetService;
import kr.co.nurilife.fis.fa.service.FaAssetVO;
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
 * @Class Name : FaAssetController.java
 * @Description : 고정자산 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     조은비         최초생성
 * @ 2015.11.12     권혁진         CSR-2015-0588 조회조건 추가
 * @ 2018.10.12     서준호         CSR-2018-0698 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaAssetController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetController.class);

	/** FaAssetService */
	@Resource(name = "faAssetService")
	private FaAssetService faAssetService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고정자산 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "fa/faAssetList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/faAssetList.do")
	public String selectFaAssetList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = faAssetService.selectFaAssetList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = faAssetService.selectFaAssetListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "fa/faAssetList";
	}

	/**
	 * 고정자산 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faAssetRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/addFaAssetView.do")
	public String addFaAssetView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("faAssetVO", new FaAssetVO());
		return "fa/faAssetRegister";
	}

	/**
	 * 고정자산을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/fa/addFaAsset.do", method = RequestMethod.POST)
	public String addFaAsset(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaAssetVO faAssetVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faAssetVO", faAssetVO);
			return "fa/faAssetRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faAssetVO.setRegId(loginVO.getUserId());
		faAssetVO.setUpdId(loginVO.getUserId());

		faAssetService.insertFaAsset(faAssetVO);
		status.setComplete();
		return "forward:/fa/faAssetList.do";
	}

	/**
	 * 고정자산 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "fa/faAssetRegister"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaAssetView.do")
	public String updateFaAssetView(@RequestParam("sel_assetNo") String assetNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FaAssetVO vo = new FaAssetVO();
		vo.setAssetNo(assetNo);
		// 변수명은 CoC 에 따라 faAssetVO
		model.addAttribute(selectFaAsset(vo, searchVO));
		return "fa/faAssetRegister";
	}

	/**
	 * 고정자산을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("faAssetVO") - 조회한 정보
	 * @exception Exception
	 */
	public FaAssetVO selectFaAsset(FaAssetVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return faAssetService.selectFaAsset(vo);
	}

	/**
	 * 고정자산을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/updateFaAsset.do")
	public String updateFaAsset(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FaAssetVO faAssetVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("faAssetVO", faAssetVO);
			return "fa/faAssetRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		faAssetVO.setUpdId(loginVO.getUserId());

		faAssetService.updateFaAsset(faAssetVO);
		status.setComplete();
		return "forward:/fa/faAssetList.do";
	}

	/**
	 * 고정자산을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/fa/faAssetList.do"
	 * @exception Exception
	 */
	@RequestMapping("/fa/deleteFaAsset.do")
	public String deleteFaAsset(FaAssetVO faAssetVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FaAsset : " + faAssetVO.getAssetNo());
		faAssetService.deleteFaAsset(faAssetVO);
		status.setComplete();
		return "forward:/fa/faAssetList.do";
	}

}
