<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%-- 회계·결산시스템 메뉴 --%>
<div id="menu">
	<dl><dt>공통</dt>
		<dd><a href="${pageContext.request.contextPath}/cmm/main.do">메인</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cmm/logout.do">로그아웃</a></dd>
	</dl>
	<dl><dt>총계정</dt>
		<dd><a href="${pageContext.request.contextPath}/gl/glSlipList.do">회계전표</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glSlipHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glSlipAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glSlipDtlList.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glSlipDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glSlip/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/gl/glAccountList.do">계정과목</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glAccountHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glAccountAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glAccountMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glAccountCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glAccount/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/gl/glBudgetList.do">예산</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glBudgetHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glBudgetAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glBudgetMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glBudgetCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glBudget/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/gl/glClosingList.do">결산작업</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glClosingHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glClosingAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glClosingErrList.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glClosingReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gl/glClosing/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>지급</dt>
		<dd><a href="${pageContext.request.contextPath}/ap/apPayReqList.do">지급요청</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apPayReqHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apPayReqAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apPayReqDtlList.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apPayReqNotiList.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apPayReq/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ap/apVendorList.do">거래처</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apVendorHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apVendorAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apVendorAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apVendorCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apVendor/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ap/apTransferFileList.do">이체파일</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apTransferFileHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apTransferFileReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apTransferFileErrList.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apTransferFileNotiList.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ap/apTransferFile/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>채권</dt>
		<dd><a href="${pageContext.request.contextPath}/ar/arReceivableList.do">미수채권</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ar/arReceivableHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ar/arReceivableCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ar/arReceivableReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ar/arReceivableMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ar/arReceivable/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ar/arSuspenseList.do">가수금</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ar/arSuspenseHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ar/arSuspenseTrgtList.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ar/arSuspenseReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ar/arSuspenseErrList.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ar/arSuspense/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>고정자산</dt>
		<dd><a href="${pageContext.request.contextPath}/fa/faAssetList.do">고정자산</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/fa/faAssetHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/fa/faAssetAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/fa/faAssetMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/fa/faAssetCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/fa/faAsset/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/fa/faDisposalList.do">자산처분</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/fa/faDisposalHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/fa/faDisposalAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/fa/faDisposalDtlList.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/fa/faDisposalAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/fa/faDisposal/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>투자자산</dt>
		<dd><a href="${pageContext.request.contextPath}/iv/ivBondList.do">채권투자</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivBondHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivBondReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivBondMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivBondDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivBond/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/iv/ivFundList.do">수익증권</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivFundHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivFundReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivFundMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivFundDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivFund/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/iv/ivLoanList.do">대출자산</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivLoanHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivLoanCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivLoanMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivLoanErrList.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/iv/ivLoan/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>준비금</dt>
		<dd><a href="${pageContext.request.contextPath}/rs/rsReserveList.do">책임준비금</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsReserveHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsReserveAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsReserveReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsReserveMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsReserve/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rs/rsIbnrList.do">미보고발생손해액</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsIbnrHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsIbnrAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsIbnrReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsIbnrCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsIbnr/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rs/rsDacList.do">이연신계약비</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsDacHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsDacMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsDacReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsDacCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rs/rsDac/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>세무</dt>
		<dd><a href="${pageContext.request.contextPath}/tx/txTaxInvoiceList.do">세금계산서</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txTaxInvoiceHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txTaxInvoiceErrList.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txTaxInvoiceReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txTaxInvoiceNotiList.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txTaxInvoice/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/tx/txWithholdingList.do">원천세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txWithholdingHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txWithholdingMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txWithholdingCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txWithholdingReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txWithholding/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/tx/txVatReportList.do">부가세신고</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txVatReportHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txVatReportAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txVatReportDtlList.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txVatReportAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/tx/txVatReport/summary.do">- 현황</a></dd>
	</dl>
</div>
