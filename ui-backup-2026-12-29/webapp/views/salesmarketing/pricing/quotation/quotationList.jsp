<style>
.multiselect {
	width: 217px !important
}
</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
         <div class="form-group">
        <label class="col-md-5 control-label">Customer</label>
        <div class="col-md-7">        
  		<div class="input-group">
  		 <select ng-model="mloshtname" multiple="multiple" id="mloshortname_id"
										name="mloshortname_id"
										ng-options="option.id as option.text for option in mloList" nextvalue=pol_id>
									</select>									
									
									
           <!--  <selectivity list="mloList" property="quotation.mloshtname" id="mloshortname_id" ng-model="quotation.mloshtname" nextvalue="pol_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('mloshortname_id','mloshtname')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span> -->
         </div>         
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Customer Category</label>
        <div class="col-md-7">
        
  		<div class="input-group">
            <selectivity list="custCategoryList" property="quotation.custCategory" id="custCategory_id" ng-model="quotation.custCategory" nextvalue="poliso_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('custCategory_id','custCategory')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
         
        </div>
       </div>
       
       <div class="form-group">
    <label class="col-md-5 control-label">Rate Request</label>
    <div class="col-md-7">
        <div class="input-group">
            <selectivity list="rateRequestList" 
                         property="quotation.rateRequestNo" 
                         id="rateRequest_id" 
                         name="rateRequest_id" 
                         ng-model="quotation.rateRequestNo" 
                         friendly-name="Rate Request">
            </selectivity>
            <span class="input-group-btn">
                <button class="btn btn-info input-sm" type="button" ng-click="clearData('rateRequest_id','rateRequestNo')" style="margin-top:-4px">
                    <i class="fa fa-times"></i>
                </button>
            </span>
        </div>
    </div>
