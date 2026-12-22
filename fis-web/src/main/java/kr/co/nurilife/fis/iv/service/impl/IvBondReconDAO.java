package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvBondReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvBondReconDAO.java
 * @Description : 채권투자 대사에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     최동욱         최초생성
 * @ 2017.07.12     서준호         CSR-2017-0838 차세대 전환 대응
 * @ 2020.07.02     윤태식         CSR-2020-0238 검색조건 기본값 변경
 * @ 2020.12.18     박지영         CSR-2020-0720 검색조건 기본값 변경
 * @ 2024.02.15     최동욱         CSR-2024-0592 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivBondReconDAO")
public class IvBondReconDAO extends EgovAbstractMapper {

	/**
	 * 채권투자 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondReconVO
	 * @exception Exception
	 */
	public void insertIvBondRecon(IvBondReconVO vo) throws Exception {
		insert("ivBondReconDAO.insertIvBondRecon", vo);
	}

	/**
	 * 채권투자 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondReconVO
	 * @exception Exception
	 */
	public void updateIvBondRecon(IvBondReconVO vo) throws Exception {
		update("ivBondReconDAO.updateIvBondRecon", vo);
	}

	/**
	 * 채권투자 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondReconVO
	 * @exception Exception
	 */
	public void deleteIvBondRecon(IvBondReconVO vo) throws Exception {
		delete("ivBondReconDAO.deleteIvBondRecon", vo);
	}

	/**
	 * 채권투자 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondReconVO
	 * @return 조회한 채권투자 대사
	 * @exception Exception
	 */
	public IvBondReconVO selectIvBondRecon(IvBondReconVO vo) throws Exception {
		return (IvBondReconVO) selectOne("ivBondReconDAO.selectIvBondRecon", vo);
	}

	/**
	 * 채권투자 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 대사 목록
	 * @exception Exception
	 */
	public List<?> selectIvBondReconList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivBondReconDAO.selectIvBondReconList", searchVO);
	}

	/**
	 * 채권투자 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 대사 총 갯수
	 * @exception
	 */
	public int selectIvBondReconListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivBondReconDAO.selectIvBondReconListTotCnt", searchVO);
	}

}
