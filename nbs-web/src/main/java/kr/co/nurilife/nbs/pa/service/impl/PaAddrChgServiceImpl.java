package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaAddrChgService;
import kr.co.nurilife.nbs.pa.service.PaAddrChgVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaAddrChgServiceImpl.java
 * @Description : 주소변경 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.03     김성훈         최초생성
 * @ 2017.01.18     신미경         CSR-2017-0573 상품 개정 반영
 * @ 2018.02.04     임재현         CSR-2018-0842 화면 항목 변경
 * @ 2019.09.14     한승우         CSR-2019-0802 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2016.05.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paAddrChgService")
public class PaAddrChgServiceImpl extends EgovAbstractServiceImpl implements PaAddrChgService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaAddrChgServiceImpl.class);

	/** PaAddrChgMapper */
	@Resource(name = "paAddrChgMapper")
	private PaAddrChgMapper paAddrChgMapper;

	/**
	 * 주소변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaAddrChgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaAddrChg(PaAddrChgVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paAddrChgMapper.registPaAddrChg(vo);
		return vo.getCustNo();
	}

	/**
	 * 주소변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaAddrChgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaAddrChg(PaAddrChgVO vo) throws Exception {
		paAddrChgMapper.modifyPaAddrChg(vo);
	}

	/**
	 * 주소변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaAddrChgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaAddrChg(PaAddrChgVO vo) throws Exception {
		paAddrChgMapper.removePaAddrChg(vo);
	}

	/**
	 * 주소변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaAddrChgVO
	 * @return 조회한 주소변경
	 * @exception Exception
	 */
	@Override
	public PaAddrChgVO retrievePaAddrChg(PaAddrChgVO vo) throws Exception {
		PaAddrChgVO resultVO = paAddrChgMapper.retrievePaAddrChg(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 주소변경 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주소변경 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaAddrChgList(CmmDefaultVO searchVO) throws Exception {
		return paAddrChgMapper.retrievePaAddrChgList(searchVO);
	}

	/**
	 * 주소변경 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주소변경 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaAddrChgListCnt(CmmDefaultVO searchVO) {
		return paAddrChgMapper.retrievePaAddrChgListCnt(searchVO);
	}

}
