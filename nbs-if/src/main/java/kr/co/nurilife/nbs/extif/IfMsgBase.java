package kr.co.nurilife.nbs.extif;

/**
 * @Class Name : IfMsgBase.java
 * @Description : 대외 전문 공통부 (60 byte) + 본문 인코딩/디코딩
 * <pre>
 * [공통부 레이아웃]
 *  No  항목명         속성 길이 위치
 *   1  전문길이        N     4    0   (공통부 + 본문, 전문길이 필드 자신 포함)
 *   2  전문코드        AN    7    4
 *   3  송수신구분      AN    1   11   (S:요청, R:응답)
 *   4  송신기관코드    AN    3   12   (누리생명 L27)
 *   5  수신기관코드    AN    3   15
 *   6  전문일련번호    N    10   18
 *   7  전송일시        N    14   28   (yyyyMMddHHmmss)
 *   8  응답코드        AN    4   42   (0000 정상)
 *   9  예비            AN   14   46
 * </pre>
 */
public abstract class IfMsgBase {

	public static final int HEADER_LEN = 60;
	public static final String OUR_INST_CD = "L27";

	private String seqNo = "";
	private String sendDtm = "";
	private String respCd = "0000";
	private String sndRcvGb = "S";

	public abstract String getMsgCd();

	public abstract String getInstCd();

	public abstract int getBodyLen();

	protected abstract void encodeBody(byte[] body);

	protected abstract void decodeBody(byte[] body);

	public byte[] encode() {
		int total = HEADER_LEN + getBodyLen();
		byte[] b = new byte[total];
		IfFieldUtil.putN(b, 0, 4, String.valueOf(total));
		IfFieldUtil.putAN(b, 4, 7, getMsgCd());
		IfFieldUtil.putAN(b, 11, 1, sndRcvGb);
		IfFieldUtil.putAN(b, 12, 3, OUR_INST_CD);
		IfFieldUtil.putAN(b, 15, 3, getInstCd());
		IfFieldUtil.putN(b, 18, 10, seqNo);
		IfFieldUtil.putN(b, 28, 14, sendDtm);
		IfFieldUtil.putAN(b, 42, 4, respCd);
		IfFieldUtil.putAN(b, 46, 14, "");
		byte[] body = new byte[getBodyLen()];
		encodeBody(body);
		System.arraycopy(body, 0, b, HEADER_LEN, body.length);
		return b;
	}

	public void decode(byte[] b) {
		if (b.length < HEADER_LEN + getBodyLen()) {
			throw new IllegalArgumentException("전문 길이 부족 " + getMsgCd() + " : " + b.length);
		}
		sndRcvGb = IfFieldUtil.getAN(b, 11, 1);
		seqNo = IfFieldUtil.getN(b, 18, 10);
		sendDtm = IfFieldUtil.getN(b, 28, 14);
		respCd = IfFieldUtil.getAN(b, 42, 4);
		byte[] body = new byte[getBodyLen()];
		System.arraycopy(b, HEADER_LEN, body, 0, body.length);
		decodeBody(body);
	}

	public String getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
	}

	public String getSendDtm() {
		return sendDtm;
	}

	public void setSendDtm(String sendDtm) {
		this.sendDtm = sendDtm;
	}

	public String getRespCd() {
		return respCd;
	}

	public void setRespCd(String respCd) {
		this.respCd = respCd;
	}

	public String getSndRcvGb() {
		return sndRcvGb;
	}

	public void setSndRcvGb(String sndRcvGb) {
		this.sndRcvGb = sndRcvGb;
	}
}
