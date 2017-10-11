package kr.co.nurilife.nbs.uw.web;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cmm.service.LoginVO;
import kr.co.nurilife.nbs.cmm.util.CmmUtil;
import kr.co.nurilife.nbs.uw.service.UwJudgeService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @Class Name : UwJudgeController.java
 * @Description : 심사팀 화면 (심사대기 목록, 심사 승인)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.10.16     정수진        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2017.10.16
 * @version 1.0
 */
@Controller
public class UwJudgeController {

	@Resource(name = "uwJudgeService")
	private UwJudgeService uwJudgeService;

	@RequestMapping("/uw/judgeWaitList.do")
	public String judgeWaitList(@RequestParam(value = "prodCd", required = false) String prodCd, HttpSession session,
			ModelMap model) throws Exception {
		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("prodCd", CmmUtil.nvl(prodCd));
		if (CmmUtil.isEmpty(loginVO.getUwGradeCd())) {
			param.put("branchCd", loginVO.getBranchCd());
		}
		model.addAttribute("resultList", uwJudgeService.selectJudgeWaitList(param));
		return "uw/judgeWaitList";
	}

	@RequestMapping("/uw/approveJudge.do")
	public String approveJudge(@RequestParam("contNo") String contNo, HttpSession session) throws Exception {
		uwJudgeService.approveJudge(contNo, (LoginVO) session.getAttribute("loginVO"));
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}
}
