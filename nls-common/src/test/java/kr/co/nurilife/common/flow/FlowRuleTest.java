package kr.co.nurilife.common.flow;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class FlowRuleTest {

	private final FlowRule rule = new FlowRule().state("01", "접수").state("02", "완료").action("finish", "02", "01");

	@Test
	public void 허용된_전이() {
		assertEquals("02", rule.next("finish", "01"));
		assertTrue(rule.isFinal("02"));
		assertFalse(rule.isFinal("01"));
	}

	@Test(expected = FlowException.class)
	public void 이미_완료된_건은_다시_완료할_수_없다() {
		rule.next("finish", "02");
	}
}
