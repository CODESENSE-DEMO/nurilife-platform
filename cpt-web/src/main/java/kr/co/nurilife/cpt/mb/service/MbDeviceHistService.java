package kr.co.nurilife.cpt.mb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MbDeviceHistService.java
 * @Description : 등록기기 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     김성훈         최초생성
 * @ 2019.02.11     장혜린         CSR-2019-0009 화면 항목 변경
 * @ 2022.01.04     정수진         CSR-2022-0532 운영 오류 수정
 * @ 2024.04.26     박지영         CSR-2024-0153 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MbDeviceHistService {

	/**
	 * 등록기기 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbDeviceHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMbDeviceHist(MbDeviceHistVO vo) throws Exception;

	/**
	 * 등록기기 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbDeviceHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMbDeviceHist(MbDeviceHistVO vo) throws Exception;

	/**
	 * 등록기기 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbDeviceHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMbDeviceHist(MbDeviceHistVO vo) throws Exception;

	/**
	 * 등록기기 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceHistVO
	 * @return 조회한 등록기기 변경이력
	 * @exception Exception
	 */
	MbDeviceHistVO retrieveMbDeviceHist(MbDeviceHistVO vo) throws Exception;

	/**
	 * 등록기기 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveMbDeviceHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 등록기기 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 변경이력 총 갯수
	 * @exception
	 */
	int retrieveMbDeviceHistListCnt(CmmDefaultVO searchVO);

}
