<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
     
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
     
     <!--   <div class="form-group">
        <label class="col-md-4 control-label">FILE</label>
        <div class="col-md-6">
         <input type="file" class="form-control btn-primary" name="excelfile"
          onchange="angular.element(this).scope().uploadFile(this)" accept=".xlsx,.xls" />
        </div>
       </div> -->
      </fieldset>
     </div>
    </div>
    <div class="text-center">
     <div class="row ">
      <div class="col-md-12 ">
      
      <button class="btn btn-danger" type="button" style=" background-color: blueviolet; border-color: blueviolet;" ng-click="fileNewUpload()">
        Upload  
       </button>
          <a id="tbnewExport" style="display:none" href="filePath/TS-SLOTMSGSample-NEW.xls" download="TS-SLOTMSGSample-NEW.xls"></a>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
<script type="text/ng-template" id="fileNewModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
	<a ng-click="downloadNewFile()">Download sample excel file</a>
  
   <button class="btn btn-info" type="button" ng-click="uploadnewSlotMessage()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>