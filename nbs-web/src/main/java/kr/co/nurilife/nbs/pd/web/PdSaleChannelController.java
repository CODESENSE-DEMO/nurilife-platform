package kr.co.nurilife.nbs.pd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pd.service.PdSaleChannelService;
import kr.co.nurilife.nbs.pd.service.PdSaleChannelVO;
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
 * @Class Name : PdSaleChannelController.java
 * @Description : 판매채널 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.16     신미경         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2011.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PdSaleChannelController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdSaleChannelController.class);

	/** PdSaleChannelService */
	@Resource(name = "pdSaleChannelService")
	private PdSaleChannelService pdSaleChannelService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 판매채널 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pd/pdSaleChannelList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/pdSaleChannelList.do")
	public String selectPdSaleChannelList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pdSaleChannelService.selectPdSaleChannelList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pdSaleChannelService.selectPdSaleChannelListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pd/pdSaleChannelList";
	}

	/**
	 * 판매채널 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdSaleChannelRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdSaleChannelView.do", method = RequestMethod.GET)
	public String addPdSaleChannelView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pdSaleChannelVO", new PdSaleChannelVO());
		return "pd/pdSaleChannelRegister";
	}

	/**
	 * 판매채널을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdSaleChannelList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pd/addPdSaleChannel.do", method = RequestMethod.POST)
	public String addPdSaleChannel(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdSaleChannelVO pdSaleChannelVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdSaleChannelVO", pdSaleChannelVO);
			return "pd/pdSaleChannelRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdSaleChannelVO.setRegId(loginVO.getUserId());
		pdSaleChannelVO.setUpdId(loginVO.getUserId());

		pdSaleChannelService.insertPdSaleChannel(pdSaleChannelVO);
		status.setComplete();
		return "forward:/pd/pdSaleChannelList.do";
	}

	/**
	 * 판매채널 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pd/pdSaleChannelRegister"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdSaleChannelView.do")
	public String updatePdSaleChannelView(@RequestParam("sel_prodCd") String prodCd, @RequestParam("sel_channelCd") String channelCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PdSaleChannelVO vo = new PdSaleChannelVO();
		vo.setProdCd(prodCd);
		vo.setChannelCd(channelCd);
		// 변수명은 CoC 에 따라 pdSaleChannelVO
		model.addAttribute(selectPdSaleChannel(vo, searchVO));
		return "pd/pdSaleChannelRegister";
	}

	/**
	 * 판매채널을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdSaleChannelVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pdSaleChannelVO") - 조회한 정보
	 * @exception Exception
	 */
	public PdSaleChannelVO selectPdSaleChannel(PdSaleChannelVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pdSaleChannelService.selectPdSaleChannel(vo);
	}

	/**
	 * 판매채널을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdSaleChannelList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/updatePdSaleChannel.do")
	public String updatePdSaleChannel(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PdSaleChannelVO pdSaleChannelVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pdSaleChannelVO", pdSaleChannelVO);
			return "pd/pdSaleChannelRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pdSaleChannelVO.setUpdId(loginVO.getUserId());

		pdSaleChannelService.updatePdSaleChannel(pdSaleChannelVO);
		status.setComplete();
		return "forward:/pd/pdSaleChannelList.do";
	}

	/**
	 * 판매채널을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pd/pdSaleChannelList.do"
	 * @exception Exception
	 */
	@RequestMapping("/pd/deletePdSaleChannel.do")
	public String deletePdSaleChannel(PdSaleChannelVO pdSaleChannelVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PdSaleChannel : " + pdSaleChannelVO.getProdCd());
		pdSaleChannelService.deletePdSaleChannel(pdSaleChannelVO);
		status.setComplete();
		return "forward:/pd/pdSaleChannelList.do";
	}

}
