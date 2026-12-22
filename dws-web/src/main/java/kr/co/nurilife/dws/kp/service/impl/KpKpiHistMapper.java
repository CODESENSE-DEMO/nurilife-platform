package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpKpiHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpKpiHistMapper.java
 * @Description : 핵심지표 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     박지영         최초생성
 * @ 2020.10.08     서준호         CSR-2020-0535 금감원 지적사항 반영
 * @ 2021.09.03     서준호         CSR-2021-0829 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpKpiHistMapper")
public interface KpKpiHistMapper {

	/** 핵심지표 변경이력 등록 */
	void registKpKpiHist(KpKpiHistVO vo) throws Exception;

	/** 핵심지표 변경이력 수정 */
	void modifyKpKpiHist(KpKpiHistVO vo) throws Exception;

	/** 핵심지표 변경이력 삭제 */
	void removeKpKpiHist(KpKpiHistVO vo) throws Exception;

	/** 핵심지표 변경이력 상세조회 */
	KpKpiHistVO retrieveKpKpiHist(KpKpiHistVO vo) throws Exception;

	/** 핵심지표 변경이력 목록조회 */
	List<?> retrieveKpKpiHistList(CmmDefaultVO searchVO) throws Exception;

	/** 핵심지표 변경이력 목록 건수 */
	int retrieveKpKpiHistListCnt(CmmDefaultVO searchVO);

}
