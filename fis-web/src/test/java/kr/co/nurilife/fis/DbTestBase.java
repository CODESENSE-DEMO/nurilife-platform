package kr.co.nurilife.fis;

import kr.co.nurilife.common.vo.LoginVO;

import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.AbstractTransactionalJUnit4SpringContextTests;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/** H2 + 실제 스프링 설정으로 도는 테스트의 부모. 테스트가 끝나면 롤백된다. */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath*:egovframework/spring/context-*.xml")
public abstract class DbTestBase extends AbstractTransactionalJUnit4SpringContextTests {

	protected LoginVO user(String userId) {
		LoginVO user = new LoginVO();
		user.setUserId(userId);
		user.setUserNm(userId);
		user.setIp("10.20.1.1");
		return user;
	}
}
