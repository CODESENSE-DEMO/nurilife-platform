package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityResultHistService;
import kr.co.nurilife.dws.dq.service.DqQualityResultHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DqQualityResultHistServiceImpl.java
 * @Description : 품질점검결과 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     김성훈         최초생성
 * @ 2024.05.28     한승우         CSR-2024-0735 정렬순서 변경
 * @ 2024.08.24     한승우         CSR-2024-0561 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dqQualityResultHistService")
public class DqQualityResultHistServiceImpl extends EgovAbstractServiceImpl implements DqQualityResultHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultHistServiceImpl.class);

	/** DqQualityResultHistMapper */
	@Resource(name = "dqQualityResultHistMapper")
	private DqQualityResultHistMapper dqQualityResultHistMapper;

	/**
	 * 품질점검결과 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityResultHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDqQualityResultHist(DqQualityResultHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dqQualityResultHistMapper.registDqQualityResultHist(vo);
		return vo.getDqResultNo();
	}

	/**
	 * 품질점검결과 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityResultHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDqQualityResultHist(DqQualityResultHistVO vo) throws Exception {
		dqQualityResultHistMapper.modifyDqQualityResultHist(vo);
	}

	/**
	 * 품질점검결과 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityResultHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDqQualityResultHist(DqQualityResultHistVO vo) throws Exception {
		dqQualityResultHistMapper.removeDqQualityResultHist(vo);
	}

	/**
	 * 품질점검결과 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultHistVO
	 * @return 조회한 품질점검결과 변경이력
	 * @exception Exception
	 */
	@Override
	public DqQualityResultHistVO retrieveDqQualityResultHist(DqQualityResultHistVO vo) throws Exception {
		DqQualityResultHistVO resultVO = dqQualityResultHistMapper.retrieveDqQualityResultHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 품질점검결과 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDqQualityResultHistList(CmmDefaultVO searchVO) throws Exception {
		return dqQualityResultHistMapper.retrieveDqQualityResultHistList(searchVO);
	}

	/**
	 * 품질점검결과 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDqQualityResultHistListCnt(CmmDefaultVO searchVO) {
		return dqQualityResultHistMapper.retrieveDqQualityResultHistListCnt(searchVO);
	}

}
