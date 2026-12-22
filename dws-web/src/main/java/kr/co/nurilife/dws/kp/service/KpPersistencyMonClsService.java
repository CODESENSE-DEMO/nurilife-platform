package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpPersistencyMonClsService.java
 * @Description : 유지율지표 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     한승우         최초생성
 * @ 2018.05.15     오지은         CSR-2018-0364 금감원 지적사항 반영
 * @ 2021.11.12     최동욱         CSR-2021-0016 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpPersistencyMonClsService {

	/**
	 * 유지율지표 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpPersistencyMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception;

	/**
	 * 유지율지표 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpPersistencyMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception;

	/**
	 * 유지율지표 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpPersistencyMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception;

	/**
	 * 유지율지표 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyMonClsVO
	 * @return 조회한 유지율지표 월마감
	 * @exception Exception
	 */
	KpPersistencyMonClsVO retrieveKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception;

	/**
	 * 유지율지표 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 월마감 목록
	 * @exception Exception
	 */
	List<?> retrieveKpPersistencyMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 유지율지표 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 월마감 총 갯수
	 * @exception
	 */
	int retrieveKpPersistencyMonClsListCnt(CmmDefaultVO searchVO);

}
