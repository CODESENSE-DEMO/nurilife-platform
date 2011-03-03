package kr.co.nurilife.nbs.cmm.web;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import kr.co.nurilife.nbs.cmm.service.impl.CmmStatDAO;
import kr.co.nurilife.nbs.cmm.util.CmmUtil;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @Class Name : CmmStatController.java
 * @Description : 통계 리포트 Controller
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.07     권혁진         최초생성
 * @ 2013.11.19     조은비         CSR-2013-0758 차세대 전환 대응
 * @ 2022.05.13     오지은         CSR-2022-0372 권한 체크 추가
 * @ 2024.12.26     한승우         CSR-2024-0886 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2011.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmmStatController {

	@Resource(name = "cmmStatDAO")
	private CmmStatDAO cmmStatDAO;

	/**
	 * 월간 상품별 실적 리포트. 정렬은 화면 컬럼 헤더 클릭 값(sortColumn)을 그대로 쓴다.
	 */
	@RequestMapping("/cmm/stat/monthlyReport.do")
	public String monthlyReport(HttpServletRequest request, ModelMap model) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("baseYm", CmmUtil.nvl(request.getParameter("baseYm"), CmmUtil.getToday().substring(0, 6)));
		param.put("catNm", CmmUtil.nvl(request.getParameter("catNm")));
		param.put("sortColumn", CmmUtil.nvl(request.getParameter("sortColumn"), "PROD_CD"));
		model.addAttribute("resultList", cmmStatDAO.selectMonthlyReport(param));
		model.addAttribute("param", param);
		return "cmm/stat/monthlyReport";
	}
}
