package kr.co.nurilife.common.login.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.common.login.service.NlsLoginService;
import kr.co.nurilife.common.vo.LoginVO;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @Class Name : NlsLoginController.java
 * @Description : 공통 로그인/메인 Controller
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     김성훈        최초생성
 *
 * @author 누리생명 공통개발파트 (김성훈)
 * @since 2012.04.09
 * @version 1.0
 */
@Controller
public class NlsLoginController {

	@Resource(name = "nlsLoginService")
	private NlsLoginService nlsLoginService;

	@RequestMapping("/cmm/main.do")
	public String main() {
		return "cmm/main";
	}

	@RequestMapping("/cmm/login.do")
	public String loginView() {
		return "cmm/login";
	}

	@RequestMapping(value = "/cmm/actionLogin.do", method = RequestMethod.POST)
	public String actionLogin(@RequestParam("userId") String userId, @RequestParam("password") String password,
			HttpServletRequest request, ModelMap model) throws Exception {
		LoginVO loginVO = nlsLoginService.login(userId, password, request.getRemoteAddr());
		if (loginVO == null) {
			model.addAttribute("message", "아이디 또는 비밀번호가 올바르지 않거나 잠긴 계정입니다.");
			return "cmm/login";
		}
		// 세션 고정 방지 : 로그인 성공 시 세션을 새로 만든다
		request.getSession().invalidate();
		HttpSession session = request.getSession(true);
		session.setAttribute("loginVO", loginVO);
		return "redirect:/cmm/main.do";
	}

	@RequestMapping("/cmm/logout.do")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/cmm/login.do";
	}
}
