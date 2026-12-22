package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionNotiService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionNotiVO;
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
 * @Class Name : VcVocOpinionNotiController.java
 * @Description : 고객의소리 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     김성훈         최초생성
 * @ 2024.11.20     장혜린         CSR-2024-0862 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcVocOpinionNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionNotiController.class);

	/** VcVocOpinionNotiService */
	@Resource(name = "vcVocOpinionNotiService")
	private VcVocOpinionNotiService vcVocOpinionNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객의소리 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcVocOpinionNotiList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcVocOpinionNotiList.do")
	public String selectVcVocOpinionNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcVocOpinionNotiService.selectVcVocOpinionNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcVocOpinionNotiService.selectVcVocOpinionNotiListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcVocOpinionNotiList";
	}

	/**
	 * 고객의소리 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcVocOpinionNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcVocOpinionNotiView.do")
	public String addVcVocOpinionNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcVocOpinionNotiVO", new VcVocOpinionNotiVO());
		return "vc/vcVocOpinionNotiRegister";
	}

	/**
	 * 고객의소리 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcVocOpinionNoti.do", method = RequestMethod.POST)
	public String addVcVocOpinionNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcVocOpinionNotiVO vcVocOpinionNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcVocOpinionNotiVO", vcVocOpinionNotiVO);
			return "vc/vcVocOpinionNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcVocOpinionNotiVO.setRegId(loginVO.getUserId());
		vcVocOpinionNotiVO.setUpdId(loginVO.getUserId());

		vcVocOpinionNotiService.insertVcVocOpinionNoti(vcVocOpinionNotiVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionNotiList.do";
	}

	/**
	 * 고객의소리 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcVocOpinionNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcVocOpinionNotiView.do")
	public String updateVcVocOpinionNotiView(@RequestParam("sel_vocNo") String vocNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcVocOpinionNotiVO vo = new VcVocOpinionNotiVO();
		vo.setVocNo(vocNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 vcVocOpinionNotiVO
		model.addAttribute(selectVcVocOpinionNoti(vo, searchVO));
		return "vc/vcVocOpinionNotiRegister";
	}

	/**
	 * 고객의소리 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcVocOpinionNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcVocOpinionNotiVO selectVcVocOpinionNoti(VcVocOpinionNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcVocOpinionNotiService.selectVcVocOpinionNoti(vo);
	}

	/**
	 * 고객의소리 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcVocOpinionNoti.do")
	public String updateVcVocOpinionNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcVocOpinionNotiVO vcVocOpinionNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcVocOpinionNotiVO", vcVocOpinionNotiVO);
			return "vc/vcVocOpinionNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcVocOpinionNotiVO.setUpdId(loginVO.getUserId());

		vcVocOpinionNotiService.updateVcVocOpinionNoti(vcVocOpinionNotiVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionNotiList.do";
	}

	/**
	 * 고객의소리 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcVocOpinionNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcVocOpinionNoti.do")
	public String deleteVcVocOpinionNoti(VcVocOpinionNotiVO vcVocOpinionNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcVocOpinionNoti : " + vcVocOpinionNotiVO.getVocNo());
		vcVocOpinionNotiService.deleteVcVocOpinionNoti(vcVocOpinionNotiVO);
		status.setComplete();
		return "forward:/vc/vcVocOpinionNotiList.do";
	}

}
