<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="Stackusageform" novalidate
				method="post">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<selectivity list="customerList" ng-model="stackusage.customer"
										property="stackusage.customer" id="customer" object="customer"
										name="customer" friendly-name="Customer"
										form-name="Stackusageform"></selectivity>


								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<selectivity list="portList" ng-model="stackusage.pol"
										property="stackusage.pol" id="pol" name="pol"
										friendly-name="POL" form-name="Stackusageform"></selectivity>


								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Discharge Rotation
									No</label>
								<div class="col-md-7">

									<input type="text" class="form-control input-sm"
										name="rotationNo_id" id="rotationNo_id"
										ng-model="stackusage.rotationNo" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">From Date</label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="stackusage.fromDate"
										name="fromDate" id="fromDate" validation="required"
										friendly-name="From Date" />
									<label class="control-label text-left" id="fromDate"
										name="fromDate" data-ng-model="stackusage.fromDate">{{stackusage.fromDate}}</label>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									<selectivity list="portList" ng-model="stackusage.pod"
										property="stackusage.pod" id="pod" name="pod"
										friendly-name="POD" form-name="Stackusageform"></selectivity>


								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Load Rotation No</label>
								<div class="col-md-7">

									<input type="text" class="form-control input-sm"
										name="loadrotationno_id" id="loadrotationno_id"
										ng-model="stackusage.loadrotationno" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">To Date</label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="stackusage.toDate"
										name="toDate" id="toDate" friendly-name="To Date" />
									<label class="control-label text-left" id="toDate"
										name="toDate" data-ng-model="stackusage.toDate">{{stackusage.toDate}}</label>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">Type</label>
								<div class="col-md-7">
									<selectivity list="typeList" ng-model="stackusage.type"
										property="stackusage.type" id="type" name="type"
										friendly-name="TYPE" form-name="Stackusageform"></selectivity>


								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Payer</label>
								<div class="col-md-7">
									<selectivity list="payerList" ng-model="stackusage.payer"
										property="stackusage.payer" id="payer" name="payer"
										friendly-name="PAYER" form-name="Stackusageform"></selectivity>


								</div>
							</div>

						</fieldset>
					</div>

					<div class="row text-center">
						<div class="row">
							<div class="col-md-12 ">
								<security:authorize access="hasRole('${form_code}_${search}')">
									<button class="btn btn-success" type="submit" tooltip="Search"
										ng-click="search(stackusage)">
										<i class="fa fa-search"></i>
									</button>
								</security:authorize>
								<button class="btn btn-danger" type="reset" tooltip="Reset"
									ng-click="resetData()">
									<i class="fa fa-undo"></i>
								</button>
								<security:authorize access="hasRole('${form_code}_${approve}')">
									<button class="btn btn-primary" type="button"
										ng-click="uploadall()" tooltip="File Upload"
										ng-if="userId == 'M001' || userId == 'E046' || userId == 'E435' || userId == 'E725' || userId == 'E764' || userId == 'E985' || userId == 'E995' || userId=='E900' || userId=='E1036' || userId=='E1068' || userId=='E1070' || userId=='E1163' || userId=='E1251'">
										<i class="fa fa-upload"></i> Upload - Modify
									</button>
									<a id="containerExport" stype="display:none"
										href="filePath/InvalidContainers.xlsx"
										download="InvalidContainers.xlsx"></a>
								</security:authorize>
								<security:authorize access="hasRole('${form_code}_${approve}')">
									<button class="btn btn-info" type="submit" tooltip="Search"
										ng-click="approvesearch(stackusage)">
										<i class="fa fa-check-circle"></i> Search For Approval
									</button>
								</security:authorize>
								<security:authorize
									access="hasRole('${form_code}_${correction_approve}')">
									<button class="btn btn-info" type="submit" tooltip="Search"
										ng-click="approveReversal(stackusage)">
										<i class="fa fa-check-circle"></i> Search For Reversal
										Approval
									</button>
								</security:authorize>

								<security:authorize access="hasRole('${form_code}_${delete}')">
									<button class="btn btn-danger" type="submit" tooltip="Search"
										ng-click="bulkDelete(stackusage)">
										<i class="fa fa-trash-o"></i> Bulk Delete
									</button>
								</security:authorize>

								<button class="btn btn-default" ng-if="userId!='E995'" type="button" tooltip="Reset"
									ng-click="autoapproval()">Refresh Auto Approval</button>
									<a id="alertExport" style="display:none" href="filePath/autoapprovalcheck.xlsx" download="autoapprovalcheck.xlsx"></a>
								<!--TGX start -->	
								<button class="btn btn-default" ng-if="userId!='E995'" type="button" tooltip="Reset"
									ng-click="tgxdiscr()">Refresh TGX Discrepancy Report</button>
									<a id="alertExportt" style="display:none" href="filePath/tgxdiscrepancycheck.xlsx" download="tgxdiscrepancycheck.xlsx"></a>
								<!-- TGX end -->
								<!--TASS start -->	
								<button class="btn btn-default" ng-if="userId!='E995'" type="button" tooltip="Reset"
									ng-click="tassdiscr()">Refresh TASS Discrepancy Report</button>
									<a id="alertExportt1" style="display:none" href="filePath/tassdiscrepancycheck.xlsx" download="tassdiscrepancycheck.xlsx"></a>
								<!-- TASS end -->
							</div>
						</div>
					</div>
				</div>

				<br> <br>
				<div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="rowCollection"
					ng-if="approval=='N' && approvalReversal=='N'">
					<%@include file="/views/layout/panel-header.jsp"%>
					<div class="panel-body">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_1"></th>
										<th class="width_12" st-sort="port">Find Cont</th>
										<th class="width_12" st-sort="stackUsageId">StackUsageId</th>
										<th class="width_12" st-sort="stackusgtype">Stack Usage Type</th>
										<th class="width_12" st-sort="dischargeDt">Discharge&nbsp;Dt.</th>
										<th class="width_12" st-sort="rotationNo">Rotation&nbsp;No</th>
										<th class="width_12" st-sort="rotationNo">Load
											Rotation&nbsp;No</th>
										<th class="width_12" st-sort="customer">Customer</th>
										<th class="width_12" st-sort="payerName">Payer</th>
										<th class="width_12" st-sort="sailingdt">Sailing Dt</th>
										<th class="width_12" st-sort="pol">POL</th>
										<th class="width_12" st-sort="pod">POD</th>
										<th class="width_12" st-sort="exvoyage">EX-VESSEL</th>
										<!-- 										<th class="width_12" st-sort="vesselname">LOAD-VESSEL</th> -->

										<th class="width_12" st-sort="vesselname">Shipment Terms</th>
										<th class="width_12" st-sort="vesselname">Stack Usage
											Flag</th>
										<th class="width_12" st-sort="d20">D20</th>
										<th class="width_12" st-sort="d40">D40</th>
										<th class="width_12" st-sort="d45">D45</th>
										<th class="width_12" st-sort="m20">M20</th>
										<th class="width_12" st-sort="m40">M40</th>
										<th class="width_12" st-sort="m45">M45</th>
										<th class="width_12" st-sort="r20">R20</th>
										<th class="width_12" st-sort="r40">R40</th>
										<th class="width_12" st-sort="ri20">RI20</th>
										<th class="width_12" st-sort="ri40">RI40</th>
										<th class="width_12" st-sort="oog20">OOG20</th>
										<th class="width_12" st-sort="oog40">OOG40</th>
										<th class="width_12" st-sort="imco20">IMCO20</th>
										<th class="width_12" st-sort="imco40">IMCO40</th>
										<th class="width_12" st-sort="imco5120">IMCO5.1_20</th>
										<th class="width_12" st-sort="imco5140">IMCO5.1_40</th>
										<th class="width_12" st-sort="invoiceno">Stack Approved By</th>
										<th class="width_12" st-sort="invoiceno">Stack Approved Dt</th>
										<th class="width_12" st-sort="invoiceno">INVOICE NO</th>
										<th class="width_12">Actions</th>

									</tr>
								</thead>
								<tbody ng-repeat="data in displayedCollection ">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
										<td class="width_1"><label class="i-checks m-b-none"
											ng-if="data.stackInvoice =='N'"> <input
												type="checkbox" ng-model="data.select"
												id="section{{trIndex}}"> <i></i>
										</label></td>
										<td class="width_12"><button
												ng-click="findContainer(data.stackUsageId,data.invoiceno)"
												class="btn btn-sm  btn-primary" type="button"
												data-toggle="tooltip" title="Find Containers"
												ng-disabled="disabled">
												<i class="fa fa-list-alt"></i>
											</button></td>

										<td class="width_12"><span
											tooltip="{{data.stackUsageId}}" class="tool-tip-span">
												{{data.stackUsageId}}</span></td>
										<td class="width_12"><span
											tooltip="{{data.stackusg_type}}" class="tool-tip-span">
												{{data.stackusg_type}}</span></td>

										<td class="width_12"><span tooltip="{{data.customer}}"
											class="tool-tip-span"> {{data.dischargeDt}}</span></td>
										<td class="width_12"><span tooltip="{{data.rotationNo}}"
											class="tool-tip-span"> {{data.rotationNo}}</span></td>
										<td class="width_12"><span
											tooltip="{{data.loadrotationno}}" class="tool-tip-span">
												{{data.loadrotationno}}</span></td>
										<td class="width_12"><span tooltip="{{data.customer}}"
											class="tool-tip-span"> {{data.customer}}</span></td>
										<td class="width_12"><span tooltip="{{data.payerName}}"
											class="tool-tip-span"> {{data.payerName}}</span></td>
										<td class="width_12"><span tooltip="{{data.sailingdt}}"
											class="tool-tip-span"> {{data.sailingdt}}</span></td>
										<td class="width_12"><span tooltip="{{data.pol}}"
											class="tool-tip-span"> {{data.pol}}</span></td>

										<td class="width_12"><span tooltip="{{data.pod}}"
											class="tool-tip-span"> {{data.pod}}</span></td>

										<td class="width_12"><span tooltip="{{data.exvoyage}}"
											class="tool-tip-span"> {{data.exvoyage}}</span></td>
