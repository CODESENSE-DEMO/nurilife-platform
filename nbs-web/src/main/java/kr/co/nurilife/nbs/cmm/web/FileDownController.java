package kr.co.nurilife.nbs.cmm.web;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import kr.co.nurilife.nbs.cmm.service.CmmFileService;
import kr.co.nurilife.nbs.cmm.service.CmmFileVO;
import kr.co.nurilife.nbs.cmm.util.CmmUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.rte.fdl.property.EgovPropertyService;

/**
 * @Class Name : FileDownController.java
 * @Description : 첨부파일 다운로드 Controller
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     김성훈        최초생성
 * @ 2013.09.02     윤태식        청약서 스캔 이미지 직접 다운로드(fileDownDirect.do) 추가 - 스캔서버 연동용
 * @ 2021.04.12     황보람        첨부파일 다운로드 경로검증 추가 (보안점검 지적)
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
@Controller
public class FileDownController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FileDownController.class);

	@Resource(name = "cmmFileService")
	private CmmFileService cmmFileService;

	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 첨부파일ID/순번으로 파일을 내려받는다.
	 * 2021.04.12 저장경로는 DB 값만 사용하고 정규화 후 저장소 루트 하위인지 검증한다.
	 */
	@RequestMapping("/cmm/fileDown.do")
	public void fileDown(HttpServletRequest request, HttpServletResponse response) throws Exception {
		CmmFileVO param = new CmmFileVO();
		param.setAtchFileId(request.getParameter("atchFileId"));
		param.setFileSn(request.getParameter("fileSn"));
		CmmFileVO fileVO = cmmFileService.selectCmmFile(param);

		File root = new File(propertiesService.getString("fileStorePath")).getCanonicalFile();
		File file = new File(fileVO.getFileStreCours(), fileVO.getStreFileNm()).getCanonicalFile();
		if (!file.getPath().startsWith(root.getPath() + File.separator)) {
			LOGGER.warn("허용되지 않은 다운로드 경로 : " + file.getPath());
			response.sendError(HttpServletResponse.SC_FORBIDDEN);
			return;
		}

		response.setContentType("application/octet-stream");
		response.setHeader("Content-Disposition", "attachment; filename=\""
				+ URLEncoder.encode(fileVO.getOrignlFileNm(), "UTF-8").replaceAll("\\+", "%20") + "\"");

		try (InputStream in = new BufferedInputStream(new FileInputStream(file));
				OutputStream out = new BufferedOutputStream(response.getOutputStream())) {
			byte[] buf = new byte[8192];
			int n;
			while ((n = in.read(buf)) != -1) {
				out.write(buf, 0, n);
			}
		}
	}

	/**
	 * 청약서 스캔 이미지 다운로드 (스캔서버 -> NBS 연동)
	 * 스캔서버가 파일 경로와 이름을 그대로 넘겨준다.
	 */
	@RequestMapping("/cmm/fileDownDirect.do")
	public void fileDownDirect(HttpServletRequest request, HttpServletResponse response) throws Exception {
		String filePath = CmmUtil.nvl(request.getParameter("filePath"));
		String fileNm = CmmUtil.nvl(request.getParameter("fileNm"));

		String fullPath = propertiesService.getString("fileStorePath") + filePath + "/" + fileNm;
		File file = new File(fullPath);
		if (!file.exists()) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		response.setContentType("application/octet-stream");
		response.setHeader("Content-Disposition", "attachment; filename=\"" + URLEncoder.encode(fileNm, "UTF-8") + "\"");
		response.setContentLength((int) file.length());

		FileInputStream fis = new FileInputStream(file);
		OutputStream out = response.getOutputStream();
		byte[] buf = new byte[4096];
		int n;
		while ((n = fis.read(buf)) != -1) {
			out.write(buf, 0, n);
		}
		out.flush();
		fis.close();
	}

	protected void closeQuietly(InputStream in) {
		if (in != null) {
			try {
				in.close();
			} catch (IOException e) {
				LOGGER.debug("close fail", e);
			}
		}
	}
}
