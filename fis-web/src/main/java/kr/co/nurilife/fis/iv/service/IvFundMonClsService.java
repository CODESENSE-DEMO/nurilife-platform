package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvFundMonClsService.java
 * @Description : 수익증권 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     임재현         최초생성
 * @ 2017.09.10     최동욱         CSR-2017-0152 신규 상품 대응
 * @ 2024.07.11     신미경         CSR-2024-0834 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvFundMonClsService {

	/**
	 * 수익증권 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvFundMonCls(IvFundMonClsVO vo) throws Exception;

	/**
	 * 수익증권 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvFundMonCls(IvFundMonClsVO vo) throws Exception;

	/**
	 * 수익증권 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvFundMonCls(IvFundMonClsVO vo) throws Exception;

	/**
	 * 수익증권 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundMonClsVO
	 * @return 조회한 수익증권 월마감
	 * @exception Exception
	 */
	IvFundMonClsVO selectIvFundMonCls(IvFundMonClsVO vo) throws Exception;

	/**
	 * 수익증권 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 월마감 목록
	 * @exception Exception
	 */
	List<?> selectIvFundMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수익증권 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 월마감 총 갯수
	 * @exception
	 */
	int selectIvFundMonClsListTotCnt(CmmDefaultVO searchVO);

}