<!-- 										<td class="width_12"><span tooltip="{{data.vesselname}}" -->
<!-- 											class="tool-tip-span"> {{data.vesselname}}</span></td> -->
										<td class="width_12"><span tooltip="{{data.shipmentterms}}"
											class="tool-tip-span"> {{data.shipmentterms}}</span></td>

										<td class="width_12"><span tooltip="{{data.stackflag}}"
											class="tool-tip-span"> {{data.stackflag}}</span></td>

										<td class="width_12"><span tooltip="{{data.d20}}"
											class="tool-tip-span"> {{data.d20}}</span></td>
										<td class="width_12"><span tooltip="{{data.d40}}"
											class="tool-tip-span"> {{data.d40}}</span></td>
										<td class="width_12"><span tooltip="{{data.d45}}"
											class="tool-tip-span"> {{data.d45}}</span></td>

										<td class="width_12"><span tooltip="{{data.m20}}"
											class="tool-tip-span"> {{data.m20}}</span></td>
										<td class="width_12"><span tooltip="{{data.m40}}"
											class="tool-tip-span"> {{data.m40}}</span></td>
										<td class="width_12"><span tooltip="{{data.m45}}"
											class="tool-tip-span"> {{data.m45}}</span></td>

										<td class="width_12"><span tooltip="{{data.r20}}"
											class="tool-tip-span"> {{data.r20}}</span></td>
										<td class="width_12"><span tooltip="{{data.r40}}"
											class="tool-tip-span"> {{data.r40}}</span></td>

										<td class="width_12"><span tooltip="{{data.ri20}}"
											class="tool-tip-span"> {{data.ri20}}</span></td>
										<td class="width_12"><span tooltip="{{data.ri40}}"
											class="tool-tip-span"> {{data.ri40}}</span></td>
										<td class="width_12"><span tooltip="{{data.oog20}}"
											class="tool-tip-span"> {{data.oog20}}</span></td>
										<td class="width_12"><span tooltip="{{data.oog40}}"
											class="tool-tip-span"> {{data.oog40}}</span></td>

										<td class="width_12"><span tooltip="{{data.imco20}}"
											class="tool-tip-span"> {{data.imco20}}</span></td>
										<td class="width_12"><span tooltip="{{data.imco40}}"
											class="tool-tip-span"> {{data.imco40}}</span></td>
										
										<td class="width_12"><span tooltip="{{data.imco5120}}"
											class="tool-tip-span"> {{data.imco5120}}</span></td>
										<td class="width_12"><span tooltip="{{data.imco5140}}"
											class="tool-tip-span"> {{data.imco5140}}</span></td>
											
											<td class="width_12"><span tooltip="{{data.approvedBy}}"													
											class="tool-tip-span"> {{data.approvedBy}}</span></td>
											
										<td class="width_12"><span tooltip="{{data.approvedDt}}"													
											class="tool-tip-span"> {{data.approvedDt}}</span></td>
											
										 <td>
                                               <a ng-click="printCNDiv(data.invoiceno)"> 
                                          <span style="color: #0965ed;" tooltip="{{data.invoiceno}}" class="tool-tip-span font-blue" 
                                             ng-bind="data.invoiceno">{{data.invoiceno}}</span>
                                          </td>

										<td class="td-actions text-center"
											ng-if="data.stackInvoice =='N'"><span
											ng-if="data.shipmentterms == 'STACKUSAGE' || data.shipmentterms == 'FICY' ">
												<i class="fa  fa-pencil text-success text"
												data-ng-click="editStockList(data.stackUsageId)"></i>
										</span> <!-- 	<td class="width_12"><button
												ng-click="findContainer(data.stackUsageId,data.invoiceno)"
												class="btn btn-sm  btn-primary" type="button"
												data-toggle="tooltip" title="Find Containers"
												ng-disabled="disabled">
												<i class="fa fa-list-alt"></i>
											</button></td> --> <span> <i
												class="fa fa-trash-o text-danger-dker text"
												ng-click="findContainer1(data.stackUsageId,data.invoiceno)"></i>
										</span> <!--  <span> <i class="fa fa-trash-o text-danger-dker text"
												data-ng-click="deleteRow(data.stackUsageId)"></i>
										</span> --></td>
										<td class="td-actions text-center"
											ng-if="data.stackInvoice =='Y'"><b style="color: green">
												Invoice generated</b> <span
											ng-if="data.shipmentterms == 'STACKUSAGE' "> <i
												class="fa  fa-pencil text-success text"
												data-ng-click="editCurrvoyage(data.stackUsageId)"></i>
										</span> <security:authorize
												access="hasRole('${form_code}_${advice}')">
												<span data-toggle="tooltip" title="REQUEST FOR REVERSAL"
													class="text-right" style="margin-left: 10px;"
													ng-if="data.requestforApproval=='N'"> <i
													class="fa  fa-envelope text-error text"
													data-ng-click="requestForReversal(data.stackUsageId)"></i>
												</span>
											</security:authorize> <security:authorize
												access="hasRole('${form_code}_${advice}')">
												<span data-toggle="tooltip" title="CA Request"
													class="text-right" style="margin-left: 10px;"
													ng-if="data.stackInvoice =='Y' && (data.caFlag =='N' || data.caFlag =='R' )">
													<i class="fa  fa-random text-error text"
													data-ng-click="requestForCA(data.stackUsageId)"></i>
												</span>
											</security:authorize> <security:authorize
												access="hasRole('${form_code}_${correction_approve}')">
												<span data-toggle="tooltip" title="CA Approve"
													class="text-right" style="margin-left: 10px;"
													ng-if="data.stackInvoice =='Y' && data.caFlag =='P'">
													<i class="fa  fa-pencil-square text-error text"
													data-ng-click="approveCA(data.stackUsageId)"></i>
												</span>
											</security:authorize></td>


									</tr>
								</tbody>


							</table>


						</div>
						<table>
						</table>
						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>

					</div>
				</div>
				<div class="panel panel-default panel-default-list"
					ng-if="approval=='Y' || approvalReversal=='Y'">

					<div class="panel-body">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<td class="width_1">Select</td>
										<th class="width_12">Find Cont</th>
										<th class="width_12">StackUsageId</th>
										<th class="width_12">Discharge&nbsp;Dt.</th>
										<th class="width_12">Rotation&nbsp;No</th>
										<th class="width_12">Load Rotation&nbsp;No</th>
										<th class="width_12">Customer</th>
										<th class="width_12">Payer</th>
										<th class="width_12">POL</th>
										<th class="width_12">POD</th>
										<th class="width_12">EX-VESSEL</th>
