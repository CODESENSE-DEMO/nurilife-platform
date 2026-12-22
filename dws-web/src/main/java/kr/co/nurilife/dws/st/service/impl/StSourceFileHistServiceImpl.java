package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StSourceFileHistService;
import kr.co.nurilife.dws.st.service.StSourceFileHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : StSourceFileHistServiceImpl.java
 * @Description : 원천파일 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     최동욱         최초생성
 * @ 2019.11.22     황보람         CSR-2019-0319 개인정보 마스킹 적용
 * @ 2023.10.02     권혁진         CSR-2023-0812 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stSourceFileHistService")
public class StSourceFileHistServiceImpl extends EgovAbstractServiceImpl implements StSourceFileHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileHistServiceImpl.class);

	/** StSourceFileHistMapper */
	@Resource(name = "stSourceFileHistMapper")
	private StSourceFileHistMapper stSourceFileHistMapper;

	/**
	 * 원천파일 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StSourceFileHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStSourceFileHist(StSourceFileHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		stSourceFileHistMapper.registStSourceFileHist(vo);
		return vo.getSrcFileNo();
	}

	/**
	 * 원천파일 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StSourceFileHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStSourceFileHist(StSourceFileHistVO vo) throws Exception {
		stSourceFileHistMapper.modifyStSourceFileHist(vo);
	}

	/**
	 * 원천파일 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StSourceFileHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStSourceFileHist(StSourceFileHistVO vo) throws Exception {
		stSourceFileHistMapper.removeStSourceFileHist(vo);
	}

	/**
	 * 원천파일 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileHistVO
	 * @return 조회한 원천파일 변경이력
	 * @exception Exception
	 */
	@Override
	public StSourceFileHistVO retrieveStSourceFileHist(StSourceFileHistVO vo) throws Exception {
		StSourceFileHistVO resultVO = stSourceFileHistMapper.retrieveStSourceFileHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 원천파일 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStSourceFileHistList(CmmDefaultVO searchVO) throws Exception {
		return stSourceFileHistMapper.retrieveStSourceFileHistList(searchVO);
	}

	/**
	 * 원천파일 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStSourceFileHistListCnt(CmmDefaultVO searchVO) {
		return stSourceFileHistMapper.retrieveStSourceFileHistListCnt(searchVO);
	}

}
