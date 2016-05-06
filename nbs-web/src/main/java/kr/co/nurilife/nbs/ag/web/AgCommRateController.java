package kr.co.nurilife.nbs.ag.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.ag.service.AgCommRateService;
import kr.co.nurilife.nbs.ag.service.AgCommRateVO;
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
 * @Class Name : AgCommRateController.java
 * @Description : 수수료율 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.24     임재현         최초생성
 * @ 2020.06.01     김성훈         CSR-2020-0477 신규 상품 대응
 * @ 2022.04.25     한승우         CSR-2022-0547 성능 개선(인덱스 힌트 추가)
 * @ 2022.05.17     조은비         CSR-2022-0611 페이징 오류 수정
 * @ 2023.06.14     윤태식         CSR-2023-0134 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2016.05.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AgCommRateController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AgCommRateController.class);

	/** AgCommRateService */
	@Resource(name = "agCommRateService")
	private AgCommRateService agCommRateService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수수료율 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ag/agCommRate/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ag/agCommRate/list.do")
	public String retrieveAgCommRateList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = agCommRateService.retrieveAgCommRateList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = agCommRateService.retrieveAgCommRateListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ag/agCommRate/list";
	}

	/**
	 * 수수료율 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ag/agCommRate/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ag/agCommRate/form.do", method = RequestMethod.GET)
	public String addAgCommRateView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("agCommRateVO", new AgCommRateVO());
		return "ag/agCommRate/form";
	}

	/**
	 * 수수료율을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ag/agCommRate/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ag/agCommRate/regist.do", method = RequestMethod.POST)
	public String addAgCommRate(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AgCommRateVO agCommRateVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("agCommRateVO", agCommRateVO);
			return "ag/agCommRate/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		agCommRateVO.setRegId(loginVO.getUserId());
		agCommRateVO.setUpdId(loginVO.getUserId());

		agCommRateService.registAgCommRate(agCommRateVO);
		status.setComplete();
		return "forward:/ag/agCommRate/list.do";
	}

	/**
	 * 수수료율 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ag/agCommRate/form"
	 * @exception Exception
	 */
	@RequestMapping("/ag/agCommRate/detail.do")
	public String updateAgCommRateView(@RequestParam("sel_prodCatCd") String prodCatCd, @RequestParam("sel_channelCd") String channelCd, @RequestParam("sel_commTypeCd") String commTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AgCommRateVO vo = new AgCommRateVO();
		vo.setProdCatCd(prodCatCd);
		vo.setChannelCd(channelCd);
		vo.setCommTypeCd(commTypeCd);
		// 변수명은 CoC 에 따라 agCommRateVO
		model.addAttribute(retrieveAgCommRate(vo, searchVO));
		return "ag/agCommRate/form";
	}

	/**
	 * 수수료율을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AgCommRateVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("agCommRateVO") - 조회한 정보
	 * @exception Exception
	 */
	public AgCommRateVO retrieveAgCommRate(AgCommRateVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return agCommRateService.retrieveAgCommRate(vo);
	}

	/**
	 * 수수료율을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ag/agCommRate/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ag/agCommRate/modify.do")
	public String updateAgCommRate(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AgCommRateVO agCommRateVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("agCommRateVO", agCommRateVO);
			return "ag/agCommRate/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		agCommRateVO.setUpdId(loginVO.getUserId());

		agCommRateService.modifyAgCommRate(agCommRateVO);
		status.setComplete();
		return "forward:/ag/agCommRate/list.do";
	}

	/**
	 * 수수료율을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ag/agCommRate/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ag/agCommRate/remove.do")
	public String deleteAgCommRate(AgCommRateVO agCommRateVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AgCommRate : " + agCommRateVO.getProdCatCd());
		agCommRateService.removeAgCommRate(agCommRateVO);
		status.setComplete();
		return "forward:/ag/agCommRate/list.do";
	}

}
