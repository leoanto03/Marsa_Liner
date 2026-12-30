<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="clApprovalForm" method="post" class="form-horizontal"
				novalidate>
				
				
				<div class="panel panel-default panel-default-form ">
					<div class="panel-body">
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-3 col-md-offset-1">Year</label>
									<div class="col-md-7">
										<div class="input-group input-append date" id="fromDateSearch">
											<select class="form-control input-sm"
											data-ng-model="clApproval.year"
											ng-options="y for y in yearsListDrop"></select>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-3 col-md-offset-1">Vessel</label>
									<div class="col-md-7">
										<div class="input-group input-append date" id="fromDateSearch">
											<select class="form-control input-sm"
											data-ng-model="clApproval.vessel"
											ng-options="y.id as y.text for y in clVesselList"></select>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-2 col-lg-2">
							<fieldset>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-3 col-md-offset-1">From
										Date</label>
									<div class="col-md-7">
										<div class="input-group input-append date" id="fromDateSearch">
											<ng-bs3-datepicker
												data-ng-model="clApproval.fromDate"
												date-format="DD/MM/YYYY " name="fromDateFilter"
												id="fromDateSearch" friendly-name="From Date" />
										</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-2 col-lg-2">
							<fieldset>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-3 col-md-offset-1">To Date
									</label>
									<div class="col-md-7">
										<div class="input-group input-append date" id="toDateSearch">
											<ng-bs3-datepicker data-ng-model="clApproval.toDate"
												date-format="DD/MM/YYYY " name="toDateFilter"
												id="toDateSearch" friendly-name="To Date" />
										</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-2 col-lg-2">
							<button class="btn btn-info" type="button" tooltip="Search"
								ng-click="getApprovedList()">
								<i class="fa fa-search"></i>
							</button>
							<button class="btn btn-primary" type="button"
								ng-click="resetData()" tooltip="Reset">
								<i class="fa fa-undo"></i>
							</button>

						</div>
						
						<div style="width: 100%; margin-left: 5%; margin-top: 3%">
						<div style="width: 90%" align="center">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
<!-- 										<th class="width_5">Id</th> -->
										<th class="width_9">Purchase Invoice No</th>
										<th class="width_10 text-center">Vessel Name</th>
										<th class="width_10 text-center">Due Date</th>
										<th class="width_5 text-center">Type</th>
										<th class="width_3 text-center">Instalment</th>
										<th class="width_9 text-center">Invoice No</th>
										<th class="width_9 text-center">Actual Amount</th>
										<th class="text-center width_8">Remarks</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
								
								
									<tr ng-repeat="objItem in rowCollection">
<!-- 									<td class="width_1">{{objItem.id}}</td> -->
										<td class="width_9">{{objItem.purchaseInvNO}}</td>
										<td class="width_10">{{objItem.vesselName}}</td>
										<td class="width_10">{{objItem.lohDate}}</td>
										<td class="">{{objItem.quarter}}</td>
										<td class="">{{objItem.instalment}}</td>
										<td class="">{{objItem.invoiceNo}}</td>
										<td class="">{{objItem.amount}}</td>
										<td class="">{{objItem.remarks}}</td>
										 
									</tr>
								</tbody>
							</table>
						</div>
					</div>
	
	
	</div>
	</div>
	
	
	<div class="form-actions">
					<div class="row">
						<div class="row text-center">
						
							<button class="btn btn-danger" type="button"
								ng-click="backToClApproval()">
								 Cancel
							</button>
						
						</div>
					</div>
				</div>
				
				
				
			</form>
		</div>
	</div>
</div>
