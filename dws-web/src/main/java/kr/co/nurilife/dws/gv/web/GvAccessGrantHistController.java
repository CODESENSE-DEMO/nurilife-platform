package kr.co.nurilife.dws.gv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvAccessGrantHistService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantHistVO;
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
 * @Class Name : GvAccessGrantHistController.java
 * @Description : 데이터권한 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     최동욱         최초생성
 * @ 2018.06.02     신미경         CSR-2018-0015 금감원 지적사항 반영
 * @ 2024.08.27     김성훈         CSR-2024-0064 화면 항목 변경
 * @ 2024.12.19     장혜린         CSR-2024-0377 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvAccessGrantHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantHistController.class);

	/** GvAccessGrantHistService */
	@Resource(name = "gvAccessGrantHistService")
	private GvAccessGrantHistService gvAccessGrantHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 데이터권한 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gv/gvAccessGrantHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvAccessGrantHist/list.do")
	public String retrieveGvAccessGrantHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = gvAccessGrantHistService.retrieveGvAccessGrantHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = gvAccessGrantHistService.retrieveGvAccessGrantHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gv/gvAccessGrantHist/list";
	}

	/**
	 * 데이터권한 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvAccessGrantHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantHist/form.do")
	public String addGvAccessGrantHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("gvAccessGrantHistVO", new GvAccessGrantHistVO());
		return "gv/gvAccessGrantHist/form";
	}

	/**
	 * 데이터권한 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gv/gvAccessGrantHist/regist.do", method = RequestMethod.POST)
	public String addGvAccessGrantHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvAccessGrantHistVO gvAccessGrantHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvAccessGrantHistVO", gvAccessGrantHistVO);
			return "gv/gvAccessGrantHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvAccessGrantHistVO.setRegId(loginVO.getUserId());
		gvAccessGrantHistVO.setUpdId(loginVO.getUserId());

		gvAccessGrantHistService.registGvAccessGrantHist(gvAccessGrantHistVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantHist/list.do";
	}

	/**
	 * 데이터권한 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gv/gvAccessGrantHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantHist/detail.do")
	public String updateGvAccessGrantHistView(@RequestParam("sel_grantNo") String grantNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GvAccessGrantHistVO vo = new GvAccessGrantHistVO();
		vo.setGrantNo(grantNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 gvAccessGrantHistVO
		model.addAttribute(retrieveGvAccessGrantHist(vo, searchVO));
		return "gv/gvAccessGrantHist/form";
	}

	/**
	 * 데이터권한 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("gvAccessGrantHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public GvAccessGrantHistVO retrieveGvAccessGrantHist(GvAccessGrantHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return gvAccessGrantHistService.retrieveGvAccessGrantHist(vo);
	}

	/**
	 * 데이터권한 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantHist/modify.do")
	public String updateGvAccessGrantHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GvAccessGrantHistVO gvAccessGrantHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("gvAccessGrantHistVO", gvAccessGrantHistVO);
			return "gv/gvAccessGrantHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		gvAccessGrantHistVO.setUpdId(loginVO.getUserId());

		gvAccessGrantHistService.modifyGvAccessGrantHist(gvAccessGrantHistVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantHist/list.do";
	}

	/**
	 * 데이터권한 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gv/gvAccessGrantHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/gv/gvAccessGrantHist/remove.do")
	public String deleteGvAccessGrantHist(GvAccessGrantHistVO gvAccessGrantHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GvAccessGrantHist : " + gvAccessGrantHistVO.getGrantNo());
		gvAccessGrantHistService.removeGvAccessGrantHist(gvAccessGrantHistVO);
		status.setComplete();
		return "forward:/gv/gvAccessGrantHist/list.do";
	}

}
