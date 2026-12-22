package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactContractHistService;
import kr.co.nurilife.dws.ft.service.FtFactContractHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactContractHistServiceImpl.java
 * @Description : 계약팩트 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     강민호         최초생성
 * @ 2019.02.11     장혜린         CSR-2019-0469 컬럼 추가에 따른 수정
 * @ 2021.04.08     강민호         CSR-2021-0765 권한 체크 추가
 * @ 2023.11.03     장혜린         CSR-2023-0667 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactContractHistService")
public class FtFactContractHistServiceImpl extends EgovAbstractServiceImpl implements FtFactContractHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactContractHistServiceImpl.class);

	/** FtFactContractHistMapper */
	@Resource(name = "ftFactContractHistMapper")
	private FtFactContractHistMapper ftFactContractHistMapper;

	/**
	 * 계약팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactContractHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactContractHist(FtFactContractHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactContractHistMapper.registFtFactContractHist(vo);
		return vo.getFactContNo();
	}

	/**
	 * 계약팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactContractHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactContractHist(FtFactContractHistVO vo) throws Exception {
		ftFactContractHistMapper.modifyFtFactContractHist(vo);
	}

	/**
	 * 계약팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactContractHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactContractHist(FtFactContractHistVO vo) throws Exception {
		ftFactContractHistMapper.removeFtFactContractHist(vo);
	}

	/**
	 * 계약팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractHistVO
	 * @return 조회한 계약팩트 변경이력
	 * @exception Exception
	 */
	@Override
	public FtFactContractHistVO retrieveFtFactContractHist(FtFactContractHistVO vo) throws Exception {
		FtFactContractHistVO resultVO = ftFactContractHistMapper.retrieveFtFactContractHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약팩트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactContractHistList(CmmDefaultVO searchVO) throws Exception {
		return ftFactContractHistMapper.retrieveFtFactContractHistList(searchVO);
	}

	/**
	 * 계약팩트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactContractHistListCnt(CmmDefaultVO searchVO) {
		return ftFactContractHistMapper.retrieveFtFactContractHistListCnt(searchVO);
	}

}
