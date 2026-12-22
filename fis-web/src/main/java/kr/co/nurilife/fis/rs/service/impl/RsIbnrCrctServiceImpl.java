package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsIbnrCrctService;
import kr.co.nurilife.fis.rs.service.RsIbnrCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsIbnrCrctServiceImpl.java
 * @Description : 미보고발생손해액 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     오지은         최초생성
 * @ 2016.10.21     윤태식         CSR-2016-0195 성능 개선(인덱스 힌트 추가)
 * @ 2016.11.27     오지은         CSR-2016-0855 컬럼 추가에 따른 수정
 * @ 2022.10.27     윤태식         CSR-2022-0612 성능 개선(인덱스 힌트 추가)
 * @ 2022.12.28     한승우         CSR-2022-0894 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsIbnrCrctService")
public class RsIbnrCrctServiceImpl extends EgovAbstractServiceImpl implements RsIbnrCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrCrctServiceImpl.class);

	/** RsIbnrCrctDAO */
	@Resource(name = "rsIbnrCrctDAO")
	private RsIbnrCrctDAO rsIbnrCrctDAO;

	/**
	 * 미보고발생손해액 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsIbnrCrct(RsIbnrCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsIbnrCrctDAO.insertRsIbnrCrct(vo);
		return vo.getIbnrNo();
	}

	/**
	 * 미보고발생손해액 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsIbnrCrct(RsIbnrCrctVO vo) throws Exception {
		rsIbnrCrctDAO.updateRsIbnrCrct(vo);
	}

	/**
	 * 미보고발생손해액 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsIbnrCrct(RsIbnrCrctVO vo) throws Exception {
		rsIbnrCrctDAO.deleteRsIbnrCrct(vo);
	}

	/**
	 * 미보고발생손해액 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrCrctVO
	 * @return 조회한 미보고발생손해액 정정
	 * @exception Exception
	 */
	@Override
	public RsIbnrCrctVO selectRsIbnrCrct(RsIbnrCrctVO vo) throws Exception {
		RsIbnrCrctVO resultVO = rsIbnrCrctDAO.selectRsIbnrCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 미보고발생손해액 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsIbnrCrctList(CmmDefaultVO searchVO) throws Exception {
		return rsIbnrCrctDAO.selectRsIbnrCrctList(searchVO);
	}

	/**
	 * 미보고발생손해액 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsIbnrCrctListTotCnt(CmmDefaultVO searchVO) {
		return rsIbnrCrctDAO.selectRsIbnrCrctListTotCnt(searchVO);
	}

}
