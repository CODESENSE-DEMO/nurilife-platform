package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcScheduleNotiService;
import kr.co.nurilife.sfa.ac.service.AcScheduleNotiVO;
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
 * @Class Name : AcScheduleNotiController.java
 * @Description : 영업일정 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     최동욱         최초생성
 * @ 2018.12.28     임재현         CSR-2018-0664 차세대 전환 대응
 * @ 2021.02.10     임재현         CSR-2021-0641 예외처리 보완
 * @ 2021.02.10     최동욱         CSR-2021-0218 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcScheduleNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleNotiController.class);

	/** AcScheduleNotiService */
	@Resource(name = "acScheduleNotiService")
	private AcScheduleNotiService acScheduleNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 영업일정 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acScheduleNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acScheduleNoti/list.do")
	public String retrieveAcScheduleNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acScheduleNotiService.retrieveAcScheduleNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acScheduleNotiService.retrieveAcScheduleNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acScheduleNoti/list";
	}

	/**
	 * 영업일정 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acScheduleNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleNoti/form.do")
	public String addAcScheduleNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acScheduleNotiVO", new AcScheduleNotiVO());
		return "ac/acScheduleNoti/form";
	}

	/**
	 * 영업일정 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acScheduleNoti/regist.do", method = RequestMethod.POST)
	public String addAcScheduleNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcScheduleNotiVO acScheduleNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acScheduleNotiVO", acScheduleNotiVO);
			return "ac/acScheduleNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acScheduleNotiVO.setRegId(loginVO.getUserId());
		acScheduleNotiVO.setUpdId(loginVO.getUserId());

		acScheduleNotiService.registAcScheduleNoti(acScheduleNotiVO);
		status.setComplete();
		return "forward:/ac/acScheduleNoti/list.do";
	}

	/**
	 * 영업일정 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acScheduleNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleNoti/detail.do")
	public String updateAcScheduleNotiView(@RequestParam("sel_scheduleNo") String scheduleNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcScheduleNotiVO vo = new AcScheduleNotiVO();
		vo.setScheduleNo(scheduleNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 acScheduleNotiVO
		model.addAttribute(retrieveAcScheduleNoti(vo, searchVO));
		return "ac/acScheduleNoti/form";
	}

	/**
	 * 영업일정 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acScheduleNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcScheduleNotiVO retrieveAcScheduleNoti(AcScheduleNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acScheduleNotiService.retrieveAcScheduleNoti(vo);
	}

	/**
	 * 영업일정 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleNoti/modify.do")
	public String updateAcScheduleNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcScheduleNotiVO acScheduleNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acScheduleNotiVO", acScheduleNotiVO);
			return "ac/acScheduleNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acScheduleNotiVO.setUpdId(loginVO.getUserId());

		acScheduleNotiService.modifyAcScheduleNoti(acScheduleNotiVO);
		status.setComplete();
		return "forward:/ac/acScheduleNoti/list.do";
	}

	/**
	 * 영업일정 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acScheduleNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acScheduleNoti/remove.do")
	public String deleteAcScheduleNoti(AcScheduleNotiVO acScheduleNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcScheduleNoti : " + acScheduleNotiVO.getScheduleNo());
		acScheduleNotiService.removeAcScheduleNoti(acScheduleNotiVO);
		status.setComplete();
		return "forward:/ac/acScheduleNoti/list.do";
	}

}
