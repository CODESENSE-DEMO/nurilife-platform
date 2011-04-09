/*
 * nbs-common.js : NBS 화면 공통 스크립트
 * 2011.03 구축 (jQuery 1.4) -> 2017.06 jQuery 1.12 교체 (윤태식)
 * ※ 화면별 검증 함수는 NBS.validate.{화면} 에 추가. 예상보험료(NBS.premium)는 상담용 근사치이며 청약 시 서버에서 재계산한다.
 */
var NBS = window.NBS || {};

/* ============================================================
 * 1. 공통 유틸
 * ============================================================ */
NBS.util = {
	nvl: function (v, d) {
		return (v === null || v === undefined || v === "") ? (d === undefined ? "" : d) : v;
	},
	trim: function (v) {
		return NBS.util.nvl(v).toString().replace(/^\s+|\s+$/g, "");
	},
	onlyNumber: function (v) {
		return NBS.util.nvl(v).toString().replace(/[^0-9]/g, "");
	},
	lpad: function (v, len, ch) {
		var s = NBS.util.nvl(v).toString();
		while (s.length < len) {
			s = (ch || "0") + s;
		}
		return s;
	},
	formatMoney: function (v) {
		var s = NBS.util.onlyNumber(v);
		return s.replace(/\B(?=(\d{3})+(?!\d))/g, ",");
	},
	unformat: function (v) {
		return parseInt(NBS.util.onlyNumber(v) || "0", 10);
	},
	toDate: function (yyyymmdd) {
		var s = NBS.util.onlyNumber(yyyymmdd);
		return new Date(parseInt(s.substr(0, 4), 10), parseInt(s.substr(4, 2), 10) - 1, parseInt(s.substr(6, 2), 10));
	},
	fromDate: function (d) {
		return d.getFullYear() + NBS.util.lpad(d.getMonth() + 1, 2) + NBS.util.lpad(d.getDate(), 2);
	},
	getToday: function () {
		return NBS.util.fromDate(new Date());
	},
	isDate: function (yyyymmdd) {
		var s = NBS.util.onlyNumber(yyyymmdd);
		if (s.length !== 8) {
			return false;
		}
		var d = NBS.util.toDate(s);
		return NBS.util.fromDate(d) === s;
	},
	addDays: function (yyyymmdd, n) {
		var d = NBS.util.toDate(yyyymmdd);
		d.setDate(d.getDate() + n);
		return NBS.util.fromDate(d);
	},
	addMonths: function (yyyymmdd, n) {
		var d = NBS.util.toDate(yyyymmdd);
		d.setMonth(d.getMonth() + n);
		return NBS.util.fromDate(d);
	},
	diffDays: function (from, to) {
		return Math.round((NBS.util.toDate(to) - NBS.util.toDate(from)) / 86400000);
	},
	byteLength: function (s) {
		var len = 0;
		for (var i = 0; i < s.length; i++) {
			len += s.charCodeAt(i) > 127 ? 2 : 1;
		}
		return len;
	}
};

/* ============================================================
 * 2. 주민번호 / 나이
 * ============================================================ */
NBS.jumin = {
	isValid: function (jumin) {
		var n = NBS.util.onlyNumber(jumin);
		if (n.length !== 13) {
			return false;
		}
		var w = [2, 3, 4, 5, 6, 7, 8, 9, 2, 3, 4, 5], sum = 0;
		for (var i = 0; i < 12; i++) {
			sum += parseInt(n.charAt(i), 10) * w[i];
		}
		return (11 - (sum % 11)) % 10 === parseInt(n.charAt(12), 10) || n.charAt(7) === "0";
	},
	getBirth: function (jumin) {
		var n = NBS.util.onlyNumber(jumin), g = n.charAt(6);
		return ((g === "1" || g === "2" || g === "5" || g === "6") ? "19" : "20") + n.substr(0, 6);
	},
	getSex: function (jumin) {
		return "13579".indexOf(NBS.util.onlyNumber(jumin).charAt(6)) >= 0 ? "1" : "2";
	},
	mask: function (jumin) {
		var n = NBS.util.onlyNumber(jumin);
		return n.length < 7 ? jumin : n.substr(0, 6) + "-" + n.charAt(6) + "******";
	}
};

NBS.age = {
	manAge: function (birth, base) {
		var age = parseInt(base.substr(0, 4), 10) - parseInt(birth.substr(0, 4), 10);
		return base.substr(4, 4) < birth.substr(4, 4) ? age - 1 : age;
	},
	/* 보험나이 (화면 예상보험료용) */
	insAge: function (birth, base) {
		var days = NBS.util.diffDays(birth, base);
		return Math.round(days / 365);
	}
};

/* ============================================================
 * 3. 메시지 / 그리드
 * ============================================================ */
NBS.msg = {
	show: function (m) {
		$("#nbsMsg").html(m).show();
	},
	confirm: function (m) {
		return window.confirm(m);
	}
};

NBS.grid = {
	addRow: function (tableId, tmplId) {
		var $row = $("#" + tmplId).clone().removeAttr("id").show();
		$row.find("input[name=rowStatus]").val("I");
		$("#" + tableId).append($row);
		return $row;
	},
	deleteRow: function (btn) {
		var $tr = $(btn).closest("tr");
		if ($tr.find("input[name=rowStatus]").val() === "I") {
			$tr.remove();
		} else {
			$tr.find("input[name=rowStatus]").val("D");
			$tr.hide();
		}
	},
	markUpdate: function (input) {
		var $st = $(input).closest("tr").find("input[name=rowStatus]");
		if ($st.val() === "R") {
			$st.val("U");
		}
	}
};

/* ============================================================
 * 4. 화면별 입력 검증 (엔티티별)
 * ============================================================ */
NBS.validate = {};

