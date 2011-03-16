package kr.co.nurilife.nbs.sy.service.impl;

import java.security.MessageDigest;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cmm.service.LoginVO;
import kr.co.nurilife.nbs.cmm.util.CmmUtil;
import kr.co.nurilife.nbs.sy.service.SyLoginService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SyLoginServiceImpl.java
 * @Description : 로그인 처리 ServiceImpl
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     김성훈        최초생성
 * @ 2015.11.23     한승우        비밀번호 5회 오류 잠금 처리
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
@Service("syLoginService")
public class SyLoginServiceImpl extends EgovAbstractServiceImpl implements SyLoginService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyLoginServiceImpl.class);

	/** 비밀번호 오류 허용 횟수 */
	private static final int MAX_FAIL_CNT = 5;

	@Resource(name = "syLoginDAO")
	private SyLoginDAO syLoginDAO;

	@Override
	public LoginVO actionLogin(LoginVO vo) throws Exception {
		LoginVO userVO = syLoginDAO.selectLoginUser(vo.getUserId());
		if (userVO == null) {
			syLoginDAO.insertLoginHist(vo.getUserId(), vo.getIp(), "N");
			return null;
		}

		if (CmmUtil.toInt(syLoginDAO.selectPwdFailCnt(vo.getUserId())) >= MAX_FAIL_CNT) {
			LOGGER.warn("계정 잠금 상태 : " + vo.getUserId());
			return null;
		}

		String encPwd = encryptPassword(vo.getPassword());
		if (!encPwd.equals(userVO.getPassword())) {
			syLoginDAO.updatePwdFailCnt(vo.getUserId());
			syLoginDAO.insertLoginHist(vo.getUserId(), vo.getIp(), "N");
			return null;
		}

		syLoginDAO.resetPwdFailCnt(vo.getUserId());
		syLoginDAO.insertLoginHist(vo.getUserId(), vo.getIp(), "Y");
		userVO.setPassword(null);
		userVO.setIp(vo.getIp());
		return userVO;
	}

	@Override
	public void updateLogout(LoginVO vo) throws Exception {
		syLoginDAO.updateLogoutDt(vo.getUserId());
	}

	/**
	 * 비밀번호 단방향 암호화
	 */
	private String encryptPassword(String password) throws Exception {
		MessageDigest md = MessageDigest.getInstance("MD5");
		byte[] digest = md.digest(CmmUtil.nvl(password).getBytes("UTF-8"));
		StringBuilder sb = new StringBuilder();
		for (byte b : digest) {
			sb.append(String.format("%02x", b));
		}
		return sb.toString();
	}
}
