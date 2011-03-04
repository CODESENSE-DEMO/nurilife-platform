package kr.co.nurilife.nbs.nb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.nb.service.NbRiderService;
import kr.co.nurilife.nbs.nb.service.NbRiderVO;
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
 * @Class Name : NbRiderController.java
 * @Description : 청약특약 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.16     정수진         최초생성
 * @ 2017.12.17     황보람         CSR-2017-0071 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class NbRiderController {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbRiderController.class);

	/** NbRiderService */
	@Resource(name = "nbRiderService")
	private NbRiderService nbRiderService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 청약특약 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "nb/nbRiderList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/nbRiderList.do")
	public String selectNbRiderList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = nbRiderService.selectNbRiderList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = nbRiderService.selectNbRiderListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "nb/nbRiderList";
	}

	/**
	 * 청약특약 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbRiderRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbRiderView.do", method = RequestMethod.GET)
	public String addNbRiderView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("nbRiderVO", new NbRiderVO());
		return "nb/nbRiderRegister";
	}

	/**
	 * 청약특약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbRiderList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/nb/addNbRider.do", method = RequestMethod.POST)
	public String addNbRider(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbRiderVO nbRiderVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbRiderVO", nbRiderVO);
			return "nb/nbRiderRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbRiderVO.setRegId(loginVO.getUserId());
		nbRiderVO.setUpdId(loginVO.getUserId());

		nbRiderService.insertNbRider(nbRiderVO);
		status.setComplete();
		return "forward:/nb/nbRiderList.do";
	}

	/**
	 * 청약특약 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "nb/nbRiderRegister"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbRiderView.do")
	public String updateNbRiderView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_riderSeq") String riderSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		NbRiderVO vo = new NbRiderVO();
		vo.setContNo(contNo);
		vo.setRiderSeq(riderSeq);
		// 변수명은 CoC 에 따라 nbRiderVO
		model.addAttribute(selectNbRider(vo, searchVO));
		return "nb/nbRiderRegister";
	}

	/**
	 * 청약특약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbRiderVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("nbRiderVO") - 조회한 정보
	 * @exception Exception
	 */
	public NbRiderVO selectNbRider(NbRiderVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return nbRiderService.selectNbRider(vo);
	}

	/**
	 * 청약특약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbRiderList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/updateNbRider.do")
	public String updateNbRider(@ModelAttribute("searchVO") CmmDefaultVO searchVO, NbRiderVO nbRiderVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("nbRiderVO", nbRiderVO);
			return "nb/nbRiderRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		nbRiderVO.setUpdId(loginVO.getUserId());

		nbRiderService.updateNbRider(nbRiderVO);
		status.setComplete();
		return "forward:/nb/nbRiderList.do";
	}

	/**
	 * 청약특약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/nb/nbRiderList.do"
	 * @exception Exception
	 */
	@RequestMapping("/nb/deleteNbRider.do")
	public String deleteNbRider(NbRiderVO nbRiderVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete NbRider : " + nbRiderVO.getContNo());
		nbRiderService.deleteNbRider(nbRiderVO);
		status.setComplete();
		return "forward:/nb/nbRiderList.do";
	}

}
