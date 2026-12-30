<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
	 <div class="panel-heading panel-heading-list  font-bold">
  
   <%@include file="/views/layout/panel-header.jsp"%>
  </div>
  <div class="col-sm-6">
  </div>
  <div class="col-sm-6">
  <a id="NoonExport" style="display:none" href="filePath/{{fileName}}" download="{{fileName}}"></a>
  	<button class="btn btn-primary" type="button" data-ng-click="getExcelExport();" style="float: right;">
		<i class="fa fa-table"></i>Excel Export
	</button>
  </div>
<div class="panel-body float-left padding-0">
  <div class="table-responsive ">
 <table class="table table-striped table-hover dataTable no-footer">
	     <thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting" st-sort="voyageId">Voyage</th>
							<th class="sorting" st-sort="mailSubject">Subject</th>
							<th class="sorting" st-sort="mailDate">Date</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="arrivalReport in displayedCollection">
							<td>
								<a ng-click="view(arrivalReport.noonId)">
							        <span tooltip="{{arrivalReport.voyageId}}" class="tool-tip-span font-blue">{{arrivalReport.voyageId}}</span>
							    </a>
					       </td>
							<td class="sorting ">{{arrivalReport.mailSubject}}</td>
							<td class="sorting ">{{arrivalReport.mailDate}}</td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>
<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
   <a href="assets/docs/Arrival_Report_Sample.xls" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadArrivalReport()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>