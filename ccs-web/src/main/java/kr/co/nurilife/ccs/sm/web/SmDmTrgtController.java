package kr.co.nurilife.ccs.sm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.sm.service.SmDmTrgtService;
import kr.co.nurilife.ccs.sm.service.SmDmTrgtVO;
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
 * @Class Name : SmDmTrgtController.java
 * @Description : 우편발송 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     박지영         최초생성
 * @ 2019.08.09     황보람         CSR-2019-0030 불필요 로그 정리
 * @ 2021.02.18     박지영         CSR-2021-0173 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class SmDmTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmTrgtController.class);

	/** SmDmTrgtService */
	@Resource(name = "smDmTrgtService")
	private SmDmTrgtService smDmTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 우편발송 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sm/smDmTrgtList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/smDmTrgtList.do")
	public String selectSmDmTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = smDmTrgtService.selectSmDmTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = smDmTrgtService.selectSmDmTrgtListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sm/smDmTrgtList";
	}

	/**
	 * 우편발송 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smDmTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/addSmDmTrgtView.do")
	public String addSmDmTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("smDmTrgtVO", new SmDmTrgtVO());
		return "sm/smDmTrgtRegister";
	}

	/**
	 * 우편발송 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sm/addSmDmTrgt.do", method = RequestMethod.POST)
	public String addSmDmTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmDmTrgtVO smDmTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smDmTrgtVO", smDmTrgtVO);
			return "sm/smDmTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smDmTrgtVO.setRegId(loginVO.getUserId());
		smDmTrgtVO.setUpdId(loginVO.getUserId());

		smDmTrgtService.insertSmDmTrgt(smDmTrgtVO);
		status.setComplete();
		return "forward:/sm/smDmTrgtList.do";
	}

	/**
	 * 우편발송 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sm/smDmTrgtRegister"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmDmTrgtView.do")
	public String updateSmDmTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		SmDmTrgtVO vo = new SmDmTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 smDmTrgtVO
		model.addAttribute(selectSmDmTrgt(vo, searchVO));
		return "sm/smDmTrgtRegister";
	}

	/**
	 * 우편발송 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("smDmTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public SmDmTrgtVO selectSmDmTrgt(SmDmTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return smDmTrgtService.selectSmDmTrgt(vo);
	}

	/**
	 * 우편발송 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/updateSmDmTrgt.do")
	public String updateSmDmTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, SmDmTrgtVO smDmTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("smDmTrgtVO", smDmTrgtVO);
			return "sm/smDmTrgtRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		smDmTrgtVO.setUpdId(loginVO.getUserId());

		smDmTrgtService.updateSmDmTrgt(smDmTrgtVO);
		status.setComplete();
		return "forward:/sm/smDmTrgtList.do";
	}

	/**
	 * 우편발송 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sm/smDmTrgtList.do"
	 * @exception Exception
	 */
	@RequestMapping("/sm/deleteSmDmTrgt.do")
	public String deleteSmDmTrgt(SmDmTrgtVO smDmTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete SmDmTrgt : " + smDmTrgtVO.getExtrDt());
		smDmTrgtService.deleteSmDmTrgt(smDmTrgtVO);
		status.setComplete();
		return "forward:/sm/smDmTrgtList.do";
	}

}
