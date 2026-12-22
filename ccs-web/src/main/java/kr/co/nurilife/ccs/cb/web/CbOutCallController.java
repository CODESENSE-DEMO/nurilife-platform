package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbOutCallService;
import kr.co.nurilife.ccs.cb.service.CbOutCallVO;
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
 * @Class Name : CbOutCallController.java
 * @Description : 아웃바운드콜 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     오지은         최초생성
 * @ 2019.08.26     김성훈         CSR-2019-0266 권한 체크 추가
 * @ 2020.06.08     한승우         CSR-2020-0672 차세대 전환 대응
 * @ 2021.12.18     장혜린         CSR-2021-0888 상품 개정 반영
 * @ 2022.06.06     권혁진         CSR-2022-0738 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbOutCallController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbOutCallController.class);

	/** CbOutCallService */
	@Resource(name = "cbOutCallService")
	private CbOutCallService cbOutCallService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 아웃바운드콜 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbOutCallList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbOutCallList.do")
	public String selectCbOutCallList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbOutCallService.selectCbOutCallList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbOutCallService.selectCbOutCallListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbOutCallList";
	}

	/**
	 * 아웃바운드콜 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbOutCallRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbOutCallView.do")
	public String addCbOutCallView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbOutCallVO", new CbOutCallVO());
		return "cb/cbOutCallRegister";
	}

	/**
	 * 아웃바운드콜을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbOutCallList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbOutCall.do", method = RequestMethod.POST)
	public String addCbOutCall(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbOutCallVO cbOutCallVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbOutCallVO", cbOutCallVO);
			return "cb/cbOutCallRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbOutCallVO.setRegId(loginVO.getUserId());
		cbOutCallVO.setUpdId(loginVO.getUserId());

		cbOutCallService.insertCbOutCall(cbOutCallVO);
		status.setComplete();
		return "forward:/cb/cbOutCallList.do";
	}

	/**
	 * 아웃바운드콜 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbOutCallRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbOutCallView.do")
	public String updateCbOutCallView(@RequestParam("sel_outCallNo") String outCallNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbOutCallVO vo = new CbOutCallVO();
		vo.setOutCallNo(outCallNo);
		// 변수명은 CoC 에 따라 cbOutCallVO
		model.addAttribute(selectCbOutCall(vo, searchVO));
		return "cb/cbOutCallRegister";
	}

	/**
	 * 아웃바운드콜을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbOutCallVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbOutCallVO selectCbOutCall(CbOutCallVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbOutCallService.selectCbOutCall(vo);
	}

	/**
	 * 아웃바운드콜을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbOutCallList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbOutCall.do")
	public String updateCbOutCall(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbOutCallVO cbOutCallVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbOutCallVO", cbOutCallVO);
			return "cb/cbOutCallRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbOutCallVO.setUpdId(loginVO.getUserId());

		cbOutCallService.updateCbOutCall(cbOutCallVO);
		status.setComplete();
		return "forward:/cb/cbOutCallList.do";
	}

	/**
	 * 아웃바운드콜을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbOutCallList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbOutCall.do")
	public String deleteCbOutCall(CbOutCallVO cbOutCallVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbOutCall : " + cbOutCallVO.getOutCallNo());
		cbOutCallService.deleteCbOutCall(cbOutCallVO);
		status.setComplete();
		return "forward:/cb/cbOutCallList.do";
	}

}
