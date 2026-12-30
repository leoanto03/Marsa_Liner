<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="pull-right"
			style="position: absolute; top: 54px; right: 42%;">
			<div class="row" style="line-height: 30px; height: 30px;">
				<div class="col-md-12 "></div>
			</div>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<!-- 							<th class="width_1"><label class="i-checks m-b-none"> -->
							<!-- 									<input type="checkbox" name="post[]"> <i></i> -->
							<!-- 							</label></th> -->
							<th class="sorting" st-sort="vesselName">Vessel Name</th>
							<th class="sorting" st-sort="yearOfBuild">Year Of Build</th>
							<th class="sorting" st-sort="rfCapacity">Reefer Capacity</th>
							<th class="text-center">ACTION</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollection">
							<!-- 							<td class=""><label class="i-checks m-b-none"> <input -->
							<!-- 									type="checkbox" name="post[]" data-ng-model="objItem.isSelect"> -->
							<!-- 									<i></i> -->
							<!-- 							</label></td> -->
							<td>{{objItem.vesselName}}</td>
							<td>{{objItem.yearOfBuild}}</td>
							<td>{{objItem.rfCapacity}}</td>
							<td class="td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${view}')">
									<span> <i class="fa   fa-eye text-success text"
										data-ng-click="view(objItem.vslFinancialTemplateHdrId,$index)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objItem.vslFinancialTemplateHdrId,$index)"></i>
									</span>
								</security:authorize></td>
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
	<a href="assets/docs/vesselFin.xlsx" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadVslDtl('U')">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
<script type="text/ng-template" id="uploadAlertModal">
<div class="row"> 
 <div class="col-lg-12">
<br><br>
<div><span class="padding-left-30" style="color: green;">File Uploaded Successfully!</span></div><br>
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
.deletebtn {
	display: block !important;
}
</style>