</div>
       
       <div class="form-group">
        <label class="col-md-5 control-label">Quotation</label>
        <div class="col-md-7">
     <div id="quotationNo" class="selectivity-input example-input selectivity-slot quotationNo" ><input type="text" class="input-sm selectivity-single-select-input" nextvalue="poliso_id"></div>  
     
        </div>
       </div>
    
       <div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">Quotation Type</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="quotationTypeList"
										property="quotation.quotationType" id="quotationType_id"
										name="quotationType_id" ng-model="quotation.quotationType"
										object="quotationType" friendly-name="Quotation Type"
										validation="required" 
										disabled="disabled"></selectivity>

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('quotationType','quotationType')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
							
							<div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="vesselList" property="quotation.vessel"
										id="vessel_id" ng-model="quotation.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="quotationForm"
										disabled="disabled"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('vessel','vessel')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
							
							<div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="voyageList" property="quotation.voyage"
										id="voyage_id" ng-model="quotation.voyage" name="voyage_id"
										friendly-name="VOYAGE" 
										disabled="disabled"></selectivity>

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('voyage','voyage')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>

							</div>
							
         <div class="form-group">
        <label class="col-md-5 control-label">Payer</label>
        <div class="col-md-7">
        
  		<div class="input-group">
            <selectivity list="payerList" property="quotation.payerCode" id="payer_id" ng-model="quotation.payerCode" nextvalue="validFromDate"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('payer_id','payerCode')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
         
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-5 control-label">Created Date </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validCreatedDate">
      
          <input type="text" class="form-control input-sm   text-left"  style="background:white" name="validCreated" id="validCreated" ng-model="quotation.validCreated" placeholder='dd/mm/yyyy' nextvalue="termsofshipment"/>
             <span class="input-group-addon add-on"> <span class="glyphicon glyphicon-calendar"></span> 
          </span>
         </div>
        </div>
       </div>
       	<div class="form-group " ng-if="companyCode=='C0001'">
								<label for="inputPassword" class="col-md-5 control-label">Service Hub
									 </label>

								<div class="col-md-7">

									<selectivity list="companyList"
										property="quotation.sectorcompany" id="sectorcompany_id"
										name="sectorcompany_id" ng-model="quotation.sectorcompany" nextvalue="search"></selectivity>

								</div>



							</div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">POL</label>
        <div class="col-md-7">
        <div class="input-group">
        
        
        <select ng-model="pol" multiple="multiple" id="pol_id"
										name="pol_id"
										ng-options="option.id as option.text for option in port" nextvalue="pod_id">
									</select>									
									
        <!--  <selectivity list="port" property="quotation.pol" id="pol_id" ng-model="quotation.pol" nextvalue="pod_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('pol_id','pol')" style="margin-top:-4px" >
            <i class="fa fa-times"></i>
           </button>
          </span> -->
         </div>
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-5 control-label">POL ISO CODE</label>
        <div class="col-md-7">
        <div class="input-group">
         <!-- <selectivity list="port" property="pol" id="pol_id" object="quotation.pol"></selectivity> -->
         <!-- <selectivity list="portiso" property="quotation.poliso" id="poliso_id" ng-model="quotation.poliso" nextvalue="podiso_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('poliso_id','poliso')" style="margin-top:-4px" >
            <i class="fa fa-times"></i>
           </button>
          </span> -->
        <select ng-model="quotation.poliso" multiple="multiple" id="poliso_id"
										name="poliso_id"
										ng-options="option.id as option.text for option in portiso" nextvalue="podiso_id">
									</select>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">VALID FROM </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate">
      
          <input type="text" class="form-control input-sm   text-left"  style="background:white" name="validFrom" id="validFrom" ng-model="quotation.validFrom" placeholder='dd/mm/yyyy' nextvalue="validToDate"/>
             <span class="input-group-addon add-on"> <span class="glyphicon glyphicon-calendar"></span> 
          </span>
         </div>
        </div>
       </div>
       
       <div class="form-group">
								<label class="control-label col-md-5">Valid From Month</label>
								<div class="col-md-7">
									<selectivity list="monthList"
										property="quotation.validFromMonth" id="fromMonth"
										object="month"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="control-label col-md-5">Valid From Year</label>
								<div class="col-md-7">
									<selectivity list="yearList"
										property="quotation.fromYear" id="fromYear"
										object="fromYear"></selectivity>
								</div>
							</div>
							
					<!-- 		<div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Projected Volume</label>
								<div class="col-md-7">								   
									<input type="text"
									ng-model="quotation.projVolume " id="projVolume"  
									class="form-control input-sm text-right"> 
									 
									</div>
								</div> -->
								
							<!-- 	 <div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">TEUS</label>
								<div class="col-md-7">								   
									<input type="text"
									ng-model="quotation.teus" id="teus"  
									class="form-control input-sm text-right" 
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"> 
									 
									</div>
								</div> -->

							<div class="form-group">
        <label class="col-md-5 control-label">SHIPMENT</label>
        <div class="col-md-7">
        
  		<div class="input-group">
            <selectivity list="termsofshipmentList" property="quotation.termsofshipment" id="termsofshipment" ng-model="quotation.termsofshipment" nextvalue="Verified_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('termsofshipment','termsofshipment')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
         
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-5 control-label">SECTOR</label>
        <div class="col-md-7">
         <div class="input-group">
          <select ng-model="sector" multiple="multiple" id="sector_id"
										name="sector_id"
										ng-options="option.id as option.text for option in sectorList" nextvalue="sector_id">
									</select>									
									
									
        <!--   <selectivity list="sectorList" property="quotation.sector" id="sector_id" ng-model="quotation.sector"  nextvalue="sector_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('sector_id','sector')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span> -->
          </div>
        </div>
       </div>				
							 
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">POD</label>
        <div class="col-md-6">
         <div class="input-group">
         
         <select ng-model="pod" multiple="multiple" id="pod_id"
										name="pod_id"
										ng-options="option.id as option.text for option in port" nextvalue="quotationNo">
									</select>				
									
         <!--  <selectivity list="port" property="quotation.pod" id="pod_id" ng-model="quotation.pod"  nextvalue="quotationNo"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('pod_id','pod')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span> -->
          </div>
        </div>
       </div>
       
         <div class="form-group">
        <label class="col-md-5 control-label">POD ISO CODE</label>
        <div class="col-md-6">
         <div class="input-group">
         <!-- <selectivity list="port" property="pod" id="pod_id" object="quotation.pod"></selectivity> -->
         <!-- <selectivity list="portiso" property="quotation.podiso" id="podiso_id" ng-model="quotation.podiso"  nextvalue="payer_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('podiso_id','podiso')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span> -->
          <select ng-model="quotation.podiso" multiple="multiple" id="podiso_id"
										name="podiso_id"
										ng-options="option.id as option.text for option in portiso" nextvalue="payer_id">
									</select>
          </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Valid To </label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control input-sm" name="validTo" id="validTo" ng-model="quotation.validTo" placeholder='dd/mm/yyyy' nextvalue="validCreated"/>
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       
       <div class="form-group">
								<label class="control-label col-md-5">Valid To Month</label>
								<div class="col-md-7">
									<selectivity list="monthList" property="quotation.validToMonth"
										id="toMonth" object="month"></selectivity>
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="control-label col-md-5">Valid To Year</label>
								<div class="col-md-7">
									<selectivity list="yearList"
										property="quotation.toYear" id="toYear"
										object="toYear"></selectivity>
								</div>
							</div>
       
       	<div class="form-group " ng-if="companyCode=='C0001'">
								<label for="inputPassword" class="col-md-5 control-label">VERIFIED
									 </label>

								<div class="col-md-6">

									<selectivity list="verifyList"
										property="quotation.verify" id="Verified_id"
										name="Verified_id" ng-model="quotation.verify" nextvalue="sectorcompany_id"></selectivity>

								</div>



							</div>
								<div class="form-group" >
							
							<label class="col-md-2 control-label"> </label>
								<div class="col-md-7">
								<div class="input-group" id="active">
									<label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="quotation.isactive"  
										 > <i></i>
								</label>
								<label class="control-label">Active </label>
								</div>
								</div>
							</div>
      </fieldset>
     </div>
    </div>
    <div class="row text-center">
     <div class="row">
      <div class="col-md-15 ">
       <security:authorize access="hasRole('${form_code}_${search}')">
        <button class="btn btn-success" id="search" type="button" tooltip="Search"  ng-click="search(quotation)">
         <i class="fa fa-search"></i>
        </button>
       </security:authorize>
     
