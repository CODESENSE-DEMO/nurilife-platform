package kr.co.nurilife.common.io;

import java.util.Arrays;

import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : FixedRecord.java
 * @Description : 고정길이 레코드 조립/해석 (MS949 바이트 기준)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     윤태식        최초생성
 *
 * @author 누리생명 공통개발파트 (윤태식)
 * @since 2013.09.02
 * @version 1.0
 */
public class FixedRecord {

	private final byte[] data;
	private int pos;

	/** 조립용 : 공백으로 채운 레코드 */
	public FixedRecord(int length) {
		data = new byte[length];
		Arrays.fill(data, (byte) ' ');
	}

	/** 해석용 */
	public FixedRecord(byte[] record, int length) {
		if (record.length != length) {
			throw new IllegalArgumentException("레코드 길이 오류. 기대 " + length + ", 실제 " + record.length);
		}
		data = record.clone();
	}

	/** 문자 : 왼쪽 정렬, 오른쪽 공백. 길이를 넘으면 한글이 깨지지 않는 위치에서 자른다. */
	public FixedRecord putText(String value, int len) {
		int offset = pos;
		String text = value == null ? "" : value;
		for (int i = 0; i < text.length(); i++) {
			byte[] ch = text.substring(i, i + 1).getBytes(ValidUtil.MS949);
			if (offset + ch.length > pos + len) {
				break;
			}
			System.arraycopy(ch, 0, data, offset, ch.length);
			offset += ch.length;
		}
		pos += len;
		return this;
	}

	/** 숫자 : 오른쪽 정렬, 왼쪽 0. 음수는 첫 자리에 '-'. 자릿수를 넘으면 예외 (금액이 잘리면 안 된다) */
	public FixedRecord putNumber(String value, int len) {
		String num = ValidUtil.isEmpty(value) ? "0" : value.trim().replace(",", "");
		boolean minus = num.startsWith("-");
		String digits = minus ? num.substring(1) : num;
		int width = minus ? len - 1 : len;
		if (!digits.matches("[0-9]+(\\.[0-9]+)?") || digits.length() > width) {
			throw new IllegalArgumentException("숫자 항목 오류. 값 " + value + ", 자릿수 " + len);
		}
		StringBuilder sb = new StringBuilder(minus ? "-" : "");
		for (int i = digits.length(); i < width; i++) {
			sb.append('0');
		}
		return putText(sb.append(digits).toString(), len);
	}

	public String getText(int len) {
		String value = new String(data, pos, len, ValidUtil.MS949);
		pos += len;
		return value.replaceAll("\\s+$", "");
	}

	public String getNumber(int len) {
		String value = getText(len).trim();
		if (value.isEmpty()) {
			return "0";
		}
		boolean minus = value.startsWith("-");
		String digits = (minus ? value.substring(1) : value).replaceFirst("^0+(?=[0-9])", "");
		return minus && !"0".equals(digits) ? "-" + digits : digits;
	}

	public byte[] toBytes() {
		return data.clone();
	}
}
