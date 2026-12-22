package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtJobRequestNotiService.java
 * @Description : 업무의뢰 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     권혁진         최초생성
 * @ 2014.04.09     임재현         CSR-2014-0258 성능 개선(인덱스 힌트 추가)
 * @ 2018.01.09     장혜린         CSR-2018-0231 검색조건 기본값 변경
 * @ 2020.08.19     한승우         CSR-2020-0866 금감원 지적사항 반영
 * @ 2024.02.19     신미경         CSR-2024-0692 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtJobRequestNotiService {

	/**
	 * 업무의뢰 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception;

	/**
	 * 업무의뢰 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception;

	/**
	 * 업무의뢰 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception;

	/**
	 * 업무의뢰 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestNotiVO
	 * @return 조회한 업무의뢰 통지
	 * @exception Exception
	 */
	CtJobRequestNotiVO selectCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception;

	/**
	 * 업무의뢰 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 통지 목록
	 * @exception Exception
	 */
	List<?> selectCtJobRequestNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 업무의뢰 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 통지 총 갯수
	 * @exception
	 */
	int selectCtJobRequestNotiListTotCnt(CmmDefaultVO searchVO);

}
