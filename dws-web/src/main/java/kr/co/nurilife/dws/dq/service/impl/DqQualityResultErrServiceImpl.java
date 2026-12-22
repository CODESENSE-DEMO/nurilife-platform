package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityResultErrService;
import kr.co.nurilife.dws.dq.service.DqQualityResultErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DqQualityResultErrServiceImpl.java
 * @Description : 품질점검결과 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     박지영         최초생성
 * @ 2018.12.25     김성훈         CSR-2018-0855 운영 오류 수정
 * @ 2022.05.15     윤태식         CSR-2022-0506 페이징 오류 수정
 * @ 2023.08.21     신미경         CSR-2023-0409 컬럼 추가에 따른 수정
 * @ 2024.12.16     황보람         CSR-2024-0425 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dqQualityResultErrService")
public class DqQualityResultErrServiceImpl extends EgovAbstractServiceImpl implements DqQualityResultErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultErrServiceImpl.class);

	/** DqQualityResultErrMapper */
	@Resource(name = "dqQualityResultErrMapper")
	private DqQualityResultErrMapper dqQualityResultErrMapper;

	/**
	 * 품질점검결과 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityResultErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDqQualityResultErr(DqQualityResultErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dqQualityResultErrMapper.registDqQualityResultErr(vo);
		return vo.getDqResultNo();
	}

	/**
	 * 품질점검결과 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityResultErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDqQualityResultErr(DqQualityResultErrVO vo) throws Exception {
		dqQualityResultErrMapper.modifyDqQualityResultErr(vo);
	}

	/**
	 * 품질점검결과 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityResultErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDqQualityResultErr(DqQualityResultErrVO vo) throws Exception {
		dqQualityResultErrMapper.removeDqQualityResultErr(vo);
	}

	/**
	 * 품질점검결과 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultErrVO
	 * @return 조회한 품질점검결과 오류
	 * @exception Exception
	 */
	@Override
	public DqQualityResultErrVO retrieveDqQualityResultErr(DqQualityResultErrVO vo) throws Exception {
		DqQualityResultErrVO resultVO = dqQualityResultErrMapper.retrieveDqQualityResultErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 품질점검결과 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDqQualityResultErrList(CmmDefaultVO searchVO) throws Exception {
		return dqQualityResultErrMapper.retrieveDqQualityResultErrList(searchVO);
	}

	/**
	 * 품질점검결과 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDqQualityResultErrListCnt(CmmDefaultVO searchVO) {
		return dqQualityResultErrMapper.retrieveDqQualityResultErrListCnt(searchVO);
	}

}
