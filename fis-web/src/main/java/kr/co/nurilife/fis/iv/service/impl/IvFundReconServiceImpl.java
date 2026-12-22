package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvFundReconService;
import kr.co.nurilife.fis.iv.service.IvFundReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvFundReconServiceImpl.java
 * @Description : 수익증권 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     장혜린         최초생성
 * @ 2014.06.20     조은비         CSR-2014-0344 상품 개정 반영
 * @ 2017.03.04     박지영         CSR-2017-0850 권한 체크 추가
 * @ 2019.04.15     김성훈         CSR-2019-0490 예외처리 보완
 * @ 2020.09.22     박지영         CSR-2020-0322 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivFundReconService")
public class IvFundReconServiceImpl extends EgovAbstractServiceImpl implements IvFundReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvFundReconServiceImpl.class);

	/** IvFundReconDAO */
	@Resource(name = "ivFundReconDAO")
	private IvFundReconDAO ivFundReconDAO;

	/**
	 * 수익증권 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvFundRecon(IvFundReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivFundReconDAO.insertIvFundRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 수익증권 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvFundRecon(IvFundReconVO vo) throws Exception {
		ivFundReconDAO.updateIvFundRecon(vo);
	}

	/**
	 * 수익증권 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvFundRecon(IvFundReconVO vo) throws Exception {
		ivFundReconDAO.deleteIvFundRecon(vo);
	}

	/**
	 * 수익증권 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundReconVO
	 * @return 조회한 수익증권 대사
	 * @exception Exception
	 */
	@Override
	public IvFundReconVO selectIvFundRecon(IvFundReconVO vo) throws Exception {
		IvFundReconVO resultVO = ivFundReconDAO.selectIvFundRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수익증권 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvFundReconList(CmmDefaultVO searchVO) throws Exception {
		return ivFundReconDAO.selectIvFundReconList(searchVO);
	}

	/**
	 * 수익증권 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvFundReconListTotCnt(CmmDefaultVO searchVO) {
		return ivFundReconDAO.selectIvFundReconListTotCnt(searchVO);
	}

}
