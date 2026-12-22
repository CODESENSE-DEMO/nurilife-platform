package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsDacMonClsService.java
 * @Description : 이연신계약비 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     최동욱         최초생성
 * @ 2020.02.24     최동욱         CSR-2020-0714 신규 상품 대응
 * @ 2022.02.09     임재현         CSR-2022-0097 정렬순서 변경
 * @ 2022.07.10     권혁진         CSR-2022-0772 정렬순서 변경
 * @ 2022.10.14     강민호         CSR-2022-0216 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsDacMonClsService {

	/**
	 * 이연신계약비 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsDacMonCls(RsDacMonClsVO vo) throws Exception;

	/**
	 * 이연신계약비 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsDacMonCls(RsDacMonClsVO vo) throws Exception;

	/**
	 * 이연신계약비 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsDacMonCls(RsDacMonClsVO vo) throws Exception;

	/**
	 * 이연신계약비 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacMonClsVO
	 * @return 조회한 이연신계약비 월마감
	 * @exception Exception
	 */
	RsDacMonClsVO selectRsDacMonCls(RsDacMonClsVO vo) throws Exception;

	/**
	 * 이연신계약비 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 월마감 목록
	 * @exception Exception
	 */
	List<?> selectRsDacMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이연신계약비 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 월마감 총 갯수
	 * @exception
	 */
	int selectRsDacMonClsListTotCnt(CmmDefaultVO searchVO);

}
