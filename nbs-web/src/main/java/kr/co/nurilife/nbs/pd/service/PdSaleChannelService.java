package kr.co.nurilife.nbs.pd.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PdSaleChannelService.java
 * @Description : 판매채널 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.25     권혁진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2011.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PdSaleChannelService {

	/**
	 * 판매채널을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdSaleChannelVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertPdSaleChannel(PdSaleChannelVO vo) throws Exception;

	/**
	 * 판매채널을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdSaleChannelVO
	 * @return void형
	 * @exception Exception
	 */
	void updatePdSaleChannel(PdSaleChannelVO vo) throws Exception;

	/**
	 * 판매채널을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdSaleChannelVO
	 * @return void형
	 * @exception Exception
	 */
	void deletePdSaleChannel(PdSaleChannelVO vo) throws Exception;

	/**
	 * 판매채널을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdSaleChannelVO
	 * @return 조회한 판매채널
	 * @exception Exception
	 */
	PdSaleChannelVO selectPdSaleChannel(PdSaleChannelVO vo) throws Exception;

	/**
	 * 판매채널 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매채널 목록
	 * @exception Exception
	 */
	List<?> selectPdSaleChannelList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 판매채널 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매채널 총 갯수
	 * @exception
	 */
	int selectPdSaleChannelListTotCnt(CmmDefaultVO searchVO);

}
