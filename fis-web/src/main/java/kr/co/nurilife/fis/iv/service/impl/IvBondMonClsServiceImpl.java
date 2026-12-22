package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvBondMonClsService;
import kr.co.nurilife.fis.iv.service.IvBondMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvBondMonClsServiceImpl.java
 * @Description : 채권투자 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     임재현         최초생성
 * @ 2015.08.08     정수진         CSR-2015-0114 예외처리 보완
 * @ 2020.04.11     강민호         CSR-2020-0823 성능 개선(인덱스 힌트 추가)
 * @ 2020.11.15     임재현         CSR-2020-0415 화면 항목 변경
 * @ 2023.11.03     권혁진         CSR-2023-0498 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivBondMonClsService")
public class IvBondMonClsServiceImpl extends EgovAbstractServiceImpl implements IvBondMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondMonClsServiceImpl.class);

	/** IvBondMonClsDAO */
	@Resource(name = "ivBondMonClsDAO")
	private IvBondMonClsDAO ivBondMonClsDAO;

	/**
	 * 채권투자 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvBondMonCls(IvBondMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivBondMonClsDAO.insertIvBondMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 채권투자 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvBondMonCls(IvBondMonClsVO vo) throws Exception {
		ivBondMonClsDAO.updateIvBondMonCls(vo);
	}

	/**
	 * 채권투자 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvBondMonCls(IvBondMonClsVO vo) throws Exception {
		ivBondMonClsDAO.deleteIvBondMonCls(vo);
	}

	/**
	 * 채권투자 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondMonClsVO
	 * @return 조회한 채권투자 월마감
	 * @exception Exception
	 */
	@Override
	public IvBondMonClsVO selectIvBondMonCls(IvBondMonClsVO vo) throws Exception {
		IvBondMonClsVO resultVO = ivBondMonClsDAO.selectIvBondMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 채권투자 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvBondMonClsList(CmmDefaultVO searchVO) throws Exception {
		return ivBondMonClsDAO.selectIvBondMonClsList(searchVO);
	}

	/**
	 * 채권투자 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvBondMonClsListTotCnt(CmmDefaultVO searchVO) {
		return ivBondMonClsDAO.selectIvBondMonClsListTotCnt(searchVO);
	}

}
