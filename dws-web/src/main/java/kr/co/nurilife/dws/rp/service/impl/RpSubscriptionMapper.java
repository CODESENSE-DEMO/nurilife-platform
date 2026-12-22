package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpSubscriptionVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpSubscriptionMapper.java
 * @Description : 보고서구독 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     신미경         최초생성
 * @ 2019.07.01     최동욱         CSR-2019-0618 불필요 로그 정리
 * @ 2021.01.19     서준호         CSR-2021-0660 차세대 전환 대응
 * @ 2021.03.24     정수진         CSR-2021-0738 개인정보 마스킹 적용
 * @ 2022.08.07     박지영         CSR-2022-0890 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpSubscriptionMapper")
public interface RpSubscriptionMapper {

	/** 보고서구독 등록 */
	void registRpSubscription(RpSubscriptionVO vo) throws Exception;

	/** 보고서구독 수정 */
	void modifyRpSubscription(RpSubscriptionVO vo) throws Exception;

	/** 보고서구독 삭제 */
	void removeRpSubscription(RpSubscriptionVO vo) throws Exception;

	/** 보고서구독 상세조회 */
	RpSubscriptionVO retrieveRpSubscription(RpSubscriptionVO vo) throws Exception;

	/** 보고서구독 목록조회 */
	List<?> retrieveRpSubscriptionList(CmmDefaultVO searchVO) throws Exception;

	/** 보고서구독 목록 건수 */
	int retrieveRpSubscriptionListCnt(CmmDefaultVO searchVO);

}