<%--        <security:authorize access="hasRole('${form_code}_${add}')"> --%>
<!--         <button class="btn btn-primary" type="button" ng-click="addData()" tooltip="Add"> -->
<!--          <i class="fa fa-plus"></i> -->
<!--         </button> -->
<%--        </security:authorize> --%>
      <%--  <security:authorize access="hasRole('${form_code}_${upload}')">
        <button class="btn btn-success" type="button" ng-click="openFileModal()" tooltip="File Upload">
         <i class="fa fa-upload"></i> Upload File
        </button>
       </security:authorize> --%>
         <%-- <security:authorize access="hasRole('${form_code}_${upload}')">
        <button ng-if="userID!='E1096'" class="btn btn-info" type="button" ng-click="openBulkFileModal()" tooltip="File Upload">
         <i class="fa fa-upload"></i> Bulk Upload 
        </button>
       </security:authorize>
         <security:authorize access="hasRole('${form_code}_${upload}')">
        <button ng-if="userID!='E1096'" class="btn btn-info" type="button" ng-click="openBulkFileModalNew()" tooltip="File Upload New">
         <i class="fa fa-upload"></i> Bulk Upload New
        </button>
       </security:authorize> --%>
        <security:authorize access="hasRole('${form_code}_${modify}')">
        <button class="btn btn-info" type="button" ng-click="bulkModification()" tooltip="bulkModification">
         <i class="fa fa-modify"></i> Bulk Modification
        </button>
       </security:authorize>
        <security:authorize access="hasRole('${form_code}_${modify}')">
        <button class="btn btn-primary" type="button" ng-click="bulkprint()" tooltip="bulkprint">
         <i class="fa fa-print"></i> Bulk Print
        </button>
       </security:authorize>
       
         <security:authorize access="hasRole('${form_code}_${upload}')">
        <!-- <button class="btn btn-success" type="button" ng-click="excelexport(quotation)" tooltip="bulkprint">
         <i class="fa fa-upload"></i> Excel Export
        </button> -->
       </security:authorize>
       
       <security:authorize access="hasRole('${form_code}_${upload}')">
        <button class="btn btn-success" type="button" ng-click="excelexportTHC(quotation)" tooltip="bulkprint">
         <i class="fa fa-upload"></i> Excel Export THC
        </button>
       </security:authorize>
       
       <security:authorize access="hasRole('${form_code}_${upload}')">
        <button class="btn btn-success" type="button" ng-click="excelexportCRR(quotation)" tooltip="bulkprint">
         <i class="fa fa-upload"></i> Excel Export (similar to Customer rate req. Upload)
        </button>
       </security:authorize>
       
       <security:authorize access="hasRole('${form_code}_${upload}')">
        <button class="btn btn-success" type="button" ng-click="excelexportAll(quotation)" tooltip="excelexportAll">
         <i class="fa fa-upload"></i> Excel Export All charges
        </button>
       </security:authorize>
       
       <security:authorize access="hasRole('${form_code}_${upload}')">
        <button class="btn btn-success" type="button" ng-click="openBulkAttachement()" tooltip="File Upload"   ng-if="companyCode=='C0003'">
         <i class="fa fa-upload"></i> Bulk Upload - Attachment 
        </button>
       </security:authorize> 
       
         <button class="btn btn-info" type="reset" tooltip="Reset" ng-click="resetData()">
        <i class="fa fa-undo"></i>
       </button>     
       
         <div class="excel"></div>
       <a id="tbPdfExport" style="display:none" href="filePath/Sample_Qutoation_Upload_File.xls" download="Sample_Qutoation_Upload_File.xls"></a>
       <a id="tbResultExport" style="display:none" href="filePath/bulkuploadresult.txt" download="bulkuploadresult.txt"></a>
       <a id="tbResultExportNew" style="display:none" href="filePath/bulkuploadresultnew.txt" download="bulkuploadresultnew.txt"></a>
       <a id="tbbulkExport" style="display:none" href="filePath/BulkUpload_QUOT.xls" download="BulkUpload_QUOT.xls"></a>
       <a id="tbbulkExportNewCRR" style="display:none" href="filePath/BulkUpload_QUOT_NEW.xls" download="BulkUpload_QUOT_NEW.xls"></a>
      </div>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-15 ">
      <security:authorize access="hasRole('${form_code}_${search}')">
        <button class="btn btn-success" id="search" type="button" tooltip="Search"  ng-click="validSearch(quotation)">
         <i class="fa fa-search"></i> Valid Quotations
        </button>
       </security:authorize>
       </div>
       </div>
       </div>
   </form>
  </div>
 </div>
