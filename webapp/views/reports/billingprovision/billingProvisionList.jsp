<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="billingProvisionForm">
				<div class="row" style="padding-right: 51px";>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Date <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<div class="input-group input-append date"
											id="billingProvision_tillDate">
											<input type="text" class="form-control input-sm"
												placeholder="dd/mm/yyyy"
												ng-model="billingProvision.tillDate" name="tillDate"
												id="tillDate"> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Company <span
										style="color: red;">*</span></label>
									<div class="col-md-6">
										<selectivity list="companyList"
											property="billingProvision.companyCode"
											ng-model="billingProvision.companyCode" id="companyCode"
											name="companyCode" object="tempDropDownObj"
											friendly-name="Company Code" form-name="billingProvisionForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<!-- <a id="BillingProvisionExcelExport" style="display: none"
								href="filePath/BillingProvisionExcelExport.xls"
								download="BillingProvisionExcelExport.xls"></a> -->
							<a id="BillingProvisionExcelExport" style="display: none"
									href={{billingProvision.filePath}}
									download={{billingProvision.fileName}}></a>
							<security:authorize access="hasRole('${form_code}_${view}')">
								<button class="btn btn-success"
									ng-click="viewBillingProvisionReport()">
									<i class="fa fa-search"></i>View Report
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button"
									ng-click="exportBillingProvisionExcel()">
									<i class="fa fa-export"></i>&nbsp;Export Excel
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${approve}')">
								<button class="btn btn-success" type="button"
									ng-click="approveBillingProvision()">
									<i class="fa fa-export"></i>&nbsp;Approve Provision
								</button>
							</security:authorize>
							<button class="btn btn-info" type="reset" class="btn btn-success"
								ng-click="formreset()">
								<i class="fa fa-undo"> </i>Reset
							</button>
						</div>
					</div>
				</div>
				<div ng-if="billingProvisionDetails">
					<label>OWN VOYAGE LIST</label>
				</div>
				<div class="panel panel-default panel-default-list"
					ng-if="billingProvisionDetails" st-table="displayedCollection"
					st-safe-src="searchList">
					<div class="panel-body padding-0">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="sorting width_12" st-sort="vesselName">VESSEL
											NAME</th>
										<th class="sorting width_12" st-sort="voyageCode">VOYAGE
											CODE</th>
										<th class="sorting width_12" st-sort="sectorCode">SECTOR
											CODE</th>
										<th class="sorting width_12" st-sort="blNo">BL NO</th>
										<th class="sorting width_12" st-sort="portCode">POL</th>
										<th class="sorting width_12" st-sort="podCode">POD</th>
										<th class="sorting width_12" st-sort="customerName">CUSTOMER</th>
										<th class="sorting width_12" st-sort="totalTues">TOTAL
											TEUS</th>
										<th class="sorting width_12" st-sort="provisionAmount">PROVISION
											AMOUNT</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objtds in displayedCollection">
										<td>{{objtds.vesselName}}</td>
										<td>{{objtds.voyageCode}}</td>
										<td>{{objtds.sectorCode}}</td>
										<td>{{objtds.blNo}}</td>
										<td>{{objtds.portCode}}</td>
										<td>{{objtds.podCode}}</td>
										<td>{{objtds.customerName}}</td>
										<td>{{objtds.totalTues}}</td>
										<td>{{objtds.provisionAmount}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6" class="text-right">No Records Found</td>
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
				<br>
				<div ng-if="billingProvisionDetailsNew">
					<label>THIRD PARTY VOYAGE LIST</label>
				</div>
				<div class="panel panel-default panel-default-list"
					ng-if="billingProvisionDetailsNew" st-table="displayedCollection1"
					st-safe-src="searchListNew">
					<div class="panel-body padding-0">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="sorting width_12" st-sort="vesselName">VESSEL
											NAME</th>
										<th class="sorting width_12" st-sort="voyageCode">VOYAGE
											CODE</th>
										<th class="sorting width_12" st-sort="sectorCode">SECTOR
											CODE</th>
										<th class="sorting width_12" st-sort="blNo">BL NO</th>
										<th class="sorting width_12" st-sort="portCode">POL</th>
										<th class="sorting width_12" st-sort="podCode">POD</th>
										<th class="sorting width_12" st-sort="customerName">CUSTOMER</th>
										<th class="sorting width_12" st-sort="totalTues">TOTAL
											TEUS</th>
										<th class="sorting width_12" st-sort="provisionAmount">PROVISION
											AMOUNT</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objtds in displayedCollection1">
										<td>{{objtds.vesselName}}</td>
										<td>{{objtds.voyageCode}}</td>
										<td>{{objtds.sectorCode}}</td>
										<td>{{objtds.blNo}}</td>
										<td>{{objtds.portCode}}</td>
										<td>{{objtds.podCode}}</td>
										<td>{{objtds.customerName}}</td>
										<td>{{objtds.totalTues}}</td>
										<td>{{objtds.provisionAmount}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6" class="text-right">No Records Found</td>
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>