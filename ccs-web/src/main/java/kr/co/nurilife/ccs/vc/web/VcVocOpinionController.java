package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionVO;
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
 * @Class Name : VcVocOpinionController.java
 * @Description : 고객의소리 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     권혁진         최초생성
 * @ 2017.05.27     윤태식         CSR-2017-0896 화면 항목 변경
 * @ 2019.08.12     신미경         CSR-2019-0884 화면 항목 변경
 * @ 2020.10.12     황보람         CSR-2020-0591 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcVocOpinionController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionController.class);

	/** VcVocOpinionService */
	@Resource(name = "vcVocOpinionService")
	private VcVocOpinionService vcVocOpinionService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객의소리 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcVocOpinionList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcVocOpinionList.do")
	public String selectVcVocOpinionList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcVocOpinionService.selectVcVocOpinionList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcVocOpinionService.selectVcVocOpinionListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcVocOpinionList";
	}

	/**
	 * 고객의소리 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcVocOpinionRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcVocOpinionView.do")
	public String addVcVocOpinionView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcVocOpinionVO", new VcVocOpinionVO());
		return "vc/vcVocOpinionRegister";
	}

	/**
	 * 고객의소리을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcVocOpinion.do", method = RequestMethod.POST)
	public String addVcVocOpinion(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcVocOpinionVO vcVocOpinionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcVocOpinionVO", vcVocOpinionVO);
			return "vc/vcVocOpinionRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcVocOpinionVO.setRegId(loginVO.getUserId());
		vcVocOpinionVO.setUpdId(loginVO.getUserId());

		vcVocOpinionService.insertVcVocOpinion(vcVocOpinionVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionList.do";
	}

	/**
	 * 고객의소리 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcVocOpinionRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcVocOpinionView.do")
	public String updateVcVocOpinionView(@RequestParam("sel_vocNo") String vocNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcVocOpinionVO vo = new VcVocOpinionVO();
		vo.setVocNo(vocNo);
		// 변수명은 CoC 에 따라 vcVocOpinionVO
		model.addAttribute(selectVcVocOpinion(vo, searchVO));
		return "vc/vcVocOpinionRegister";
	}

	/**
	 * 고객의소리을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcVocOpinionVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcVocOpinionVO selectVcVocOpinion(VcVocOpinionVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcVocOpinionService.selectVcVocOpinion(vo);
	}

	/**
	 * 고객의소리을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcVocOpinion.do")
	public String updateVcVocOpinion(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcVocOpinionVO vcVocOpinionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcVocOpinionVO", vcVocOpinionVO);
			return "vc/vcVocOpinionRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcVocOpinionVO.setUpdId(loginVO.getUserId());

		vcVocOpinionService.updateVcVocOpinion(vcVocOpinionVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionList.do";
	}

	/**
	 * 고객의소리을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcVocOpinion.do")
	public String deleteVcVocOpinion(VcVocOpinionVO vcVocOpinionVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcVocOpinion : " + vcVocOpinionVO.getVocNo());
		vcVocOpinionService.deleteVcVocOpinion(vcVocOpinionVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionList.do";
	}

}
