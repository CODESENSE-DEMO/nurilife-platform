package kr.co.nurilife.nbs.cmm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cmm.service.CmmFileService;
import kr.co.nurilife.nbs.cmm.service.CmmFileVO;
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
 * @Class Name : CmmFileController.java
 * @Description : 첨부파일 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.07     조은비         최초생성
 * @ 2019.11.03     강민호         CSR-2019-0749 신규 상품 대응
 * @ 2023.12.25     한승우         CSR-2023-0153 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2011.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmmFileController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmmFileController.class);

	/** CmmFileService */
	@Resource(name = "cmmFileService")
	private CmmFileService cmmFileService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 첨부파일 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cmm/cmmFileList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cmm/cmmFileList.do")
	public String selectCmmFileList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmmFileService.selectCmmFileList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmmFileService.selectCmmFileListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cmm/cmmFileList";
	}

	/**
	 * 첨부파일 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cmm/cmmFileRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cmm/addCmmFileView.do", method = RequestMethod.GET)
	public String addCmmFileView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmmFileVO", new CmmFileVO());
		return "cmm/cmmFileRegister";
	}

	/**
	 * 첨부파일을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cmm/cmmFileList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cmm/addCmmFile.do", method = RequestMethod.POST)
	public String addCmmFile(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmmFileVO cmmFileVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmmFileVO", cmmFileVO);
			return "cmm/cmmFileRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmmFileVO.setRegId(loginVO.getUserId());
		cmmFileVO.setUpdId(loginVO.getUserId());

		cmmFileService.insertCmmFile(cmmFileVO);
		status.setComplete();
		return "forward:/cmm/cmmFileList.do";
	}

	/**
	 * 첨부파일 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cmm/cmmFileRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cmm/updateCmmFileView.do")
	public String updateCmmFileView(@RequestParam("sel_atchFileId") String atchFileId, @RequestParam("sel_fileSn") String fileSn, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmmFileVO vo = new CmmFileVO();
		vo.setAtchFileId(atchFileId);
		vo.setFileSn(fileSn);
		// 변수명은 CoC 에 따라 cmmFileVO
		model.addAttribute(selectCmmFile(vo, searchVO));
		return "cmm/cmmFileRegister";
	}

	/**
	 * 첨부파일을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmmFileVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmmFileVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmmFileVO selectCmmFile(CmmFileVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmmFileService.selectCmmFile(vo);
	}

	/**
	 * 첨부파일을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cmm/cmmFileList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cmm/updateCmmFile.do")
	public String updateCmmFile(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmmFileVO cmmFileVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmmFileVO", cmmFileVO);
			return "cmm/cmmFileRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmmFileVO.setUpdId(loginVO.getUserId());

		cmmFileService.updateCmmFile(cmmFileVO);
		status.setComplete();
		return "forward:/cmm/cmmFileList.do";
	}

	/**
	 * 첨부파일을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cmm/cmmFileList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cmm/deleteCmmFile.do")
	public String deleteCmmFile(CmmFileVO cmmFileVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmmFile : " + cmmFileVO.getAtchFileId());
		cmmFileService.deleteCmmFile(cmmFileVO);
		status.setComplete();
		return "forward:/cmm/cmmFileList.do";
	}

}
