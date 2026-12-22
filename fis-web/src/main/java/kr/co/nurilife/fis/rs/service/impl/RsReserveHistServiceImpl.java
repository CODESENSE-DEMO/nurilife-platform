package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsReserveHistService;
import kr.co.nurilife.fis.rs.service.RsReserveHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsReserveHistServiceImpl.java
 * @Description : 책임준비금 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     윤태식         최초생성
 * @ 2017.12.03     정수진         CSR-2017-0759 정렬순서 변경
 * @ 2020.12.03     김성훈         CSR-2020-0180 예외처리 보완
 * @ 2022.07.20     장혜린         CSR-2022-0666 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsReserveHistService")
public class RsReserveHistServiceImpl extends EgovAbstractServiceImpl implements RsReserveHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsReserveHistServiceImpl.class);

	/** RsReserveHistDAO */
	@Resource(name = "rsReserveHistDAO")
	private RsReserveHistDAO rsReserveHistDAO;

	/**
	 * 책임준비금 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsReserveHist(RsReserveHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsReserveHistDAO.insertRsReserveHist(vo);
		return vo.getReserveNo();
	}

	/**
	 * 책임준비금 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsReserveHist(RsReserveHistVO vo) throws Exception {
		rsReserveHistDAO.updateRsReserveHist(vo);
	}

	/**
	 * 책임준비금 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsReserveHist(RsReserveHistVO vo) throws Exception {
		rsReserveHistDAO.deleteRsReserveHist(vo);
	}

	/**
	 * 책임준비금 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveHistVO
	 * @return 조회한 책임준비금 변경이력
	 * @exception Exception
	 */
	@Override
	public RsReserveHistVO selectRsReserveHist(RsReserveHistVO vo) throws Exception {
		RsReserveHistVO resultVO = rsReserveHistDAO.selectRsReserveHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 책임준비금 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsReserveHistList(CmmDefaultVO searchVO) throws Exception {
		return rsReserveHistDAO.selectRsReserveHistList(searchVO);
	}

	/**
	 * 책임준비금 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsReserveHistListTotCnt(CmmDefaultVO searchVO) {
		return rsReserveHistDAO.selectRsReserveHistListTotCnt(searchVO);
	}

}
