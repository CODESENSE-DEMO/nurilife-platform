package kr.co.nurilife.sfa.ed.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdLicenseHistService.java
 * @Description : 판매자격 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     임재현         최초생성
 * @ 2017.02.07     임재현         CSR-2017-0167 조회조건 추가
 * @ 2018.09.11     김성훈         CSR-2018-0541 컬럼 추가에 따른 수정
 * @ 2019.05.09     오지은         CSR-2019-0800 차세대 전환 대응
 * @ 2022.11.11     권혁진         CSR-2022-0737 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface EdLicenseHistService {

	/**
	 * 판매자격 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdLicenseHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registEdLicenseHist(EdLicenseHistVO vo) throws Exception;

	/**
	 * 판매자격 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdLicenseHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyEdLicenseHist(EdLicenseHistVO vo) throws Exception;

	/**
	 * 판매자격 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdLicenseHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeEdLicenseHist(EdLicenseHistVO vo) throws Exception;

	/**
	 * 판매자격 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseHistVO
	 * @return 조회한 판매자격 변경이력
	 * @exception Exception
	 */
	EdLicenseHistVO retrieveEdLicenseHist(EdLicenseHistVO vo) throws Exception;

	/**
	 * 판매자격 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveEdLicenseHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 판매자격 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 변경이력 총 갯수
	 * @exception
	 */
	int retrieveEdLicenseHistListCnt(CmmDefaultVO searchVO);

}