<!-- 										<th class="width_12">LOAD-VESSEL</th> -->
										<th class="width_12">Shipment Term</th>
										<th class="width_12">Stack Usage Flag</th>
										<th class="width_12">D20</th>
										<th class="width_12">D40</th>
										<th class="width_12">D45</th>
										<th class="width_12">M20</th>
										<th class="width_12">M40</th>
										<th class="width_12">M45</th>
										<th class="width_12">R20</th>
										<th class="width_12">R40</th>
										<th class="width_12">RI20</th>
										<th class="width_12">RI40</th>
										<th class="width_12">OOG20</th>
										<th class="width_12">OOG40</th>
										<th class="width_12">IMCO20</th>
										<th class="width_12">IMCO40</th>


									</tr>
								</thead>
								<tbody ng-repeat="data in rowCollection">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
										<td class="width_1"><label class="i-checks m-b-none">
												<input type="checkbox" ng-model="data.select"
												id="section{{trIndex}}"> <i></i>
										</label></td>
										<td class="width_12"><button
												ng-click="findContainer(data.stackUsageId,data.invoiceno)"
												class="btn btn-sm  btn-primary" type="button"
												data-toggle="tooltip" title="Find Containers"
												ng-disabled="disabled">
												<i class="fa fa-list-alt"></i>
											</button></td>

										<td class="width_12"><span
											tooltip="{{data.stackUsageId}}" class="tool-tip-span">
												{{data.stackUsageId}}</span></td>

										<td class="width_12"><span tooltip="{{data.customer}}"
											class="tool-tip-span"> {{data.dischargeDt}}</span></td>
										<td class="width_12"><span tooltip="{{data.rotationNo}}"
											class="tool-tip-span"> {{data.rotationNo}}</span></td>
										<td class="width_12"><span
											tooltip="{{data.loadrotationno}}" class="tool-tip-span">
												{{data.loadrotationno}}</span></td>
										<td class="width_12"><span tooltip="{{data.customer}}"
											class="tool-tip-span"> {{data.customer}}</span></td>
										<td class="width_12"><span tooltip="{{data.payerName}}"
											class="tool-tip-span"> {{data.payerName}}</span></td>
										<td class="width_12"><span tooltip="{{data.pol}}"
											class="tool-tip-span"> {{data.pol}}</span></td>

										<td class="width_12"><span tooltip="{{data.pod}}"
											class="tool-tip-span"> {{data.pod}}</span></td>

										<td class="width_12"><span tooltip="{{data.exvoyage}}"
											class="tool-tip-span"> {{data.exvoyage}}</span></td>