/* 공통코드그룹 */
NBS.validate.cmmCode = function (frm) {
	if (NBS.util.trim(frm.codeId.value) === "") {
		alert("코드그룹ID을(를) 입력하세요.");
		frm.codeId.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.codeId.value) > 6) {
		alert("코드그룹ID은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.codeIdNm.value) > 60) {
		alert("코드그룹명은(는) 60byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.codeIdDc.value) > 200) {
		alert("코드그룹설명은(는) 200byte 이내입니다.");
		return false;
	}
	return true;
};

/* 공통상세코드 */
NBS.validate.cmmCodeDetail = function (frm) {
	if (NBS.util.trim(frm.codeId.value) === "") {
		alert("코드그룹ID을(를) 입력하세요.");
		frm.codeId.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.codeId.value) > 6) {
		alert("코드그룹ID은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.code.value) === "") {
		alert("코드을(를) 입력하세요.");
		frm.code.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.code.value) > 15) {
		alert("코드은(는) 15byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.codeNm.value) > 60) {
		alert("코드명은(는) 60byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.codeDc.value) > 200) {
		alert("코드설명은(는) 200byte 이내입니다.");
		return false;
	}
	if (frm.sortOrdr.value !== "" && isNaN(NBS.util.unformat(frm.sortOrdr.value))) {
		alert("정렬순서은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 첨부파일 */
NBS.validate.cmmFile = function (frm) {
	if (NBS.util.trim(frm.atchFileId.value) === "") {
		alert("첨부파일ID을(를) 입력하세요.");
		frm.atchFileId.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.atchFileId.value) > 20) {
		alert("첨부파일ID은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.fileSn.value) === "") {
		alert("파일순번을(를) 입력하세요.");
		frm.fileSn.focus();
		return false;
	}
	if (frm.fileSn.value !== "" && isNaN(NBS.util.unformat(frm.fileSn.value))) {
		alert("파일순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.fileStreCours.value) > 200) {
		alert("저장경로은(는) 200byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.streFileNm.value) > 100) {
		alert("저장파일명은(는) 100byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.orignlFileNm.value) > 200) {
		alert("원파일명은(는) 200byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.fileExtsn.value) > 20) {
		alert("확장자은(는) 20byte 이내입니다.");
		return false;
	}
	if (frm.fileSize.value !== "" && isNaN(NBS.util.unformat(frm.fileSize.value))) {
		alert("파일크기은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 사용자 */
NBS.validate.syUser = function (frm) {
	if (NBS.util.trim(frm.userId.value) === "") {
		alert("사용자ID을(를) 입력하세요.");
		frm.userId.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.userId.value) > 20) {
		alert("사용자ID은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.userNm.value) > 50) {
		alert("사용자명은(는) 50byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.password.value) > 100) {
		alert("비밀번호은(는) 100byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.deptCd.value) > 10) {
		alert("부서코드은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.branchCd.value) > 6) {
		alert("지점코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.authCd.value) > 10) {
		alert("권한코드은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.emailAdres.value) > 100) {
		alert("이메일은(는) 100byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.mbtlnum.value) > 20) {
		alert("휴대폰번호은(는) 20byte 이내입니다.");
		return false;
	}
	if (frm.pwdFailCnt.value !== "" && isNaN(NBS.util.unformat(frm.pwdFailCnt.value))) {
		alert("비밀번호오류횟수은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.lastLoginDt.value !== "" && !NBS.util.isDate(frm.lastLoginDt.value)) {
		alert("최종접속일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 권한 */
NBS.validate.syAuth = function (frm) {
	if (NBS.util.trim(frm.authCd.value) === "") {
		alert("권한코드을(를) 입력하세요.");
		frm.authCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.authCd.value) > 10) {
		alert("권한코드은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.authNm.value) > 50) {
		alert("권한명은(는) 50byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.authDc.value) > 200) {
		alert("권한설명은(는) 200byte 이내입니다.");
		return false;
	}
	return true;
};

/* 메뉴 */
NBS.validate.syMenu = function (frm) {
	if (NBS.util.trim(frm.menuNo.value) === "") {
		alert("메뉴번호을(를) 입력하세요.");
		frm.menuNo.focus();
		return false;
	}
	if (frm.menuNo.value !== "" && isNaN(NBS.util.unformat(frm.menuNo.value))) {
		alert("메뉴번호은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.upperMenuNo.value !== "" && isNaN(NBS.util.unformat(frm.upperMenuNo.value))) {
		alert("상위메뉴번호은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.menuNm.value) > 60) {
		alert("메뉴명은(는) 60byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.menuUrl.value) > 200) {
		alert("메뉴URL은(는) 200byte 이내입니다.");
		return false;
	}
	if (frm.menuOrdr.value !== "" && isNaN(NBS.util.unformat(frm.menuOrdr.value))) {
		alert("메뉴순서은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.authCd.value) > 10) {
		alert("권한코드은(는) 10byte 이내입니다.");
		return false;
	}
	return true;
};

/* 접속이력 */
NBS.validate.syLoginHist = function (frm) {
	if (NBS.util.trim(frm.loginSn.value) === "") {
		alert("접속순번을(를) 입력하세요.");
		frm.loginSn.focus();
		return false;
	}
	if (frm.loginSn.value !== "" && isNaN(NBS.util.unformat(frm.loginSn.value))) {
		alert("접속순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.userId.value) > 20) {
		alert("사용자ID은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.loginIp.value) > 40) {
		alert("접속IP은(는) 40byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.loginDt.value) > 14) {
		alert("접속일시은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.logoutDt.value) > 14) {
		alert("로그아웃일시은(는) 14byte 이내입니다.");
		return false;
	}
	return true;
};

/* 지점 */
NBS.validate.syBranch = function (frm) {
	if (NBS.util.trim(frm.branchCd.value) === "") {
		alert("지점코드을(를) 입력하세요.");
		frm.branchCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.branchCd.value) > 6) {
		alert("지점코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.branchNm.value) > 60) {
		alert("지점명은(는) 60byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.upperBranchCd.value) > 6) {
		alert("상위지점코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.telNo.value) > 20) {
		alert("전화번호은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.zip.value) > 6) {
		alert("우편번호은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.addr.value) > 200) {
		alert("주소은(는) 200byte 이내입니다.");
		return false;
	}
	return true;
};

/* 공지사항 */
NBS.validate.syNotice = function (frm) {
	if (NBS.util.trim(frm.nttId.value) === "") {
		alert("게시물ID을(를) 입력하세요.");
		frm.nttId.focus();
		return false;
	}
	if (frm.nttId.value !== "" && isNaN(NBS.util.unformat(frm.nttId.value))) {
		alert("게시물ID은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.nttSj.value) > 200) {
		alert("제목은(는) 200byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.nttCn.value) > 4000) {
		alert("내용은(는) 4000byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.ntcrId.value) > 20) {
		alert("게시자ID은(는) 20byte 이내입니다.");
		return false;
	}
	if (frm.ntceBgnde.value !== "" && !NBS.util.isDate(frm.ntceBgnde.value)) {
		alert("게시시작일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.ntceEndde.value !== "" && !NBS.util.isDate(frm.ntceEndde.value)) {
		alert("게시종료일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.inqireCo.value !== "" && isNaN(NBS.util.unformat(frm.inqireCo.value))) {
		alert("조회수은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.atchFileId.value) > 20) {
		alert("첨부파일ID은(는) 20byte 이내입니다.");
		return false;
	}
	return true;
};

/* 상품 */
NBS.validate.pdProduct = function (frm) {
	if (NBS.util.trim(frm.prodCd.value) === "") {
		alert("상품코드을(를) 입력하세요.");
		frm.prodCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.prodCd.value) > 5) {
		alert("상품코드은(는) 5byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.prodNm.value) > 100) {
		alert("상품명은(는) 100byte 이내입니다.");
		return false;
	}
	if (frm.minAge.value !== "" && isNaN(NBS.util.unformat(frm.minAge.value))) {
		alert("최소가입나이은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.maxAge.value !== "" && isNaN(NBS.util.unformat(frm.maxAge.value))) {
		alert("최대가입나이은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.minSumAssured.value !== "" && isNaN(NBS.util.unformat(frm.minSumAssured.value))) {
		alert("최소가입금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.maxSumAssured.value !== "" && isNaN(NBS.util.unformat(frm.maxSumAssured.value))) {
		alert("최대가입금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.saleStartDt.value !== "" && !NBS.util.isDate(frm.saleStartDt.value)) {
		alert("판매시작일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.saleEndDt.value !== "" && !NBS.util.isDate(frm.saleEndDt.value)) {
		alert("판매종료일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.exemptDays.value !== "" && isNaN(NBS.util.unformat(frm.exemptDays.value))) {
		alert("면책일수은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.reduceDays.value !== "" && isNaN(NBS.util.unformat(frm.reduceDays.value))) {
		alert("감액기간일수은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.reduceRate.value !== "" && isNaN(NBS.util.unformat(frm.reduceRate.value))) {
		alert("감액률은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.uwRuleVer.value) > 10) {
		alert("심사룰버전은(는) 10byte 이내입니다.");
		return false;
	}
	return true;
};

/* 특약 */
NBS.validate.pdRider = function (frm) {
	if (NBS.util.trim(frm.riderCd.value) === "") {
		alert("특약코드을(를) 입력하세요.");
		frm.riderCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.riderCd.value) > 6) {
		alert("특약코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.riderNm.value) > 100) {
		alert("특약명은(는) 100byte 이내입니다.");
		return false;
	}
	if (frm.minSumAssured.value !== "" && isNaN(NBS.util.unformat(frm.minSumAssured.value))) {
		alert("최소가입금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.maxSumAssured.value !== "" && isNaN(NBS.util.unformat(frm.maxSumAssured.value))) {
		alert("최대가입금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.exemptDays.value !== "" && isNaN(NBS.util.unformat(frm.exemptDays.value))) {
		alert("면책일수은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 상품특약매핑 */
NBS.validate.pdProdRider = function (frm) {
	if (NBS.util.trim(frm.prodCd.value) === "") {
		alert("상품코드을(를) 입력하세요.");
		frm.prodCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.prodCd.value) > 5) {
		alert("상품코드은(는) 5byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.riderCd.value) === "") {
		alert("특약코드을(를) 입력하세요.");
		frm.riderCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.riderCd.value) > 6) {
		alert("특약코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (frm.maxRatio.value !== "" && isNaN(NBS.util.unformat(frm.maxRatio.value))) {
		alert("주계약대비최대비율은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.sortOrdr.value !== "" && isNaN(NBS.util.unformat(frm.sortOrdr.value))) {
		alert("정렬순서은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 보험료율 */
NBS.validate.pdRate = function (frm) {
	if (NBS.util.trim(frm.prodCd.value) === "") {
		alert("상품코드을(를) 입력하세요.");
		frm.prodCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.prodCd.value) > 5) {
		alert("상품코드은(는) 5byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.sexCd.value) === "") {
		alert("성별을(를) 입력하세요.");
		frm.sexCd.focus();
		return false;
	}
	if (NBS.util.trim(frm.insAge.value) === "") {
		alert("보험나이을(를) 입력하세요.");
		frm.insAge.focus();
		return false;
	}
	if (frm.insAge.value !== "" && isNaN(NBS.util.unformat(frm.insAge.value))) {
		alert("보험나이은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.trim(frm.payTermYy.value) === "") {
		alert("납입기간을(를) 입력하세요.");
		frm.payTermYy.focus();
		return false;
	}
	if (frm.payTermYy.value !== "" && isNaN(NBS.util.unformat(frm.payTermYy.value))) {
		alert("납입기간은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.trim(frm.insTermYy.value) === "") {
		alert("보험기간을(를) 입력하세요.");
		frm.insTermYy.focus();
		return false;
	}
	if (frm.insTermYy.value !== "" && isNaN(NBS.util.unformat(frm.insTermYy.value))) {
		alert("보험기간은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.rate.value !== "" && isNaN(NBS.util.unformat(frm.rate.value))) {
		alert("요율은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.applyStartDt.value !== "" && !NBS.util.isDate(frm.applyStartDt.value)) {
		alert("적용시작일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 판매채널 */
NBS.validate.pdSaleChannel = function (frm) {
	if (NBS.util.trim(frm.prodCd.value) === "") {
		alert("상품코드을(를) 입력하세요.");
		frm.prodCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.prodCd.value) > 5) {
		alert("상품코드은(는) 5byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.channelCd.value) === "") {
		alert("채널코드을(를) 입력하세요.");
		frm.channelCd.focus();
		return false;
	}
	if (frm.maxSumAssured.value !== "" && isNaN(NBS.util.unformat(frm.maxSumAssured.value))) {
		alert("채널가입한도은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 고지항목 */
NBS.validate.pdDiscItem = function (frm) {
	if (NBS.util.trim(frm.discItemCd.value) === "") {
		alert("고지항목코드을(를) 입력하세요.");
		frm.discItemCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.discItemCd.value) > 3) {
		alert("고지항목코드은(는) 3byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.discItemNm.value) > 500) {
		alert("고지항목명은(는) 500byte 이내입니다.");
		return false;
	}
	if (frm.periodMm.value !== "" && isNaN(NBS.util.unformat(frm.periodMm.value))) {
		alert("고지기간개월은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.sortOrdr.value !== "" && isNaN(NBS.util.unformat(frm.sortOrdr.value))) {
		alert("정렬순서은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 고객 */
NBS.validate.csCustomer = function (frm) {
	if (NBS.util.trim(frm.custNo.value) === "") {
		alert("고객번호을(를) 입력하세요.");
		frm.custNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.custNo.value) > 10) {
		alert("고객번호은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.custNm.value) > 50) {
		alert("고객명은(는) 50byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.juminNo.value) > 14) {
		alert("주민등록번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (frm.birthDt.value !== "" && !NBS.util.isDate(frm.birthDt.value)) {
		alert("생년월일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.visaCd.value) > 4) {
		alert("체류자격은(는) 4byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.jobCd.value) > 6) {
		alert("직업코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.mobileNo.value) > 20) {
		alert("휴대폰번호은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.emailAddr.value) > 100) {
		alert("이메일은(는) 100byte 이내입니다.");
		return false;
	}
	if (frm.annualIncome.value !== "" && isNaN(NBS.util.unformat(frm.annualIncome.value))) {
		alert("연소득은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.deathDt.value !== "" && !NBS.util.isDate(frm.deathDt.value)) {
		alert("사망일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 고객주소 */
NBS.validate.csCustAddr = function (frm) {
	if (NBS.util.trim(frm.custNo.value) === "") {
		alert("고객번호을(를) 입력하세요.");
		frm.custNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.custNo.value) > 10) {
		alert("고객번호은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.addrSeq.value) === "") {
		alert("주소순번을(를) 입력하세요.");
		frm.addrSeq.focus();
		return false;
	}
	if (frm.addrSeq.value !== "" && isNaN(NBS.util.unformat(frm.addrSeq.value))) {
		alert("주소순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.zip.value) > 6) {
		alert("우편번호은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.addr1.value) > 200) {
		alert("기본주소은(는) 200byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.addr2.value) > 200) {
		alert("상세주소은(는) 200byte 이내입니다.");
		return false;
	}
	return true;
};

/* 고객접촉이력 */
NBS.validate.csCustContact = function (frm) {
	if (NBS.util.trim(frm.custNo.value) === "") {
		alert("고객번호을(를) 입력하세요.");
		frm.custNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.custNo.value) > 10) {
		alert("고객번호은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.contactSeq.value) === "") {
		alert("접촉순번을(를) 입력하세요.");
		frm.contactSeq.focus();
		return false;
	}
	if (frm.contactSeq.value !== "" && isNaN(NBS.util.unformat(frm.contactSeq.value))) {
		alert("접촉순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.contactDt.value !== "" && !NBS.util.isDate(frm.contactDt.value)) {
		alert("접촉일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.contactCn.value) > 1000) {
		alert("접촉내용은(는) 1000byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.userId.value) > 20) {
		alert("처리자은(는) 20byte 이내입니다.");
		return false;
	}
	return true;
};

/* 고객계좌 */
NBS.validate.csCustAccount = function (frm) {
	if (NBS.util.trim(frm.custNo.value) === "") {
		alert("고객번호을(를) 입력하세요.");
		frm.custNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.custNo.value) > 10) {
		alert("고객번호은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.acctSeq.value) === "") {
		alert("계좌순번을(를) 입력하세요.");
		frm.acctSeq.focus();
		return false;
	}
	if (frm.acctSeq.value !== "" && isNaN(NBS.util.unformat(frm.acctSeq.value))) {
		alert("계좌순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.bankCd.value) > 3) {
		alert("은행코드은(는) 3byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.acctNo.value) > 20) {
		alert("계좌번호은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.depositorNm.value) > 50) {
		alert("예금주은(는) 50byte 이내입니다.");
		return false;
	}
	return true;
};

/* 고객동의 */
NBS.validate.csCustConsent = function (frm) {
	if (NBS.util.trim(frm.custNo.value) === "") {
		alert("고객번호을(를) 입력하세요.");
		frm.custNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.custNo.value) > 10) {
		alert("고객번호은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.consentTypeCd.value) === "") {
		alert("동의유형을(를) 입력하세요.");
		frm.consentTypeCd.focus();
		return false;
	}
	if (frm.consentDt.value !== "" && !NBS.util.isDate(frm.consentDt.value)) {
		alert("동의일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.expireDt.value !== "" && !NBS.util.isDate(frm.expireDt.value)) {
		alert("만료일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 청약 */
NBS.validate.nbContract = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.prodCd.value) > 5) {
		alert("상품코드은(는) 5byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.contractorNo.value) > 10) {
		alert("계약자고객번호은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.insuredNo.value) > 10) {
		alert("피보험자고객번호은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.insuredNm.value) > 50) {
		alert("피보험자명은(는) 50byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.juminNo.value) > 14) {
		alert("피보험자주민번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (frm.birthDt.value !== "" && !NBS.util.isDate(frm.birthDt.value)) {
		alert("생년월일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.jobCd.value) > 6) {
		alert("직업코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (frm.heightCm.value !== "" && isNaN(NBS.util.unformat(frm.heightCm.value))) {
		alert("키은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.weightKg.value !== "" && isNaN(NBS.util.unformat(frm.weightKg.value))) {
		alert("몸무게은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.visaCd.value) > 4) {
		alert("체류자격은(는) 4byte 이내입니다.");
		return false;
	}
	if (frm.annualIncome.value !== "" && isNaN(NBS.util.unformat(frm.annualIncome.value))) {
		alert("연소득은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.sumAssured.value !== "" && isNaN(NBS.util.unformat(frm.sumAssured.value))) {
		alert("주계약가입금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.premium.value !== "" && isNaN(NBS.util.unformat(frm.premium.value))) {
		alert("합계보험료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.payTermYy.value !== "" && isNaN(NBS.util.unformat(frm.payTermYy.value))) {
		alert("납입기간은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.insTermYy.value !== "" && isNaN(NBS.util.unformat(frm.insTermYy.value))) {
		alert("보험기간은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.contDt.value !== "" && !NBS.util.isDate(frm.contDt.value)) {
		alert("청약일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.extraRate.value !== "" && isNaN(NBS.util.unformat(frm.extraRate.value))) {
		alert("할증률은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.agentCd.value) > 8) {
		alert("설계사코드은(는) 8byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.branchCd.value) > 6) {
		alert("지점코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (frm.dueBirthDt.value !== "" && !NBS.util.isDate(frm.dueBirthDt.value)) {
		alert("출산예정일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.annuityStartAge.value !== "" && isNaN(NBS.util.unformat(frm.annuityStartAge.value))) {
		alert("연금개시나이은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 피보험자 */
NBS.validate.nbInsured = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.insuredSeq.value) === "") {
		alert("피보험자순번을(를) 입력하세요.");
		frm.insuredSeq.focus();
		return false;
	}
	if (frm.insuredSeq.value !== "" && isNaN(NBS.util.unformat(frm.insuredSeq.value))) {
		alert("피보험자순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.custNo.value) > 10) {
		alert("고객번호은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.jobCd.value) > 6) {
		alert("직업코드은(는) 6byte 이내입니다.");
		return false;
	}
	return true;
};

/* 수익자 */
NBS.validate.nbBeneficiary = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.benefSeq.value) === "") {
		alert("수익자순번을(를) 입력하세요.");
		frm.benefSeq.focus();
		return false;
	}
	if (frm.benefSeq.value !== "" && isNaN(NBS.util.unformat(frm.benefSeq.value))) {
		alert("수익자순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.custNo.value) > 10) {
		alert("고객번호은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.benefNm.value) > 50) {
		alert("수익자명은(는) 50byte 이내입니다.");
		return false;
	}
	if (frm.shareRate.value !== "" && isNaN(NBS.util.unformat(frm.shareRate.value))) {
		alert("지분율은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 청약특약 */
NBS.validate.nbRider = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.riderSeq.value) === "") {
		alert("특약순번을(를) 입력하세요.");
		frm.riderSeq.focus();
		return false;
	}
	if (frm.riderSeq.value !== "" && isNaN(NBS.util.unformat(frm.riderSeq.value))) {
		alert("특약순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.riderCd.value) > 6) {
		alert("특약코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.riderNm.value) > 100) {
		alert("특약명은(는) 100byte 이내입니다.");
		return false;
	}
	if (frm.riderSumAssured.value !== "" && isNaN(NBS.util.unformat(frm.riderSumAssured.value))) {
		alert("특약가입금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.riderPremium.value !== "" && isNaN(NBS.util.unformat(frm.riderPremium.value))) {
		alert("특약보험료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.insTermYy.value !== "" && isNaN(NBS.util.unformat(frm.insTermYy.value))) {
		alert("보험기간은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.payTermYy.value !== "" && isNaN(NBS.util.unformat(frm.payTermYy.value))) {
		alert("납입기간은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 고지사항 */
NBS.validate.nbDisclosure = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.discSeq.value) === "") {
		alert("고지순번을(를) 입력하세요.");
		frm.discSeq.focus();
		return false;
	}
	if (frm.discSeq.value !== "" && isNaN(NBS.util.unformat(frm.discSeq.value))) {
		alert("고지순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.discItemCd.value) > 3) {
		alert("고지항목은(는) 3byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.diseaseCd.value) > 6) {
		alert("질병코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.diseaseNm.value) > 100) {
		alert("질병명은(는) 100byte 이내입니다.");
		return false;
	}
	if (frm.diagDt.value !== "" && !NBS.util.isDate(frm.diagDt.value)) {
		alert("진단일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.treatEndDt.value !== "" && !NBS.util.isDate(frm.treatEndDt.value)) {
		alert("치료종료일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.hospitalDays.value !== "" && isNaN(NBS.util.unformat(frm.hospitalDays.value))) {
		alert("입원일수은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.detailCn.value) > 1000) {
		alert("상세내용은(는) 1000byte 이내입니다.");
		return false;
	}
	return true;
};

/* 구비서류 */
NBS.validate.nbDocument = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.docSeq.value) === "") {
		alert("서류순번을(를) 입력하세요.");
		frm.docSeq.focus();
		return false;
	}
	if (frm.docSeq.value !== "" && isNaN(NBS.util.unformat(frm.docSeq.value))) {
		alert("서류순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.docTypeCd.value) > 3) {
		alert("서류유형은(는) 3byte 이내입니다.");
		return false;
	}
	if (frm.submitDt.value !== "" && !NBS.util.isDate(frm.submitDt.value)) {
		alert("제출일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.atchFileId.value) > 20) {
		alert("첨부파일ID은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.checkUserId.value) > 20) {
		alert("확인자은(는) 20byte 이내입니다.");
		return false;
	}
	return true;
};

/* 청약상태이력 */
NBS.validate.nbStatusHist = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.histSeq.value) === "") {
		alert("이력순번을(를) 입력하세요.");
		frm.histSeq.focus();
		return false;
	}
	if (frm.histSeq.value !== "" && isNaN(NBS.util.unformat(frm.histSeq.value))) {
		alert("이력순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.chgReasonCn.value) > 500) {
		alert("변경사유은(는) 500byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.chgUserId.value) > 20) {
		alert("변경자은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.chgDt.value) > 14) {
		alert("변경일시은(는) 14byte 이내입니다.");
		return false;
	}
	return true;
};

/* 초회보험료납입 */
NBS.validate.nbPayInfo = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.bankCd.value) > 3) {
		alert("은행코드은(는) 3byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.acctNo.value) > 20) {
		alert("계좌번호은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.cardNo.value) > 20) {
		alert("카드번호은(는) 20byte 이내입니다.");
		return false;
	}
	if (frm.payAmt.value !== "" && isNaN(NBS.util.unformat(frm.payAmt.value))) {
		alert("납입금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.payDt.value !== "" && !NBS.util.isDate(frm.payDt.value)) {
		alert("납입일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 심사이력 */
NBS.validate.uwJudgeHist = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.judgeSeq.value) === "") {
		alert("심사순번을(를) 입력하세요.");
		frm.judgeSeq.focus();
		return false;
	}
	if (frm.judgeSeq.value !== "" && isNaN(NBS.util.unformat(frm.judgeSeq.value))) {
		alert("심사순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.extraRate.value !== "" && isNaN(NBS.util.unformat(frm.extraRate.value))) {
		alert("할증률은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.reasonCn.value) > 4000) {
		alert("심사사유은(는) 4000byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.judgeUserId.value) > 20) {
		alert("심사자은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.judgeDt.value) > 14) {
		alert("심사일시은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.ruleVer.value) > 10) {
		alert("룰버전은(는) 10byte 이내입니다.");
		return false;
	}
	return true;
};

/* 심사보류 */
NBS.validate.uwHold = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.holdSeq.value) === "") {
		alert("보류순번을(를) 입력하세요.");
		frm.holdSeq.focus();
		return false;
	}
	if (frm.holdSeq.value !== "" && isNaN(NBS.util.unformat(frm.holdSeq.value))) {
		alert("보류순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.holdReasonCn.value) > 1000) {
		alert("보류상세은(는) 1000byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.reqDocCd.value) > 3) {
		alert("요청서류은(는) 3byte 이내입니다.");
		return false;
	}
	if (frm.holdDt.value !== "" && !NBS.util.isDate(frm.holdDt.value)) {
		alert("보류일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.releaseDt.value !== "" && !NBS.util.isDate(frm.releaseDt.value)) {
		alert("해제일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.holdUserId.value) > 20) {
		alert("보류자은(는) 20byte 이내입니다.");
		return false;
	}
	return true;
};

/* 부담보 */
NBS.validate.uwExclusion = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.exclSeq.value) === "") {
		alert("부담보순번을(를) 입력하세요.");
		frm.exclSeq.focus();
		return false;
	}
	if (frm.exclSeq.value !== "" && isNaN(NBS.util.unformat(frm.exclSeq.value))) {
		alert("부담보순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.exclPartNm.value) > 100) {
		alert("부담보부위명은(는) 100byte 이내입니다.");
		return false;
	}
	if (frm.exclPeriodYy.value !== "" && isNaN(NBS.util.unformat(frm.exclPeriodYy.value))) {
		alert("부담보기간은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.exclStartDt.value !== "" && !NBS.util.isDate(frm.exclStartDt.value)) {
		alert("시작일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.exclEndDt.value !== "" && !NBS.util.isDate(frm.exclEndDt.value)) {
		alert("종료일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.riderCd.value) > 6) {
		alert("대상특약은(는) 6byte 이내입니다.");
		return false;
	}
	return true;
};

/* 할증 */
NBS.validate.uwExtraPrem = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.extraSeq.value) === "") {
		alert("할증순번을(를) 입력하세요.");
		frm.extraSeq.focus();
		return false;
	}
	if (frm.extraSeq.value !== "" && isNaN(NBS.util.unformat(frm.extraSeq.value))) {
		alert("할증순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.extraRate.value !== "" && isNaN(NBS.util.unformat(frm.extraRate.value))) {
		alert("할증률은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.extraAmt.value !== "" && isNaN(NBS.util.unformat(frm.extraAmt.value))) {
		alert("할증보험료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.reasonCd.value) > 6) {
		alert("사유코드은(는) 6byte 이내입니다.");
		return false;
	}
	return true;
};

/* 심사룰마스터 */
NBS.validate.uwRuleMst = function (frm) {
	if (NBS.util.trim(frm.ruleVer.value) === "") {
		alert("룰버전을(를) 입력하세요.");
		frm.ruleVer.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.ruleVer.value) > 10) {
		alert("룰버전은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.ruleId.value) === "") {
		alert("룰ID을(를) 입력하세요.");
		frm.ruleId.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.ruleId.value) > 10) {
		alert("룰ID은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.ruleNm.value) > 200) {
		alert("룰명은(는) 200byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.paramVal1.value) > 50) {
		alert("파라미터1은(는) 50byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.paramVal2.value) > 50) {
		alert("파라미터2은(는) 50byte 이내입니다.");
		return false;
	}
	return true;
};

/* 심사권한 */
NBS.validate.uwAuthority = function (frm) {
	if (NBS.util.trim(frm.uwGradeCd.value) === "") {
		alert("심사자등급을(를) 입력하세요.");
		frm.uwGradeCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.gradeNm.value) > 50) {
		alert("등급명은(는) 50byte 이내입니다.");
		return false;
	}
	if (frm.maxSumAssured.value !== "" && isNaN(NBS.util.unformat(frm.maxSumAssured.value))) {
		alert("최대승인금액은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 건강검진 */
NBS.validate.uwMedical = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.medSeq.value) === "") {
		alert("검진순번을(를) 입력하세요.");
		frm.medSeq.focus();
		return false;
	}
	if (frm.medSeq.value !== "" && isNaN(NBS.util.unformat(frm.medSeq.value))) {
		alert("검진순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.hospitalNm.value) > 100) {
		alert("검진기관은(는) 100byte 이내입니다.");
		return false;
	}
	if (frm.medDt.value !== "" && !NBS.util.isDate(frm.medDt.value)) {
		alert("검진일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.sbp.value !== "" && isNaN(NBS.util.unformat(frm.sbp.value))) {
		alert("수축기혈압은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.dbp.value !== "" && isNaN(NBS.util.unformat(frm.dbp.value))) {
		alert("이완기혈압은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.fbs.value !== "" && isNaN(NBS.util.unformat(frm.fbs.value))) {
		alert("공복혈당은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.totChol.value !== "" && isNaN(NBS.util.unformat(frm.totChol.value))) {
		alert("총콜레스테롤은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.ast.value !== "" && isNaN(NBS.util.unformat(frm.ast.value))) {
		alert("AST은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.alt.value !== "" && isNaN(NBS.util.unformat(frm.alt.value))) {
		alert("ALT은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.ggt.value !== "" && isNaN(NBS.util.unformat(frm.ggt.value))) {
		alert("GGT은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.hba1c.value !== "" && isNaN(NBS.util.unformat(frm.hba1c.value))) {
		alert("당화혈색소은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.resultCn.value) > 1000) {
		alert("소견은(는) 1000byte 이내입니다.");
		return false;
	}
	return true;
};

/* 심사메모 */
NBS.validate.uwMemo = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.memoSeq.value) === "") {
		alert("메모순번을(를) 입력하세요.");
		frm.memoSeq.focus();
		return false;
	}
	if (frm.memoSeq.value !== "" && isNaN(NBS.util.unformat(frm.memoSeq.value))) {
		alert("메모순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.memoCn.value) > 2000) {
		alert("메모내용은(는) 2000byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.writeUserId.value) > 20) {
		alert("작성자은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.writeDt.value) > 14) {
		alert("작성일시은(는) 14byte 이내입니다.");
		return false;
	}
	return true;
};

/* 보험료계산이력 */
NBS.validate.pmCalcHist = function (frm) {
	if (NBS.util.trim(frm.calcSeq.value) === "") {
		alert("계산순번을(를) 입력하세요.");
		frm.calcSeq.focus();
		return false;
	}
	if (frm.calcSeq.value !== "" && isNaN(NBS.util.unformat(frm.calcSeq.value))) {
		alert("계산순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.prodCd.value) > 5) {
		alert("상품코드은(는) 5byte 이내입니다.");
		return false;
	}
	if (frm.insAge.value !== "" && isNaN(NBS.util.unformat(frm.insAge.value))) {
		alert("보험나이은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.sumAssured.value !== "" && isNaN(NBS.util.unformat(frm.sumAssured.value))) {
		alert("가입금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.basePremium.value !== "" && isNaN(NBS.util.unformat(frm.basePremium.value))) {
		alert("기본보험료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.discAmt.value !== "" && isNaN(NBS.util.unformat(frm.discAmt.value))) {
		alert("할인액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.extraAmt.value !== "" && isNaN(NBS.util.unformat(frm.extraAmt.value))) {
		alert("할증액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.finalPremium.value !== "" && isNaN(NBS.util.unformat(frm.finalPremium.value))) {
		alert("최종보험료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.calcDt.value) > 14) {
		alert("계산일시은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.calcUserId.value) > 20) {
		alert("계산자은(는) 20byte 이내입니다.");
		return false;
	}
	return true;
};

/* 할인 */
NBS.validate.pmDiscount = function (frm) {
	if (NBS.util.trim(frm.prodCd.value) === "") {
		alert("상품코드을(를) 입력하세요.");
		frm.prodCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.prodCd.value) > 5) {
		alert("상품코드은(는) 5byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.discCd.value) === "") {
		alert("할인코드을(를) 입력하세요.");
		frm.discCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.discCd.value) > 4) {
		alert("할인코드은(는) 4byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.discNm.value) > 100) {
		alert("할인명은(는) 100byte 이내입니다.");
		return false;
	}
	if (frm.discRate.value !== "" && isNaN(NBS.util.unformat(frm.discRate.value))) {
		alert("할인율은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.condMinAmt.value !== "" && isNaN(NBS.util.unformat(frm.condMinAmt.value))) {
		alert("조건최소금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.applyStartDt.value !== "" && !NBS.util.isDate(frm.applyStartDt.value)) {
		alert("적용시작일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.applyEndDt.value !== "" && !NBS.util.isDate(frm.applyEndDt.value)) {
		alert("적용종료일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 설계사 */
NBS.validate.agAgent = function (frm) {
	if (NBS.util.trim(frm.agentCd.value) === "") {
		alert("설계사코드을(를) 입력하세요.");
		frm.agentCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.agentCd.value) > 8) {
		alert("설계사코드은(는) 8byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.agentNm.value) > 50) {
		alert("설계사명은(는) 50byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.orgCd.value) > 6) {
		alert("소속조직은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.licenseNo.value) > 20) {
		alert("등록번호은(는) 20byte 이내입니다.");
		return false;
	}
	if (frm.entryDt.value !== "" && !NBS.util.isDate(frm.entryDt.value)) {
		alert("위촉일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.retireDt.value !== "" && !NBS.util.isDate(frm.retireDt.value)) {
		alert("해촉일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.mobileNo.value) > 20) {
		alert("휴대폰번호은(는) 20byte 이내입니다.");
		return false;
	}
	return true;
};

/* 수수료 */
NBS.validate.agCommission = function (frm) {
	if (NBS.util.trim(frm.agentCd.value) === "") {
		alert("설계사코드을(를) 입력하세요.");
		frm.agentCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.agentCd.value) > 8) {
		alert("설계사코드은(는) 8byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.commYm.value) === "") {
		alert("지급년월을(를) 입력하세요.");
		frm.commYm.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.commYm.value) > 6) {
		alert("지급년월은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (frm.basePremium.value !== "" && isNaN(NBS.util.unformat(frm.basePremium.value))) {
		alert("기준보험료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.commRate.value !== "" && isNaN(NBS.util.unformat(frm.commRate.value))) {
		alert("수수료율은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.commAmt.value !== "" && isNaN(NBS.util.unformat(frm.commAmt.value))) {
		alert("수수료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.payDt.value !== "" && !NBS.util.isDate(frm.payDt.value)) {
		alert("지급일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 수수료율 */
NBS.validate.agCommRate = function (frm) {
	if (NBS.util.trim(frm.prodCatCd.value) === "") {
		alert("상품분류을(를) 입력하세요.");
		frm.prodCatCd.focus();
		return false;
	}
	if (NBS.util.trim(frm.channelCd.value) === "") {
		alert("채널을(를) 입력하세요.");
		frm.channelCd.focus();
		return false;
	}
	if (NBS.util.trim(frm.commTypeCd.value) === "") {
		alert("수수료유형을(를) 입력하세요.");
		frm.commTypeCd.focus();
		return false;
	}
	if (frm.yearSeq.value !== "" && isNaN(NBS.util.unformat(frm.yearSeq.value))) {
		alert("차년도은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.commRate.value !== "" && isNaN(NBS.util.unformat(frm.commRate.value))) {
		alert("수수료율은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.applyStartDt.value !== "" && !NBS.util.isDate(frm.applyStartDt.value)) {
		alert("적용시작일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 모집조직 */
NBS.validate.agOrg = function (frm) {
	if (NBS.util.trim(frm.orgCd.value) === "") {
		alert("조직코드을(를) 입력하세요.");
		frm.orgCd.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.orgCd.value) > 6) {
		alert("조직코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.orgNm.value) > 60) {
		alert("조직명은(는) 60byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.upperOrgCd.value) > 6) {
		alert("상위조직은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.managerCd.value) > 8) {
		alert("관리자은(는) 8byte 이내입니다.");
		return false;
	}
	return true;
};

/* 수납 */
NBS.validate.rcReceipt = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.rcptSeq.value) === "") {
		alert("수납순번을(를) 입력하세요.");
		frm.rcptSeq.focus();
		return false;
	}
	if (frm.rcptSeq.value !== "" && isNaN(NBS.util.unformat(frm.rcptSeq.value))) {
		alert("수납순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.rcptAmt.value !== "" && isNaN(NBS.util.unformat(frm.rcptAmt.value))) {
		alert("수납금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.rcptDt.value !== "" && !NBS.util.isDate(frm.rcptDt.value)) {
		alert("수납일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.payTimes.value !== "" && isNaN(NBS.util.unformat(frm.payTimes.value))) {
		alert("납입회차은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 환급 */
NBS.validate.rcRefund = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.refundSeq.value) === "") {
		alert("환급순번을(를) 입력하세요.");
		frm.refundSeq.focus();
		return false;
	}
	if (frm.refundSeq.value !== "" && isNaN(NBS.util.unformat(frm.refundSeq.value))) {
		alert("환급순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.refundAmt.value !== "" && isNaN(NBS.util.unformat(frm.refundAmt.value))) {
		alert("환급금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.bankCd.value) > 3) {
		alert("은행코드은(는) 3byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.acctNo.value) > 20) {
		alert("계좌번호은(는) 20byte 이내입니다.");
		return false;
	}
	if (frm.refundDt.value !== "" && !NBS.util.isDate(frm.refundDt.value)) {
		alert("환급일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 자동이체 */
NBS.validate.rcAutoTransfer = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("청약번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.bankCd.value) > 3) {
		alert("은행코드은(는) 3byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.acctNo.value) > 20) {
		alert("계좌번호은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.depositorNm.value) > 50) {
		alert("예금주은(는) 50byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.transferDd.value) > 2) {
		alert("이체일은(는) 2byte 이내입니다.");
		return false;
	}
	if (frm.agreeDt.value !== "" && !NBS.util.isDate(frm.agreeDt.value)) {
		alert("동의일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 보험금청구 */
NBS.validate.clClaim = function (frm) {
	if (NBS.util.trim(frm.claimNo.value) === "") {
		alert("청구번호을(를) 입력하세요.");
		frm.claimNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.claimNo.value) > 14) {
		alert("청구번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("청약번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (frm.accidentDt.value !== "" && !NBS.util.isDate(frm.accidentDt.value)) {
		alert("사고일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.diagCd.value) > 6) {
		alert("진단코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.diagNm.value) > 100) {
		alert("진단명은(는) 100byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.hospitalNm.value) > 100) {
		alert("병원명은(는) 100byte 이내입니다.");
		return false;
	}
	if (frm.hospitalDays.value !== "" && isNaN(NBS.util.unformat(frm.hospitalDays.value))) {
		alert("입원일수은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.surgeryCd.value) > 6) {
		alert("수술코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (frm.coveredAmt.value !== "" && isNaN(NBS.util.unformat(frm.coveredAmt.value))) {
		alert("급여본인부담금은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.nonCoveredAmt.value !== "" && isNaN(NBS.util.unformat(frm.nonCoveredAmt.value))) {
		alert("비급여금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.claimAmt.value !== "" && isNaN(NBS.util.unformat(frm.claimAmt.value))) {
		alert("청구금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.claimDt.value !== "" && !NBS.util.isDate(frm.claimDt.value)) {
		alert("청구일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 청구서류 */
NBS.validate.clClaimDoc = function (frm) {
	if (NBS.util.trim(frm.claimNo.value) === "") {
		alert("청구번호을(를) 입력하세요.");
		frm.claimNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.claimNo.value) > 14) {
		alert("청구번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.docSeq.value) === "") {
		alert("서류순번을(를) 입력하세요.");
		frm.docSeq.focus();
		return false;
	}
	if (frm.docSeq.value !== "" && isNaN(NBS.util.unformat(frm.docSeq.value))) {
		alert("서류순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.docTypeCd.value) > 3) {
		alert("서류유형은(는) 3byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.atchFileId.value) > 20) {
		alert("첨부파일ID은(는) 20byte 이내입니다.");
		return false;
	}
	if (frm.submitDt.value !== "" && !NBS.util.isDate(frm.submitDt.value)) {
		alert("제출일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 보험금지급 */
NBS.validate.clPayment = function (frm) {
	if (NBS.util.trim(frm.claimNo.value) === "") {
		alert("청구번호을(를) 입력하세요.");
		frm.claimNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.claimNo.value) > 14) {
		alert("청구번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.paySeq.value) === "") {
		alert("지급순번을(를) 입력하세요.");
		frm.paySeq.focus();
		return false;
	}
	if (frm.paySeq.value !== "" && isNaN(NBS.util.unformat(frm.paySeq.value))) {
		alert("지급순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.riderCd.value) > 6) {
		alert("지급특약은(는) 6byte 이내입니다.");
		return false;
	}
	if (frm.payAmt.value !== "" && isNaN(NBS.util.unformat(frm.payAmt.value))) {
		alert("지급금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.deductAmt.value !== "" && isNaN(NBS.util.unformat(frm.deductAmt.value))) {
		alert("공제금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.payDt.value !== "" && !NBS.util.isDate(frm.payDt.value)) {
		alert("지급일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.bankCd.value) > 3) {
		alert("은행코드은(는) 3byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.acctNo.value) > 20) {
		alert("계좌번호은(는) 20byte 이내입니다.");
		return false;
	}
	return true;
};

/* 보험금조사 */
NBS.validate.clInvestigation = function (frm) {
	if (NBS.util.trim(frm.claimNo.value) === "") {
		alert("청구번호을(를) 입력하세요.");
		frm.claimNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.claimNo.value) > 14) {
		alert("청구번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.investSeq.value) === "") {
		alert("조사순번을(를) 입력하세요.");
		frm.investSeq.focus();
		return false;
	}
	if (frm.investSeq.value !== "" && isNaN(NBS.util.unformat(frm.investSeq.value))) {
		alert("조사순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.investorNm.value) > 50) {
		alert("조사자은(는) 50byte 이내입니다.");
		return false;
	}
	if (frm.requestDt.value !== "" && !NBS.util.isDate(frm.requestDt.value)) {
		alert("의뢰일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.completeDt.value !== "" && !NBS.util.isDate(frm.completeDt.value)) {
		alert("완료일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.resultCn.value) > 2000) {
		alert("조사내용은(는) 2000byte 이내입니다.");
		return false;
	}
	return true;
};

/* 배치작업 */
NBS.validate.btJobMst = function (frm) {
	if (NBS.util.trim(frm.jobId.value) === "") {
		alert("작업ID을(를) 입력하세요.");
		frm.jobId.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.jobId.value) > 20) {
		alert("작업ID은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.jobNm.value) > 100) {
		alert("작업명은(는) 100byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.cronExpr.value) > 50) {
		alert("실행주기은(는) 50byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.beanNm.value) > 100) {
		alert("실행빈은(는) 100byte 이내입니다.");
		return false;
	}
	return true;
};

/* 배치이력 */
NBS.validate.btJobHist = function (frm) {
	if (NBS.util.trim(frm.jobId.value) === "") {
		alert("작업ID을(를) 입력하세요.");
		frm.jobId.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.jobId.value) > 20) {
		alert("작업ID은(는) 20byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.execSeq.value) === "") {
		alert("실행순번을(를) 입력하세요.");
		frm.execSeq.focus();
		return false;
	}
	if (frm.execSeq.value !== "" && isNaN(NBS.util.unformat(frm.execSeq.value))) {
		alert("실행순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.startDt.value) > 14) {
		alert("시작일시은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.endDt.value) > 14) {
		alert("종료일시은(는) 14byte 이내입니다.");
		return false;
	}
	if (frm.procCnt.value !== "" && isNaN(NBS.util.unformat(frm.procCnt.value))) {
		alert("처리건수은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.errCnt.value !== "" && isNaN(NBS.util.unformat(frm.errCnt.value))) {
		alert("오류건수은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.errMsg.value) > 4000) {
		alert("오류메시지은(는) 4000byte 이내입니다.");
		return false;
	}
	return true;
};

/* 배서 */
NBS.validate.paEndorse = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.endorseSeq.value) === "") {
		alert("배서순번을(를) 입력하세요.");
		frm.endorseSeq.focus();
		return false;
	}
	if (frm.endorseSeq.value !== "" && isNaN(NBS.util.unformat(frm.endorseSeq.value))) {
		alert("배서순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.befVal.value) > 200) {
		alert("변경전값은(는) 200byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.aftVal.value) > 200) {
		alert("변경후값은(는) 200byte 이내입니다.");
		return false;
	}
	if (frm.applyDt.value !== "" && !NBS.util.isDate(frm.applyDt.value)) {
		alert("적용일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.reqDt.value !== "" && !NBS.util.isDate(frm.reqDt.value)) {
		alert("신청일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.procUserId.value) > 20) {
		alert("처리자은(는) 20byte 이내입니다.");
		return false;
	}
	return true;
};

/* 계약자변경 */
NBS.validate.paContractorChg = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.chgSeq.value) === "") {
		alert("변경순번을(를) 입력하세요.");
		frm.chgSeq.focus();
		return false;
	}
	if (frm.chgSeq.value !== "" && isNaN(NBS.util.unformat(frm.chgSeq.value))) {
		alert("변경순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.befCustNo.value) > 10) {
		alert("변경전계약자은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.aftCustNo.value) > 10) {
		alert("변경후계약자은(는) 10byte 이내입니다.");
		return false;
	}
	if (frm.applyDt.value !== "" && !NBS.util.isDate(frm.applyDt.value)) {
		alert("적용일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 수익자변경 */
NBS.validate.paBenefChg = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.chgSeq.value) === "") {
		alert("변경순번을(를) 입력하세요.");
		frm.chgSeq.focus();
		return false;
	}
	if (frm.chgSeq.value !== "" && isNaN(NBS.util.unformat(frm.chgSeq.value))) {
		alert("변경순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.befCustNo.value) > 10) {
		alert("변경전수익자은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.aftCustNo.value) > 10) {
		alert("변경후수익자은(는) 10byte 이내입니다.");
		return false;
	}
	if (frm.shareRate.value !== "" && isNaN(NBS.util.unformat(frm.shareRate.value))) {
		alert("지분율은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.applyDt.value !== "" && !NBS.util.isDate(frm.applyDt.value)) {
		alert("적용일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 주소변경 */
NBS.validate.paAddrChg = function (frm) {
	if (NBS.util.trim(frm.custNo.value) === "") {
		alert("고객번호을(를) 입력하세요.");
		frm.custNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.custNo.value) > 10) {
		alert("고객번호은(는) 10byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.chgSeq.value) === "") {
		alert("변경순번을(를) 입력하세요.");
		frm.chgSeq.focus();
		return false;
	}
	if (frm.chgSeq.value !== "" && isNaN(NBS.util.unformat(frm.chgSeq.value))) {
		alert("변경순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.befAddr.value) > 400) {
		alert("변경전주소은(는) 400byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.aftAddr.value) > 400) {
		alert("변경후주소은(는) 400byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.zip.value) > 6) {
		alert("우편번호은(는) 6byte 이내입니다.");
		return false;
	}
	if (frm.applyDt.value !== "" && !NBS.util.isDate(frm.applyDt.value)) {
		alert("적용일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 납입주기변경 */
NBS.validate.paPayCycleChg = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.chgSeq.value) === "") {
		alert("변경순번을(를) 입력하세요.");
		frm.chgSeq.focus();
		return false;
	}
	if (frm.chgSeq.value !== "" && isNaN(NBS.util.unformat(frm.chgSeq.value))) {
		alert("변경순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.befPremium.value !== "" && isNaN(NBS.util.unformat(frm.befPremium.value))) {
		alert("변경전보험료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.aftPremium.value !== "" && isNaN(NBS.util.unformat(frm.aftPremium.value))) {
		alert("변경후보험료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.applyDt.value !== "" && !NBS.util.isDate(frm.applyDt.value)) {
		alert("적용일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 감액 */
NBS.validate.paSaReduce = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.reduceSeq.value) === "") {
		alert("감액순번을(를) 입력하세요.");
		frm.reduceSeq.focus();
		return false;
	}
	if (frm.reduceSeq.value !== "" && isNaN(NBS.util.unformat(frm.reduceSeq.value))) {
		alert("감액순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.befSa.value !== "" && isNaN(NBS.util.unformat(frm.befSa.value))) {
		alert("변경전가입금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.aftSa.value !== "" && isNaN(NBS.util.unformat(frm.aftSa.value))) {
		alert("변경후가입금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.refundAmt.value !== "" && isNaN(NBS.util.unformat(frm.refundAmt.value))) {
		alert("감액환급금은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.applyDt.value !== "" && !NBS.util.isDate(frm.applyDt.value)) {
		alert("적용일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 특약중도부가 */
NBS.validate.paRiderAdd = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.addSeq.value) === "") {
		alert("부가순번을(를) 입력하세요.");
		frm.addSeq.focus();
		return false;
	}
	if (frm.addSeq.value !== "" && isNaN(NBS.util.unformat(frm.addSeq.value))) {
		alert("부가순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.riderCd.value) > 6) {
		alert("특약코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (frm.riderSa.value !== "" && isNaN(NBS.util.unformat(frm.riderSa.value))) {
		alert("특약가입금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.riderPremium.value !== "" && isNaN(NBS.util.unformat(frm.riderPremium.value))) {
		alert("특약보험료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.applyDt.value !== "" && !NBS.util.isDate(frm.applyDt.value)) {
		alert("적용일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 특약해지 */
NBS.validate.paRiderCancel = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.cancelSeq.value) === "") {
		alert("해지순번을(를) 입력하세요.");
		frm.cancelSeq.focus();
		return false;
	}
	if (frm.cancelSeq.value !== "" && isNaN(NBS.util.unformat(frm.cancelSeq.value))) {
		alert("해지순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.riderCd.value) > 6) {
		alert("특약코드은(는) 6byte 이내입니다.");
		return false;
	}
	if (frm.refundAmt.value !== "" && isNaN(NBS.util.unformat(frm.refundAmt.value))) {
		alert("해지환급금은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.applyDt.value !== "" && !NBS.util.isDate(frm.applyDt.value)) {
		alert("적용일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 해약 */
NBS.validate.paSurrender = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (frm.reqDt.value !== "" && !NBS.util.isDate(frm.reqDt.value)) {
		alert("신청일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.surrenderDt.value !== "" && !NBS.util.isDate(frm.surrenderDt.value)) {
		alert("해약일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.reserveAmt.value !== "" && isNaN(NBS.util.unformat(frm.reserveAmt.value))) {
		alert("책임준비금은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.deductAmt.value !== "" && isNaN(NBS.util.unformat(frm.deductAmt.value))) {
		alert("해약공제액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.loanBalance.value !== "" && isNaN(NBS.util.unformat(frm.loanBalance.value))) {
		alert("약관대출잔액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.unpaidPremium.value !== "" && isNaN(NBS.util.unformat(frm.unpaidPremium.value))) {
		alert("미납보험료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.surrenderAmt.value !== "" && isNaN(NBS.util.unformat(frm.surrenderAmt.value))) {
		alert("해약환급금은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.taxAmt.value !== "" && isNaN(NBS.util.unformat(frm.taxAmt.value))) {
		alert("원천징수세액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.payAmt.value !== "" && isNaN(NBS.util.unformat(frm.payAmt.value))) {
		alert("실지급액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (NBS.util.byteLength(frm.bankCd.value) > 3) {
		alert("은행코드은(는) 3byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.acctNo.value) > 20) {
		alert("계좌번호은(는) 20byte 이내입니다.");
		return false;
	}
	return true;
};

/* 부활 */
NBS.validate.paRevival = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (frm.lapseDt.value !== "" && !NBS.util.isDate(frm.lapseDt.value)) {
		alert("실효일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.reqDt.value !== "" && !NBS.util.isDate(frm.reqDt.value)) {
		alert("부활신청일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.unpaidCnt.value !== "" && isNaN(NBS.util.unformat(frm.unpaidCnt.value))) {
		alert("미납회차은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.unpaidPremium.value !== "" && isNaN(NBS.util.unformat(frm.unpaidPremium.value))) {
		alert("미납보험료은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.interestAmt.value !== "" && isNaN(NBS.util.unformat(frm.interestAmt.value))) {
		alert("연체이자은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.revivalDt.value !== "" && !NBS.util.isDate(frm.revivalDt.value)) {
		alert("부활일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 실효 */
NBS.validate.paLapse = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.lapseSeq.value) === "") {
		alert("실효순번을(를) 입력하세요.");
		frm.lapseSeq.focus();
		return false;
	}
	if (frm.lapseSeq.value !== "" && isNaN(NBS.util.unformat(frm.lapseSeq.value))) {
		alert("실효순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.noticeDt.value !== "" && !NBS.util.isDate(frm.noticeDt.value)) {
		alert("납입최고일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.lapseDt.value !== "" && !NBS.util.isDate(frm.lapseDt.value)) {
		alert("실효일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.unpaidCnt.value !== "" && isNaN(NBS.util.unformat(frm.unpaidCnt.value))) {
		alert("미납회차은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 약관대출 */
NBS.validate.paLoan = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.loanSeq.value) === "") {
		alert("대출순번을(를) 입력하세요.");
		frm.loanSeq.focus();
		return false;
	}
	if (frm.loanSeq.value !== "" && isNaN(NBS.util.unformat(frm.loanSeq.value))) {
		alert("대출순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.loanDt.value !== "" && !NBS.util.isDate(frm.loanDt.value)) {
		alert("대출일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.loanAmt.value !== "" && isNaN(NBS.util.unformat(frm.loanAmt.value))) {
		alert("대출금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.loanRate.value !== "" && isNaN(NBS.util.unformat(frm.loanRate.value))) {
		alert("대출이율은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.balanceAmt.value !== "" && isNaN(NBS.util.unformat(frm.balanceAmt.value))) {
		alert("대출잔액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.maxLoanAmt.value !== "" && isNaN(NBS.util.unformat(frm.maxLoanAmt.value))) {
		alert("대출한도은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.repayDt.value !== "" && !NBS.util.isDate(frm.repayDt.value)) {
		alert("상환일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 대출상환 */
NBS.validate.paLoanRepay = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.repaySeq.value) === "") {
		alert("상환순번을(를) 입력하세요.");
		frm.repaySeq.focus();
		return false;
	}
	if (frm.repaySeq.value !== "" && isNaN(NBS.util.unformat(frm.repaySeq.value))) {
		alert("상환순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.loanSeq.value !== "" && isNaN(NBS.util.unformat(frm.loanSeq.value))) {
		alert("대출순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.repayDt.value !== "" && !NBS.util.isDate(frm.repayDt.value)) {
		alert("상환일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.principalAmt.value !== "" && isNaN(NBS.util.unformat(frm.principalAmt.value))) {
		alert("원금은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.interestAmt.value !== "" && isNaN(NBS.util.unformat(frm.interestAmt.value))) {
		alert("이자은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 만기 */
NBS.validate.paMaturity = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (frm.maturityDt.value !== "" && !NBS.util.isDate(frm.maturityDt.value)) {
		alert("만기일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.maturityAmt.value !== "" && isNaN(NBS.util.unformat(frm.maturityAmt.value))) {
		alert("만기환급금은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.dividendAmt.value !== "" && isNaN(NBS.util.unformat(frm.dividendAmt.value))) {
		alert("배당금은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.taxAmt.value !== "" && isNaN(NBS.util.unformat(frm.taxAmt.value))) {
		alert("세액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.payAmt.value !== "" && isNaN(NBS.util.unformat(frm.payAmt.value))) {
		alert("지급액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.noticeDt.value !== "" && !NBS.util.isDate(frm.noticeDt.value)) {
		alert("안내일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.payDt.value !== "" && !NBS.util.isDate(frm.payDt.value)) {
		alert("지급일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 연금지급 */
NBS.validate.paAnnuity = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.payTimes.value) === "") {
		alert("지급회차을(를) 입력하세요.");
		frm.payTimes.focus();
		return false;
	}
	if (frm.payTimes.value !== "" && isNaN(NBS.util.unformat(frm.payTimes.value))) {
		alert("지급회차은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.payDt.value !== "" && !NBS.util.isDate(frm.payDt.value)) {
		alert("지급일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.payAmt.value !== "" && isNaN(NBS.util.unformat(frm.payAmt.value))) {
		alert("연금액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.taxAmt.value !== "" && isNaN(NBS.util.unformat(frm.taxAmt.value))) {
		alert("세액은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.guarYy.value !== "" && isNaN(NBS.util.unformat(frm.guarYy.value))) {
		alert("보증기간은(는) 숫자만 입력하세요.");
		return false;
	}
	return true;
};

/* 배당 */
NBS.validate.paDividend = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.divYy.value) === "") {
		alert("배당년도을(를) 입력하세요.");
		frm.divYy.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.divYy.value) > 4) {
		alert("배당년도은(는) 4byte 이내입니다.");
		return false;
	}
	if (frm.divAmt.value !== "" && isNaN(NBS.util.unformat(frm.divAmt.value))) {
		alert("배당금은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.payDt.value !== "" && !NBS.util.isDate(frm.payDt.value)) {
		alert("지급일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 증권재발행 */
NBS.validate.paPolicyReissue = function (frm) {
	if (NBS.util.trim(frm.contNo.value) === "") {
		alert("증권번호을(를) 입력하세요.");
		frm.contNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.trim(frm.reissueSeq.value) === "") {
		alert("재발행순번을(를) 입력하세요.");
		frm.reissueSeq.focus();
		return false;
	}
	if (frm.reissueSeq.value !== "" && isNaN(NBS.util.unformat(frm.reissueSeq.value))) {
		alert("재발행순번은(는) 숫자만 입력하세요.");
		return false;
	}
	if (frm.reqDt.value !== "" && !NBS.util.isDate(frm.reqDt.value)) {
		alert("신청일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (frm.issueDt.value !== "" && !NBS.util.isDate(frm.issueDt.value)) {
		alert("발행일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* 민원 */
NBS.validate.paComplaint = function (frm) {
	if (NBS.util.trim(frm.complaintNo.value) === "") {
		alert("민원번호을(를) 입력하세요.");
		frm.complaintNo.focus();
		return false;
	}
	if (NBS.util.byteLength(frm.complaintNo.value) > 14) {
		alert("민원번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.contNo.value) > 14) {
		alert("증권번호은(는) 14byte 이내입니다.");
		return false;
	}
	if (frm.receiptDt.value !== "" && !NBS.util.isDate(frm.receiptDt.value)) {
		alert("접수일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.contentCn.value) > 4000) {
		alert("민원내용은(는) 4000byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.answerCn.value) > 4000) {
		alert("답변내용은(는) 4000byte 이내입니다.");
		return false;
	}
	if (NBS.util.byteLength(frm.handlerId.value) > 20) {
		alert("처리자은(는) 20byte 이내입니다.");
		return false;
	}
	if (frm.closeDt.value !== "" && !NBS.util.isDate(frm.closeDt.value)) {
		alert("종결일 날짜 형식(YYYYMMDD)이 올바르지 않습니다.");
		return false;
	}
	return true;
};

/* ============================================================
 * 5. 상품별 예상보험료 (상담용 근사치, 2015 영업지원팀 요청)
 *    요율은 2015 기준 엑셀에서 옮김. 이후 요율 개정 미반영.
 * ============================================================ */
NBS.premium = {};

/* (무)누리든든종신보험 */
NBS.premium.L0101 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 15 || age > 65) {
		return { premium: 0, msg: "가입나이 15~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [1.01, 2.83, 1.33, 7.29, 8.29, 1.93, 11.89, 11.87][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리평생종신보험 */
NBS.premium.L0102 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 15 || age > 70) {
		return { premium: 0, msg: "가입나이 15~70세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [1.52, 11.86, 7.81, 7.50, 6.98, 4.13, 3.35, 6.81][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리스마트종신보험 */
NBS.premium.L0103 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 19 || age > 60) {
		return { premium: 0, msg: "가입나이 19~60세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [4.15, 2.72, 9.38, 4.83, 9.35, 4.67, 10.22, 2.46][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리하이브리드종신보험 */
NBS.premium.L0104 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 15 || age > 65) {
		return { premium: 0, msg: "가입나이 15~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [7.68, 4.27, 6.24, 1.78, 10.82, 11.79, 10.51, 5.82][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리경영인정기종신보험 */
NBS.premium.L0105 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 25 || age > 70) {
		return { premium: 0, msg: "가입나이 25~70세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [2.80, 3.79, 1.60, 6.76, 9.47, 8.22, 5.99, 4.34][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리간편종신보험 */
NBS.premium.L0106 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 35 || age > 75) {
		return { premium: 0, msg: "가입나이 35~75세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [8.04, 5.58, 9.19, 4.81, 2.89, 2.92, 8.20, 11.16][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리든든정기보험 */
NBS.premium.L0201 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 15 || age > 60) {
		return { premium: 0, msg: "가입나이 15~60세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [1.78, 8.21, 11.10, 3.37, 9.07, 6.90, 2.26, 3.76][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리가족사랑정기보험 */
NBS.premium.L0202 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 20 || age > 60) {
		return { premium: 0, msg: "가입나이 20~60세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [3.16, 3.45, 10.65, 4.87, 1.43, 7.67, 10.22, 1.41][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리체증형정기보험 */
NBS.premium.L0203 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 20 || age > 55) {
		return { premium: 0, msg: "가입나이 20~55세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [10.26, 5.99, 5.05, 3.52, 4.36, 5.08, 7.26, 5.83][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리온라인정기보험 */
NBS.premium.L0204 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 19 || age > 55) {
		return { premium: 0, msg: "가입나이 19~55세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [9.51, 11.30, 7.38, 11.84, 8.34, 3.41, 3.71, 4.39][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리대출안심정기보험 */
NBS.premium.L0205 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 20 || age > 65) {
		return { premium: 0, msg: "가입나이 20~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [7.34, 1.96, 10.64, 7.79, 5.05, 11.32, 2.65, 3.03][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리암보험 */
NBS.premium.H0301 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 0 || age > 65) {
		return { premium: 0, msg: "가입나이 0~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [10.48, 11.81, 8.95, 11.25, 3.07, 5.34, 5.38, 7.71][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리든든암보험 */
NBS.premium.H0302 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 0 || age > 70) {
		return { premium: 0, msg: "가입나이 0~70세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [4.17, 10.20, 7.16, 9.03, 6.26, 5.91, 8.55, 2.58][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리간편암보험 */
NBS.premium.H0303 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 40 || age > 80) {
		return { premium: 0, msg: "가입나이 40~80세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [11.27, 2.75, 1.40, 3.46, 9.33, 2.07, 8.01, 7.66][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리재진단암보험 */
NBS.premium.H0304 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 15 || age > 65) {
		return { premium: 0, msg: "가입나이 15~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [7.36, 4.61, 2.14, 1.80, 3.26, 4.64, 8.91, 2.57][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리표적항암보험 */
NBS.premium.H0305 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 15 || age > 70) {
		return { premium: 0, msg: "가입나이 15~70세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [2.77, 11.36, 7.93, 9.66, 1.01, 11.91, 4.23, 1.53][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리여성암보험 */
NBS.premium.H0306 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 15 || age > 65) {
		return { premium: 0, msg: "가입나이 15~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [6.17, 6.30, 11.27, 9.32, 3.08, 9.93, 11.22, 8.44][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리CI보험 */
NBS.premium.H0401 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 15 || age > 60) {
		return { premium: 0, msg: "가입나이 15~60세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [11.27, 10.77, 1.93, 10.07, 2.79, 6.48, 2.25, 5.21][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리3대질병보험 */
NBS.premium.H0402 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 15 || age > 65) {
		return { premium: 0, msg: "가입나이 15~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [1.52, 7.13, 4.86, 9.53, 3.56, 7.25, 6.71, 6.17][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리뇌심장든든보험 */
NBS.premium.H0403 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 20 || age > 70) {
		return { premium: 0, msg: "가입나이 20~70세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [11.73, 9.74, 3.75, 2.68, 8.59, 7.04, 4.24, 5.39][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리간편3대질병보험 */
NBS.premium.H0404 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 40 || age > 80) {
		return { premium: 0, msg: "가입나이 40~80세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [4.91, 10.72, 2.76, 11.16, 7.92, 1.70, 1.30, 6.12][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리실손의료비보험 */
NBS.premium.H0501 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 0 || age > 60) {
		return { premium: 0, msg: "가입나이 0~60세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [11.48, 11.01, 2.50, 7.78, 11.54, 3.25, 3.73, 1.80][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리실손의료비보험II */
NBS.premium.H0502 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 0 || age > 65) {
		return { premium: 0, msg: "가입나이 0~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [3.00, 2.54, 4.34, 4.57, 4.26, 2.15, 7.89, 2.73][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리착한실손의료비보험 */
NBS.premium.H0503 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 0 || age > 65) {
		return { premium: 0, msg: "가입나이 0~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [2.60, 3.03, 2.07, 3.15, 9.82, 1.77, 2.87, 2.81][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리4세대실손의료비보험 */
NBS.premium.H0504 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 0 || age > 70) {
		return { premium: 0, msg: "가입나이 0~70세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [2.39, 5.92, 1.49, 5.33, 10.91, 7.15, 7.82, 6.42][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리유병력자실손의료비보험 */
NBS.premium.H0505 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 50 || age > 75) {
		return { premium: 0, msg: "가입나이 50~75세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [8.45, 11.26, 4.04, 6.35, 11.62, 4.59, 1.06, 10.30][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리우리아이보험 */
NBS.premium.H0601 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 0 || age > 15) {
		return { premium: 0, msg: "가입나이 0~15세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [8.58, 10.12, 8.08, 7.12, 8.99, 10.96, 1.86, 7.81][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리태아보험 */
NBS.premium.H0602 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 0 || age > 0) {
		return { premium: 0, msg: "가입나이 0~0세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [2.92, 7.26, 4.71, 6.30, 3.20, 3.75, 11.57, 2.78][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리아이든든보험 */
NBS.premium.H0603 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 0 || age > 30) {
		return { premium: 0, msg: "가입나이 0~30세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [3.54, 2.97, 9.49, 2.96, 8.76, 9.53, 2.04, 10.72][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리청소년보험 */
NBS.premium.H0604 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 10 || age > 19) {
		return { premium: 0, msg: "가입나이 10~19세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [1.50, 1.92, 1.45, 2.23, 10.13, 10.88, 11.97, 3.21][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리연금저축보험 */
NBS.premium.A0701 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 19 || age > 65) {
		return { premium: 0, msg: "가입나이 19~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [11.63, 2.53, 8.41, 3.76, 11.92, 3.10, 5.30, 1.41][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리즉시연금보험 */
NBS.premium.A0702 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 45 || age > 80) {
		return { premium: 0, msg: "가입나이 45~80세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [11.28, 7.87, 9.34, 10.40, 5.36, 6.21, 3.26, 4.07][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리개인연금보험 */
NBS.premium.A0703 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 19 || age > 70) {
		return { premium: 0, msg: "가입나이 19~70세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [11.86, 9.28, 3.90, 9.58, 3.85, 5.42, 6.02, 5.33][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리세제적격연금보험 */
NBS.premium.A0704 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 19 || age > 65) {
		return { premium: 0, msg: "가입나이 19~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [8.82, 5.65, 9.79, 4.78, 8.11, 2.14, 9.12, 4.83][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리저축보험 */
NBS.premium.S0801 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 0 || age > 70) {
		return { premium: 0, msg: "가입나이 0~70세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [1.61, 3.86, 6.32, 5.72, 6.37, 9.44, 4.76, 7.31][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리비과세저축보험 */
NBS.premium.S0802 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 19 || age > 70) {
		return { premium: 0, msg: "가입나이 19~70세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [4.17, 1.39, 8.30, 6.80, 7.99, 11.65, 11.57, 7.84][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* 누리목돈마련저축보험 */
NBS.premium.S0803 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 15 || age > 65) {
		return { premium: 0, msg: "가입나이 15~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [1.92, 11.36, 1.61, 6.65, 11.23, 9.09, 11.85, 10.93][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리치아보험 */
NBS.premium.H0901 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 5 || age > 65) {
		return { premium: 0, msg: "가입나이 5~65세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [8.11, 5.89, 11.26, 5.58, 9.49, 10.10, 11.96, 8.82][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리간병보험 */
NBS.premium.H0902 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 30 || age > 75) {
		return { premium: 0, msg: "가입나이 30~75세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [9.47, 8.39, 2.80, 5.26, 5.62, 1.26, 8.68, 7.37][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

/* (무)누리치매보험 */
NBS.premium.H0903 = function (birth, contDt, sexCd, sumAssured, payTermYy) {
	var age = NBS.age.insAge(birth, contDt);
	if (age < 40 || age > 80) {
		return { premium: 0, msg: "가입나이 40~80세" };
	}
	var band = Math.min(7, Math.floor(age / 10));
	var rate = [11.79, 1.36, 1.19, 7.28, 10.61, 10.12, 1.55, 3.35][band];
	if (sexCd === "2") {
		rate = rate * 0.85;
	}
	if (payTermYy >= 20) {
		rate = rate * 0.72;
	}
	var premium = Math.floor(sumAssured / 10000 * rate / 10) * 10;
	return { premium: premium, age: age, msg: "" };
};

NBS.premium.estimate = function (prodCd, birth, contDt, sexCd, sumAssured, payTermYy) {
	var fn = NBS.premium[prodCd];
	if (typeof fn !== "function") {
		return { premium: 0, msg: "예상보험료 미지원 상품" };
	}
	return fn(birth, contDt, sexCd, NBS.util.unformat(sumAssured), parseInt(payTermYy || "0", 10));
};
