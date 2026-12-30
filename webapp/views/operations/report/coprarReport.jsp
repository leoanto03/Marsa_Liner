<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id"><div class="panel panel-default">
		<!-- 		<div class="panel-heading font-bold">Invoice View</div>
 -->
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-5 col-md-5 col-lg-5">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Vessel<span style="color: red"> * </span></label>
							<div class="col-md-6">
								<selectivity list="vesselList"
									property="coprarBean.vesselid" id="vesselid"
									object="vesselObj"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-5 col-md-5 col-lg-5">
					<fieldset>
						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Voyage<span style="color: red;"> * </span></label>
							<div class="col-md-6">
								<selectivity list="voyageList"
									property="coprarBean.voyageCode" id="voyageCode"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-2 col-md-2 col-lg-2">
  						<a href="assets/docs/COPRAR_SAMPLE_CSV_FORMAT.xls" class="control-label" style="color:orange;font-weight:bold;">Download sample CSV</a>
				</div>
			</div>
		</div>
		<div align="center">
			<div class="row panel-body">
				<div class="col-md-10">
				<div class="col-md-2">File Upload</div>
  				<div class="col-md-10">
   					<div class="col-lg-12">
    					<div class="col-lg-12">
     						<input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    					</div>
   					</div> 
  				</div>
  				</div>
				<div class="col-md-2">
					<security:authorize access="hasRole('${form_code}_${search}')">
						<button id="uploadCSV" class="btn btn-success"
							data-ng-click="uploadCSV('U',coprarBean);" type="button">
							<i class="fa fa-upload"></i>            Upload CSV
						</button>
						<button class="btn btn-info" type="reset" class="btn btn-success"
							ng-click="formreset()">
							<i class="fa fa-undo"> </i>Reset
						</button>
					</security:authorize>
				</div>
			</div>
		</div>
	</div>
     <ul  class="nav nav-tabs" role="tablist">
                <li><a style="background-color: #cccc10; font-weight:bold;" ng-click="pushUploadListToRowCollection()">Upload List</a></li>
                <li><a style="background-color: #cc7110; font-weight:bold;" ng-click="pushUploadCSVListToRowCollection()">CSV Upload List</a></li>
     </ul>
   
			<div role="tabpanel"   ng-show="tab == 'upload'" >
			<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollectionUpload">
				<div class="panel-body padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				       <th class="sorting width_10" st-sort="invoiceCode" style="background-color : #cccc10 !important;">VESSEL</th>
				       <th class="sorting width_9" st-sort="invoiceDate" style="background-color : #cccc10 !important;">VOYAGE NO</th>
				       <th class="sorting width_6" st-sort="invoiceExchangeRate" style="background-color : #cccc10 !important;">ACTION</th>
				      </tr>
				     </thead>
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
				       <td>{{objItem.vessel}}</td>
				       <td>{{objItem.voyageCode}}</td> 
        				<td>     
           					<security:authorize access="hasRole('${form_code}_${export}')">
         						<i class="fa fa-file-excel-o text-success text input-sm"
							data-ng-click="excelexport(objItem.voyageCode)" title="Download Excel"></i>
							<a id="excelExport" style="display: none"
							href={{filePath}} download={{filename}}></a>
         					</security:authorize> 
       					</td> 
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6" class="text-center">No Records Found</td>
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
			 <div role="tabpanel"   ng-show="tab == 'uploadCSV'" >
			<div class="panel panel-default panel-default-list" st-table="displayedCollectionCSV" st-safe-src="rowCollectionUploadCSV">
				<div class="panel-body padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				       <th class="sorting width_10" st-sort="vessel" style="background-color : #cc7110 !important;">VESSEL</th>
				       <th class="sorting width_9" st-sort="voyageCode" style="background-color : #cc7110 !important;">VOYAGE NO</th>
				       <th class="sorting width_6" style="background-color : #cc7110 !important;">ACTION</th>
				      </tr>
				     </thead>
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollectionCSV">
				       <td>{{objItem.vessel}}</td>
				       <td>{{objItem.voyageCode}}</td> 
        				<td>     
           					<security:authorize access="hasRole('${form_code}_${export}')">
         						<!-- <i class="fa fa-file-excel-o" data-ng-click="excelexportCSV(objItem.voyageCode)"></i> -->
         						<i class="fa fa-file-excel-o text-success text input-sm"
							data-ng-click="excelexportCSV(objItem.voyageCode)" title="Download Excel"></i>
							<a id="excelExportCSV" style="display: none"
							href={{filePathCSV}} download={{filenameCSV}}></a>
         					</security:authorize> 
       					</td> 
      </tr>
      <tr x-ng-show="showEmptyLabelCSV">
       <td colspan="6" class="text-center">No Records Found</td>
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
 </div>
</div>
 
<script type="text/ng-template" id="fileModal">
 <div class="modal-header">File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
  <a href="assets/docs/COPRAR_SAMPLE_FORMAT.XLS" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadBookingRequest('U')">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
 <script type="text/ng-template" id="uploadAlertModal">
<div class="row"> 
 <div class="col-lg-12">
<br><br>
<div><span class="padding-left-30" style="color: green;">File Uploaded Successfully!</span></div><br>
 <div><span class="padding-left-30" style="color: red;">{{errorData}}</span></div>
</div>
</div>
<div class="modal-footer">
    <button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</script>
<script type="text/ng-template" id="uploadFailAlertModal">
<div class="row"> 
 <div class="col-lg-12">
<br><br>
<div><span class="padding-left-30" style="color: red;"> Failed! {{uploadFailAlertModalMsg}}</span></div><br>
</div>
</div>
<div class="modal-footer">
    <button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</script>
<style>
.deletebtn{
display:block !important;
}
</style>