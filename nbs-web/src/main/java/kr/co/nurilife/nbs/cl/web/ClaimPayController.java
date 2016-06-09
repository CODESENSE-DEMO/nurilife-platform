package kr.co.nurilife.nbs.cl.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cl.service.ClaimPayService;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @Class Name : ClaimPayController.java
 * @Description : 보험금 지급 계산/결정 Controller
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.06.13     신미경        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2016.06.13
 * @version 1.0
 */
@Controller
public class ClaimPayController {

	@Resource(name = "claimPayService")
	private ClaimPayService claimPayService;

	@RequestMapping("/cl/claimPay/calc.do")
	public String calc(@RequestParam("claimNo") String claimNo, ModelMap model) throws Exception {
		model.addAttribute("claimNo", claimNo);
		model.addAttribute("resultList", claimPayService.calcClaim(claimNo));
		return "cl/claimPay/calc";
	}

	@RequestMapping("/cl/claimPay/pay.do")
	public String pay(@RequestParam("claimNo") String claimNo, HttpSession session, ModelMap model) throws Exception {
		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		long total = claimPayService.payClaim(claimNo, loginVO);
		model.addAttribute("claimNo", claimNo);
		model.addAttribute("total", total);
		model.addAttribute("resultList", claimPayService.calcClaim(claimNo));
		return "cl/claimPay/calc";
	}
}
