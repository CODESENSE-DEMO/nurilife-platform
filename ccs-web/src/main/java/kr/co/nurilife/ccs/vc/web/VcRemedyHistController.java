package kr.co.nurilife.ccs.vc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.vc.service.VcRemedyHistService;
import kr.co.nurilife.ccs.vc.service.VcRemedyHistVO;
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
 * @Class Name : VcRemedyHistController.java
 * @Description : 개선과제 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     임재현         최초생성
 * @ 2019.02.08     김성훈         CSR-2019-0853 검색조건 기본값 변경
 * @ 2019.10.14     권혁진         CSR-2019-0510 금감원 지적사항 반영
 * @ 2021.04.08     신미경         CSR-2021-0873 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class VcRemedyHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyHistController.class);

	/** VcRemedyHistService */
	@Resource(name = "vcRemedyHistService")
	private VcRemedyHistService vcRemedyHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 개선과제 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "vc/vcRemedyHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/vcRemedyHistList.do")
	public String selectVcRemedyHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = vcRemedyHistService.selectVcRemedyHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = vcRemedyHistService.selectVcRemedyHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "vc/vcRemedyHistList";
	}

	/**
	 * 개선과제 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcRemedyHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/addVcRemedyHistView.do")
	public String addVcRemedyHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("vcRemedyHistVO", new VcRemedyHistVO());
		return "vc/vcRemedyHistRegister";
	}

	/**
	 * 개선과제 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/vc/addVcRemedyHist.do", method = RequestMethod.POST)
	public String addVcRemedyHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcRemedyHistVO vcRemedyHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcRemedyHistVO", vcRemedyHistVO);
			return "vc/vcRemedyHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcRemedyHistVO.setRegId(loginVO.getUserId());
		vcRemedyHistVO.setUpdId(loginVO.getUserId());

		vcRemedyHistService.insertVcRemedyHist(vcRemedyHistVO);
		status.setComplete();
		return "forward:/vc/vcRemedyHistList.do";
	}

	/**
	 * 개선과제 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "vc/vcRemedyHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcRemedyHistView.do")
	public String updateVcRemedyHistView(@RequestParam("sel_remedyNo") String remedyNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		VcRemedyHistVO vo = new VcRemedyHistVO();
		vo.setRemedyNo(remedyNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 vcRemedyHistVO
		model.addAttribute(selectVcRemedyHist(vo, searchVO));
		return "vc/vcRemedyHistRegister";
	}

	/**
	 * 개선과제 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("vcRemedyHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public VcRemedyHistVO selectVcRemedyHist(VcRemedyHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return vcRemedyHistService.selectVcRemedyHist(vo);
	}

	/**
	 * 개선과제 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/updateVcRemedyHist.do")
	public String updateVcRemedyHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, VcRemedyHistVO vcRemedyHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("vcRemedyHistVO", vcRemedyHistVO);
			return "vc/vcRemedyHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		vcRemedyHistVO.setUpdId(loginVO.getUserId());

		vcRemedyHistService.updateVcRemedyHist(vcRemedyHistVO);
		status.setComplete();
		return "forward:/vc/vcRemedyHistList.do";
	}

	/**
	 * 개선과제 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/vc/vcRemedyHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/vc/deleteVcRemedyHist.do")
	public String deleteVcRemedyHist(VcRemedyHistVO vcRemedyHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete VcRemedyHist : " + vcRemedyHistVO.getRemedyNo());
		vcRemedyHistService.deleteVcRemedyHist(vcRemedyHistVO);
		status.setComplete();
		return "forward:/vc/vcRemedyHistList.do";
	}

}