</div>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Quotation List</a>
    </li>
   </ol>
  </div>
  <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr role="row">
        <th class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" ng-model="selectAll" name="post[]" ng-click="multiSelect(displayedCollection)">
         <i></i>
        </label>
       </th>
       <th class="sorting width_5" st-sort="quotationNo">Quot #</th>
       <th class="sorting width_10" st-sort="quotatondt">Quot Date</th>
              <th class="sorting width_12" st-sort="quotatonType">Quotaton Type</th>
       
       <th class="sorting width_18" st-sort="mloName">Customer</th>
        <th class="sorting width_18" st-sort="mloName">Customer Category</th>
             <th class="sorting width_18" st-sort="payername">Payer</th>
       <th class="sorting width_5" st-sort="termsofshipment">Shipment</th>
       <th class="sorting width_5" st-sort="sector">Service</th>
       <th class="sorting width_5" st-sort="sector">Service Hub</th> 
       <th class="sorting width_5" st-sort="sector">Vessel</th>
       <th class="sorting width_5" st-sort="sector">Voyage</th>      
       <th class="sorting width_5" st-sort="pol">POL</th>
       <th class="sorting width_5" st-sort="pod">POD</th>
       <th class="sorting width_5" st-sort="tendershare">Tender Share</th>
       <th class="sorting width_5" st-sort="containerType">Container Type</th>
       <th class="sorting width_20" st-sort="remarks">Remarks</th>
       <th class="sorting width_10" st-sort="validFrom">Valid From</th>
       <th class="sorting width_5" st-sort="validTill">Valid To</th>
     <th class="sorting width_5" st-sort="attachedfile">Attached File</th>          
       
       
       <th class="width_30">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox"  ng-model="objTranslationItem.select" ng-change="updateSelectAll(displayedCollection)" id="select{{trIndex}}">
         <i></i>
        </label>
       </td>
      
       <td>
        <a  ng-click="view(objTranslationItem.quotationNo)">
        
        <!-- href="#/quotation/view/{{objTranslationItem.quotationNo}}" -->
         <span tooltip="{{objTranslationItem.mloName}}" class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
        </a>
       </td>
       <td>{{objTranslationItem.quotatondt}}</td>
         <td>
        <span tooltip="{{objTranslationItem.quotationType}}" class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.mloName}}" class="tool-tip-span">{{objTranslationItem.mloName}}</span>
       </td>
       
       <td>
        <span tooltip="{{objTranslationItem.mloCategory}}" class="tool-tip-span">{{objTranslationItem.mloCategory}}</span>
       </td>
       
      <td>
        <span tooltip="{{objTranslationItem.payername}}" class="tool-tip-span">{{objTranslationItem.payername}}</span>
       </td>  
        <td>{{objTranslationItem.termsofshipment}}</td>
       <td>
        <span tooltip="{{objTranslationItem.sector}}" class="tool-tip-span">{{objTranslationItem.sector}}</span>
       </td>
      <td>
        <span tooltip="{{objTranslationItem.sector}}" class="tool-tip-span">{{objTranslationItem.sectorcompany}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.sector}}" class="tool-tip-span">{{objTranslationItem.vessel}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.sector}}" class="tool-tip-span">{{objTranslationItem.voyage}}</span>
       </td>  
       <td>
        <span tooltip="{{objTranslationItem.pol}}" class="tool-tip-span">{{objTranslationItem.pol}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.pod}}" class="tool-tip-span">{{objTranslationItem.pod}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.tendershare}}" class="tool-tip-span">{{objTranslationItem.tendershare}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.containerType}}" class="tool-tip-span">{{objTranslationItem.containerType}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.remarks}}" class="tool-tip-span">{{objTranslationItem.remarks}}</span>
       </td>
       <td>{{objTranslationItem.validFrom}}</td>
       <td>{{objTranslationItem.validTill}}</td>
     <td>{{objTranslationItem.attachedfile}}</td>  
       <td class="td-actions text-center" ng-if="objTranslationItem.activeportpair=='Y'">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span data-toggle="tooltip" title="edit" class="text-right" ng-hide="(objTranslationItem.loginuserlocation=='C0001' && objTranslationItem.loginempid!='M001'
          && objTranslationItem.loginempid!='E276' && objTranslationItem.loginempid!='E046' && objTranslationItem.loginempid!='E760'
           && objTranslationItem.loginempid!='E1081' && objTranslationItem.loginempid!='E1083' && objTranslationItem.loginempid!='E1196'
           && objTranslationItem.loginempid!='E1299' && objTranslationItem.loginempid!='E1197' && objTranslationItem.loginempid!='E1313'
            && objTranslationItem.loginempid!='E1339' && objTranslationItem.loginempid!='E1459' && objTranslationItem.loginempid!='E1434' && objTranslationItem.loginempid!='E1405' && objTranslationItem.loginempid!='E1373'
           && objTranslationItem.quotationType=='TENDER') 
          || (objTranslationItem.loginuserlocation=='C0003' && (objTranslationItem.approveby=='Y' 
         || objTranslationItem.sectorcompany=='DUBAI')) ">
                  
          <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objTranslationItem.quotationNo)" tooltip="Edit"></i>
         </span>
         
         <span data-toggle="tooltip" title="Attached Files" class="text-right" ng-hide="objTranslationItem.loginuserlocation=='C0003' && (objTranslationItem.approveby!='Y')"> 
          <i class="fa fa-paperclip text-success text" data-ng-click="editfileUpload(objTranslationItem.quotationNo)" tooltip="Attached Files"></i>
         </span>
        </security:authorize>
        
                
        <%-- <security:authorize access="hasrole('${form_code}_${approve}')"> 
 <span data-toggle="tooltip" title="history info" class="text-right" style="margin-left: 10px;">
  <i class="fa fa-info-circle text-info" data-ng-click="openhistorypopup(objtranslationitem.quotationno)" style="cursor: pointer;"></i>
 </span>
 </security:authorize>  --%>
 
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span data-toggle="tooltip" title="Invalid" class="text-right" style="margin-left: 10px;" ng-hide="objTranslationItem.loginuserlocation=='C0003' &&  
         objTranslationItem.sectorcompany=='DUBAI'">
          <i class="fa fa-exclamation-circle text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)" tooltip="Delete"></i>
         </span>
        </security:authorize>
        
        <security:authorize access="hasRole('${form_code}_${modify}')">
        <span data-toggle="tooltip" title="Save as RR" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-floppy-o text-dark-dker text" data-ng-click="copyAsCustRateRequest(objTranslationItem.quotationNo)" style="color: orange;"></i>
        </span>
        </security:authorize>
        
         <security:authorize access="hasRole('${form_code}_${approve}')">
        <span data-toggle="tooltip" title="VERIFIED" class="text-right" style="margin-left: 10px;" ng-if="objTranslationItem.verifyflag=='Y'">
         <i class="fa fa-check text-success" data-ng-click="verifiedRow()" ></i>
        </span>
        <span data-toggle="tooltip" title="NOT VERIFIED" class="text-right" style="margin-left: 10px;" ng-if="objTranslationItem.verifyflag=='N'">
         <i class="fa fa-check red" data-ng-click="verifyRow('Y',objTranslationItem.quotationNo,objTranslationItem)" ></i>
        </span>
        </security:authorize>
           <security:authorize access="hasRole('${form_code}_${approve}')">
      	<!-- <span ng-if="userID!='E681'" data-toggle="tooltip" title="Mail" class="text-right" style="margin-left: 10px;">
        <i class="icon-envelope red" data-ng-click="sendMail(objTranslationItem.quotationNo)" style="cursor: pointer; color: gray;"></i>
        </span> -->

									<span ng-if="userID!='E681'" data-toggle="tooltip" title="Mail"
										class="text-right" style="margin-left: 10px;"> <i
										class="icon-envelope red"
										data-ng-click="openMailPopup(objTranslationItem.quotationNo)"
										style="cursor: pointer; color: gray;"> </i>

									</span>

								</security:authorize>
        <security:authorize access="hasRole('${form_code}_${approve}')">
        <span ng-if="!objTranslationItem.holdrelease">
        <i  class="fa fa-pause"   style="font-size:12px;color:red"  type="button"  ng-click="holdbutton(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)"></i>  </span>
        <span ng-if="objTranslationItem.holdrelease">
		<i  class="fa fa-play" type="button" ng-click="relsbutton(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)"></i>  </span>
		</security:authorize>
       </td>
       <td class="td-actions text-center" ng-if="objTranslationItem.activeportpair=='N'">
       
         <security:authorize access="hasRole('${form_code}_${loc_flag}')">
        <span data-toggle="tooltip" title="Attached Files" class="text-right">
         <i class="fa fa-upload text-success text" data-ng-click="editfileUpload(objTranslationItem.quotationNo)" tooltip="Attaching Files"></i>
        </span>
        </security:authorize>

        
       </td>
      </tr>
     </tbody>
      </table>      
   </div>
   <div class="row">
 <div class="col-sm-12 col-md-6 col-md-offset-5 padding-right-0">
   <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-success" type="button" ng-click="saveExcel(quotation , displayedCollection,'V')" tooltip="saveExcel">
         <i class="fa fa-upload"></i> Download Valid Quotations 
        </button>
        
        <button class="btn btn-success" type="button" ng-click="saveExcel(quotation , displayedCollection,'E')" tooltip="saveExcel">
         <i class="fa fa-upload"></i> Export Excel 
        </button>
        
       </security:authorize>
       </div>
       </div>
   <footer class="panel-footer">
    	<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>

