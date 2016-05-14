package kr.co.nurilife.nbs.bt.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.bt.service.BtJobMstService;
import kr.co.nurilife.nbs.bt.service.BtJobMstVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BtJobMstServiceImpl.java
 * @Description : 배치작업 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.12     윤태식         최초생성
 * @ 2017.01.18     한승우         CSR-2017-0778 컬럼 추가에 따른 수정
 * @ 2019.02.01     신미경         CSR-2019-0559 금감원 지적사항 반영
 * @ 2022.06.24     권혁진         CSR-2022-0072 차세대 전환 대응
 * @ 2023.09.18     신미경         CSR-2023-0376 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2016.05.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("btJobMstService")
public class BtJobMstServiceImpl extends EgovAbstractServiceImpl implements BtJobMstService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BtJobMstServiceImpl.class);

	/** BtJobMstMapper */
	@Resource(name = "btJobMstMapper")
	private BtJobMstMapper btJobMstMapper;

	/**
	 * 배치작업을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BtJobMstVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBtJobMst(BtJobMstVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		btJobMstMapper.registBtJobMst(vo);
		return vo.getJobId();
	}

	/**
	 * 배치작업을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BtJobMstVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBtJobMst(BtJobMstVO vo) throws Exception {
		btJobMstMapper.modifyBtJobMst(vo);
	}

	/**
	 * 배치작업을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BtJobMstVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBtJobMst(BtJobMstVO vo) throws Exception {
		btJobMstMapper.removeBtJobMst(vo);
	}

	/**
	 * 배치작업을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BtJobMstVO
	 * @return 조회한 배치작업
	 * @exception Exception
	 */
	@Override
	public BtJobMstVO retrieveBtJobMst(BtJobMstVO vo) throws Exception {
		BtJobMstVO resultVO = btJobMstMapper.retrieveBtJobMst(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 배치작업 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배치작업 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBtJobMstList(CmmDefaultVO searchVO) throws Exception {
		return btJobMstMapper.retrieveBtJobMstList(searchVO);
	}

	/**
	 * 배치작업 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배치작업 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBtJobMstListCnt(CmmDefaultVO searchVO) {
		return btJobMstMapper.retrieveBtJobMstListCnt(searchVO);
	}

}
