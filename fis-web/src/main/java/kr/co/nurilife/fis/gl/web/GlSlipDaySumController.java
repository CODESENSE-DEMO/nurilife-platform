package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlSlipDaySumService;
import kr.co.nurilife.fis.gl.service.GlSlipDaySumVO;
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
 * @Class Name : GlSlipDaySumController.java
 * @Description : 회계전표 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     서준호         최초생성
 * @ 2016.01.06     권혁진         CSR-2016-0718 금감원 지적사항 반영
 * @ 2018.07.24     김성훈         CSR-2018-0690 정렬순서 변경
 * @ 2019.05.23     김성훈         CSR-2019-0125 성능 개선(인덱스 힌트 추가)
 * @ 2024.10.04     신미경         CSR-2024-0764 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlSlipDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlSlipDaySumController.class);

	/** GlSlipDaySumService */
	@Resource(name = "glSlipDaySumService")
	private GlSlipDaySumService glSlipDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 회계전표 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glSlipDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glSlipDaySumList.do")
	public String selectGlSlipDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glSlipDaySumService.selectGlSlipDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glSlipDaySumService.selectGlSlipDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glSlipDaySumList";
	}

	/**
	 * 회계전표 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glSlipDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlSlipDaySumView.do")
	public String addGlSlipDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glSlipDaySumVO", new GlSlipDaySumVO());
		return "gl/glSlipDaySumRegister";
	}

	/**
	 * 회계전표 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlSlipDaySum.do", method = RequestMethod.POST)
	public String addGlSlipDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlSlipDaySumVO glSlipDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glSlipDaySumVO", glSlipDaySumVO);
			return "gl/glSlipDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glSlipDaySumVO.setRegId(loginVO.getUserId());
		glSlipDaySumVO.setUpdId(loginVO.getUserId());

		glSlipDaySumService.insertGlSlipDaySum(glSlipDaySumVO);
		status.setComplete();
		return "forward:/gl/glSlipDaySumList.do";
	}

	/**
	 * 회계전표 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glSlipDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlSlipDaySumView.do")
	public String updateGlSlipDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_slipTypeCd") String slipTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlSlipDaySumVO vo = new GlSlipDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setSlipTypeCd(slipTypeCd);
		// 변수명은 CoC 에 따라 glSlipDaySumVO
		model.addAttribute(selectGlSlipDaySum(vo, searchVO));
		return "gl/glSlipDaySumRegister";
	}

	/**
	 * 회계전표 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glSlipDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlSlipDaySumVO selectGlSlipDaySum(GlSlipDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glSlipDaySumService.selectGlSlipDaySum(vo);
	}

	/**
	 * 회계전표 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlSlipDaySum.do")
	public String updateGlSlipDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlSlipDaySumVO glSlipDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glSlipDaySumVO", glSlipDaySumVO);
			return "gl/glSlipDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glSlipDaySumVO.setUpdId(loginVO.getUserId());

		glSlipDaySumService.updateGlSlipDaySum(glSlipDaySumVO);
		status.setComplete();
		return "forward:/gl/glSlipDaySumList.do";
	}

	/**
	 * 회계전표 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlSlipDaySum.do")
	public String deleteGlSlipDaySum(GlSlipDaySumVO glSlipDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlSlipDaySum : " + glSlipDaySumVO.getSumDt());
		glSlipDaySumService.deleteGlSlipDaySum(glSlipDaySumVO);
		status.setComplete();
		return "forward:/gl/glSlipDaySumList.do";
	}

}
