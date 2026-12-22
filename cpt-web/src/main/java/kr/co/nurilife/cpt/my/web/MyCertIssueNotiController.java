package kr.co.nurilife.cpt.my.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MyCertIssueNotiService;
import kr.co.nurilife.cpt.my.service.MyCertIssueNotiVO;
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
 * @Class Name : MyCertIssueNotiController.java
 * @Description : 증명서발급 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     최동욱         최초생성
 * @ 2020.03.24     황보람         CSR-2020-0802 권한 체크 추가
 * @ 2020.05.13     권혁진         CSR-2020-0078 상품 개정 반영
 * @ 2024.06.27     서준호         CSR-2024-0348 신규 상품 대응
 * @ 2024.11.06     장혜린         CSR-2024-0321 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MyCertIssueNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueNotiController.class);

	/** MyCertIssueNotiService */
	@Resource(name = "myCertIssueNotiService")
	private MyCertIssueNotiService myCertIssueNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 증명서발급 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "my/myCertIssueNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myCertIssueNoti/list.do")
	public String retrieveMyCertIssueNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = myCertIssueNotiService.retrieveMyCertIssueNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = myCertIssueNotiService.retrieveMyCertIssueNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "my/myCertIssueNoti/list";
	}

	/**
	 * 증명서발급 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myCertIssueNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueNoti/form.do")
	public String addMyCertIssueNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("myCertIssueNotiVO", new MyCertIssueNotiVO());
		return "my/myCertIssueNoti/form";
	}

	/**
	 * 증명서발급 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/my/myCertIssueNoti/regist.do", method = RequestMethod.POST)
	public String addMyCertIssueNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyCertIssueNotiVO myCertIssueNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myCertIssueNotiVO", myCertIssueNotiVO);
			return "my/myCertIssueNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myCertIssueNotiVO.setRegId(loginVO.getUserId());
		myCertIssueNotiVO.setUpdId(loginVO.getUserId());

		myCertIssueNotiService.registMyCertIssueNoti(myCertIssueNotiVO);
		status.setComplete();
		return "forward:/my/myCertIssueNoti/list.do";
	}

	/**
	 * 증명서발급 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "my/myCertIssueNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueNoti/detail.do")
	public String updateMyCertIssueNotiView(@RequestParam("sel_certNo") String certNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		MyCertIssueNotiVO vo = new MyCertIssueNotiVO();
		vo.setCertNo(certNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 myCertIssueNotiVO
		model.addAttribute(retrieveMyCertIssueNoti(vo, searchVO));
		return "my/myCertIssueNoti/form";
	}

	/**
	 * 증명서발급 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("myCertIssueNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public MyCertIssueNotiVO retrieveMyCertIssueNoti(MyCertIssueNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return myCertIssueNotiService.retrieveMyCertIssueNoti(vo);
	}

	/**
	 * 증명서발급 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueNoti/modify.do")
	public String updateMyCertIssueNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, MyCertIssueNotiVO myCertIssueNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("myCertIssueNotiVO", myCertIssueNotiVO);
			return "my/myCertIssueNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		myCertIssueNotiVO.setUpdId(loginVO.getUserId());

		myCertIssueNotiService.modifyMyCertIssueNoti(myCertIssueNotiVO);
		status.setComplete();
		return "forward:/my/myCertIssueNoti/list.do";
	}

	/**
	 * 증명서발급 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/my/myCertIssueNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/my/myCertIssueNoti/remove.do")
	public String deleteMyCertIssueNoti(MyCertIssueNotiVO myCertIssueNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete MyCertIssueNoti : " + myCertIssueNotiVO.getCertNo());
		myCertIssueNotiService.removeMyCertIssueNoti(myCertIssueNotiVO);
		status.setComplete();
		return "forward:/my/myCertIssueNoti/list.do";
	}

}
