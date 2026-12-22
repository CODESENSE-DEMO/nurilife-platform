package kr.co.nurilife.dws.gv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvAccessGrantNotiService.java
 * @Description : 데이터권한 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     박지영         최초생성
 * @ 2020.08.16     신미경         CSR-2020-0324 차세대 전환 대응
 * @ 2020.10.25     한승우         CSR-2020-0104 정렬순서 변경
 * @ 2021.03.08     최동욱         CSR-2021-0132 예외처리 보완
 * @ 2021.09.03     이정민         CSR-2021-0873 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GvAccessGrantNotiService {

	/**
	 * 데이터권한 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvAccessGrantNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception;

	/**
	 * 데이터권한 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvAccessGrantNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception;

	/**
	 * 데이터권한 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvAccessGrantNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception;

	/**
	 * 데이터권한 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantNotiVO
	 * @return 조회한 데이터권한 통지
	 * @exception Exception
	 */
	GvAccessGrantNotiVO retrieveGvAccessGrantNoti(GvAccessGrantNotiVO vo) throws Exception;

	/**
	 * 데이터권한 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveGvAccessGrantNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 데이터권한 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 통지 총 갯수
	 * @exception
	 */
	int retrieveGvAccessGrantNotiListCnt(CmmDefaultVO searchVO);

}
