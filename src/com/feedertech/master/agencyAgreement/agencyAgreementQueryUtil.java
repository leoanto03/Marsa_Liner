package com.feedertech.master.agencyAgreement;

public class agencyAgreementQueryUtil {
	
	public static final String List_Page = " SELECT agreement_id as agentAgreementId,agreement_number as agentNumber, am.agent_name as agent , to_char(date,'dd/MM/YYYY') as disDate, \r\n" + 
			"			      registered_office as regOffice, bam.beni_bank  as bank FROM agency_agreement aa\r\n" + 
			"			      left join agent_master am on aa.agent = am.agent_code \r\n" + 
			"			      left join agent_master_dtl bam on aa.bank = bam.agent_detail_id::varchar  ";
	public static final String INSERT_HDR = "INSERT INTO public.agency_agreement\r\n" + 
			"(agreement_number, agent, date, registered_office, agent_to_represent, agency_fee_usd_port_call, laden_imports_usd_box, conveyance_usd, service_charge, empty_imports_usd_box, laden_exports_usd_box, agency_communication_usd, empty_exports_usd_box, incorporated_under_law, territory, bank, created_dt)\r\n" + 
			"VALUES( ?, ?,to_date(?, 'DD/MM/YYYY'),?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?,?,?, now());";
	public static String getAgentBankList = "select amd.agent_detail_id as id, amd.benificiary_bankno as text  from agent_master_dtl amd \r\n"
			+ "where amd.agent_code =? and null_or_empty(amd.benificiary_bankno) = 'f'";
	public static String getAgentList ="SELECT agreement_id, am.agent_name  as agent, date as disDate, registered_office as regOffice, agent_to_represent as fromLineNo, agency_fee_usd_port_call as agencyFee,\r\n" + 
			"laden_imports_usd_box as ladenImports,conveyance_usd as conveyance, service_charge as serviceCharge,\r\n" + 
			"empty_imports_usd_box as emptyImports, laden_exports_usd_box as ladenExports, \r\n" + 
			"agency_communication_usd as agencyCommunication, empty_exports_usd_box as emptyExports,\r\n" + 
			"incorporated_under_law as toLineNo, territory as territory, bank as bank\r\n" + 
			"FROM public.agency_agreement aa\r\n" + 
			"left join agent_master am on am.agent_code = aa.agent\r\n" + 
			"where agreement_number =?";
	public static String getAgentBankDtlList ="select  COALESCE(beni_bank, '') as bankName,\r\n" + 
			"    COALESCE(benificiary_bankno, '') as bankNo,\r\n" + 
			"    COALESCE(amd.correspond_bankno, '') as accountNo,\r\n" + 
			"    COALESCE(banifici_swift_code, '') as swiftCode,\r\n" + 
			"    COALESCE(benificiary_address, '') as bankAddress from agent_master_dtl amd \r\n" + 
			"where amd.agent_detail_id =?";
	// 2026-06-29: agent_master is empty, so ${AGENT} came out blank in the generated
	// Word doc. Resolve the agent name from vendor_master (the dropdown source), falling
	// back to the raw stored value for non-vendor agents (e.g. Starline Asia Singapore).
	// Also surfaces the Excel-import fields (territory / CTM / signatory / bank) for the doc.
	public static String getAgentNVOList ="SELECT aa.agreement_id AS agentAgreementId, aa.agreement_number AS agentNumber, COALESCE(vm.vendor_name, aa.agent) as agent, aa.date AS disDate,\r\n" +
			"aa.registered_office AS regOffice, aa.incorporated_in AS incorporatedIn, aa.agent_activities as agentActivities, aa.local_currency as localCurrency,\r\n" +
			"aa.principal_activities as principalActivities, aa.container_damage as containerDamage,aa.reduced_detention_commission AS reducedDetentionCommission, aa.inland_ports as inlandPorts,\r\n" +
			"aa.contact_person AS contactPerson,aa.designation,aa.address,aa.email,aa.phone,aa.import_commission AS importCommission,aa.export_commission AS exportCommission,aa.cross_trade AS crossTrade,aa.transshipment,aa.demurrage_commission AS demurrageCommission,aa.agency_fee_usd_port_call AS agencyFee,aa.laden_exports_usd_box AS ladenExports,aa.laden_imports_usd_box AS ladenImports,aa.empty_exports_usd_box AS emptyExports,aa.empty_imports_usd_box AS emptyImports,aa.agency_communication_usd AS agencyCommunication,aa.conveyance_usd AS conveyance,aa.service_charge AS serviceCharge,\r\n" +
			"aa.territory,aa.ctm,aa.signatory_name AS signatoryName,aa.bank_name AS bankName,aa.bank_account_no AS accountNo,aa.bank_swift AS swiftCode,aa.bank_address AS bankAddress\r\n" +
			"FROM agency_agreement_NVO aa"
			+ " left join vendor_master vm on vm.vendor_code = aa.agent"
			+ " WHERE aa.agreement_number =?";
	public static final String GET_MAX_SEQ =
		    "SELECT COALESCE(MAX(CAST(SUBSTRING(agreement_number,4) AS INTEGER)), 0) AS max_seq "
		  + "FROM agency_agreement";
	public static final String DELETE = "delete from agency_agreement where agreement_id =?::int";
	public static final String EDIT = " SELECT agreement_id as agentAgreementId, agreement_number as agentNumber, agent as agent, date as disDate,\r\n" + 
			"		registered_office as regOffice, agent_to_represent as fromLineNo, agency_fee_usd_port_call as agencyFee,\r\n" + 
			"			laden_imports_usd_box as ladenImports,conveyance_usd as conveyance, service_charge as serviceCharge,\r\n" + 
			"			empty_imports_usd_box as emptyImports, laden_exports_usd_box as ladenExports,  \r\n" + 
			"			agency_communication_usd as agencyCommunication, empty_exports_usd_box as emptyExports,reduced_detention_commission AS reducedDetentionCommission, \r\n" + 
			"			incorporated_under_law as toLineNo, territory as territory, bank as bank\r\n" + 
			"          FROM public.agency_agreement where agreement_id =?::int;";
	public static final String UPDATE_HDR = "UPDATE public.agency_agreement\r\n" + 
			"SET agent=?, date =to_date(?, 'DD/MM/YYYY'), registered_office=?, agent_to_represent=?, agency_fee_usd_port_call=?, laden_imports_usd_box=?, conveyance_usd=?, service_charge=?, empty_imports_usd_box=?, laden_exports_usd_box=?, agency_communication_usd=?, empty_exports_usd_box=?, incorporated_under_law=?, territory=?, bank=?, updated_dt=NOW()\r\n" + 
			"WHERE agreement_id=?::int";
	public static final String GET_MAX_SEQ_NVO = "SELECT COALESCE(MAX(CAST(SUBSTRING(agreement_number,6) AS INTEGER)), 0) AS max_seq FROM agency_agreement_NVO";

