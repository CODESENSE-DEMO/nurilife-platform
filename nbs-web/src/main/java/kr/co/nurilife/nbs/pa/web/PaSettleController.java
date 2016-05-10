package kr.co.nurilife.nbs.pa.web;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cmm.util.CmmUtil;
import kr.co.nurilife.nbs.pa.service.PaSettleService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @Class Name : PaSettleController.java
 * @Description : 계약유지 정산 조회 Controller (해약/만기/부활)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.13     신미경         최초생성
 * @ 2017.06.23     한승우         CSR-2017-0358 차세대 전환 대응
 * @ 2019.08.23     강민호         CSR-2019-0027 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2016.05.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaSettleController {

	@Resource(name = "paSettleService")
	private PaSettleService paSettleService;

	/**
	 * 해약환급금 조회 (콜센터/영업점 상담 화면)
	 */
	@RequestMapping("/pa/settle/surrender.do")
	public String surrender(@RequestParam("contNo") String contNo, @RequestParam(value = "baseDt", required = false) String baseDt,
			ModelMap model) throws Exception {
		model.addAttribute("result", paSettleService.calcSurrender(contNo, CmmUtil.nvl(baseDt, CmmUtil.getToday())));
		return "pa/settle/settleResult";
	}

	@RequestMapping("/pa/settle/maturity.do")
	public String maturity(@RequestParam("contNo") String contNo, ModelMap model) throws Exception {
		model.addAttribute("result", paSettleService.calcMaturity(contNo));
		return "pa/settle/settleResult";
	}

	@RequestMapping("/pa/settle/revival.do")
	public String revival(@RequestParam("contNo") String contNo, @RequestParam("fromDt") String fromDt, ModelMap model)
			throws Exception {
		model.addAttribute("result", paSettleService.calcRevival(contNo, fromDt));
		return "pa/settle/settleResult";
	}
}
