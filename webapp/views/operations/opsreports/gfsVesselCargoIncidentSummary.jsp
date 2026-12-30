<style>
.inactive {
	color: red !important;
}
</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body">
			<div class="form-horizontal" name="gfsvesselCargoForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselList"
										property="gfsvesselCargo.vesselCode" id="vessel_code"
										ng-model="gfsvesselCargo.vesselCode"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList"
										property="gfsvesselCargo.voyageCode" id="voyage_code"
										ng-model="gfsvesselCargo.voyageCode"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label for="from_date" class="control-label col-md-5">From
									Date </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="gfsvesselCargo.validFrom"
										date-format="DD/MM/YYYY" id="from_date" />

								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label for="to_date" class="control-label col-md-5">To
									Date </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="gfsvesselCargo.validTo"
										date-format="DD/MM/YYYY" id="to_date" />
								</div>
							</div>
						</fieldset>
					</div>
				</div>
			</div>

			<div align="center">
				<div class="row panel-body">
					<div class="col-md-12 ">
						<security:authorize access="hasRole('${form_code}_${upload}')">
							<button class="btn btn-danger" type="button"
								style="background-color: darkkhaki;border-color: black;color: black !important;"
								ng-click="fileUpload()">Upload</button>
						</security:authorize>
						<security:authorize access="hasRole('${form_code}_${export}')">
						<button type="button" class="btn btn-success btn-m"
							ng-click="excelexport(gfsvesselCargo)"
							style="background-color: #e831a6;border-color: #000;color: black !important;">
							<i class="fa fa fa-file-excel-o zoom"></i> Export Excel
						</button>
						</security:authorize>
						<button class="btn btn-info" type="button" data-ng-click="reset()" style="background-color: aquamarine;border-color: black;color: black !important;">
							<i class="fa fa-undo"></i> Reset
						</button>

						<a id="tbgfsvesselCargoExcelExport" style="display: none"
							href={{gfsvesselCargo.filePath}}
							download={{gfsvesselCargo.fileName}}></a>
					</div>
				</div>
			</div>
		</div>

		<div class="panel-body float-left padding-0">
			<div class="table-responsive">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_10" st-sort="sector">Service</th>
							<th class="sorting width_10" st-sort="incidentDate">Incident
								Date</th>
							<th class="sorting width_10" st-sort="vesselId">Vessel</th>
							<th class="sorting width_10" st-sort="voyageNo">Voyage</th>
							<th class="sorting width_5" st-sort="POL">POL</th>
							<th class="sorting width_15" st-sort="customer">Customer</th>
							<th class="sorting width_5" st-sort="claimAmount">Claim
								Amount</th>
							<th class="sorting width_10" st-sort="commodity">Commodity</th>
							<th class="sorting width_10" st-sort="remark">Remark</th>
							<th class="sorting width_10" st-sort="remark">Claimee</th>
							<th class="sorting width_10" st-sort="remark">Is Amount recovered</th>
							<th class="sorting width_10" st-sort="remark">Recovered Amount</th>
							<th class="width_10">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr ng-repeat="objPortMasterItem in displayedCollection">
							<td><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.sector}}</td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.incidentDate}}</td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.vesselId}}</td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.voyageNo}}</td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.pol}}</td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.customer}}</td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.claimAmount}}</td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.commodity}}</td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.remark}}</td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.claimee}}</td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.isAmountRec}}</td>
							<td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.amountRec}}</td>

							<td class="width_10 td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa fa-pencil text-success text"
										data-ng-click="editRow(objPortMasterItem, $index)"> </i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span><i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objPortMasterItem, $index)"></i> </span>
								</security:authorize></td>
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
     <input type="file" class="form-control btn-primary" name="excelfile" style="background-color: darkgreen;" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
   <a href="assets/docs/Gfs_Vessel_Cargo_Incident_Summay_Sample.xlsx" class="control-label">Download sample excel file <b style="color: red;font-size: 13px;">New!</b></a>
   <button class="btn btn-info" type="button" ng-click="uploadIncidentSummary()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>