	public static final String INSERT_NVO_HDR = "INSERT INTO agency_agreement_NVO(agreement_number,agent,date,registered_office,incorporated_in,agent_activities,local_currency,principal_activities,container_damage,inland_ports,contact_person,designation,address,email,phone,import_commission,export_commission,cross_trade,transshipment,demurrage_commission,reduced_detention_commission,agency_fee_usd_port_call,laden_exports_usd_box,laden_imports_usd_box,empty_exports_usd_box,empty_imports_usd_box,agency_communication_usd,conveyance_usd,service_charge) VALUES(?,?,to_date(?, 'DD/MM/YYYY'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";


	
    // Change request 2026-05-22 (UAT review):
    //   Switched source to vendor_master.  agent_master is empty, but the agency
    //   companies the client wants (Marsa Express Cargo LLC, Oriental Shipping &
    //   Maritime, Horizon Navigation Shipping, Marsa Shipping Services - Egypt,
    //   etc.) already exist in vendor_master (~927 rows).
    public static final String GET_AGENT_LIST = "select vendor_code as id, vendor_code || ' - ' || vendor_name as text from vendor_master order by vendor_name";

    // -----------------------------------------------------------------
    // 2026-05-22 (UAT review): Upload Signed Copy + Add Addendum
    // (S4 follow-up: PDF merge for "Generate Full Agreement" comes next.)
    // -----------------------------------------------------------------

    public static final String UPDATE_SIGNED_DOC =
        "UPDATE agency_agreement_NVO SET signed_doc_path = ?, modified_by = ?, modified_date = now() WHERE agreement_id = ?";

    public static final String INSERT_ADDENDUM =
        "INSERT INTO agency_agreement_NVO_addendum (agreement_id, file_name, file_path, uploaded_by, uploaded_date, notes) "
        + "VALUES (?, ?, ?, ?, now(), ?)";

