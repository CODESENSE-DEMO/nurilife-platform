package kr.co.nurilife.nbs.cmm.web;

import java.io.OutputStream;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import kr.co.nurilife.nbs.cmm.service.impl.CmmDAO;
import kr.co.nurilife.nbs.cmm.util.CmmUtil;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @Class Name : CmmExcelController.java
 * @Description : 공통코드 엑셀 다운로드
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.02.08     조은비        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2017.02.08
 * @version 1.0
 */
@Controller
public class CmmExcelController {

	@Resource(name = "cmmDAO")
	private CmmDAO cmmDAO;

	@RequestMapping("/cmm/codeExcelDown.do")
	public void codeExcelDown(HttpServletRequest request, HttpServletResponse response) throws Exception {
		List<Map<String, Object>> list = cmmDAO.selectCodeDetailList(CmmUtil.nvl(request.getParameter("codeId")));

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"code.xls\"");

		try (HSSFWorkbook wb = new HSSFWorkbook(); OutputStream out = response.getOutputStream()) {
			Sheet sheet = wb.createSheet("코드");
			Row head = sheet.createRow(0);
			head.createCell(0).setCellValue("코드그룹");
			head.createCell(1).setCellValue("코드");
			head.createCell(2).setCellValue("코드명");
			int r = 1;
			for (Map<String, Object> m : list) {
				Row row = sheet.createRow(r++);
				row.createCell(0).setCellValue(CmmUtil.nvl(m.get("codeId")));
				row.createCell(1).setCellValue(CmmUtil.nvl(m.get("code")));
				row.createCell(2).setCellValue(CmmUtil.nvl(m.get("codeNm")));
			}
			wb.write(out);
		}
	}
}
