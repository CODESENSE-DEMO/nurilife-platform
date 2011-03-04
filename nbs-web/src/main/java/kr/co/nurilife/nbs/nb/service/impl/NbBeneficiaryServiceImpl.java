package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.nb.service.NbBeneficiaryService;
import kr.co.nurilife.nbs.nb.service.NbBeneficiaryVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : NbBeneficiaryServiceImpl.java
 * @Description : 수익자 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.22     정수진         최초생성
 * @ 2013.06.07     임재현         CSR-2013-0632 권한 체크 추가
 * @ 2018.10.13     임재현         CSR-2018-0214 권한 체크 추가
 * @ 2020.04.28     김성훈         CSR-2020-0084 컬럼 추가에 따른 수정
 * @ 2021.04.06     최동욱         CSR-2021-0399 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("nbBeneficiaryService")
public class NbBeneficiaryServiceImpl extends EgovAbstractServiceImpl implements NbBeneficiaryService {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbBeneficiaryServiceImpl.class);

	/** NbBeneficiaryDAO */
	@Resource(name = "nbBeneficiaryDAO")
	private NbBeneficiaryDAO nbBeneficiaryDAO;

	/**
	 * 수익자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbBeneficiaryVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertNbBeneficiary(NbBeneficiaryVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		nbBeneficiaryDAO.insertNbBeneficiary(vo);
		return vo.getContNo();
	}

	/**
	 * 수익자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbBeneficiaryVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateNbBeneficiary(NbBeneficiaryVO vo) throws Exception {
		nbBeneficiaryDAO.updateNbBeneficiary(vo);
	}

	/**
	 * 수익자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbBeneficiaryVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteNbBeneficiary(NbBeneficiaryVO vo) throws Exception {
		nbBeneficiaryDAO.deleteNbBeneficiary(vo);
	}

	/**
	 * 수익자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbBeneficiaryVO
	 * @return 조회한 수익자
	 * @exception Exception
	 */
	@Override
	public NbBeneficiaryVO selectNbBeneficiary(NbBeneficiaryVO vo) throws Exception {
		NbBeneficiaryVO resultVO = nbBeneficiaryDAO.selectNbBeneficiary(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수익자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익자 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectNbBeneficiaryList(CmmDefaultVO searchVO) throws Exception {
		return nbBeneficiaryDAO.selectNbBeneficiaryList(searchVO);
	}

	/**
	 * 수익자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익자 총 갯수
	 * @exception
	 */
	@Override
	public int selectNbBeneficiaryListTotCnt(CmmDefaultVO searchVO) {
		return nbBeneficiaryDAO.selectNbBeneficiaryListTotCnt(searchVO);
	}

}
