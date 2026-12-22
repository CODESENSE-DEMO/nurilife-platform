package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfTargetMonClsService.java
 * @Description : 영업목표 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     서준호         최초생성
 * @ 2017.01.07     박지영         CSR-2017-0352 금감원 지적사항 반영
 * @ 2017.05.24     강민호         CSR-2017-0474 차세대 전환 대응
 * @ 2023.08.19     한승우         CSR-2023-0307 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfTargetMonClsService {

	/**
	 * 영업목표 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfTargetMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfTargetMonCls(PfTargetMonClsVO vo) throws Exception;

	/**
	 * 영업목표 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfTargetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfTargetMonCls(PfTargetMonClsVO vo) throws Exception;

	/**
	 * 영업목표 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfTargetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfTargetMonCls(PfTargetMonClsVO vo) throws Exception;

	/**
	 * 영업목표 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetMonClsVO
	 * @return 조회한 영업목표 월마감
	 * @exception Exception
	 */
	PfTargetMonClsVO retrievePfTargetMonCls(PfTargetMonClsVO vo) throws Exception;

	/**
	 * 영업목표 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 월마감 목록
	 * @exception Exception
	 */
	List<?> retrievePfTargetMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 영업목표 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 월마감 총 갯수
	 * @exception
	 */
	int retrievePfTargetMonClsListCnt(CmmDefaultVO searchVO);

}
