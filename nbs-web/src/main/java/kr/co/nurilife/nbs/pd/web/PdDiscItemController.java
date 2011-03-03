package kr.co.nurilife.nbs.pd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pd.service.PdDiscItemService;
import kr.co.nurilife.nbs.pd.service.PdDiscItemVO;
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
 * @Class Name : PdDiscItemController.java
 * @Description : 고지항목 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     신미경         최초생성
 * @ 2012.06.26     윤태식         CSR-2012-0794 권한 체크 추가
 * @ 2013.05.28     최동욱         CSR-2013-0595 컬럼 추가에 따른 수정
 * @ 2019.07.26     윤태식         CSR-2019-0285 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PdDiscItemController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdDiscItemController.class);

	/** PdDiscItemService */
	@Resource(name = "pdDiscItemService")
	private PdDiscItemService pdDiscItemService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고지항목 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pd/pdDiscItemList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/pdDiscItemList.do")
	public String selectPdDiscItemList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pdDiscItemService.selectPdDiscItemList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pdDiscItemService.selectPdDiscItemListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pd/pdDiscItemList";
	}

	/**
	 * 고지항목 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdDiscItemRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdDiscItemView.do", method = RequestMethod.GET)
	public String addPdDiscItemView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pdDiscItemVO", new PdDiscItemVO());
		return "pd/pdDiscItemRegister";
	}

	/**
	 * 고지항목을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdDiscItemList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdDiscItem.do", method = RequestMethod.POST)
	public String addPdDiscItem(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdDiscItemVO pdDiscItemVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdDiscItemVO", pdDiscItemVO);
			return "pd/pdDiscItemRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdDiscItemVO.setRegId(loginVO.getUserId());
		pdDiscItemVO.setUpdId(loginVO.getUserId());

		pdDiscItemService.insertPdDiscItem(pdDiscItemVO);
		status.setComplete();
		return "forward:/pd/pdDiscItemList.do";
	}

	/**
	 * 고지항목 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdDiscItemRegister"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdDiscItemView.do")
	public String updatePdDiscItemView(@RequestParam("sel_discItemCd") String discItemCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PdDiscItemVO vo = new PdDiscItemVO();
		vo.setDiscItemCd(discItemCd);
		// 변수명은 CoC 에 따라 pdDiscItemVO
		model.addAttribute(selectPdDiscItem(vo, searchVO));
		return "pd/pdDiscItemRegister";
	}

	/**
	 * 고지항목을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdDiscItemVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pdDiscItemVO") - 조회한 정보
	 * @exception Exception
	 */
	public PdDiscItemVO selectPdDiscItem(PdDiscItemVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pdDiscItemService.selectPdDiscItem(vo);
	}

	/**
	 * 고지항목을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdDiscItemList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdDiscItem.do")
	public String updatePdDiscItem(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdDiscItemVO pdDiscItemVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdDiscItemVO", pdDiscItemVO);
			return "pd/pdDiscItemRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdDiscItemVO.setUpdId(loginVO.getUserId());

		pdDiscItemService.updatePdDiscItem(pdDiscItemVO);
		status.setComplete();
		return "forward:/pd/pdDiscItemList.do";
	}

	/**
	 * 고지항목을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdDiscItemList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/deletePdDiscItem.do")
	public String deletePdDiscItem(PdDiscItemVO pdDiscItemVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PdDiscItem : " + pdDiscItemVO.getDiscItemCd());
		pdDiscItemService.deletePdDiscItem(pdDiscItemVO);
		status.setComplete();
		return "forward:/pd/pdDiscItemList.do";
	}

}
