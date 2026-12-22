package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvBondReconService;
import kr.co.nurilife.fis.iv.service.IvBondReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvBondReconServiceImpl.java
 * @Description : 채권투자 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.02     김성훈         최초생성
 * @ 2023.09.18     장혜린         CSR-2023-0808 신규 상품 대응
 * @ 2023.09.19     이정민         CSR-2023-0265 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivBondReconService")
public class IvBondReconServiceImpl extends EgovAbstractServiceImpl implements IvBondReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondReconServiceImpl.class);

	/** IvBondReconDAO */
	@Resource(name = "ivBondReconDAO")
	private IvBondReconDAO ivBondReconDAO;

	/**
	 * 채권투자 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvBondRecon(IvBondReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivBondReconDAO.insertIvBondRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 채권투자 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvBondRecon(IvBondReconVO vo) throws Exception {
		ivBondReconDAO.updateIvBondRecon(vo);
	}

	/**
	 * 채권투자 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvBondRecon(IvBondReconVO vo) throws Exception {
		ivBondReconDAO.deleteIvBondRecon(vo);
	}

	/**
	 * 채권투자 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondReconVO
	 * @return 조회한 채권투자 대사
	 * @exception Exception
	 */
	@Override
	public IvBondReconVO selectIvBondRecon(IvBondReconVO vo) throws Exception {
		IvBondReconVO resultVO = ivBondReconDAO.selectIvBondRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 채권투자 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvBondReconList(CmmDefaultVO searchVO) throws Exception {
		return ivBondReconDAO.selectIvBondReconList(searchVO);
	}

	/**
	 * 채권투자 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvBondReconListTotCnt(CmmDefaultVO searchVO) {
		return ivBondReconDAO.selectIvBondReconListTotCnt(searchVO);
	}

}
