package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxWithholdingMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxWithholdingMonClsDAO.java
 * @Description : 원천세 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     정수진         최초생성
 * @ 2013.12.02     서준호         CSR-2013-0301 운영 오류 수정
 * @ 2020.04.27     조은비         CSR-2020-0060 차세대 전환 대응
 * @ 2021.01.14     박지영         CSR-2021-0477 운영 오류 수정
 * @ 2024.02.05     최동욱         CSR-2024-0151 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txWithholdingMonClsDAO")
public class TxWithholdingMonClsDAO extends EgovAbstractMapper {

	/**
	 * 원천세 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingMonClsVO
	 * @exception Exception
	 */
	public void insertTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception {
		insert("txWithholdingMonClsDAO.insertTxWithholdingMonCls", vo);
	}

	/**
	 * 원천세 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingMonClsVO
	 * @exception Exception
	 */
	public void updateTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception {
		update("txWithholdingMonClsDAO.updateTxWithholdingMonCls", vo);
	}

	/**
	 * 원천세 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingMonClsVO
	 * @exception Exception
	 */
	public void deleteTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception {
		delete("txWithholdingMonClsDAO.deleteTxWithholdingMonCls", vo);
	}

	/**
	 * 원천세 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingMonClsVO
	 * @return 조회한 원천세 월마감
	 * @exception Exception
	 */
	public TxWithholdingMonClsVO selectTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception {
		return (TxWithholdingMonClsVO) selectOne("txWithholdingMonClsDAO.selectTxWithholdingMonCls", vo);
	}

	/**
	 * 원천세 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectTxWithholdingMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txWithholdingMonClsDAO.selectTxWithholdingMonClsList", searchVO);
	}

	/**
	 * 원천세 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 월마감 총 갯수
	 * @exception
	 */
	public int selectTxWithholdingMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txWithholdingMonClsDAO.selectTxWithholdingMonClsListTotCnt", searchVO);
	}

}
