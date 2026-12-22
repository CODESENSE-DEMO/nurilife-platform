<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%-- 정보계시스템 메뉴 --%>
<div id="menu">
	<dl><dt>공통</dt>
		<dd><a href="${pageContext.request.contextPath}/cmm/main.do">메인</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cmm/logout.do">로그아웃</a></dd>
	</dl>
	<dl><dt>수집</dt>
		<dd><a href="${pageContext.request.contextPath}/st/stEtlJob/list.do">적재작업</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stEtlJobHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stEtlJobTrgt/list.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stEtlJobErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stEtlJobDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stEtlJob/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/st/stSourceFile/list.do">원천파일</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stSourceFileHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stSourceFileRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stSourceFileErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stSourceFileAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stSourceFile/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/st/stChangeLog/list.do">변경분수집</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stChangeLogHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stChangeLogTrgt/list.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stChangeLogRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stChangeLogErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/st/stChangeLog/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>차원</dt>
		<dd><a href="${pageContext.request.contextPath}/dm/dmDimCustomer/list.do">고객차원</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimCustomerHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimCustomerCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimCustomerRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimCustomerDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimCustomer/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/dm/dmDimProduct/list.do">상품차원</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimProductHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimProductCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimProductRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimProductDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimProduct/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/dm/dmDimOrg/list.do">조직차원</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimOrgHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimOrgCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimOrgRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimOrgMonCls/list.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dm/dmDimOrg/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>팩트</dt>
		<dd><a href="${pageContext.request.contextPath}/ft/ftFactContract/list.do">계약팩트</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactContractHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactContractDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactContractMonCls/list.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactContractRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactContract/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ft/ftFactClaim/list.do">보험금팩트</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactClaimHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactClaimDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactClaimMonCls/list.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactClaimRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactClaim/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ft/ftFactPremium/list.do">수입보험료팩트</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactPremiumHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactPremiumDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactPremiumMonCls/list.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactPremiumRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactPremium/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ft/ftFactAgent/list.do">설계사실적팩트</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactAgentHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactAgentDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactAgentMonCls/list.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactAgentCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ft/ftFactAgent/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>보고서</dt>
		<dd><a href="${pageContext.request.contextPath}/rp/rpReport/list.do">정형보고서</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpReportHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpReportAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpReportDtl/list.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpReportAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpReport/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rp/rpRegulatory/list.do">감독보고</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpRegulatoryHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpRegulatoryAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpRegulatoryRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpRegulatoryErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpRegulatory/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rp/rpSubscription/list.do">보고서구독</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpSubscriptionHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpSubscriptionNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpSubscriptionErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpSubscriptionDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rp/rpSubscription/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>지표</dt>
		<dd><a href="${pageContext.request.contextPath}/kp/kpKpi/list.do">핵심지표</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpKpiHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpKpiAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpKpiMonCls/list.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpKpiCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpKpi/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/kp/kpRiskIndex/list.do">리스크지표</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpRiskIndexHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpRiskIndexNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpRiskIndexMonCls/list.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpRiskIndexErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpRiskIndex/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/kp/kpPersistency/list.do">유지율지표</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpPersistencyHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpPersistencyDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpPersistencyMonCls/list.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpPersistencyRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/kp/kpPersistency/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>품질</dt>
		<dd><a href="${pageContext.request.contextPath}/dq/dqQualityRule/list.do">품질규칙</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dq/dqQualityRuleHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dq/dqQualityRuleAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dq/dqQualityRuleErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dq/dqQualityRuleCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dq/dqQualityRule/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/dq/dqQualityResult/list.do">품질점검결과</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dq/dqQualityResultHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dq/dqQualityResultNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dq/dqQualityResultAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dq/dqQualityResultErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/dq/dqQualityResult/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>거버넌스</dt>
		<dd><a href="${pageContext.request.contextPath}/gv/gvMetaColumn/list.do">컬럼메타</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gv/gvMetaColumnHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gv/gvMetaColumnAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gv/gvMetaColumnCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gv/gvMetaColumnAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gv/gvMetaColumn/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/gv/gvAccessGrant/list.do">데이터권한</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gv/gvAccessGrantHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gv/gvAccessGrantAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gv/gvAccessGrantNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gv/gvAccessGrantTrgt/list.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/gv/gvAccessGrant/summary.do">- 현황</a></dd>
	</dl>
</div>
