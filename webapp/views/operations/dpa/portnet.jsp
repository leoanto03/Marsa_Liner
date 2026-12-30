<style type="text/css">
.ngdialog-content{
	width: 50% !important;
  	bottom: 160px !important;
  	margin: 0 auto !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
   <!-- 
   <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Operation</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">DPA</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">Port Net Upload</a>
    </li>
   </ol> -->
  </div>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" ng-submit="search(quotation)">
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
      
       <div class="form-group">
        <label class="col-md-5 control-label">VESSEL</label>
        <div class="col-md-6">
          <selectivity list="vesselList" property="vessel" id="vessel_id" ></selectivity>
       
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-5 control-label">VOYAGE</label>
        <div class="col-md-6">
          <selectivity list="voyageList" property="voyage" id="voyage_id" ></selectivity>
         <!-- <div id="voyageCode" class="selectivity-input example-input selectivity-slot vessel_sel"></div> -->
        </div>
       </div>
     <!--   <div class="form-group">
        <label class="col-md-5 control-label">Service</label>
        <div class="col-md-7">
       
           <label class="col-md-5 control-label text-left" id="servicecode"></label>
        </div>
       </div> -->
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">PORT</label>
        <div class="col-md-6">
         <selectivity list="portList" property="port" id="port_id" ></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">FILE</label>
        <div class="col-md-6">
         <input type="file" class="form-control btn-primary" name="excelfile"
          onchange="angular.element(this).scope().uploadFile(this)" accept=".xls,.xlsx,.xlsm" />
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="text-center">
     <div class="row ">
      <div class="col-md-12 ">
       <button class="btn btn-success" type="submit" tooltip="Search" ng-click="search()">
        Search
       </button>
       <button class="btn btn-info" type="reset" tooltip="Reset">
        Reset
       </button>
       <button class="btn btn-primary" type="button" ng-click="uploadFileUpload()" tooltip="Import" id="importbutton">
        Import
       </button>
       <a id="tbPdfExport" stype="display:none" href="filePath/Port_Net_Upload_File.xls" download="Port_Net_Upload_File.xls">Sample File <b style="color: red;">New!</b></a>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid"
     aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr role="row">
       <th class="width_1"></th>
       <th class="sorting width_12" st-sort="vessel">Vessel</th>
       <th class="sorting width_12" st-sort="voyage">Voyage</th>
       <th class="sorting width_20" st-sort="port">Port</th>
       <th class="sorting width_28" st-sort="portSeq">Port Seq</th>
       <th>Action</th>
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
         <span tooltip="{{objTranslationItem.mloName}}" class="tool-tip-span text-right">{{objTranslationItem.vessel}}</span>      
       </td>
       <td>
        <span tooltip="{{objTranslationItem.mloName}}" class="tool-tip-span text-right">{{objTranslationItem.voyage}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.remarks}}" class="tool-tip-span text-right">{{objTranslationItem.pol}}</span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.remarks}}" class="tool-tip-span text-right">{{objTranslationItem.polseq}}</span>
       </td>
       <td class="td-actions text-center">
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objTranslationItem,$index)" tooltip="Delete"></i>
        </span>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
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
<div class="modal-header"> DPA Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='DPA Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/DPA_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>  