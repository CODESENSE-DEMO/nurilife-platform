package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpRiskIndexMonClsService.java
 * @Description : 리스크지표 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     서준호         최초생성
 * @ 2018.11.14     이정민         CSR-2018-0860 운영 오류 수정
 * @ 2019.09.09     김성훈         CSR-2019-0296 검색조건 기본값 변경
 * @ 2022.06.09     박지영         CSR-2022-0182 성능 개선(인덱스 힌트 추가)
 * @ 2023.10.03     이정민         CSR-2023-0813 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpRiskIndexMonClsService {

	/**
	 * 리스크지표 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpRiskIndexMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception;

	/**
	 * 리스크지표 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpRiskIndexMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception;

	/**
	 * 리스크지표 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpRiskIndexMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception;

	/**
	 * 리스크지표 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexMonClsVO
	 * @return 조회한 리스크지표 월마감
	 * @exception Exception
	 */
	KpRiskIndexMonClsVO retrieveKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception;

	/**
	 * 리스크지표 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 월마감 목록
	 * @exception Exception
	 */
	List<?> retrieveKpRiskIndexMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 리스크지표 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 월마감 총 갯수
	 * @exception
	 */
	int retrieveKpRiskIndexMonClsListCnt(CmmDefaultVO searchVO);

}
