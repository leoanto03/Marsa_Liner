<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <div class="panel-heading panel-heading-form font-bold">
     <ol class="breadcrumb padding-left-0">
    <li>
     <a> Sales </a>
    </li>
    <li>
     <a>Customer Service Department</a>
    </li>
     <li>
     <a>Rate Check</a>
    </li>
  
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
         <div class="form-group">
        <label class="col-md-5 control-label">Customer</label>
        <div class="col-md-7">        
  		<div class="input-group">
            <selectivity list="mloList" property="quotation.mloshtname" id="mloshortname_id" ng-model="quotation.mloshtname" nextvalue="pol_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('mloshortname_id','mloshtname')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>         
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Service</label>
        <div class="col-md-7">
        
  		<div class="input-group">
            <selectivity list="sectorList" property="quotation.sector" id="service_id" ng-model="quotation.sector" nextvalue="poliso_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('sector_id','sector')" style="margin-top:-4px">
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
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">POL</label>
        <div class="col-md-7">
        <div class="input-group">
         <!-- <selectivity list="port" property="pol" id="pol_id" object="quotation.pol"></selectivity> -->
         <selectivity list="polPort" property="quotation.pol" id="pol_id" ng-model="quotation.pol" nextvalue="pod_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('pol_id','pol')" style="margin-top:-4px" >
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
        </div>
       </div>
          <div class="form-group">
        <label class="col-md-5 control-label">POL ISO CODE</label>
        <div class="col-md-7">
        <div class="input-group">
         <!-- <selectivity list="port" property="pol" id="pol_id" object="quotation.pol"></selectivity> -->
         <selectivity list="portiso" property="quotation.poliso" id="poliso_id" ng-model="quotation.poliso" nextvalue="podiso_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('poliso_id','poliso')" style="margin-top:-4px" >
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Valid From </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate">
      
          <input type="text" class="form-control input-sm   text-left"  style="background:white" name="validFrom" id="validFrom" ng-model="quotation.validFrom" placeholder='dd/mm/yyyy' nextvalue="validToDate"/>
             <span class="input-group-addon add-on"> <span class="glyphicon glyphicon-calendar"></span> 
          </span>
         </div>
        </div>
       </div>
 <!--       	<div class="form-group" >
							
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
							</div> -->
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">POD</label>
        <div class="col-md-6">
         <div class="input-group">
         <!-- <selectivity list="port" property="pod" id="pod_id" object="quotation.pod"></selectivity> -->
         <selectivity list="port" property="quotation.pod" id="pod_id" ng-model="quotation.pod"  nextvalue="service_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('pod_id','pod')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
          </div>
        </div>
       </div>
             <div class="form-group">
        <label class="col-md-5 control-label">POD ISO CODE</label>
        <div class="col-md-6">
         <div class="input-group">
         <!-- <selectivity list="port" property="pod" id="pod_id" object="quotation.pod"></selectivity> -->
         <selectivity list="portiso" property="quotation.podiso" id="podiso_id" ng-model="quotation.podiso"  nextvalue="payer_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('podiso_id','podiso')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
          </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Valid To </label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control input-sm" name="validTo" id="validTo" ng-model="quotation.validTo" placeholder='dd/mm/yyyy' nextvalue="search"/>
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="row text-center">
     <div class="row">
      <div class="col-md-12 ">
       <security:authorize access="hasRole('${form_code}_${search}')">
        <button class="btn btn-success" id="search" type="button" tooltip="Search"  ng-click="search(quotation)">
         <i class="fa fa-search"></i>
        </button>
       </security:authorize>
       <button class="btn btn-info" type="reset" tooltip="Reset" ng-click="resetData()">
        <i class="fa fa-undo"></i>
       </button>
       <security:authorize access="hasRole('${form_code}_${add}')">
        <button class="btn btn-primary" type="button" ng-click="addData()" tooltip="Add">
         <i class="fa fa-plus"></i>
        </button>
       </security:authorize>
       <security:authorize access="hasRole('${form_code}_${upload}')">
        <button class="btn btn-success" type="button" ng-click="openFileModal()" tooltip="File Upload">
         <i class="fa fa-upload"></i> Upload File
        </button>
       </security:authorize>
         <security:authorize access="hasRole('${form_code}_${upload}')">
        <button class="btn btn-info" type="button" ng-click="openBulkFileModal()" tooltip="File Upload">
         <i class="fa fa-upload"></i> Bulk Upload 
        </button>
       </security:authorize>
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
       <a id="tbPdfExport" style="display:none" href="filePath/Sample_Qutoation_Upload_File.xls" download="Sample_Qutoation_Upload_File.xls"></a>
       <a id="tbResultExport" style="display:none" href="filePath/bulkuploadresult.txt" download="bulkuploadresult.txt"></a>
       <a id="tbbulkExport" style="display:none" href="filePath/BulkUpload_QUOT.xls" download="BulkUpload_QUOT.xls"></a>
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
       <th class="width_1"></th>
       <th class="sorting width_5" st-sort="quotationNo" >Quot #</th>
       <th class="sorting width_10" st-sort="quotatondt">Quot Date</th>
              <th class="sorting width_10" st-sort="quotationType">Quot Type</th>
       
       <th class="sorting width_18" st-sort="mloName">Customer</th>
       <th class="sorting width_18" st-sort="payerCode">Payer</th>
       <th class="sorting width_18" st-sort="typeOfCustomer">Type Of Customer</th>
       <th class="sorting width_18" st-sort="country">Payment Location</th>
       <th class="sorting width_8" st-sort="sector">Service</th>
       <th class="sorting width_5" st-sort="pol">POL</th>
       <th class="sorting width_5" st-sort="pod">POD</th>
       <th class="sorting width_20" st-sort="remarks">Remarks</th>
       <th class="sorting width_10" st-sort="validFrom">Valid From</th>
       <th class="sorting width_5" st-sort="validTill">Valid To</th>
        <th class="sorting width_5" st-sort="termsofshipment">Shipment Terms</th>    
           <th class="sorting width_5" st-sort="">Action</th>    
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td>
         
         <span tooltip="{{objTranslationItem.mloName}}" class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
        
       </td>
       <td>{{objTranslationItem.quotatondt}}</td>
         <td>
        <span tooltip="{{objTranslationItem.quotationType}}" class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.mloName}}" class="tool-tip-span">{{objTranslationItem.mloName}}</span>
       </td>
          <td>
        <span tooltip="{{objTranslationItem.payerCode}}" class="tool-tip-span">{{objTranslationItem.payerCode}}</span>
       </td>
          <td>
        <span tooltip="{{objTranslationItem.typeOfCustomer}}" class="tool-tip-span">{{objTranslationItem.typeOfCustomer}}</span>
       </td>
          <td>
        <span tooltip="{{objTranslationItem.country}}" class="tool-tip-span">{{objTranslationItem.location}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.sector}}" class="tool-tip-span">{{objTranslationItem.sector}}</span>
       </td><td>
        <span tooltip="{{objTranslationItem.pol}}" class="tool-tip-span">{{objTranslationItem.pol}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.pod}}" class="tool-tip-span">{{objTranslationItem.pod}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.remarks}}" class="tool-tip-span">{{objTranslationItem.remarks}}</span>
       </td>
       <td>{{objTranslationItem.validFrom}}</td>
       <td>{{objTranslationItem.validTill}}</td>
   <td>{{objTranslationItem.termsofshipment}}</td>
    <td> <span class="td-actions text-center">
         <i class="fa fa-eye text-danger-dker text" data-ng-click="view(objTranslationItem.quotationNo)" tooltip="Quotation View"></i>
        </span> <td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    	<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div> 