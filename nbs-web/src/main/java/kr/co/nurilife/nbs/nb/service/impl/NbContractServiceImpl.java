package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.nb.service.NbContractService;
import kr.co.nurilife.nbs.nb.service.NbContractVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : NbContractServiceImpl.java
 * @Description : 청약 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.15     임재현         최초생성
 * @ 2022.01.25     한승우         CSR-2022-0025 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2011.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("nbContractService")
public class NbContractServiceImpl extends EgovAbstractServiceImpl implements NbContractService {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbContractServiceImpl.class);

	/** NbContractDAO */
	@Resource(name = "nbContractDAO")
	private NbContractDAO nbContractDAO;

	/**
	 * 청약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbContractVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertNbContract(NbContractVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		nbContractDAO.insertNbContract(vo);
		return vo.getContNo();
	}

	/**
	 * 청약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbContractVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateNbContract(NbContractVO vo) throws Exception {
		nbContractDAO.updateNbContract(vo);
	}

	/**
	 * 청약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbContractVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteNbContract(NbContractVO vo) throws Exception {
		nbContractDAO.deleteNbContract(vo);
	}

	/**
	 * 청약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbContractVO
	 * @return 조회한 청약
	 * @exception Exception
	 */
	@Override
	public NbContractVO selectNbContract(NbContractVO vo) throws Exception {
		NbContractVO resultVO = nbContractDAO.selectNbContract(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 청약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectNbContractList(CmmDefaultVO searchVO) throws Exception {
		return nbContractDAO.selectNbContractList(searchVO);
	}

	/**
	 * 청약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약 총 갯수
	 * @exception
	 */
	@Override
	public int selectNbContractListTotCnt(CmmDefaultVO searchVO) {
		return nbContractDAO.selectNbContractListTotCnt(searchVO);
	}

}