<!-- Mail Popup Modal -->
<div class="modal fade" id="mailModal" tabindex="-1" role="dialog">
    <div class="modal-dialog" role="document">

        <div class="modal-content">

            <!-- Header -->
            <div class="modal-header">
                <h4 class="modal-title">Send Mail</h4>
            </div>

            <!-- Body -->
            <div class="modal-body">

                <div class="form-group">
                    <label>Enter Email IDs (comma separated)</label>
                    <input type="text"
                           class="form-control"
                           ng-model="mailData.emailList"
                           placeholder="example@gmail.com, test@yahoo.com">
                </div>

            </div>

            <!-- Footer -->
            <div class="modal-footer">

                <button type="button"
                        class="btn btn-default"
                        data-dismiss="modal">
                    Cancel
                </button>

                <button type="button"
                        class="btn btn-primary"
                        ng-click="confirmSendMail()">
                    Send Mail
                </button>

            </div>

        </div>
    </div>
</div>


<script type="text/ng-template" id="quotationfileupload">

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadQuotaionFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a ng-click="downloadFile()">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadQuotaionFileUpload()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
 
 
 
 
 
 <script type="text/ng-template" id="quotationinvaild">

<div class="modal-header">CONFIRMATION</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
Do you want to  Invaild the  Quotation?
  </div>
 </div> 
