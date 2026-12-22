package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsIbnrReconService;
import kr.co.nurilife.fis.rs.service.RsIbnrReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsIbnrReconServiceImpl.java
 * @Description : 미보고발생손해액 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     정수진         최초생성
 * @ 2021.06.10     서준호         CSR-2021-0659 불필요 로그 정리
 * @ 2023.10.22     김성훈         CSR-2023-0298 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsIbnrReconService")
public class RsIbnrReconServiceImpl extends EgovAbstractServiceImpl implements RsIbnrReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrReconServiceImpl.class);

	/** RsIbnrReconDAO */
	@Resource(name = "rsIbnrReconDAO")
	private RsIbnrReconDAO rsIbnrReconDAO;

	/**
	 * 미보고발생손해액 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsIbnrRecon(RsIbnrReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsIbnrReconDAO.insertRsIbnrRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 미보고발생손해액 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsIbnrRecon(RsIbnrReconVO vo) throws Exception {
		rsIbnrReconDAO.updateRsIbnrRecon(vo);
	}

	/**
	 * 미보고발생손해액 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsIbnrRecon(RsIbnrReconVO vo) throws Exception {
		rsIbnrReconDAO.deleteRsIbnrRecon(vo);
	}

	/**
	 * 미보고발생손해액 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrReconVO
	 * @return 조회한 미보고발생손해액 대사
	 * @exception Exception
	 */
	@Override
	public RsIbnrReconVO selectRsIbnrRecon(RsIbnrReconVO vo) throws Exception {
		RsIbnrReconVO resultVO = rsIbnrReconDAO.selectRsIbnrRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 미보고발생손해액 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsIbnrReconList(CmmDefaultVO searchVO) throws Exception {
		return rsIbnrReconDAO.selectRsIbnrReconList(searchVO);
	}

	/**
	 * 미보고발생손해액 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsIbnrReconListTotCnt(CmmDefaultVO searchVO) {
		return rsIbnrReconDAO.selectRsIbnrReconListTotCnt(searchVO);
	}

}
