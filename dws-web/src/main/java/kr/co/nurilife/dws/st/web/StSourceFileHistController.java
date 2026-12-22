package kr.co.nurilife.dws.st.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StSourceFileHistService;
import kr.co.nurilife.dws.st.service.StSourceFileHistVO;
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
 * @Class Name : StSourceFileHistController.java
 * @Description : 원천파일 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     정수진         최초생성
 * @ 2019.03.05     권혁진         CSR-2019-0668 예외처리 보완
 * @ 2019.07.07     임재현         CSR-2019-0518 신규 상품 대응
 * @ 2022.01.27     최동욱         CSR-2022-0378 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StSourceFileHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileHistController.class);

	/** StSourceFileHistService */
	@Resource(name = "stSourceFileHistService")
	private StSourceFileHistService stSourceFileHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 원천파일 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "st/stSourceFileHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stSourceFileHist/list.do")
	public String retrieveStSourceFileHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = stSourceFileHistService.retrieveStSourceFileHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = stSourceFileHistService.retrieveStSourceFileHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "st/stSourceFileHist/list";
	}

	/**
	 * 원천파일 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stSourceFileHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileHist/form.do")
	public String addStSourceFileHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("stSourceFileHistVO", new StSourceFileHistVO());
		return "st/stSourceFileHist/form";
	}

	/**
	 * 원천파일 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/st/stSourceFileHist/regist.do", method = RequestMethod.POST)
	public String addStSourceFileHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StSourceFileHistVO stSourceFileHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stSourceFileHistVO", stSourceFileHistVO);
			return "st/stSourceFileHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stSourceFileHistVO.setRegId(loginVO.getUserId());
		stSourceFileHistVO.setUpdId(loginVO.getUserId());

		stSourceFileHistService.registStSourceFileHist(stSourceFileHistVO);
		status.setComplete();
		return "forward:/st/stSourceFileHist/list.do";
	}

	/**
	 * 원천파일 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "st/stSourceFileHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileHist/detail.do")
	public String updateStSourceFileHistView(@RequestParam("sel_srcFileNo") String srcFileNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		StSourceFileHistVO vo = new StSourceFileHistVO();
		vo.setSrcFileNo(srcFileNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 stSourceFileHistVO
		model.addAttribute(retrieveStSourceFileHist(vo, searchVO));
		return "st/stSourceFileHist/form";
	}

	/**
	 * 원천파일 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("stSourceFileHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public StSourceFileHistVO retrieveStSourceFileHist(StSourceFileHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return stSourceFileHistService.retrieveStSourceFileHist(vo);
	}

	/**
	 * 원천파일 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileHist/modify.do")
	public String updateStSourceFileHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, StSourceFileHistVO stSourceFileHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("stSourceFileHistVO", stSourceFileHistVO);
			return "st/stSourceFileHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		stSourceFileHistVO.setUpdId(loginVO.getUserId());

		stSourceFileHistService.modifyStSourceFileHist(stSourceFileHistVO);
		status.setComplete();
		return "forward:/st/stSourceFileHist/list.do";
	}

	/**
	 * 원천파일 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/st/stSourceFileHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/st/stSourceFileHist/remove.do")
	public String deleteStSourceFileHist(StSourceFileHistVO stSourceFileHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete StSourceFileHist : " + stSourceFileHistVO.getSrcFileNo());
		stSourceFileHistService.removeStSourceFileHist(stSourceFileHistVO);
		status.setComplete();
		return "forward:/st/stSourceFileHist/list.do";
	}

}