<!-- 										<td class="width_12"><span tooltip="{{data.vesselname}}" -->
<!-- 											class="tool-tip-span"> {{data.vesselname}}</span></td> -->
										<td class="width_12"><span tooltip="{{data.shipmentterms}}"
											class="tool-tip-span"> {{data.shipmentterms}}</span></td>

										<td class="width_12"><span tooltip="{{data.stackflag}}"
											class="tool-tip-span"> {{data.stackflag}}</span></td>

										<td class="width_12"><span tooltip="{{data.d20}}"
											class="tool-tip-span"> {{data.d20}}</span></td>
										<td class="width_12"><span tooltip="{{data.d40}}"
											class="tool-tip-span"> {{data.d40}}</span></td>
										<td class="width_12"><span tooltip="{{data.d45}}"
											class="tool-tip-span"> {{data.d45}}</span></td>

										<td class="width_12"><span tooltip="{{data.m20}}"
											class="tool-tip-span"> {{data.m20}}</span></td>
										<td class="width_12"><span tooltip="{{data.m40}}"
											class="tool-tip-span"> {{data.m40}}</span></td>
										<td class="width_12"><span tooltip="{{data.m45}}"
											class="tool-tip-span"> {{data.m45}}</span></td>

										<td class="width_12"><span tooltip="{{data.r20}}"
											class="tool-tip-span"> {{data.r20}}</span></td>
										<td class="width_12"><span tooltip="{{data.r40}}"
											class="tool-tip-span"> {{data.r40}}</span></td>

										<td class="width_12"><span tooltip="{{data.ri20}}"
											class="tool-tip-span"> {{data.ri20}}</span></td>
										<td class="width_12"><span tooltip="{{data.ri40}}"
											class="tool-tip-span"> {{data.ri40}}</span></td>
										<td class="width_12"><span tooltip="{{data.oog20}}"
											class="tool-tip-span"> {{data.oog20}}</span></td>
										<td class="width_12"><span tooltip="{{data.oog40}}"
											class="tool-tip-span"> {{data.oog40}}</span></td>

										<td class="width_12"><span tooltip="{{data.imco20}}"
											class="tool-tip-span"> {{data.imco20}}</span></td>
										<td class="width_12"><span tooltip="{{data.imco40}}"
											class="tool-tip-span"> {{data.imco40}}</span></td>
											
										<td class="width_12"><span tooltip="{{data.imco5120}}"
											class="tool-tip-span"> {{data.imco5120}}</span></td>
										<td class="width_12"><span tooltip="{{data.imco5140}}"
											class="tool-tip-span"> {{data.imco5140}}</span></td>




									</tr>
								</tbody>
								<tr ng-if="approval=='Y'">

									<td class="width_1"></td>
									<td class="width_12"></td>

									<td class="width_12"></td>

									<td class="width_12"></td>
									<td class="width_12"></td>
									<td class="width_12"></td>
									<td class="width_12"></td>
									<td class="width_12"></td>

									<td class="width_12"></td>

									<td class="width_12"></td>
									<td class="width_12"></td>

									<td class="width_12"></td>
									<td class="width_12">{{rowCollection|sumByKey:'d20'}}</td>
									<td class="width_12">{{rowCollection|sumByKey:'d40'}}</td>
									<td class="width_12">{{rowCollection|sumByKey:'d45'}}</td>

									<td class="width_12">{{rowCollection|sumByKey:'m20'}}</td>
									<td class="width_12">{{rowCollection|sumByKey:'m40'}}</td>
									<td class="width_12">{{rowCollection|sumByKey:'m45'}}</td>

									<td class="width_12">{{rowdata|sumByKey:'r20'}}</td>
									<td class="width_12">{{rowCollection|sumByKey:'r40'}}</td>

									<td class="width_12">{{rowCollection|sumByKey:'ri20'}}</td>
									<td class="width_12">{{rowCollection|sumByKey:'ri40'}}</td>
									<td class="width_12">{{rowCollection|sumByKey:'oog20'}}</td>
									<td class="width_12">{{rowCollection|sumByKey:'oog40'}}</td>

									<td class="width_12">{{rowCollection|sumByKey:'imco20'}}</td>
									<td class="width_12">{{rowCollection|sumByKey:'imco40'}}</td>
									
									<td class="width_12">{{rowCollection|sumByKey:'imco5120'}}</td>
									<td class="width_12">{{rowCollection|sumByKey:'imco5140'}}</td>



								</tr>

							</table>


						</div>
						<table>
						</table>

						<div class="row text-center">
							<div class="row">
								<div class="col-md-12 ">
									<button class="btn btn-info text-center" type="submit"
										ng-click="approved()"
										ng-show="approval=='Y' && approvalReversal=='N'">
										<i class="fa fa-check-circle"></i> Approve
									</button>
									<button class="btn btn-info text-center" type="submit"
										ng-click="approvedfullRevesal()"
										ng-show="approvalReversal=='Y' && approval=='N'">
										<i class="fa fa-check-circle"></i> Reversal Approval
									</button>
								</div>
							</div>
						</div>
					</div>

				</div>
			</form>
		</div>
	</div>
