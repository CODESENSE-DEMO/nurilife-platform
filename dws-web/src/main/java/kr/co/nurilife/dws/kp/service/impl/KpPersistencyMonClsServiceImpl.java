package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpPersistencyMonClsService;
import kr.co.nurilife.dws.kp.service.KpPersistencyMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpPersistencyMonClsServiceImpl.java
 * @Description : 유지율지표 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     김성훈         최초생성
 * @ 2019.01.23     서준호         CSR-2019-0225 금감원 지적사항 반영
 * @ 2021.03.21     정수진         CSR-2021-0768 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpPersistencyMonClsService")
public class KpPersistencyMonClsServiceImpl extends EgovAbstractServiceImpl implements KpPersistencyMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyMonClsServiceImpl.class);

	/** KpPersistencyMonClsMapper */
	@Resource(name = "kpPersistencyMonClsMapper")
	private KpPersistencyMonClsMapper kpPersistencyMonClsMapper;

	/**
	 * 유지율지표 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpPersistencyMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpPersistencyMonClsMapper.registKpPersistencyMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 유지율지표 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpPersistencyMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception {
		kpPersistencyMonClsMapper.modifyKpPersistencyMonCls(vo);
	}

	/**
	 * 유지율지표 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpPersistencyMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception {
		kpPersistencyMonClsMapper.removeKpPersistencyMonCls(vo);
	}

	/**
	 * 유지율지표 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyMonClsVO
	 * @return 조회한 유지율지표 월마감
	 * @exception Exception
	 */
	@Override
	public KpPersistencyMonClsVO retrieveKpPersistencyMonCls(KpPersistencyMonClsVO vo) throws Exception {
		KpPersistencyMonClsVO resultVO = kpPersistencyMonClsMapper.retrieveKpPersistencyMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 유지율지표 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpPersistencyMonClsList(CmmDefaultVO searchVO) throws Exception {
		return kpPersistencyMonClsMapper.retrieveKpPersistencyMonClsList(searchVO);
	}

	/**
	 * 유지율지표 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpPersistencyMonClsListCnt(CmmDefaultVO searchVO) {
		return kpPersistencyMonClsMapper.retrieveKpPersistencyMonClsListCnt(searchVO);
	}

}
