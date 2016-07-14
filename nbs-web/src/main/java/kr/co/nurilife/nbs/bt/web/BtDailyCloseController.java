package kr.co.nurilife.nbs.bt.web;

import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.bt.service.BtDailyCloseService;
import kr.co.nurilife.nbs.cmm.util.CmmUtil;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @Class Name : BtDailyCloseController.java
 * @Description : 일마감 배치 수동 실행 (운영자용)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.07.04     권혁진        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2016.07.04
 * @version 1.0
 */
@Controller
public class BtDailyCloseController {

	@Resource(name = "btDailyCloseService")
	private BtDailyCloseService btDailyCloseService;

	@RequestMapping("/bt/runDailyClose.do")
	public String runDailyClose(@RequestParam(value = "baseDt", required = false) String baseDt, ModelMap model) throws Exception {
		Map<String, Object> summary = btDailyCloseService.runDailyClose(CmmUtil.nvl(baseDt, CmmUtil.getToday()));
		model.addAttribute("summary", summary);
		return "bt/dailyCloseResult";
	}
}
