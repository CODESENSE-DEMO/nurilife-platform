package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdFaqHistService;
import kr.co.nurilife.cpt.bd.service.BdFaqHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BdFaqHistServiceImpl.java
 * @Description : 자주묻는질문 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     서준호         최초생성
 * @ 2019.03.16     강민호         CSR-2019-0197 조회조건 추가
 * @ 2020.02.21     최동욱         CSR-2020-0091 불필요 로그 정리
 * @ 2024.06.07     오지은         CSR-2024-0856 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdFaqHistService")
public class BdFaqHistServiceImpl extends EgovAbstractServiceImpl implements BdFaqHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdFaqHistServiceImpl.class);

	/** BdFaqHistMapper */
	@Resource(name = "bdFaqHistMapper")
	private BdFaqHistMapper bdFaqHistMapper;

	/**
	 * 자주묻는질문 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdFaqHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdFaqHist(BdFaqHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		bdFaqHistMapper.registBdFaqHist(vo);
		return vo.getFaqNo();
	}

	/**
	 * 자주묻는질문 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdFaqHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdFaqHist(BdFaqHistVO vo) throws Exception {
		bdFaqHistMapper.modifyBdFaqHist(vo);
	}

	/**
	 * 자주묻는질문 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdFaqHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdFaqHist(BdFaqHistVO vo) throws Exception {
		bdFaqHistMapper.removeBdFaqHist(vo);
	}

	/**
	 * 자주묻는질문 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqHistVO
	 * @return 조회한 자주묻는질문 변경이력
	 * @exception Exception
	 */
	@Override
	public BdFaqHistVO retrieveBdFaqHist(BdFaqHistVO vo) throws Exception {
		BdFaqHistVO resultVO = bdFaqHistMapper.retrieveBdFaqHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자주묻는질문 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdFaqHistList(CmmDefaultVO searchVO) throws Exception {
		return bdFaqHistMapper.retrieveBdFaqHistList(searchVO);
	}

	/**
	 * 자주묻는질문 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdFaqHistListCnt(CmmDefaultVO searchVO) {
		return bdFaqHistMapper.retrieveBdFaqHistListCnt(searchVO);
	}

}
