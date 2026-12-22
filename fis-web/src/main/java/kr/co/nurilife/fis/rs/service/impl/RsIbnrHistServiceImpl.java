package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsIbnrHistService;
import kr.co.nurilife.fis.rs.service.RsIbnrHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsIbnrHistServiceImpl.java
 * @Description : 미보고발생손해액 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.01     김성훈         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsIbnrHistService")
public class RsIbnrHistServiceImpl extends EgovAbstractServiceImpl implements RsIbnrHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrHistServiceImpl.class);

	/** RsIbnrHistDAO */
	@Resource(name = "rsIbnrHistDAO")
	private RsIbnrHistDAO rsIbnrHistDAO;

	/**
	 * 미보고발생손해액 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsIbnrHist(RsIbnrHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsIbnrHistDAO.insertRsIbnrHist(vo);
		return vo.getIbnrNo();
	}

	/**
	 * 미보고발생손해액 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsIbnrHist(RsIbnrHistVO vo) throws Exception {
		rsIbnrHistDAO.updateRsIbnrHist(vo);
	}

	/**
	 * 미보고발생손해액 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsIbnrHist(RsIbnrHistVO vo) throws Exception {
		rsIbnrHistDAO.deleteRsIbnrHist(vo);
	}

	/**
	 * 미보고발생손해액 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrHistVO
	 * @return 조회한 미보고발생손해액 변경이력
	 * @exception Exception
	 */
	@Override
	public RsIbnrHistVO selectRsIbnrHist(RsIbnrHistVO vo) throws Exception {
		RsIbnrHistVO resultVO = rsIbnrHistDAO.selectRsIbnrHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 미보고발생손해액 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsIbnrHistList(CmmDefaultVO searchVO) throws Exception {
		return rsIbnrHistDAO.selectRsIbnrHistList(searchVO);
	}

	/**
	 * 미보고발생손해액 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsIbnrHistListTotCnt(CmmDefaultVO searchVO) {
		return rsIbnrHistDAO.selectRsIbnrHistListTotCnt(searchVO);
	}

}