</div>
<script type="text/ng-template" id="findcontainerstackusage">

<div class="modal-header"> Container Details <b style="color:red">* When you change load vessel and load rotation, changes will get reflected for the selected container(s) in T/S summary only</b> </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
<tr>
<th><label
														class="i-checks m-b-none"> <input type="checkbox"
															ng-model="master.selectMaster" ng-click="selectAll()">
															<i style="
    margin-top: -22px !important;
"></i>
													</label></th>

<th>Container No</th>
<th>Check Digit</th>
<th>Dis Voyage</th>
<th>Dis Rotation</th>
<th>Load Voyage</th>
<th>Load Rotation</th>
<th>Origin Port</th>
<th>Load Port</th>
<th>Destination Port</th>
<th>Designation</th>
<th>OOG</th>
<th>IMCO</th>
<th>UNNO</th>
<th>Remarks</th>
</tr>		     	


		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="container in lcontainerDetail" ng-init="$rowIndex = $index" ng-if="lcontainerDetail.length > 0">
		      <tr>
<td class="width_1"><label class="i-checks m-b-none">
												<input type="checkbox" ng-model="container.select"
												id="section{{trIndex}}" ng-click="checkselectAll()"> <i></i>
										</label></td>
		    <td>{{container.containerNo}}</td>
