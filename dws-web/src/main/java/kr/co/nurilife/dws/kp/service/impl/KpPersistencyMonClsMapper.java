package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpPersistencyMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpPersistencyMonClsMapper.java
 * @Description : 유지율지표 월마감 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     김성훈         최초생성
 * @ 2021.09.28     김성훈         CSR-2021-0626 성능 개선(인덱스 힌트 추가)
 * @ 2022.01.03     황보람         CSR-2022-0145 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpPersistencyMonClsMapper")
public interface KpPersistencyMonClsMapper {

	/** 유지율지표 월마감 등록 */
	void registKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception;

	/** 유지율지표 월마감 수정 */
	void modifyKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception;

	/** 유지율지표 월마감 삭제 */
	void removeKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception;

	/** 유지율지표 월마감 상세조회 */
	KpPersistencyMonClsVO retrieveKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception;

	/** 유지율지표 월마감 목록조회 */
	List<?> retrieveKpPersistencyMonClsList(CmmDefaultVO searchVO) throws Exception;

	/** 유지율지표 월마감 목록 건수 */
	int retrieveKpPersistencyMonClsListCnt(CmmDefaultVO searchVO);

}
