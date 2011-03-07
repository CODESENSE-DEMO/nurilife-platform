package kr.co.nurilife.nbs.cs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cs.service.CsCustAddrService;
import kr.co.nurilife.nbs.cs.service.CsCustAddrVO;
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
 * @Class Name : CsCustAddrController.java
 * @Description : 고객주소 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.12     윤태식         최초생성
 * @ 2014.11.07     장혜린         CSR-2014-0101 조회조건 추가
 * @ 2014.12.20     장혜린         CSR-2014-0272 화면 항목 변경
 * @ 2018.02.22     장혜린         CSR-2018-0815 화면 항목 변경
 * @ 2018.12.26     박지영         CSR-2018-0803 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2011.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CsCustAddrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CsCustAddrController.class);

	/** CsCustAddrService */
	@Resource(name = "csCustAddrService")
	private CsCustAddrService csCustAddrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객주소 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cs/csCustAddrList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/csCustAddrList.do")
	public String selectCsCustAddrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = csCustAddrService.selectCsCustAddrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = csCustAddrService.selectCsCustAddrListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cs/csCustAddrList";
	}

	/**
	 * 고객주소 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cs/csCustAddrRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/addCsCustAddrView.do", method = RequestMethod.GET)
	public String addCsCustAddrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("csCustAddrVO", new CsCustAddrVO());
		return "cs/csCustAddrRegister";
	}

	/**
	 * 고객주소을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustAddrList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/addCsCustAddr.do", method = RequestMethod.POST)
	public String addCsCustAddr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CsCustAddrVO csCustAddrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("csCustAddrVO", csCustAddrVO);
			return "cs/csCustAddrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		csCustAddrVO.setRegId(loginVO.getUserId());
		csCustAddrVO.setUpdId(loginVO.getUserId());

		csCustAddrService.insertCsCustAddr(csCustAddrVO);
		status.setComplete();
		return "forward:/cs/csCustAddrList.do";
	}

	/**
	 * 고객주소 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cs/csCustAddrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cs/updateCsCustAddrView.do")
	public String updateCsCustAddrView(@RequestParam("sel_custNo") String custNo, @RequestParam("sel_addrSeq") String addrSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CsCustAddrVO vo = new CsCustAddrVO();
		vo.setCustNo(custNo);
		vo.setAddrSeq(addrSeq);
		// 변수명은 CoC 에 따라 csCustAddrVO
		model.addAttribute(selectCsCustAddr(vo, searchVO));
		return "cs/csCustAddrRegister";
	}

	/**
	 * 고객주소을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustAddrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("csCustAddrVO") - 조회한 정보
	 * @exception Exception
	 */
	public CsCustAddrVO selectCsCustAddr(CsCustAddrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return csCustAddrService.selectCsCustAddr(vo);
	}

	/**
	 * 고객주소을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustAddrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cs/updateCsCustAddr.do")
	public String updateCsCustAddr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CsCustAddrVO csCustAddrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("csCustAddrVO", csCustAddrVO);
			return "cs/csCustAddrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		csCustAddrVO.setUpdId(loginVO.getUserId());

		csCustAddrService.updateCsCustAddr(csCustAddrVO);
		status.setComplete();
		return "forward:/cs/csCustAddrList.do";
	}

	/**
	 * 고객주소을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustAddrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cs/deleteCsCustAddr.do")
	public String deleteCsCustAddr(CsCustAddrVO csCustAddrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CsCustAddr : " + csCustAddrVO.getCustNo());
		csCustAddrService.deleteCsCustAddr(csCustAddrVO);
		status.setComplete();
		return "forward:/cs/csCustAddrList.do";
	}

}