</div>
<div class="modal-footer">

 <button class="btn btn-info" type="button" ng-click="deleteconfirm()">YES</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>
</div>
 </script>
 
 
<script type="text/ng-template" id="quotationbulkfileupload">

<div class="modal-header">Bulk File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadbulkQuotaionFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a ng-click="downloadbulkFile()">Download sample file <b style="color: red;font-size: 13px;">New!</b></a>
 <button class="btn btn-info" type="button" ng-click="uploadBulkQuotaionFileUpload()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
  
<script type="text/ng-template" id="quotationbulkfileuploadNew">

<div class="modal-header">Bulk File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadbulkQuotaionFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a ng-click="downloadbulkFileNew()">Download sample file <b style="color: red;font-size: 13px;">New!</b></a>
 <button class="btn btn-info" type="button" ng-click="uploadBulkQuotaionFileUploadNew()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
 
 
 <script type="text/ng-template" id="quotationFileattched">

<div class="modal-header">Attached Files in Quot # {{quotationfileattach}} </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadAttachQuotaionFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <button class="btn btn-info" type="button" ng-click="uploadAttachedFileUpload()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
 
 
 
 <script type="text/ng-template" id="bulkquotationFileattched">

<div class="modal-header">Attached Files</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadAttachQuotaionFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <button class="btn btn-info" type="button" ng-click="uploadbulkAttachedFileUpload()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
 
 <script type="text/ng-template" id="popupctrl">
