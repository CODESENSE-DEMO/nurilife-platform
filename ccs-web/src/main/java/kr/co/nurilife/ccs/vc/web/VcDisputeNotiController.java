package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcDisputeNotiService;
import kr.co.nurilife.ccs.vc.service.VcDisputeNotiVO;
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
 * @Class Name : VcDisputeNotiController.java
 * @Description : 분쟁조정 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     강민호         최초생성
 * @ 2023.09.27     최동욱         CSR-2023-0362 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcDisputeNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeNotiController.class);

	/** VcDisputeNotiService */
	@Resource(name = "vcDisputeNotiService")
	private VcDisputeNotiService vcDisputeNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 분쟁조정 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcDisputeNotiList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcDisputeNotiList.do")
	public String selectVcDisputeNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcDisputeNotiService.selectVcDisputeNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcDisputeNotiService.selectVcDisputeNotiListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcDisputeNotiList";
	}

	/**
	 * 분쟁조정 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcDisputeNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcDisputeNotiView.do")
	public String addVcDisputeNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcDisputeNotiVO", new VcDisputeNotiVO());
		return "vc/vcDisputeNotiRegister";
	}

	/**
	 * 분쟁조정 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcDisputeNoti.do", method = RequestMethod.POST)
	public String addVcDisputeNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcDisputeNotiVO vcDisputeNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcDisputeNotiVO", vcDisputeNotiVO);
			return "vc/vcDisputeNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcDisputeNotiVO.setRegId(loginVO.getUserId());
		vcDisputeNotiVO.setUpdId(loginVO.getUserId());

		vcDisputeNotiService.insertVcDisputeNoti(vcDisputeNotiVO);
		status.setComplete();
		return "forward:/vc/vcDisputeNotiList.do";
	}

	/**
	 * 분쟁조정 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcDisputeNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcDisputeNotiView.do")
	public String updateVcDisputeNotiView(@RequestParam("sel_disputeNo") String disputeNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcDisputeNotiVO vo = new VcDisputeNotiVO();
		vo.setDisputeNo(disputeNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 vcDisputeNotiVO
		model.addAttribute(selectVcDisputeNoti(vo, searchVO));
		return "vc/vcDisputeNotiRegister";
	}

	/**
	 * 분쟁조정 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcDisputeNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcDisputeNotiVO selectVcDisputeNoti(VcDisputeNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcDisputeNotiService.selectVcDisputeNoti(vo);
	}

	/**
	 * 분쟁조정 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcDisputeNoti.do")
	public String updateVcDisputeNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcDisputeNotiVO vcDisputeNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcDisputeNotiVO", vcDisputeNotiVO);
			return "vc/vcDisputeNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcDisputeNotiVO.setUpdId(loginVO.getUserId());

		vcDisputeNotiService.updateVcDisputeNoti(vcDisputeNotiVO);
		status.setComplete();
		return "forward:/vc/vcDisputeNotiList.do";
	}

	/**
	 * 분쟁조정 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcDisputeNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcDisputeNoti.do")
	public String deleteVcDisputeNoti(VcDisputeNotiVO vcDisputeNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcDisputeNoti : " + vcDisputeNotiVO.getDisputeNo());
		vcDisputeNotiService.deleteVcDisputeNoti(vcDisputeNotiVO);
		status.setComplete();
		return "forward:/vc/vcDisputeNotiList.do";
	}

}
