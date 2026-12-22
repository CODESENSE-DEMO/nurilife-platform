package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpSubscriptionNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpSubscriptionNotiMapper.java
 * @Description : 보고서구독 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     최동욱         최초생성
 * @ 2018.03.13     신미경         CSR-2018-0755 성능 개선(인덱스 힌트 추가)
 * @ 2019.03.04     장혜린         CSR-2019-0167 상품 개정 반영
 * @ 2020.10.06     김성훈         CSR-2020-0648 불필요 로그 정리
 * @ 2023.04.05     한승우         CSR-2023-0514 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpSubscriptionNotiMapper")
public interface RpSubscriptionNotiMapper {

	/** 보고서구독 통지 등록 */
	void registRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception;

	/** 보고서구독 통지 수정 */
	void modifyRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception;

	/** 보고서구독 통지 삭제 */
	void removeRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception;

	/** 보고서구독 통지 상세조회 */
	RpSubscriptionNotiVO retrieveRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception;

	/** 보고서구독 통지 목록조회 */
	List<?> retrieveRpSubscriptionNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 보고서구독 통지 목록 건수 */
	int retrieveRpSubscriptionNotiListCnt(CmmDefaultVO searchVO);

}
