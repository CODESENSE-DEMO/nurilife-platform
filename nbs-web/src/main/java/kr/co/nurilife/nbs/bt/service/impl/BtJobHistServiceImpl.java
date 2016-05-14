package kr.co.nurilife.nbs.bt.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.bt.service.BtJobHistService;
import kr.co.nurilife.nbs.bt.service.BtJobHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BtJobHistServiceImpl.java
 * @Description : 배치이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.14     윤태식         최초생성
 * @ 2017.01.02     신미경         CSR-2017-0509 상품 개정 반영
 * @ 2017.08.23     황보람         CSR-2017-0499 성능 개선(인덱스 힌트 추가)
 * @ 2018.04.14     장혜린         CSR-2018-0654 운영 오류 수정
 * @ 2021.11.19     한승우         CSR-2021-0892 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2016.05.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("btJobHistService")
public class BtJobHistServiceImpl extends EgovAbstractServiceImpl implements BtJobHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BtJobHistServiceImpl.class);

	/** BtJobHistMapper */
	@Resource(name = "btJobHistMapper")
	private BtJobHistMapper btJobHistMapper;

	/**
	 * 배치이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BtJobHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBtJobHist(BtJobHistVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		btJobHistMapper.registBtJobHist(vo);
		return vo.getJobId();
	}

	/**
	 * 배치이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BtJobHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBtJobHist(BtJobHistVO vo) throws Exception {
		btJobHistMapper.modifyBtJobHist(vo);
	}

	/**
	 * 배치이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BtJobHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBtJobHist(BtJobHistVO vo) throws Exception {
		btJobHistMapper.removeBtJobHist(vo);
	}

	/**
	 * 배치이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BtJobHistVO
	 * @return 조회한 배치이력
	 * @exception Exception
	 */
	@Override
	public BtJobHistVO retrieveBtJobHist(BtJobHistVO vo) throws Exception {
		BtJobHistVO resultVO = btJobHistMapper.retrieveBtJobHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 배치이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배치이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBtJobHistList(CmmDefaultVO searchVO) throws Exception {
		return btJobHistMapper.retrieveBtJobHistList(searchVO);
	}

	/**
	 * 배치이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배치이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBtJobHistListCnt(CmmDefaultVO searchVO) {
		return btJobHistMapper.retrieveBtJobHistListCnt(searchVO);
	}

}
