package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactAgentHistService;
import kr.co.nurilife.dws.ft.service.FtFactAgentHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactAgentHistServiceImpl.java
 * @Description : 설계사실적팩트 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     장혜린         최초생성
 * @ 2019.09.02     김성훈         CSR-2019-0216 조회조건 추가
 * @ 2020.03.12     오지은         CSR-2020-0638 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactAgentHistService")
public class FtFactAgentHistServiceImpl extends EgovAbstractServiceImpl implements FtFactAgentHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactAgentHistServiceImpl.class);

	/** FtFactAgentHistMapper */
	@Resource(name = "ftFactAgentHistMapper")
	private FtFactAgentHistMapper ftFactAgentHistMapper;

	/**
	 * 설계사실적팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactAgentHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactAgentHist(FtFactAgentHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactAgentHistMapper.registFtFactAgentHist(vo);
		return vo.getFactAgentNo();
	}

	/**
	 * 설계사실적팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactAgentHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactAgentHist(FtFactAgentHistVO vo) throws Exception {
		ftFactAgentHistMapper.modifyFtFactAgentHist(vo);
	}

	/**
	 * 설계사실적팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactAgentHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactAgentHist(FtFactAgentHistVO vo) throws Exception {
		ftFactAgentHistMapper.removeFtFactAgentHist(vo);
	}

	/**
	 * 설계사실적팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentHistVO
	 * @return 조회한 설계사실적팩트 변경이력
	 * @exception Exception
	 */
	@Override
	public FtFactAgentHistVO retrieveFtFactAgentHist(FtFactAgentHistVO vo) throws Exception {
		FtFactAgentHistVO resultVO = ftFactAgentHistMapper.retrieveFtFactAgentHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 설계사실적팩트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactAgentHistList(CmmDefaultVO searchVO) throws Exception {
		return ftFactAgentHistMapper.retrieveFtFactAgentHistList(searchVO);
	}

	/**
	 * 설계사실적팩트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactAgentHistListCnt(CmmDefaultVO searchVO) {
		return ftFactAgentHistMapper.retrieveFtFactAgentHistListCnt(searchVO);
	}

}
