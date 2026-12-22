package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyCertIssueDaySumService;
import kr.co.nurilife.cpt.my.service.MyCertIssueDaySumVO;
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
 * @Class Name : MyCertIssueDaySumController.java
 * @Description : 증명서발급 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     김성훈         최초생성
 * @ 2021.12.28     최동욱         CSR-2021-0843 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyCertIssueDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueDaySumController.class);

	/** MyCertIssueDaySumService */
	@Resource(name = "myCertIssueDaySumService")
	private MyCertIssueDaySumService myCertIssueDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 증명서발급 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/myCertIssueDaySum/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myCertIssueDaySum/list.do")
	public String retrieveMyCertIssueDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = myCertIssueDaySumService.retrieveMyCertIssueDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = myCertIssueDaySumService.retrieveMyCertIssueDaySumListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/myCertIssueDaySum/list";
	}

	/**
	 * 증명서발급 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myCertIssueDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueDaySum/form.do")
	public String addMyCertIssueDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("myCertIssueDaySumVO", new MyCertIssueDaySumVO());
		return "my/myCertIssueDaySum/form";
	}

	/**
	 * 증명서발급 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myCertIssueDaySum/regist.do", method = RequestMethod.POST)
	public String addMyCertIssueDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyCertIssueDaySumVO myCertIssueDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myCertIssueDaySumVO", myCertIssueDaySumVO);
			return "my/myCertIssueDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myCertIssueDaySumVO.setRegId(loginVO.getUserId());
		myCertIssueDaySumVO.setUpdId(loginVO.getUserId());

		myCertIssueDaySumService.registMyCertIssueDaySum(myCertIssueDaySumVO);
		status.setComplete();
		return "forward:/my/myCertIssueDaySum/list.do";
	}

	/**
	 * 증명서발급 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myCertIssueDaySum/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueDaySum/detail.do")
	public String updateMyCertIssueDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_certTypeCd") String certTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MyCertIssueDaySumVO vo = new MyCertIssueDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setCertTypeCd(certTypeCd);
		// 변수명은 CoC 에 따라 myCertIssueDaySumVO
		model.addAttribute(retrieveMyCertIssueDaySum(vo, searchVO));
		return "my/myCertIssueDaySum/form";
	}

	/**
	 * 증명서발급 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("myCertIssueDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public MyCertIssueDaySumVO retrieveMyCertIssueDaySum(MyCertIssueDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return myCertIssueDaySumService.retrieveMyCertIssueDaySum(vo);
	}

	/**
	 * 증명서발급 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueDaySum/modify.do")
	public String updateMyCertIssueDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyCertIssueDaySumVO myCertIssueDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myCertIssueDaySumVO", myCertIssueDaySumVO);
			return "my/myCertIssueDaySum/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myCertIssueDaySumVO.setUpdId(loginVO.getUserId());

		myCertIssueDaySumService.modifyMyCertIssueDaySum(myCertIssueDaySumVO);
		status.setComplete();
		return "forward:/my/myCertIssueDaySum/list.do";
	}

	/**
	 * 증명서발급 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueDaySum/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueDaySum/remove.do")
	public String deleteMyCertIssueDaySum(MyCertIssueDaySumVO myCertIssueDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MyCertIssueDaySum : " + myCertIssueDaySumVO.getSumDt());
		myCertIssueDaySumService.removeMyCertIssueDaySum(myCertIssueDaySumVO);
		status.setComplete();
		return "forward:/my/myCertIssueDaySum/list.do";
	}

}
