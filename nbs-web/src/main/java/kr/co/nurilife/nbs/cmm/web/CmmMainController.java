package kr.co.nurilife.nbs.cmm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cmm.service.LoginVO;
import kr.co.nurilife.nbs.sy.service.SyLoginService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 * @Class Name : CmmMainController.java
 * @Description : 메인/로그인/로그아웃 Controller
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
@Controller
public class CmmMainController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmmMainController.class);

	@Resource(name = "syLoginService")
	private SyLoginService syLoginService;

	@RequestMapping("/cmm/main.do")
	public String main(ModelMap model) throws Exception {
		return "cmm/main";
	}

	@RequestMapping("/cmm/login.do")
	public String loginView(@ModelAttribute("loginVO") LoginVO loginVO, ModelMap model) throws Exception {
		return "cmm/login";
	}

	@RequestMapping(value = "/cmm/actionLogin.do", method = RequestMethod.POST)
	public String actionLogin(@ModelAttribute("loginVO") LoginVO loginVO, HttpServletRequest request, ModelMap model) throws Exception {
		loginVO.setIp(request.getRemoteAddr());
		LoginVO resultVO = syLoginService.actionLogin(loginVO);

		if (resultVO == null) {
			model.addAttribute("message", "아이디 또는 비밀번호가 올바르지 않습니다.");
			return "cmm/login";
		}

		HttpSession session = request.getSession();
		session.setAttribute("loginVO", resultVO);
		LOGGER.info("login : " + resultVO.getUserId() + " / " + resultVO.getIp());
		return "redirect:/cmm/main.do";
	}

	@RequestMapping("/cmm/logout.do")
	public String logout(HttpServletRequest request) throws Exception {
		LoginVO loginVO = (LoginVO) request.getSession().getAttribute("loginVO");
		if (loginVO != null) {
			syLoginService.updateLogout(loginVO);
		}
		request.getSession().invalidate();
		return "redirect:/cmm/login.do";
	}
}
