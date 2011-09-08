package kr.co.nurilife.nbs.extif;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import java.lang.reflect.Method;

import org.junit.Test;

/**
 * 전체 전문 인코딩 -> 디코딩 -> 재인코딩 왕복 테스트
 */
public class IfMsgRoundTripTest {

	@Test
	public void testAllMessages() throws Exception {
		for (String code : IfMsgFactory.CODES) {
			IfMsgBase msg = IfMsgFactory.create(code);
			int i = 0;
			for (Method m : msg.getClass().getDeclaredMethods()) {
				if (m.getName().startsWith("set") && m.getParameterTypes().length == 1 && m.getParameterTypes()[0] == String.class) {
					m.invoke(msg, String.valueOf(++i % 10));
				}
			}
			byte[] first = msg.encode();
			assertEquals(code, IfMsgBase.HEADER_LEN + msg.getBodyLen(), first.length);
			IfMsgBase copy = IfMsgFactory.create(code);
			copy.decode(first);
			assertArrayEquals(code, first, copy.encode());
		}
	}

	@Test
	public void testKoreanPadding() {
		byte[] b = new byte[10];
		IfFieldUtil.putAN(b, 0, 10, "홍길동");
		assertEquals("홍길동", IfFieldUtil.getAN(b, 0, 10));
		IfFieldUtil.putN(b, 0, 10, "1,234");
		assertEquals("0000001234", IfFieldUtil.getN(b, 0, 10));
	}
}