<td>{{container.checkdigit}}</td>
<td>{{container.voyage}}</td>
<td>{{container.rotationNo}}</td>
<td>{{container.currvoyage}}</td>
<td>{{container.loadrotationno}}</td>
<td>{{container.originport}}</td>
<td>{{container.loadport}}</td>
<td>{{container.disport}}</td>
<td>{{container.designation}}</td>
<td>{{container.oog}}</td>
<td>{{container.imco}}</td>
<td>{{container.unno}}</td>
<td>{{container.apprreason}}</td>
		      </tr>
		    
	     	</tbody>
		    <tbody ng-repeat="bookingSummary in lBookingSummary" ng-if="lcontainerDetail.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>
		    </tbody>
		   
	   </table>
   </div> 
<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Load Voyage</label>
								<div class="col-md-7">
								 	<input type="text" class="form-control input-sm"
										name="currvoyage_id" id="currvoyage_id"
										ng-model="currvoyage" />


								</div>
							</div>

							 
						</fieldset>
					</div>
<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Load Rotation</label>
								<div class="col-md-7">
										<input type="text" class="form-control input-sm"
										name="currrotation_id" id="currrotation_id"
										ng-model="currrotation" />

								</div>
							</div>

							 
						</fieldset>
					</div>
</div>

  </div>
 </div> 
</div>
<div class="modal-footer">
<button class="btn btn-danger"  type="button" id="exportXl" ng-click="deleteContainer(container)" >
     Delete
     </button>
   <button class="btn btn-success"  type="button" id="exportXl" ng-click="download(container)" >
     Excel Export
     </button>

 <button class="btn btn-primary" type="button" ng-click="upload(container)" tooltip="File Upload">
         <i class="fa fa-upload"></i> Upload File
        </button>
  <button class="btn btn-info" type="button" ng-click="updatecontainer(currrotation,currvoyage)">Update</button>
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>

 </script>



<script type="text/ng-template" id="findcontainerdeletestackusage">

<div class="modal-header"> <b style="color:red">*The following container will be deleted.If necessary please upload in  TDL .</b> </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
<tr>


<th>Container No</th>
<th>Stack Usage Id</th>
<th>Check Digit</th>
<th>Dis Voyage</th>
<th>Dis Rotation</th>
<th>Load Voyage</th>
<th>Load Rotation</th>
<th>Origin Port</th>
<th>Load Port</th>
<th>Destination Port</th>
<th>Designation</th>


</tr>		     	


		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="container in lcontainerDetail" ng-init="$rowIndex = $index" ng-if="lcontainerDetail.length > 0">
		      <tr>

		    <td>{{container.containerNo}}</td>
		    <td>{{container.stackUsageId}}</td>

<td>{{container.checkdigit}}</td>
<td>{{container.voyage}}</td>
<td>{{container.rotationNo}}</td>
<td>{{container.currvoyage}}</td>
<td>{{container.loadrotationno}}</td>
<td>{{container.originport}}</td>
<td>{{container.loadport}}</td>
<td>{{container.disport}}</td>
<td>{{container.designation}}</td>

		      </tr>
		    
	     	</tbody>
		    <tbody ng-repeat="bookingSummary in lBookingSummary" ng-if="lcontainerDetail.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>
		    </tbody>
		   
	   </table>
   </div> 
<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						
					</div>
<div class="col-sm-12 col-md-4 col-lg-4">
						
					</div>
</div>
<div><b style="color:red">*Click ok to delete.</b>
</div>
  </div>
 </div> 
</div>
<div class="modal-footer" >
  


 <button class="btn btn-info" type="button" data-ng-click="deleteRow(container.stackUsageId)">Ok</button>
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>

 </script>


<script type="text/ng-template" id="findapprcontainerstackusage">

<div class="modal-header"> Container Details <b style="color:red">* When you change load vessel and load rotation, changes will get reflected for the selected container(s) in T/S summary only</b> </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
<tr><th colspan=13 class="text-center">TBL FILE DATA<th>
<th colspan=4 class="text-center">CONTAINER MOVES<th></tr>
<tr>
<th><label
							class="i-checks m-b-none"> <input type="checkbox"
							ng-model="master.selectMaster" ng-click="selectAll()">
							<i style="
    margin-top: -22px !important;
"></i>
													</label></th>

<th>Container No</th>
<th>Check Digit</th>
<th>Dis Voyage</th>
<th>Dis Rotation</th>
<th>Load Voyage</th>
<th>Load Rotation</th>
<th>Origin Port</th>
<th>Load Port</th>
<th>Destination Port</th>
<th>Designation</th>
<th>OOG</th>
<th>IMCO</th>
<th>UNNO</th>
<th>Container No</th>
<th>Rotation</th>
<th>Activity Type</th>
<th>Reason</th>
</tr>		     	


		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="container in lcontainerDetail" ng-init="$rowIndex = $index" ng-if="lcontainerDetail.length > 0">
		      <tr ng-if ="container.movereason!=''" style="background-color:gray">
