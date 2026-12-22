package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpPersistencyHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpPersistencyHistMapper.java
 * @Description : 유지율지표 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     한승우         최초생성
 * @ 2019.12.11     서준호         CSR-2019-0197 검색조건 기본값 변경
 * @ 2020.02.08     임재현         CSR-2020-0668 차세대 전환 대응
 * @ 2020.10.19     오지은         CSR-2020-0149 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpPersistencyHistMapper")
public interface KpPersistencyHistMapper {

	/** 유지율지표 변경이력 등록 */
	void registKpPersistencyHist(KpPersistencyHistVO vo) throws Exception;

	/** 유지율지표 변경이력 수정 */
	void modifyKpPersistencyHist(KpPersistencyHistVO vo) throws Exception;

	/** 유지율지표 변경이력 삭제 */
	void removeKpPersistencyHist(KpPersistencyHistVO vo) throws Exception;

	/** 유지율지표 변경이력 상세조회 */
	KpPersistencyHistVO retrieveKpPersistencyHist(KpPersistencyHistVO vo) throws Exception;

	/** 유지율지표 변경이력 목록조회 */
	List<?> retrieveKpPersistencyHistList(CmmDefaultVO searchVO) throws Exception;

	/** 유지율지표 변경이력 목록 건수 */
	int retrieveKpPersistencyHistListCnt(CmmDefaultVO searchVO);

}