    public static final String GET_ADDENDUMS =
        "SELECT addendum_id AS addendumId, agreement_id AS agentAgreementId, file_name AS fileName, file_path AS filePath, "
        + " uploaded_by AS uploadedBy, to_char(uploaded_date,'dd/MM/yyyy hh24:mi') AS uploadedDate, notes "
        + " FROM agency_agreement_NVO_addendum WHERE agreement_id = ? ORDER BY uploaded_date";

    public static final String DELETE_ADDENDUM =
        "DELETE FROM agency_agreement_NVO_addendum WHERE addendum_id = ?";

    public static final String GET_AGREEMENT_SIGNED_DOC_PATH =
        "SELECT signed_doc_path FROM agency_agreement_NVO WHERE agreement_id = ?";

    // 2026-06-29: agent stays the vendor_code (the Add/Edit dropdown needs it as the
    // selection id); agentName is the resolved vendor name for the read-only View input.
    // Excel-import fields (territory / CTM / signatory / bank) added for View display.
    public static final String EDIT_NVO = "SELECT " +
        "aa.agreement_id AS agentAgreementId, " +
        "aa.agreement_number AS agentNumber, " +
        "aa.agent, " + //
        "COALESCE(vm.vendor_name, aa.agent) AS agentName, " +
        "aa.date AS disDate, " +
        "aa.registered_office AS regOffice, " +
        "aa.contact_person AS contactPerson, " +
        "aa.designation, aa.address, aa.email, aa.phone, " +
        "aa.incorporated_in AS incorporatedIn, aa.agent_activities AS agentActivities, " +
        "aa.local_currency AS localCurrency, aa.principal_activities AS principalActivities, " +
        "aa.container_damage AS containerDamage, aa.inland_ports AS inlandPorts, " +
        "aa.import_commission AS importCommission, aa.export_commission AS exportCommission, " +
        "aa.cross_trade AS crossTrade, aa.transshipment, aa.demurrage_commission AS demurrageCommission, " +
        "aa.reduced_detention_commission AS reducedDetentionCommission, " +
        "aa.agency_fee_usd_port_call AS agencyFee, aa.laden_exports_usd_box AS ladenExports, " +
        "aa.laden_imports_usd_box AS ladenImports, aa.empty_exports_usd_box AS emptyExports, " +
        "aa.empty_imports_usd_box AS emptyImports, aa.agency_communication_usd AS agencyCommunication, " +
        "aa.conveyance_usd AS conveyance, aa.service_charge AS serviceCharge, " +
        "aa.territory, aa.ctm, aa.signatory_name AS signatoryName, " +
        "aa.bank_name AS bankName, aa.bank_account_no AS accountNo, aa.bank_swift AS swiftCode, aa.bank_address AS bankAddress " +
        "FROM agency_agreement_NVO aa LEFT JOIN vendor_master vm ON vm.vendor_code = aa.agent WHERE aa.agreement_id =?::int";

    public static final String UPDATE_NVO_HDR = "UPDATE agency_agreement_NVO SET " +
    	    "agent=?, date=to_date(?, 'DD/MM/YYYY'), registered_office=?, incorporated_in=?, " +
    	    "agent_activities=?, local_currency=?, principal_activities=?, container_damage=?, " +
    	    "inland_ports=?, contact_person=?, designation=?, address=?, email=?, phone=?, " +
    	    "import_commission=?, export_commission=?, cross_trade=?, transshipment=?, " +
    	    "demurrage_commission=?, reduced_detention_commission=?, " +
    	    "agency_fee_usd_port_call=?, laden_exports_usd_box=?, laden_imports_usd_box=?, " +
    	    "empty_exports_usd_box=?, empty_imports_usd_box=?, agency_communication_usd=?, " +
    	    "conveyance_usd=?, service_charge=? " +
    	    "WHERE agreement_id=?::int"; // 
    
    

    
    public static final String List_NVO_Page = "SELECT " +
    	    "aa.agreement_id AS agentAgreementId, " +
    	    "aa.agreement_number AS agentNumber, " +
    	    "COALESCE(vm.vendor_name, aa.agent) AS agent, " +
    	    "to_char(aa.date, 'DD/MM/YYYY') AS disDate, " +
    	    "aa.registered_office AS regOffice " +
    	    "FROM agency_agreement_NVO aa " +
    	    "LEFT JOIN vendor_master vm ON vm.vendor_code = aa.agent " +
    	    "ORDER BY aa.created_date DESC NULLS LAST";


    public static final String DELETE_NVO = "DELETE FROM agency_agreement_NVO WHERE agreement_id = ?::int";




}
