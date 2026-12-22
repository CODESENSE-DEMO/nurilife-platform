package kr.co.nurilife.dws.core;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * 지표 산식 계산기. 예) (신계약건수 - 철회건수) / 신계약건수 * 100
 * 0 으로 나누면 0 으로 본다 (분모가 없는 조직도 화면에 나와야 한다).
 */
public class KpiFormula {

	private final String expr;
	private final Set<String> variables = new TreeSet<String>();
	private int pos;
	private Map<String, BigDecimal> values;

	public KpiFormula(String expr) {
		this.expr = expr;
		run(null);
	}

	/** 산식에 쓰인 변수 이름 */
	public Set<String> getVariables() {
		return new TreeSet<String>(variables);
	}

	public synchronized BigDecimal eval(Map<String, BigDecimal> input) {
		return run(input);
	}

	/** input 이 null 이면 문법만 확인한다. */
	private BigDecimal run(Map<String, BigDecimal> input) {
		pos = 0;
		values = input;
		BigDecimal result = sum();
		skip();
		if (pos < expr.length()) {
			throw error("알 수 없는 문자");
		}
		return result;
	}

	private BigDecimal sum() {
		BigDecimal left = product();
		while (true) {
			if (accept('+')) {
				left = left.add(product());
			} else if (accept('-')) {
				left = left.subtract(product());
			} else {
				return left;
			}
		}
	}

	private BigDecimal product() {
		BigDecimal left = unary();
		while (true) {
			if (accept('*')) {
				left = left.multiply(unary());
			} else if (accept('/')) {
				BigDecimal right = unary();
				left = right.signum() == 0 ? BigDecimal.ZERO : left.divide(right, MathContext.DECIMAL64);
			} else {
				return left;
			}
		}
	}

	private BigDecimal unary() {
		if (accept('-')) {
			return unary().negate();
		}
		if (accept('(')) {
			BigDecimal inner = sum();
			if (!accept(')')) {
				throw error("닫는 괄호가 없음");
			}
			return inner;
		}
		return operand();
	}

	private BigDecimal operand() {
		skip();
		int start = pos;
		while (pos < expr.length() && (Character.isLetterOrDigit(expr.charAt(pos)) || expr.charAt(pos) == '_' || expr.charAt(pos) == '.')) {
			pos++;
		}
		String token = expr.substring(start, pos);
		if (token.isEmpty()) {
			throw error("값이 와야 함");
		}
		if (Character.isDigit(token.charAt(0))) {
			try {
				return new BigDecimal(token);
			} catch (NumberFormatException e) {
				throw error("숫자 형식 오류 " + token);
			}
		}
		variables.add(token);
		if (values == null) {
			return BigDecimal.ONE;
		}
		BigDecimal value = values.get(token);
		if (value == null) {
			throw new IllegalArgumentException("산식 변수 값이 없습니다. " + token);
		}
		return value;
	}

	private boolean accept(char c) {
		skip();
		if (pos < expr.length() && expr.charAt(pos) == c) {
			pos++;
			return true;
		}
		return false;
	}

	private void skip() {
		while (pos < expr.length() && Character.isWhitespace(expr.charAt(pos))) {
			pos++;
		}
	}

	private IllegalArgumentException error(String reason) {
		return new IllegalArgumentException("산식 오류(" + (pos + 1) + "번째 글자) : " + reason + " - " + expr);
	}
}