<td class="width_1"><label class="i-checks m-b-none">
												<input type="checkbox" ng-model="container.select"
												id="section{{trIndex}}" ng-click="checkselectAll()"> <i></i>
										</label></td>
		    <td>{{container.containerNo}}</td>
<td>{{container.checkdigit}}</td>
<td>{{container.voyage}}</td>
<td>{{container.rotationNo}}</td>
<td>{{container.currvoyage}}</td>
<td>{{container.loadrotationno}}</td>
<td>{{container.originport}}</td>
<td>{{container.loadport}}</td>
<td>{{container.disport}}</td>
<td>{{container.designation}}</td>
<td>{{container.oog}}</td>
<td>{{container.imco}}</td>
<td>{{container.unno}}</td>
<td>{{container.movecontainerNo}}</td>
<td>{{container.moverotation}}</td>
<td>{{container.moveactivityType}}</td>
<td>{{container.movereason}}</td>
		      </tr>

    <tr ng-if ="container.movereason==''" >
<td class="width_1"><label class="i-checks m-b-none">
												<input type="checkbox" ng-model="container.select"
												id="section{{trIndex}}" ng-click="checkselectAll()"> <i></i>
										</label></td>
		    <td>{{container.containerNo}}</td>
<td>{{container.checkdigit}}</td>
<td>{{container.voyage}}</td>
<td>{{container.rotationNo}}</td>
<td>{{container.currvoyage}}</td>
<td>{{container.loadrotationno}}</td>
<td>{{container.originport}}</td>
<td>{{container.loadport}}</td>
<td>{{container.disport}}</td>
<td>{{container.designation}}</td>
<td>{{container.oog}}</td>
<td>{{container.imco}}</td>
<td>{{container.unno}}</td>
<td>{{container.movecontainerNo}}</td>
<td>{{container.moverotation}}</td>
<td>{{container.moveactivityType}}</td>
<td>{{container.movereason}}</td>
		      </tr>
		    
		    
	     	</tbody>
		    <tbody ng-repeat="bookingSummary in lBookingSummary" ng-if="lcontainerDetail.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>
		    </tbody>
		   
	   </table>
   </div> 
<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Load Voyage</label>
								<div class="col-md-7">
								 	<input type="text" class="form-control input-sm"
										name="currvoyage_id" id="currvoyage_id"
										ng-model="currvoyage" />


								</div>
							</div>

							 
						</fieldset>
					</div>
<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Load Rotation</label>
								<div class="col-md-7">
										<input type="text" class="form-control input-sm"
										name="currrotation_id" id="currrotation_id"
										ng-model="currrotation" />

								</div>
							</div>

							 
						</fieldset>
					</div>
</div>

  </div>
 </div> 
</div>
<div class="modal-footer">
   <button class="btn btn-success"  type="button" id="exportXl" ng-click="download(container)" >
     Excel Export
     </button>

 <button class="btn btn-primary" type="button" ng-click="upload(container)" tooltip="File Upload">
         <i class="fa fa-upload"></i> Upload File
        </button>
  <button class="btn btn-info" type="button" ng-click="updatecontainer(currrotation,currvoyage)">Update</button>
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>

 </script>



<script type="text/ng-template" id="changestackusageDetails">

<div class="modal-header"> UPDATE CURRENT DETAILS IN T/S DISCHARGE LOAD</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
<tr>
<th>Curr Voyage</th>
<th>Curr Rotation</th>
 <th class="width_40">Sailing Date</th>
</tr>		     	


		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="container in lcontainerDetail" ng-init="$rowIndex = $index" ng-if="lcontainerDetail.length > 0">
		      <tr>
		    <td><input type="text" ng-model="container.currvoyage" class="form-control input-sm text-text"></td>
<td><input type="text" ng-model="container.currrotation" class="form-control input-sm text-right"></td>
   <td> <div class="input-group input-append date" id="datetimepicker1">
          <input type="text" class="form-control input-sm" name="dataOfIssue" id="dataOfIssue" ng-model="container.sailingdt" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div></td>
		      </tr>
		    
	     	</tbody>
		  
		   
	   </table>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">
<button class="btn btn-success" type="button" ng-click="save()">Save</button>
 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>

<script type="text/ng-template" id="containerfileupload">

<div class="modal-header" > File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <a  ng-click="download()">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadcontainer()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>

 </script>
<script type="text/ng-template" id="containerfileuploadall">

