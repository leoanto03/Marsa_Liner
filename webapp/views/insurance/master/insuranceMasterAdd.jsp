<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.tab-content {
	padding: 0px !important;
}

.p-b-50 {
	padding-bottom: 50px !important;
}
.ngdialog-content{
	width: 50% !important;
  	bottom: 160px !important;
  	margin: 0 auto !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form" style="border: 0px solid Red">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <!--  <div class="panel-body"> -->
  <div class="panel-body">
   <div class="row book-widget-row">
    <div class="col-md-4">
     <div class="form-group">
      <label class="col-md-6 control-label text-right">Owner Type</label>
      <div class="col-md-6">
       <select class="form-control input-sm" ng-model="ownerType" ng-change="changeOwner(ownerType)"
        ng-options="owner.ownerCode as owner.ownerName for owner in ownerList" name="Owner Name" friendly-name="Owner Name"
        validation="required"></select>
      </div>
     </div>
    </div>
    <div class="col-md-4">
     <div class="form-group">
      <label class="col-sm-6 control-label text-right">Vessel</label>
      <div class="col-sm-6">
       <selectivity list="vesselList" property="vesselCode"></selectivity>
      </div>
     </div>
    </div>
    <div class="col-md-4">
     <div class="form-group">
      <div class="col-md-6">
       <select class="form-control input-sm" data-ng-model="selectedYear" ng-options="y for y in yearsListDrop"></select>
      </div>
      <div class="col-md-6">
       <button class="btn btn-success btn-sm" ng-click="addInsurance(selectedYear)" type="button" ng-disabled="!isEdit">
        <i class="fa fa-save"></i>
        Add
       </button>
      </div>
     </div>
    </div>
    
    <div class="col-md-12">
	      <!-- <div class="col-md-2">
	       		<button ng-model="add" class="btn btn-success" ng-if="!isEdit" class="btn btn-success" ng-click="fileUpload()" style="margin-top: 25px; margin-left: 90px;">
	            	<i class="fa fa-upload"></i>H&M File Upload
	           	</button>
	     		<a id="tbPdfExport" stype="display:none" href="assets/docs/HM_Input_Sample.xlsx" download="HM_Input_Sample.xlsx"></a> 
	      </div>
	      <div class="col-md-2">
	           	<button class="btn btn-success" ng-if="!isEdit" ng-click="uploadExcelClass()" type="submit" style="margin-top: 25px; margin-left: 90px;">
			      <i class="fa fa-upload"></i>
			      CLASS I,II,III File Upload
			     </button>
			     <a id="tbCPdfExport" stype="display:none" href="assets/docs/CLASS_Premium_Sample.xlsx" download="CLASS_Premium_Sample.xlsx"></a>
	      </div>
	      
	      <div class="col-md-2">
	           	<button class="btn btn-success" ng-if="!isEdit" ng-click="uploadExcelLoh()" type="submit" style="margin-top: 25px; margin-left: 90px;">
			      <i class="fa fa-upload"></i>
			      LOH File Upload
			     </button>
			     <a id="tblohPdfExport" stype="display:none" href="assets/docs/LOH_Premium_Sample.xlsx" download="LOH_Premium_Sample.xlsx"></a>
	      </div>
	      
	      <div class="col-md-2">
	           	<button class="btn btn-success" ng-if="!isEdit" ng-click="uploadExcelPI()" type="submit" style="margin-top: 25px; margin-left: 90px;">
			      <i class="fa fa-upload"></i>
			      P & I File Upload
			     </button>
			     <a id="tbPPdfExport" stype="display:none" href="assets/docs/P&I_Sample.xlsx" download="P&I_Sample.xlsx"></a>
	      </div> -->
	      <div class="col-md-6">
	      <button class="btn btn-success" ng-if="!isEdit" ng-click="uploadExcelCharterCl()" type="submit" style="margin-top: 25px; margin-left: 90px;">
			      <i class="fa fa-upload"></i>
			      Charter CL File Upload
			     </button>
			     <a id="tbPPPdfExport" stype="display:none" href="assets/docs/charterCLSample.xlsx" download="charterCLSample.xlsx"></a>
     		</div>
     </div>
    </div>
   </div>
   <br>
   <div class="row">
    <div class="col-md-12">
     <accordion close-others="true"> <accordion-group heading="{{insuranceMasterBean.forYear}}"
      ng-repeat='insuranceMasterBean in lInsuranceMasterBean'>
     <div class="col-sm-12">
      <tabset justified="true" ng-hide="isCharted" class="tab-container padding-top-20 width_100"> <tab heading="H & M"> <%@include
       file="insuranceTypeHM.jsp"%> </tab> <tab heading="P & I"> <%@include file="insuranceTypePI.jsp"%>
      </tab>
       <tab heading="Loss of Hire"> <%@include file="insuranceTypeLOH.jsp"%> </tab>
       <tab heading="Class I"> <%@include file="insuranceTypeClassOneTwo.jsp"%> </tab>
       <tab heading="Class II"> <%@include file="insuranceTypeClassTwo.jsp"%> </tab>
       <tab heading="Class III"> <%@include file="insuranceTypeClassThree.jsp"%> </tab>
       <tab heading="Additional War Risk"> <%@include file="insuranceTypeAWR.jsp"%> </tab> <tab
       heading="KNR + LOH"> <%@include file="insuranceTypeKNRLOH.jsp"%> </tab> 
       </tabset>
      <tabset justified="true" ng-hide="isOwned" class="tab-container padding-top-20 width_100"> <tab heading="CL"> <%@include
       file="insuranceTypeCL.jsp"%> </tab> </tabset>
     </div>
     </accordion-group> </accordion>
    </div>
   </div>
   <br>
   <br>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button class="btn btn-danger" ng-click="redirectToState('app.insurance.master.list')" type="button">
       <i class="fa fa-close"></i>
       Cancel
      </button>
     </div>
    </div>
   </div>
  </div>
 </div>
 <div class="row">
 	<div class="col-sm-12 col-md-12 col-lg-12">
        <span class ="padding-left-10">
	 		<a class="btn btn-primary btn-sm" data-ng-click="algorithmView()"> Algorithm </a>	         	
        </span>
       </div>
 </div> 
</div>
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Insurance Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Insurance Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Insurance_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script> 

<script type="text/ng-template" id="fileUpload">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
<a ng-click="downloadFile('hm')">Download sample file </a>
   <button class="btn btn-info" type="button" ng-click="fileupload()">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
 <script type="text/ng-template" id="uploadExcelClass">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFileClass(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
	<a ng-click="downloadFile('class')">Download sample file </a>
   <button class="btn btn-info" type="button" ng-click="uploadExcelForClass()">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
  <script type="text/ng-template" id="uploadExcelPI">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFilePI(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
	<a ng-click="downloadFile('pi')">Download sample file </a>
   <button class="btn btn-info" type="button" ng-click="uploadExcelForPI()">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
   <script type="text/ng-template" id="uploadExcelCharterCl">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFileCL(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
	<a ng-click="downloadFile('cl')">Download sample file </a>
   <button class="btn btn-info" type="button" ng-click="uploadExcelForCl()">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
   <script type="text/ng-template" id="uploadExcelLoh">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFileloh(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
	<a ng-click="downloadFile('loh')">Download sample file </a>
   <button class="btn btn-info" type="button" ng-click="uploadExcelForLoh()">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>