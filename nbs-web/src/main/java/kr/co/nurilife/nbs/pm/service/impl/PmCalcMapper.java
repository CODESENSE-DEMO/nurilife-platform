package kr.co.nurilife.nbs.pm.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.nbs.nb.service.NbContractVO;
import kr.co.nurilife.nbs.nb.service.NbRiderVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PmCalcMapper.java
 * @Description : 보험료 계산 Mapper
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.09     강민호        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2016.05.09
 * @version 1.0
 */
@Mapper("pmCalcMapper")
public interface PmCalcMapper {

	NbContractVO selectContractForCalc(String contNo) throws Exception;

	List<NbRiderVO> selectRiderList(String contNo) throws Exception;

	void insertCalcHist(Map<String, Object> param) throws Exception;

	void updateContractPremium(Map<String, Object> param) throws Exception;

	void updateRiderPremium(Map<String, Object> param) throws Exception;
}
