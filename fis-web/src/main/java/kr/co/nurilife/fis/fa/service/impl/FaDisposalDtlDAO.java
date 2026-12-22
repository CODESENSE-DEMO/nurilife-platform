package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import kr.co.nurilife.fis.fa.service.FaDisposalDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : FaDisposalDtlDAO.java
 * @Description : 자산처분 상세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     정수진         최초생성
 * @ 2013.02.08     김성훈         CSR-2013-0172 상품 개정 반영
 * @ 2016.07.28     신미경         CSR-2016-0047 금감원 지적사항 반영
 * @ 2021.03.02     한승우         CSR-2021-0723 금감원 지적사항 반영
 * @ 2022.07.25     장혜린         CSR-2022-0291 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("faDisposalDtlDAO")
public class FaDisposalDtlDAO extends EgovAbstractMapper {

	/**
	 * 자산처분 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalDtlVO
	 * @exception Exception
	 */
	public void insertFaDisposalDtl(FaDisposalDtlVO vo) throws Exception {
		insert("faDisposalDtlDAO.insertFaDisposalDtl", vo);
	}

	/**
	 * 자산처분 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalDtlVO
	 * @exception Exception
	 */
	public void updateFaDisposalDtl(FaDisposalDtlVO vo) throws Exception {
		update("faDisposalDtlDAO.updateFaDisposalDtl", vo);
	}

	/**
	 * 자산처분 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalDtlVO
	 * @exception Exception
	 */
	public void deleteFaDisposalDtl(FaDisposalDtlVO vo) throws Exception {
		delete("faDisposalDtlDAO.deleteFaDisposalDtl", vo);
	}

	/**
	 * 자산처분 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalDtlVO
	 * @return 조회한 자산처분 상세
	 * @exception Exception
	 */
	public FaDisposalDtlVO selectFaDisposalDtl(FaDisposalDtlVO vo) throws Exception {
		return (FaDisposalDtlVO) selectOne("faDisposalDtlDAO.selectFaDisposalDtl", vo);
	}

	/**
	 * 자산처분 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 상세 목록
	 * @exception Exception
	 */
	public List<?> selectFaDisposalDtlList(CmmDefaultVO searchVO) throws Exception {
		return selectList("faDisposalDtlDAO.selectFaDisposalDtlList", searchVO);
	}

	/**
	 * 자산처분 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 상세 총 갯수
	 * @exception
	 */
	public int selectFaDisposalDtlListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("faDisposalDtlDAO.selectFaDisposalDtlListTotCnt", searchVO);
	}

}
