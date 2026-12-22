package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsReserveReconService;
import kr.co.nurilife.fis.rs.service.RsReserveReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsReserveReconServiceImpl.java
 * @Description : 책임준비금 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     강민호         최초생성
 * @ 2018.08.12     한승우         CSR-2018-0631 개인정보 마스킹 적용
 * @ 2023.12.13     신미경         CSR-2023-0002 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsReserveReconService")
public class RsReserveReconServiceImpl extends EgovAbstractServiceImpl implements RsReserveReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsReserveReconServiceImpl.class);

	/** RsReserveReconDAO */
	@Resource(name = "rsReserveReconDAO")
	private RsReserveReconDAO rsReserveReconDAO;

	/**
	 * 책임준비금 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsReserveRecon(RsReserveReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsReserveReconDAO.insertRsReserveRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 책임준비금 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsReserveRecon(RsReserveReconVO vo) throws Exception {
		rsReserveReconDAO.updateRsReserveRecon(vo);
	}

	/**
	 * 책임준비금 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsReserveRecon(RsReserveReconVO vo) throws Exception {
		rsReserveReconDAO.deleteRsReserveRecon(vo);
	}

	/**
	 * 책임준비금 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveReconVO
	 * @return 조회한 책임준비금 대사
	 * @exception Exception
	 */
	@Override
	public RsReserveReconVO selectRsReserveRecon(RsReserveReconVO vo) throws Exception {
		RsReserveReconVO resultVO = rsReserveReconDAO.selectRsReserveRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 책임준비금 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsReserveReconList(CmmDefaultVO searchVO) throws Exception {
		return rsReserveReconDAO.selectRsReserveReconList(searchVO);
	}

	/**
	 * 책임준비금 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsReserveReconListTotCnt(CmmDefaultVO searchVO) {
		return rsReserveReconDAO.selectRsReserveReconListTotCnt(searchVO);
	}

}
