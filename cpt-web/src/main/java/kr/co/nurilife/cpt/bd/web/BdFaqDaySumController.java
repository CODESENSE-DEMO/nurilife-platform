package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdFaqDaySumService;
import kr.co.nurilife.cpt.bd.service.BdFaqDaySumVO;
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
 * @Class Name : BdFaqDaySumController.java
 * @Description : 자주묻는질문 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     임재현         최초생성
 * @ 2020.02.06     김성훈         CSR-2020-0826 상품 개정 반영
 * @ 2022.02.07     서준호         CSR-2022-0207 정렬순서 변경
 * @ 2023.03.07     박지영         CSR-2023-0360 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdFaqDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdFaqDaySumController.class);

	/** BdFaqDaySumService */
	@Resource(name = "bdFaqDaySumService")
	private BdFaqDaySumService bdFaqDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 자주묻는질문 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdFaqDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdFaqDaySum/list.do")
	public String retrieveBdFaqDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdFaqDaySumService.retrieveBdFaqDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdFaqDaySumService.retrieveBdFaqDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdFaqDaySum/list";
	}

	/**
	 * 자주묻는질문 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdFaqDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqDaySum/form.do")
	public String addBdFaqDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdFaqDaySumVO", new BdFaqDaySumVO());
		return "bd/bdFaqDaySum/form";
	}

	/**
	 * 자주묻는질문 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaqDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdFaqDaySum/regist.do", method = RequestMethod.POST)
	public String addBdFaqDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdFaqDaySumVO bdFaqDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdFaqDaySumVO", bdFaqDaySumVO);
			return "bd/bdFaqDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdFaqDaySumVO.setRegId(loginVO.getUserId());
		bdFaqDaySumVO.setUpdId(loginVO.getUserId());

		bdFaqDaySumService.registBdFaqDaySum(bdFaqDaySumVO);
		status.setComplete();
		return "forward:/bd/bdFaqDaySum/list.do";
	}

	/**
	 * 자주묻는질문 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdFaqDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqDaySum/detail.do")
	public String updateBdFaqDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_categoryCd") String categoryCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdFaqDaySumVO vo = new BdFaqDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setCategoryCd(categoryCd);
		// 변수명은 CoC 에 따라 bdFaqDaySumVO
		model.addAttribute(retrieveBdFaqDaySum(vo, searchVO));
		return "bd/bdFaqDaySum/form";
	}

	/**
	 * 자주묻는질문 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdFaqDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdFaqDaySumVO retrieveBdFaqDaySum(BdFaqDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdFaqDaySumService.retrieveBdFaqDaySum(vo);
	}

	/**
	 * 자주묻는질문 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaqDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqDaySum/modify.do")
	public String updateBdFaqDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdFaqDaySumVO bdFaqDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdFaqDaySumVO", bdFaqDaySumVO);
			return "bd/bdFaqDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdFaqDaySumVO.setUpdId(loginVO.getUserId());

		bdFaqDaySumService.modifyBdFaqDaySum(bdFaqDaySumVO);
		status.setComplete();
		return "forward:/bd/bdFaqDaySum/list.do";
	}

	/**
	 * 자주묻는질문 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdFaqDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdFaqDaySum/remove.do")
	public String deleteBdFaqDaySum(BdFaqDaySumVO bdFaqDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdFaqDaySum : " + bdFaqDaySumVO.getSumDt());
		bdFaqDaySumService.removeBdFaqDaySum(bdFaqDaySumVO);
		status.setComplete();
		return "forward:/bd/bdFaqDaySum/list.do";
	}

}
