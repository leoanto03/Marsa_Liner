<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authorize access="hasRole('${form_code}_${view}')" var="isView" />
<security:authorize access="hasRole('${form_code}_${modify}')" var="isModify" />
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-persist="sfsRateTable"
		st-table="displayedCollection" st-safe-src="rowCollection">

		<%-- declares isAdd / isDelete / isSearch from ${form_code} --%>
		<%@include file="/views/layout/panel-header.jsp"%>

		<div class="panel-body float-left padding-0" style="width: 100%;">

			<c:if test="${isSearch}">
			<div class="row wrapper-sm">
				<div class="col-md-3">
					<label class="control-label">Customer</label>
					<selectivity list="mloList" property="search.mloCode" id="searchMlo"
						ng-model="search.mloCode"></selectivity>
				</div>
				<div class="col-md-2">
					<label class="control-label">POL</label>
					<selectivity list="portList" property="search.pol" id="searchPol"
						ng-model="search.pol"></selectivity>
				</div>
				<div class="col-md-2">
					<label class="control-label">POD</label>
					<selectivity list="portList" property="search.pod" id="searchPod"
						ng-model="search.pod"></selectivity>
				</div>
				<div class="col-md-2">
					<label class="control-label">Sector</label>
					<selectivity list="sectorList" property="search.sector" id="searchSector"
						ng-model="search.sector"></selectivity>
				</div>
				<div class="col-md-2">
					<label class="control-label">Valid On</label>
					<div class="input-group input-append date" id="searchValidOnDate">
						<input type="text" class="form-control input-sm" id="searchValidOn"
							ng-model="search.validOn" placeholder="dd/mm/yyyy" /> <span
							class="input-group-addon add-on"> <span
							class="glyphicon glyphicon-calendar"></span>
						</span>
					</div>
				</div>
				<div class="col-md-3" style="padding-top: 22px;">
					<button class="btn btn-sm btn-primary" type="button" ng-click="searchList()">
						<i class="fa fa-search"></i> Search
					</button>
					<button class="btn btn-sm btn-default" type="button" ng-click="clearSearch()">
						<i class="fa fa-refresh"></i> Clear
					</button>
				</div>
			</div>
			</c:if>

			<div class="table-responsive">
				<table class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_10" st-sort="sfsNo">SFS No</th>
							<th class="sorting width_20" st-sort="mloName">Customer</th>
							<th class="sorting width_15" st-sort="polName">POL</th>
							<th class="sorting width_15" st-sort="podName">POD</th>
							<th class="sorting width_10" st-sort="sector">Sector</th>
							<th class="sorting width_10" st-sort="validFrom">Valid From</th>
							<th class="sorting width_10" st-sort="validTill">Valid Till</th>
							<th class="sorting width_10" st-sort="createdDate">Created Date</th>
							<th class="sorting width_10 text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollection">
							<td><c:choose>
									<c:when test="${isView}">
										<a ng-click="view(objItem.sfsNo)"> <span
											tooltip="{{objItem.sfsNo}}" class="tool-tip-span font-blue">{{objItem.sfsNo}}</span>
										</a>
									</c:when>
									<c:otherwise>{{objItem.sfsNo}}</c:otherwise>
								</c:choose></td>
							<td data-toggle="tooltip" title="{{objItem.mloName}}">{{objItem.mloShortName}}</td>
							<td data-toggle="tooltip" title="{{objItem.polName}}">{{objItem.pol}} - {{objItem.polName}}</td>
							<td data-toggle="tooltip" title="{{objItem.podName}}">{{objItem.pod}} - {{objItem.podName}}</td>
							<td data-toggle="tooltip" title="{{objItem.sectorName}}">{{objItem.sector || 'Any'}}</td>
							<td>{{objItem.validFrom}}</td>
							<td>{{objItem.validTill}}</td>
							<td>{{objItem.createdDate}}</td>
							<td class="td-actions text-center"><c:if test="${isModify}">
									<span class="edit-button padding-right-5"
										style="cursor: pointer;"
										data-ng-click="editRow(objItem.sfsNo)" tooltip="Edit"> <i
										class="fa fa-pencil text-success text"></i>
									</span>
								</c:if> <c:if test="${isDelete}">
									<span class="delete-button" style="cursor: pointer;"
										data-ng-click="deleteRow(objItem.sfsNo)" tooltip="Delete">
										<i class="fa fa-trash-o text-danger-dker tex"></i>
									</span>
								</c:if></td>
						</tr>
					</tbody>
				</table>
				<div class="text-center wrapper-sm" ng-show="showEmptyLabel">No SFS
					rates found.</div>
			</div>

			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>

	<script type="text/ng-template" id="sfsRateFileUpload">
<div class="modal-header">Upload SFS Rates</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <input type="file" class="form-control btn-primary" name="excelfile"
    onchange="angular.element(this).scope().pickSfsRateFile(this)" accept=".xls,.xlsx,.xlsm" />
  </div>
  <div class="col-lg-12" style="margin-top:12px;font-size:12px;line-height:1.6">
   <b>One row per charge head.</b> Repeat the lane details on every row &mdash; rows sharing
   Customer, Sector, POL, POD and both dates become one lane, and each customer becomes one
   SFS number.
   <div style="margin-top:8px;color:#777">
    Columns, in order: Customer, Sector, POL, POD, Valid From, Valid Till, Remarks,
    Charge Head, M20, M40, M45, D20, D40, D45, NIL.
    Row 1 is the header. Sector may be left blank to cover every sector.
   </div>
  </div>
 </div>
</div>
<div class="modal-footer">
 <a href="app/sfsRate/template" download="SFS_Rate_Upload_Template.xlsx"
    style="margin-right:12px">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadSfsRateFile()">Upload</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>

	<script type="text/ng-template" id="sfsRateUploadErrors">
<div class="modal-header">File not uploaded</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12" style="font-size:12.5px;margin-bottom:10px">
   Nothing was saved. Correct the sheet and upload it again.
  </div>
  <div class="col-lg-12" style="max-height:340px;overflow:auto">
   <table class="table table-striped table-bordered">
    <thead><tr><th class="width_5">#</th><th>Problem</th></tr></thead>
    <tbody>
     <tr ng-repeat="err in uploadErrors">
      <td>{{$index + 1}}</td>
      <td>{{err}}</td>
     </tr>
    </tbody>
   </table>
  </div>
 </div>
</div>
<div class="modal-footer">
 <button class="btn btn-danger" ng-click="closeThisDialog()">Close</button>
</div>
 </script>
</div>
