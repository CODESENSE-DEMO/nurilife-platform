package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcRemedyMonClsService.java
 * @Description : 개선과제 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     정수진         최초생성
 * @ 2014.07.13     권혁진         CSR-2014-0205 화면 항목 변경
 * @ 2016.09.24     정수진         CSR-2016-0607 개인정보 마스킹 적용
 * @ 2018.02.16     황보람         CSR-2018-0026 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcRemedyMonClsService {

	/**
	 * 개선과제 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception;

	/**
	 * 개선과제 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception;

	/**
	 * 개선과제 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception;

	/**
	 * 개선과제 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyMonClsVO
	 * @return 조회한 개선과제 월마감
	 * @exception Exception
	 */
	VcRemedyMonClsVO selectVcRemedyMonCls(VcRemedyMonClsVO vo) throws Exception;

	/**
	 * 개선과제 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 월마감 목록
	 * @exception Exception
	 */
	List<?> selectVcRemedyMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 개선과제 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 월마감 총 갯수
	 * @exception
	 */
	int selectVcRemedyMonClsListTotCnt(CmmDefaultVO searchVO);

}
