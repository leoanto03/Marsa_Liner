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
        <label class="col-md-5 control-label">Jv Tariff</label>
        <div class="col-md-7">
         <div id="jvTariffNo" class="selectivity-input example-input selectivity-slot vessel_sel"></div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Customer</label>
        <div class="col-md-7">
        
  		<div class="input-group">
            <selectivity list="mloList" property="jvtariff.customer" id="customer_id" ng-model="jvtariff.customer"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('CUSTOMER')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
         
        </div>
       </div>
       
        <div class="form-group">
        <label class="col-md-5 control-label">Customer Category</label>
        <div class="col-md-7">
        
  		<div class="input-group">
            <selectivity list="custCategoryList" property="jvtariff.category" id="category_id" ng-model="jvtariff.category"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('CATEGORY')" style="margin-top:-4px">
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
            <selectivity list="sectorList" property="jvtariff.sSector" id="sector_id" ng-model="jvtariff.sSector"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('SECTOR')" style="margin-top:-4px">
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
         <selectivity list="portList" property="jvtariff.pol" id="pol_id" ng-model="jvtariff.pol"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('POL')" style="margin-top:-4px">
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
         <selectivity list="portIsoList" property="jvtariff.poliso" id="poliso_id" ng-model="jvtariff.poliso"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('POLISO')" style="margin-top:-4px">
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
          <input type="text" class="form-control input-sm" name="validFrom" id="validFrom" ng-model="jvtariff.validFrom" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
          <div class="form-group">
        <label class="col-md-5 control-label">JV TYPE</label>
        <div class="col-md-7">
        
  		<div class="input-group">
            <selectivity list="jvtypeList" property="jvtariff.jvType" id="jvtype_id" ng-model="jvtariff.jvType"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('JVTYPE')" style="margin-top:-4px">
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
        <label class="col-md-5 control-label">POD</label>
        <div class="col-md-6">
         <div class="input-group">
         <!-- <selectivity list="port" property="pod" id="pod_id" object="quotation.pod"></selectivity> -->
         <selectivity list="portList" property="jvtariff.pod" id="pod_id" ng-model="jvtariff.pod"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('POD')" style="margin-top:-4px">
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
         <!-- <selectivity list="port" property="pol" id="pod_id" object="quotation.pol"></selectivity> -->
         <selectivity list="portIsoList" property="jvtariff.podiso" id="poliso_id" ng-model="jvtariff.podiso"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('PODISO')" style="margin-top:-4px">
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
          <input type="text" class="form-control input-sm" name="validTo" id="validTo" ng-model="jvtariff.validTo" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">RATE TYPE</label>
        <div class="col-md-7">
        
  		<div class="input-group">
            <selectivity list="rateTypeList" property="jvtariff.rateType" id="ratetype_id" ng-model="jvtariff.rateType"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('RATETYPE')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
         
        </div>
       </div>
  			  <div class="form-group">
        <label for="inputPassword" class="control-label col-md-5">Active</label>
        <div class="col-md-5">
         <div class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0" name="jvtariff" ng-model="jvtariff.active" ng-true-value="'Y'" ng-false-value="'N'">
           <i></i>
          </label>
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
        <button class="btn btn-success" type="button" tooltip="Search" ng-click="submit()">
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
        <button class="btn btn-danger" type="button" ng-click="fileUpload()" tooltip="File Upload">
         <i class="fa fa-upload"></i> Bulk Upload 
        </button>
    </security:authorize>
      <security:authorize access="hasRole('${form_code}_${upload}')">
        <button class="btn btn-waring" type="button" ng-click="excelexport()" tooltip="bulkModification">
         <i class="fa fa-export"></i> Excel Export
        </button>
       </security:authorize>
           <security:authorize access="hasRole('${form_code}_${modify}')">
        <button class="btn btn-info" type="button" ng-click="bulkModification()" tooltip="bulkModification">
         <i class="fa fa-modify"></i> Bulk Modification
        </button>
       </security:authorize>
       
       <security:authorize access="hasRole('${form_code}_${upload}')">
								<button class="btn btn-success" type="button" tooltip="Search"
									ng-click="onValidTodayRates(quotatMlo)">
									<i class="fa fa-search"></i> All Valid JV tariff as on Today
								</button>
							</security:authorize>
							
 <div class="excel"></div>
       <a id="tbPdfExport" style="display:none" href="filePath/Sample_Qutoation_Upload_File.xls" download="Sample_Qutoation_Upload_File.xls"></a>
       <a id="tbResultExport" style="display:none" href="filePath/bulkuploadresult.txt" download="bulkuploadresult.txt"></a>
       <a id="tbbulkExport" style="display:none" href="filePath/BULK_UPLOAD_JV_TARIFF.xls" download="BULK_UPLOAD_JV_TARIFF.xls"></a>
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
     <a>JV TARIFF List</a>
    </li>
   </ol>
  </div>
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th class="sorting" st-sort="jvTariffNo">JV Tariff No</th>
       <th class="sorting" st-sort="dataOfIssues">JV Tariff Date</th>
       <th class="sorting" st-sort="jvPartnerName">JV Type</th>
       <th class="sorting" st-sort="jvPartnerName">Rate Type</th>
       <th class="sorting" st-sort="customer">Customer</th>
       <th class="sorting" st-sort="sSlots">Slot</th>
       <th class="sorting" st-sort="subslot">Sub Slot</th>    
       <th class="sorting" st-sort="pol">POL</th>
       <th class="sorting" st-sort="pod">POD</th>   
      <th class="sorting" st-sort="validFrom">Sector</th>
                
         <th class="sorting" st-sort="validFrom">VALID FROM</th>
       <th class="sorting" st-sort="validTo">VALID TILL</th> 
     <!--    <th class="sorting" st-sort="validTo">Attached File</th>  -->
        <th class="sorting" st-sort="tbl">IS TBL</th> 
              <th class="sorting" st-sort="tbl">Attached File</th> 
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>     
       <td>
        <a ng-click="view(objItem.jvTariffNo)">
         <span tooltip="{{objItem.jvTariffNo}}" class="tool-tip-span font-blue">{{objItem.jvTariffNo}}</span>
        </a>
       </td>
       <td class="sorting ">{{objItem.dataOfIssues}}</td>
       <td class="sorting ">{{objItem.jvPartnerName}}</td>
       <td class="sorting ">{{objItem.jvType}}</td> 
       <td class="sorting ">{{objItem.customer}}</td>
          <td class="sorting ">{{objItem.sSlots}}</td>
          <td class="sorting ">{{objItem.subslot}}</td>
         <td class="sorting ">{{objItem.pol}}</td>
       <td class="sorting ">{{objItem.pod}}</td>
    <td class="sorting ">{{objItem.sSector}}</td>
     <td class="sorting ">{{objItem.validFrom}}</td>
       <td class="sorting ">{{objItem.validTo}}</td> 
   <!--  <td class="sorting ">{{objItem.attachedfile}}</td>   -->
        
       <td class="sorting ">{{objItem.tbl}}</td>
             <td class="sorting ">{{objItem.attachedfile}}</td>
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span ng-if="objItem.editflag=='Y' || userDetails.userId =='E622' || userDetails.userId =='E108' || userDetails.userId =='E276'
         	|| userDetails.userId == 'M001' || userDetails.userId == 'E760' || userDetails.userId == 'E1083' || userDetails.userId == 'E1196' || userDetails.userId == 'E1197' ||  userDetails.userId == 'E640'">
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objItem.jvTariffNo,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.jvTariffNo,$index)"></i>
         </span>
        </security:authorize>
           <security:authorize access="hasRole('${form_code}_${approve}')">
        <span data-toggle="tooltip" title="VERIFIED" class="text-right" style="margin-left: 10px;" ng-if="objItem.verifyflag=='Y'">
         <i class="fa fa-check text-success" data-ng-click="verifiedRow()" ></i>
        </span>
        <span data-toggle="tooltip" title="NOT VERIFIED" class="text-right" style="margin-left: 10px;" ng-if="objItem.verifyflag=='N'">
         <i class="fa fa-check red" data-ng-click="verifyRow('Y',objItem.jvTariffNo,objItem)" ></i>
        </span>
        </security:authorize>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   <a id="tbResultExport" style="display:none" href="filePath/bulkuploadresult.txt" download="bulkuploadresult.txt"></a>
              <a id="tbbulkExport" style="display:none" href="filePath/BULK_UPLOAD_JV_TARIFF.xls" download="BULK_UPLOAD_JV_TARIFF.xls"></a>
   <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>


 
<script type="text/ng-template" id="jvtariffbulkfileupload">

<div class="modal-header">Bulk File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadbulkJvTariffFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a ng-click="downloadbulkFile()">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadBulkJvTariffFileUpload()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>