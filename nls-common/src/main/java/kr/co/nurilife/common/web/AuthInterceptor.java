package kr.co.nurilife.common.web;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

/**
 * @Class Name : AuthInterceptor.java
 * @Description : 로그인 세션 체크 인터셉터
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     김성훈        최초생성
 * @ 2012.10.04     이정민        AJAX 요청 시 401 응답 처리
 *
 * @author 누리생명 공통개발파트
 * @since 2011.03.02
 * @version 1.0
 */
public class AuthInterceptor extends HandlerInterceptorAdapter {

	private static final Logger LOGGER = LoggerFactory.getLogger(AuthInterceptor.class);

	private List<String> excludeUrls;

	public void setExcludeUrls(List<String> excludeUrls) {
		this.excludeUrls = excludeUrls;
	}

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		String uri = request.getRequestURI().substring(request.getContextPath().length());
		if (excludeUrls != null && excludeUrls.contains(uri)) {
			return true;
		}

		LoginVO loginVO = (LoginVO) request.getSession().getAttribute("loginVO");
		if (loginVO == null) {
			LOGGER.debug("미로그인 접근 : " + uri);
			if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
				response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
			} else {
				response.sendRedirect(request.getContextPath() + "/cmm/login.do");
			}
			return false;
		}
		return true;
	}
}
