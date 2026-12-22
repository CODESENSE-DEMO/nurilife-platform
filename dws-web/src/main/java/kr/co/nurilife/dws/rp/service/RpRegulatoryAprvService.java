package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpRegulatoryAprvService.java
 * @Description : 감독보고 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     임재현         최초생성
 * @ 2018.04.23     장혜린         CSR-2018-0128 개인정보 마스킹 적용
 * @ 2022.12.22     조은비         CSR-2022-0565 운영 오류 수정
 * @ 2024.07.08     김성훈         CSR-2024-0041 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpRegulatoryAprvService {

	/**
	 * 감독보고 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpRegulatoryAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception;

	/**
	 * 감독보고 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpRegulatoryAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception;

	/**
	 * 감독보고 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpRegulatoryAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception;

	/**
	 * 감독보고 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryAprvVO
	 * @return 조회한 감독보고 결재
	 * @exception Exception
	 */
	RpRegulatoryAprvVO retrieveRpRegulatoryAprv(RpRegulatoryAprvVO vo) throws Exception;

	/**
	 * 감독보고 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveRpRegulatoryAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 감독보고 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 결재 총 갯수
	 * @exception
	 */
	int retrieveRpRegulatoryAprvListCnt(CmmDefaultVO searchVO);

}
