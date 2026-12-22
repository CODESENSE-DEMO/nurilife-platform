package kr.co.nurilife.common.login.service.impl;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.common.login.service.NlsLoginService;
import kr.co.nurilife.common.util.PasswordUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * @Class Name : NlsLoginServiceImpl.java
 * @Description : 공통 로그인 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     오지은        최초생성
 *
 * @author 누리생명 공통개발파트 (오지은)
 * @since 2018.03.05
 * @version 1.0
 */
@Service("nlsLoginService")
public class NlsLoginServiceImpl implements NlsLoginService {

	private static final Logger LOGGER = LoggerFactory.getLogger(NlsLoginServiceImpl.class);

	private static final int MAX_FAIL_CNT = 5;

	@Resource(name = "nlsLoginMapper")
	private NlsLoginMapper nlsLoginMapper;

	@Override
	public LoginVO login(String userId, String password, String ip) throws Exception {
		LoginVO user = nlsLoginMapper.selectUser(userId);
		if (user == null) {
			return null;
		}
		Integer failCnt = nlsLoginMapper.selectFailCnt(userId);
		if (failCnt != null && failCnt >= MAX_FAIL_CNT) {
			LOGGER.warn("잠긴 계정 로그인 시도 : {} / {}", userId, ip);
			return null;
		}
		if (!PasswordUtil.matches(password, user.getPassword())) {
			nlsLoginMapper.updateLoginFail(userId);
			return null;
		}
		Map<String, String> param = new HashMap<String, String>();
		param.put("userId", userId);
		param.put("ip", ip);
		nlsLoginMapper.updateLoginSuccess(param);
		user.setPassword(null);
		user.setIp(ip);
		return user;
	}
}
