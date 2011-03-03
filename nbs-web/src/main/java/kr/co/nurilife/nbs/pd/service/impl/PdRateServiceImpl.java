package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pd.service.PdRateService;
import kr.co.nurilife.nbs.pd.service.PdRateVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PdRateServiceImpl.java
 * @Description : 보험료율 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.05     서준호         최초생성
 * @ 2013.09.24     박지영         CSR-2013-0424 불필요 로그 정리
 * @ 2014.02.23     장혜린         CSR-2014-0195 차세대 전환 대응
 * @ 2019.09.24     서준호         CSR-2019-0255 운영 오류 수정
 * @ 2020.08.08     정수진         CSR-2020-0545 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2011.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pdRateService")
public class PdRateServiceImpl extends EgovAbstractServiceImpl implements PdRateService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdRateServiceImpl.class);

	/** PdRateDAO */
	@Resource(name = "pdRateDAO")
	private PdRateDAO pdRateDAO;

	/**
	 * 보험료율을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdRateVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertPdRate(PdRateVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		pdRateDAO.insertPdRate(vo);
		return vo.getProdCd();
	}

	/**
	 * 보험료율을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdRateVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updatePdRate(PdRateVO vo) throws Exception {
		pdRateDAO.updatePdRate(vo);
	}

	/**
	 * 보험료율을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdRateVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deletePdRate(PdRateVO vo) throws Exception {
		pdRateDAO.deletePdRate(vo);
	}

	/**
	 * 보험료율을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdRateVO
	 * @return 조회한 보험료율
	 * @exception Exception
	 */
	@Override
	public PdRateVO selectPdRate(PdRateVO vo) throws Exception {
		PdRateVO resultVO = pdRateDAO.selectPdRate(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험료율 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험료율 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectPdRateList(CmmDefaultVO searchVO) throws Exception {
		return pdRateDAO.selectPdRateList(searchVO);
	}

	/**
	 * 보험료율 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험료율 총 갯수
	 * @exception
	 */
	@Override
	public int selectPdRateListTotCnt(CmmDefaultVO searchVO) {
		return pdRateDAO.selectPdRateListTotCnt(searchVO);
	}

}
