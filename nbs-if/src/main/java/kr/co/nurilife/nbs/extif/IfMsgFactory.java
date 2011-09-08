package kr.co.nurilife.nbs.extif;

/**
 * @Class Name : IfMsgFactory.java
 * @Description : 전문코드 -> 전문 클래스 생성 (수신 전문 디스패치용)
 */
public final class IfMsgFactory {

	/** 등록된 전문코드 (요청 xx00 / 응답 xx10) */
	public static final String[] CODES = { "C0100", "C0110", "C0200", "C0210", "C0300", "C0310", "C0400", "C0410", "C0500", "C0510", "C0600", "C0610", "C0700", "C0710", "C0800", "C0810", "C0900", "C0910", "C1000", "C1010", "E1100", "E1110", "E1200", "E1210", "E2100", "E2110", "E2200", "E2210", "E3100", "E3110", "E4100", "E4110", "E5100", "E5110", "E6100", "E6110", "L0100", "L0110", "L0200", "L0210", "L0300", "L0310", "L0400", "L0410", "L1100", "L1110", "L1200", "L1210", "L2100", "L2110", "L3100", "L3110", "H0100", "H0110", "H0200", "H0210", "H0300", "H0310", "H0400", "H0410", "H0500", "H0510", "H0600", "H0610", "N0100", "N0110", "N0200", "N0210", "N0300", "N0310", "N0400", "N0410", "P0100", "P0110", "P0200", "P0210", "P0300", "P0310", "K0100", "K0110", "K0200", "K0210" };

	private IfMsgFactory() {
	}

	public static IfMsgBase create(String msgCd) {
		if ("C0100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC01ReqMsg();
		} else if ("C0110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC01ResMsg();
		} else if ("C0200".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC02ReqMsg();
		} else if ("C0210".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC02ResMsg();
		} else if ("C0300".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC03ReqMsg();
		} else if ("C0310".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC03ResMsg();
		} else if ("C0400".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC04ReqMsg();
		} else if ("C0410".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC04ResMsg();
		} else if ("C0500".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC05ReqMsg();
		} else if ("C0510".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC05ResMsg();
		} else if ("C0600".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC06ReqMsg();
		} else if ("C0610".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC06ResMsg();
		} else if ("C0700".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC07ReqMsg();
		} else if ("C0710".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC07ResMsg();
		} else if ("C0800".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC08ReqMsg();
		} else if ("C0810".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC08ResMsg();
		} else if ("C0900".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC09ReqMsg();
		} else if ("C0910".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC09ResMsg();
		} else if ("C1000".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC10ReqMsg();
		} else if ("C1010".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kcis.KcisC10ResMsg();
		} else if ("E1100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE11ReqMsg();
		} else if ("E1110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE11ResMsg();
		} else if ("E1200".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE12ReqMsg();
		} else if ("E1210".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE12ResMsg();
		} else if ("E2100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE21ReqMsg();
		} else if ("E2110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE21ResMsg();
		} else if ("E2200".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE22ReqMsg();
		} else if ("E2210".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE22ResMsg();
		} else if ("E3100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE31ReqMsg();
		} else if ("E3110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE31ResMsg();
		} else if ("E4100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE41ReqMsg();
		} else if ("E4110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE41ResMsg();
		} else if ("E5100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE51ReqMsg();
		} else if ("E5110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE51ResMsg();
		} else if ("E6100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE61ReqMsg();
		} else if ("E6110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kftc.KftcE61ResMsg();
		} else if ("L0100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL01ReqMsg();
		} else if ("L0110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL01ResMsg();
		} else if ("L0200".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL02ReqMsg();
		} else if ("L0210".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL02ResMsg();
		} else if ("L0300".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL03ReqMsg();
		} else if ("L0310".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL03ResMsg();
		} else if ("L0400".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL04ReqMsg();
		} else if ("L0410".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL04ResMsg();
		} else if ("L1100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL11ReqMsg();
		} else if ("L1110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL11ResMsg();
		} else if ("L1200".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL12ReqMsg();
		} else if ("L1210".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL12ResMsg();
		} else if ("L2100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL21ReqMsg();
		} else if ("L2110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL21ResMsg();
		} else if ("L3100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL31ReqMsg();
		} else if ("L3110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.klia.KliaL31ResMsg();
		} else if ("H0100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH01ReqMsg();
		} else if ("H0110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH01ResMsg();
		} else if ("H0200".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH02ReqMsg();
		} else if ("H0210".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH02ResMsg();
		} else if ("H0300".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH03ReqMsg();
		} else if ("H0310".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH03ResMsg();
		} else if ("H0400".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH04ReqMsg();
		} else if ("H0410".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH04ResMsg();
		} else if ("H0500".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH05ReqMsg();
		} else if ("H0510".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH05ResMsg();
		} else if ("H0600".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH06ReqMsg();
		} else if ("H0610".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.hira.HiraH06ResMsg();
		} else if ("N0100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.nts.NtsN01ReqMsg();
		} else if ("N0110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.nts.NtsN01ResMsg();
		} else if ("N0200".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.nts.NtsN02ReqMsg();
		} else if ("N0210".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.nts.NtsN02ResMsg();
		} else if ("N0300".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.nts.NtsN03ReqMsg();
		} else if ("N0310".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.nts.NtsN03ResMsg();
		} else if ("N0400".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.nts.NtsN04ReqMsg();
		} else if ("N0410".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.nts.NtsN04ResMsg();
		} else if ("P0100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.post.PostP01ReqMsg();
		} else if ("P0110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.post.PostP01ResMsg();
		} else if ("P0200".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.post.PostP02ReqMsg();
		} else if ("P0210".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.post.PostP02ResMsg();
		} else if ("P0300".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.post.PostP03ReqMsg();
		} else if ("P0310".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.post.PostP03ResMsg();
		} else if ("K0100".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kakao.KakaoK01ReqMsg();
		} else if ("K0110".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kakao.KakaoK01ResMsg();
		} else if ("K0200".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kakao.KakaoK02ReqMsg();
		} else if ("K0210".equals(msgCd)) {
			return new kr.co.nurilife.nbs.extif.msg.kakao.KakaoK02ResMsg();
		}
		throw new IllegalArgumentException("미등록 전문코드 : " + msgCd);
	}
}