<div class="modal-header" > File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFileall(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <a  ng-click="downloadall()">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadcontainerall()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialogall()">Cancel</button>
</div>

 </script>
<script type="text/ng-template" id="requestforreversalpopoup">
  <div class="modal-header">CONFIRMATION</div> 
                  <div class="row"> 
                  <div class="col-lg-12"> 
                  <div class="col-lg-12"> 
                 
                  <b>  Enter Reason </b>  <input type="text" class="form-control input-sm"  id="dataOfIssue" ng-model="reason"  /> <br> Do you want to reverse the Stack Invoice? <br> 
                    </div> 
                   </div> 
                  </div> 
                  <div class="modal-footer">

                  <button class="btn btn-info" type="button"  ng-click="checkreasonconfirm(reason)">YES</button>
                  <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>
                  </div>
 </script>



<script type="text/ng-template" id="findcontainerdeletestackusage">

<div class="modal-header"> <b style="color:red">*The following container will be deleted.If necessary please upload in  TDL .</b> </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
<tr>


<th>Container No</th>
<th>Stack Usage Id</th>
<th>Check Digit</th>
<th>Dis Voyage</th>
<th>Dis Rotation</th>
<th>Load Voyage</th>
<th>Load Rotation</th>
<th>Origin Port</th>
<th>Load Port</th>
<th>Destination Port</th>
<th>Designation</th>


</tr>		     	


		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="container in tmpList" ng-init="$rowIndex = $index" ng-if="tmpList.length > 0">
		      <tr>

		    <td>{{container.containerNo}}</td>
		    <td>{{container.stackUsageId}}</td>

<td>{{container.checkdigit}}</td>
<td>{{container.voyage}}</td>
<td>{{container.rotationNo}}</td>
<td>{{container.currvoyage}}</td>
<td>{{container.loadrotationno}}</td>
<td>{{container.originport}}</td>
<td>{{container.loadport}}</td>
<td>{{container.disport}}</td>
<td>{{container.designation}}</td>

		      </tr>
		    
	     	</tbody>

		    <tbody ng-repeat="bookingSummary in lBookingSummary" ng-if="lcontainerDetail.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>
		    </tbody>
		   
	   </table>


<br>

<div class="form-group">
								<label class="col-md-3 control-label">Transhipment Remarks</label>
								<div class="col-md-3">
									<selectivity list="reflist" ng-model="stackUsagePopupnew.remarkspop"
										property="stackUsagePopupnew.remarkspop" id="remarkspop" object="remarkspop"
										name="remarkspop" friendly-name="remarkspop"
										></selectivity>


								</div>
		</div>
<br>
<br>
<br>
<br>
<br>
<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						
					</div>
<div class="col-sm-12 col-md-4 col-lg-4">
						
					</div>
</div>
<div class="modal-header"> <b style="color:red">*Click OK to Delete .</b> </div>
</div>
  </div>
 </div> 
</div>
<div class="modal-footer" >
  


 <button class="btn btn-info" type="button" data-ng-click="deleteRowpop(stackUsageId,containerNo,rotationNo,stackUsagePopupnew.remarkspop)">Ok</button>
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>

 </script>
 
 <script type="text/ng-template" id="findcontainerdeletestackusage">

<div class="modal-header"> <b style="color:red">*The following container will be deleted.If necessary please upload in  TDL .</b> </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
<tr>


<th>Container No</th>
<th>Stack Usage Id</th>
<th>Check Digit</th>
<th>Dis Voyage</th>
<th>Dis Rotation</th>
<th>Load Voyage</th>
<th>Load Rotation</th>
<th>Origin Port</th>
<th>Load Port</th>
<th>Destination Port</th>
<th>Designation</th>


</tr>		     	


		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="container in tmpList" ng-init="$rowIndex = $index" ng-if="tmpList.length > 0">
		      <tr>

		    <td>{{container.containerNo}}</td>
		    <td>{{container.stackUsageId}}</td>

<td>{{container.checkdigit}}</td>
<td>{{container.voyage}}</td>
<td>{{container.rotationNo}}</td>
<td>{{container.currvoyage}}</td>
<td>{{container.loadrotationno}}</td>
<td>{{container.originport}}</td>
<td>{{container.loadport}}</td>
<td>{{container.disport}}</td>
<td>{{container.designation}}</td>

		      </tr>
		    
	     	</tbody>

		    <tbody ng-repeat="bookingSummary in lBookingSummary" ng-if="lcontainerDetail.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>
		    </tbody>
		   
	   </table>


<br>

<div class="form-group">
								<label class="col-md-3 control-label">Transhipment Remarks</label>
								<div class="col-md-3">
									<selectivity list="reflist" ng-model="stackUsagePopupnew.remarkspop"
										property="stackUsagePopupnew.remarkspop" id="remarkspop" object="remarkspop"
										name="remarkspop" friendly-name="remarkspop"
										></selectivity>


								</div>
		</div>
<br>
<br>
<br>
<br>
<br>
<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						
					</div>
<div class="col-sm-12 col-md-4 col-lg-4">
						
					</div>
</div>
<div class="modal-header"> <b style="color:red">*Click OK to Delete .</b> </div>
</div>
  </div>
 </div> 
</div>
<div class="modal-footer" >
  


 <button class="btn btn-info" type="button" data-ng-click="deleteRowpop(stackUsageId,containerNo,rotationNo,stackUsagePopupnew.remarkspop)">Ok</button>
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>

 </script>
 
 <style>

/* /*   .new > div.ngdialog-content#containerfileupload{ */
/*      width: 35% !important; */
/*     } */
.ngdialog.ngdialog-theme-plain .ngdialog-content {
	width: 35%; */
	position: absolute;
	top: 4%;
	left: 32%;
	margin: 31px auto;
}

.ngdialog {
	z-index: 10000 !important;
}
</style>