package kr.co.nurilife.nbs.sy.service.impl;

import java.util.HashMap;
import java.util.Map;

import kr.co.nurilife.nbs.cmm.service.LoginVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SyLoginDAO.java
 * @Description : 로그인 DAO
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     김성훈        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
@Repository("syLoginDAO")
public class SyLoginDAO extends EgovAbstractMapper {

	public LoginVO selectLoginUser(String userId) throws Exception {
		return (LoginVO) selectOne("syLoginDAO.selectLoginUser", userId);
	}

	public String selectPwdFailCnt(String userId) throws Exception {
		return (String) selectOne("syLoginDAO.selectPwdFailCnt", userId);
	}

	public void updatePwdFailCnt(String userId) throws Exception {
		update("syLoginDAO.updatePwdFailCnt", userId);
	}

	public void resetPwdFailCnt(String userId) throws Exception {
		update("syLoginDAO.resetPwdFailCnt", userId);
	}

	public void updateLogoutDt(String userId) throws Exception {
		update("syLoginDAO.updateLogoutDt", userId);
	}

	public void insertLoginHist(String userId, String ip, String successAt) throws Exception {
		Map<String, String> param = new HashMap<String, String>();
		param.put("userId", userId);
		param.put("loginIp", ip);
		param.put("loginSuccesAt", successAt);
		insert("syLoginDAO.insertLoginHist", param);
	}
}
