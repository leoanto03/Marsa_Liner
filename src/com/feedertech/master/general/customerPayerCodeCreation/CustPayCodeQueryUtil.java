package com.feedertech.master.general.customerPayerCodeCreation;

public class CustPayCodeQueryUtil {

	public static final String GENERATE_CODE = "SELECT CASE WHEN MAX(customerCode) IS NULL  THEN 'CP0001' ELSE rpad(MAX(customerCode),2,'CP')|| lpad(cast(cast((SUBSTRING(MAX(customerCode),4)) as int)+1  as text),4,'0') END as customerCode FROM CustomerPayerCode_Temp";

	public static final String saveTempData = "Insert INTO CustomerPayerCode_Temp (customerCode ,customerName ,type ,individual ,company ,partnership ,others ,"
			+ "	tradeAddress ,tradeLicense ,purpose_of_visit ,location ,incorporationNo ,vatgst ,bussinessActivity ,"
			+ "	acting ,principleName ,principleNo ,domicileCountry ,principleRelation ,contactPerson ,"
			+ "	teleFax ,email ,idCopies ,conCopies ,crCopies ,apCopies ,ocCopies ,dcCopies ,created_by ,"
			+ "	created_dt ,status) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),'WAITING')";

	public static final String getList = "select customerCode,customerName,case when type='C' then 'Customer' else 'Payer' end as type,mlo_code as mlocode,location,status from CustomerPayerCode_Temp order by created_dt DESC";

	public static final String getEditList = "select customerCode ,customerName ,type ,to_char(request_dt,'dd/mm/yyyy') AS request_dt,individual ,company ,partnership ,others ,"
			+ "	tradeAddress ,tradeLicense ,purpose_of_visit ,location ,incorporationNo ,vatgst ,bussinessActivity ,"
			+ "	acting ,principleName ,principleNo ,domicileCountry ,principleRelation ,contactPerson , case when null_or_empty(approved_dt::varchar) = false then 'Y' else 'N' end as legalapprove , "
			+ "	teleFax ,email ,idCopies ,conCopies ,crCopies ,apCopies ,ocCopies ,dcCopies ,informationNeeded,remarks from CustomerPayerCode_Temp where customerCode = ?";

	public static final String updateTempData = "update CustomerPayerCode_Temp set  customerName = ? ,type = ?,individual = ? ,company = ? ,partnership = ? ,others = ? ,"
			+ "	tradeAddress = ? ,tradeLicense = ? ,purpose_of_visit = ? ,location = ? ,incorporationNo = ? ,vatgst = ? ,bussinessActivity = ? ,"
			+ "	acting = ? ,principleName = ? ,principleNo = ? ,domicileCountry = ? ,principleRelation = ? ,contactPerson = ? ,"
			+ "	teleFax = ? ,email= ? ,idCopies = ? ,conCopies = ? ,crCopies = ? ,apCopies = ? ,ocCopies = ? ,dcCopies = ? ,modified_by = ? , "
			+ " modified_dt = now() , remarks = ? , informationNeeded = ?   where customerCode = ?";

	public static final String INSERT_FILES = "Insert INTO CustomerPayerCode_files (customerCode,fileName,filePath,increNo,refCode) values (?,?,?,?,?)";

	public static final String updateReqDate = "update CustomerPayerCode_Temp set request_dt = to_timestamp(?,'DD/MM/YYYY'),status = ? where customerCode = ?";

	public static final String countCheck = "select count(*) from CustomerPayerCode_files where customerCode = ?";

	public static final String DELETE_FILES = "delete from CustomerPayerCode_files  where filename = ? and refcode = ?  and customerCode = ?";

	public static final String updateApproveDate = "update CustomerPayerCode_Temp set approved_dt = to_timestamp(?,'DD/MM/YYYY'),approved_by = ? ,status = ? where customerCode = ?";

	public static final String updateRejectDate = "update CustomerPayerCode_Temp set rejected_dt = to_timestamp(?,'DD/MM/YYYY'),rejected_by = ? ,status = ? where customerCode = ?";

	public static final String updateInfoNeeded = "update CustomerPayerCode_Temp set informationNeeded = ? , status = ? where customerCode = ?";

	public static final String getFileList = "select filename as filename,filepath as filepath,customerCode as customerCode,refcode as refCode from CustomerPayerCode_files where customerCode = ? ";

	public static final String UPDATE_FILES = "update CustomerPayerCode_files set refCode = ? where increNo = ? and customerCode = ?";

	public static final String deleteTempData = "delete from CustomerPayerCode_Temp where customerCode = ?";

	public static final String update_status_customer = "update CustomerPayerCode_Temp set mlo_code  = (select mlo_code from mlo_master where mlo_name in (?)),status = 'CUSTOMER CREATED' where customerCode = ?";
	
	public static final String update_status_payer = "update CustomerPayerCode_Temp set mlo_code  = (select payer_code from payer_master where payer_name in (?)),status = 'PAYER CREATED' where customerCode = ?";

	public static final String getCount = "select count(*) as count from CustomerPayerCode_Temp where customerCode = ? ";

	public static final String getMaxCount = "select case when max(increNo) is not null then max(increNo) else 0 end as maxNo from CustomerPayerCode_files where customerCode = ? ";

	public static final String getFileCount = "select count(*) as count from CustomerPayerCode_files where filename = ? and refcode = ?  and customerCode = ?";

	public static String deleteFILES = "delete from CustomerPayerCode_files  where customerCode = ?";
}
