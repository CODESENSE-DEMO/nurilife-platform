package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityResultNotiService;
import kr.co.nurilife.dws.dq.service.DqQualityResultNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DqQualityResultNotiServiceImpl.java
 * @Description : 품질점검결과 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     최동욱         최초생성
 * @ 2020.08.05     최동욱         CSR-2020-0326 정렬순서 변경
 * @ 2023.08.06     조은비         CSR-2023-0030 성능 개선(인덱스 힌트 추가)
 * @ 2023.11.02     황보람         CSR-2023-0284 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dqQualityResultNotiService")
public class DqQualityResultNotiServiceImpl extends EgovAbstractServiceImpl implements DqQualityResultNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultNotiServiceImpl.class);

	/** DqQualityResultNotiMapper */
	@Resource(name = "dqQualityResultNotiMapper")
	private DqQualityResultNotiMapper dqQualityResultNotiMapper;

	/**
	 * 품질점검결과 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityResultNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dqQualityResultNotiMapper.registDqQualityResultNoti(vo);
		return vo.getDqResultNo();
	}

	/**
	 * 품질점검결과 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityResultNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception {
		dqQualityResultNotiMapper.modifyDqQualityResultNoti(vo);
	}

	/**
	 * 품질점검결과 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityResultNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception {
		dqQualityResultNotiMapper.removeDqQualityResultNoti(vo);
	}

	/**
	 * 품질점검결과 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultNotiVO
	 * @return 조회한 품질점검결과 통지
	 * @exception Exception
	 */
	@Override
	public DqQualityResultNotiVO retrieveDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception {
		DqQualityResultNotiVO resultVO = dqQualityResultNotiMapper.retrieveDqQualityResultNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 품질점검결과 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDqQualityResultNotiList(CmmDefaultVO searchVO) throws Exception {
		return dqQualityResultNotiMapper.retrieveDqQualityResultNotiList(searchVO);
	}

	/**
	 * 품질점검결과 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDqQualityResultNotiListCnt(CmmDefaultVO searchVO) {
		return dqQualityResultNotiMapper.retrieveDqQualityResultNotiListCnt(searchVO);
	}

}