<div class="padding-0">
<div class="panel panel-default padding-0">
 <div class="panel-heading font-bold">CONFIRMATION</div>
 <div class="panel-body">
  <div><h5>Do You Want Hold This Quotataion...........!<h5></div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="popupctrcheck()">
      <i class="fa fa-check"></i>
      Yes
     </button>
     <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
      <i class="fa fa-close"></i>
      No
     </button>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
</script>
<script type="text/ng-template" id=releasectrl>
<div class="padding-0">
<div class="panel panel-default padding-0">
 <div class="panel-heading font-bold">CONFIRMATION</div>
 <div class="panel-body">
  <div><h5>Do You Want Release This Quotataion..........!<h5></div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="popupctrcheck()">
      <i class="fa fa-check"></i>
      Yes
     </button>
     <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
      <i class="fa fa-close"></i>
      No
     </button>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
</script>


<script type="text/ng-template" id="quotationHistoryModal">
<div class="modal-header bg-info" style="background-color: #23b7e5; color: white;">
    <h4 class="modal-title"><i class="fa fa-history"></i> RR/Quotation - Logs : {{historyQuotationNo}}</h4>
</div>
<div class="modal-body" style="max-height: 450px; overflow-y: auto;">
    <table class="table table-bordered table-striped">
        <thead>
            <tr style="background: #f5f5f5;">
                <th style="width: 25%;">Log Type</th>
                <th style="width: 20%;">Date / Time</th>
                <th style="width: 25%;">User</th>
                <th style="width: 30%;">Change Description / Detail</th>
            </tr>
        </thead>
        <tbody>
            <tr ng-repeat="log in quotationHistoryList">
                <td>
                    <strong ng-class="{
                        'text-primary': log.logType == 'Created by',
                        'text-success': log.logType == 'Approved By',
                        'text-warning': log.logType == 'Modified By',
						'text-danger': log.logType == 'Deleted By'	
                    }">{{log.logType}}</strong>
                </td>
                <td>{{log.dateTime}}</td>
                <td>{{log.user}}</td>
                <td>{{log.actionDescription}}</td>
            </tr>
            <tr ng-if="quotationHistoryList.length == 0">
                <td colspan="4" class="text-center text-muted">No logs found for quotation # {{historyQuotationNo}}</td>
            </tr>
        </tbody>
    </table>
</div>
<div class="modal-footer">
    <button class="btn btn-danger" ng-click="closeThisDialog()">Close</button>
</div>
</script>