package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityResultAtchService;
import kr.co.nurilife.dws.dq.service.DqQualityResultAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DqQualityResultAtchServiceImpl.java
 * @Description : 품질점검결과 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     박지영         최초생성
 * @ 2019.10.12     서준호         CSR-2019-0863 정렬순서 변경
 * @ 2021.03.11     정수진         CSR-2021-0442 상품 개정 반영
 * @ 2022.09.11     윤태식         CSR-2022-0255 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dqQualityResultAtchService")
public class DqQualityResultAtchServiceImpl extends EgovAbstractServiceImpl implements DqQualityResultAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultAtchServiceImpl.class);

	/** DqQualityResultAtchMapper */
	@Resource(name = "dqQualityResultAtchMapper")
	private DqQualityResultAtchMapper dqQualityResultAtchMapper;

	/**
	 * 품질점검결과 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityResultAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dqQualityResultAtchMapper.registDqQualityResultAtch(vo);
		return vo.getDqResultNo();
	}

	/**
	 * 품질점검결과 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityResultAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception {
		dqQualityResultAtchMapper.modifyDqQualityResultAtch(vo);
	}

	/**
	 * 품질점검결과 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityResultAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception {
		dqQualityResultAtchMapper.removeDqQualityResultAtch(vo);
	}

	/**
	 * 품질점검결과 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultAtchVO
	 * @return 조회한 품질점검결과 첨부
	 * @exception Exception
	 */
	@Override
	public DqQualityResultAtchVO retrieveDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception {
		DqQualityResultAtchVO resultVO = dqQualityResultAtchMapper.retrieveDqQualityResultAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 품질점검결과 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDqQualityResultAtchList(CmmDefaultVO searchVO) throws Exception {
		return dqQualityResultAtchMapper.retrieveDqQualityResultAtchList(searchVO);
	}

	/**
	 * 품질점검결과 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDqQualityResultAtchListCnt(CmmDefaultVO searchVO) {
		return dqQualityResultAtchMapper.retrieveDqQualityResultAtchListCnt(searchVO);
	}

}
