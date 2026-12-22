package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsReserveService;
import kr.co.nurilife.fis.rs.service.RsReserveVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.rs.service.RsReserveFlow;
import kr.co.nurilife.fis.rs.service.RsReserveValidator;

/**
 * @Class Name : RsReserveServiceImpl.java
 * @Description : 책임준비금 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     박지영         최초생성
 * @ 2014.05.03     임재현         CSR-2014-0108 성능 개선(인덱스 힌트 추가)
 * @ 2020.06.08     임재현         CSR-2020-0202 금감원 지적사항 반영
 * @ 2022.01.09     신미경         CSR-2022-0228 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsReserveService")
public class RsReserveServiceImpl extends EgovAbstractServiceImpl implements RsReserveService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsReserveServiceImpl.class);

	/** RsReserveDAO */
	@Resource(name = "rsReserveDAO")
	private RsReserveDAO rsReserveDAO;

	@Resource(name = "rsReserveProcMapper")
	private RsReserveProcMapper rsReserveProcMapper;

	/**
	 * 책임준비금을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsReserve(RsReserveVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RsReserveFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RsReserveValidator.check(vo);
		rsReserveDAO.insertRsReserve(vo);
		return vo.getReserveNo();
	}

	/**
	 * 책임준비금을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsReserve(RsReserveVO vo) throws Exception {
		RsReserveVO saved = lock(vo);
		if (!RsReserveFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RsReserveFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RsReserveValidator.check(vo);
		rsReserveDAO.updateRsReserve(vo);
	}

	/**
	 * 책임준비금을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsReserve(RsReserveVO vo) throws Exception {
		RsReserveVO saved = lock(vo);
		if (!RsReserveFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RsReserveFlow.RULE.stateName(saved.getStatCd()));
		}
		rsReserveDAO.deleteRsReserve(vo);
	}

	/**
	 * 책임준비금을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveVO
	 * @return 조회한 책임준비금
	 * @exception Exception
	 */
	@Override
	public RsReserveVO selectRsReserve(RsReserveVO vo) throws Exception {
		RsReserveVO resultVO = rsReserveDAO.selectRsReserve(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 책임준비금 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsReserveList(CmmDefaultVO searchVO) throws Exception {
		return rsReserveDAO.selectRsReserveList(searchVO);
	}

	/**
	 * 책임준비금 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsReserveListTotCnt(CmmDefaultVO searchVO) {
		return rsReserveDAO.selectRsReserveListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RsReserveVO lock(RsReserveVO vo) throws Exception {
		RsReserveVO saved = rsReserveProcMapper.selectForUpdate(vo.getReserveNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
