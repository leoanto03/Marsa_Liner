<style>
.toggleBlock-currsor {
	cursor: pointer;
}

#otherBlock table>tbody>tr>td {
	padding: 2px !important;
}

.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 75%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}

.port-wise-bunker-dialog .ngdialog-content {
	width: 85% !important;
	position: absolute !important;
	top: 50% !important;
	left: 50% !important;
	transform: translate(-50%, -50%) !important;
	margin: 0 !important;
	padding: 0 !important;
}

</style>
<div class="wrapper-md">
	<!--  <div class="panel panel-default panel-default-form">
 -->
	<!-- <div class="panel-heading panel-heading-form font-bold"> -->
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<!-- <ol class="breadcrumb inline-block padding-left-10">
    <li><a>Finance</a></li>
    <li><a>Control Screen</a></li>
    <li><a x-ui-sref="#">Estimates</a>
    </li>
   </ol> -->
		<!-- </div> -->
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="estimatesForm" novalidate>
								<div class="row">
									<div class="col-lg-12">
										<fieldset>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Company</label>
													<div class="col-md-7">
														<!-- <selectivity list="companyList" property="estimates.companyCode" id="companyCode"></selectivity> -->
														<label class="col-md-4 form-control b-none"
															ng-bind="companyNameEstimates"></label>
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Vessel</label>
													<div class="col-md-7">
														<!-- <selectivity list="vesselList" property="estimates.vesselCode" id="vesselCode" ></selectivity> -->
														<label class="col-md-4 form-control b-none"
															ng-bind="estimates.vesselName"></label>
													</div>
												</div>
											</div>
											<div class="col-lg-3">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Voyage</label>
													<div class="col-md-7">
														<!-- <selectivity list="voyageList" property="estimates.voyageId" id="voyage_id" ></selectivity> -->
														<label class="col-md-4 form-control b-none"
															ng-bind="estimates.voyageId"> </label>

													</div>

												</div>
											</div>
											<div class="col-lg-1">
												<i class="fa fa-refresh text-primary" style="color: red;"
													style="cursor: pointer;" ng-click="refreshCosting()"
													data-toggle="tooltip" data-original-title="Refresh Costing"
													tooltip></i>

											</div>

										</fieldset>
									</div>
									<div class="col-lg-12">
										<fieldset>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Service</label>
													<div class="col-md-7">
														<!-- <input type="text" class="form-control input-sm"
                                                   data-ng-model="estimates.sectorName" /> -->
														<label class="col-md-4 form-control b-none"
															ng-bind="estimates.sectorName"></label>
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Activity</label></label>
													<div class="col-md-7">
														<label class="control-label">{{estimates.activity}}</label>
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Vessel
														Operator</label></label>
													<div class="col-md-7">
														<label class="control-label col-md-4">{{estimates.vesselOperator}}</label>
													</div>
												</div>
											</div>
										</fieldset>
									</div>
									<div class="col-lg-12">
										<fieldset>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Currency</label></label>
													<div class="col-md-7">
														<!-- <selectivity class="disableable" list="currencyList" property="estimates.currencyCode" id="currency_id"  ></selectivity> -->
														<label class="col-md-4 form-control b-none"
															ng-bind="estimates.currencyCode"></label>
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Exchange
														Rate</label></label>
													<div class="col-md-7">
														<label class="control-label col-md-4">{{estimates.exchangeRate}}</label>
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="control-label col-md-5 bold">Entry
														Date <span style="color: red;">*</span>
													</label>
													<div class="col-md-7">
														<div class="input-group input-append date"
															id="tb_entryDate">
															<input type="text" class="form-control input-sm"
																placeholder="dd/mm/yyyy" ng-model="estimates.entryDate"
																name="entryDate" id="entryDate"> <span
																class="input-group-addon add-on"> <span
																class="glyphicon glyphicon-calendar"></span>
															</span>
														</div>
													</div>
												</div>
											</div>
										</fieldset>
									</div>
									<div class="col-lg-12">
										<fieldset>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Expected
														RV Days</label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															data-ng-model="estimates.expectedRvDays" />
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Actual
														RV Days</label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															data-ng-model="estimates.actualRvDays" />
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Remarks</label>
													<div class="col-md-7">
														<textarea class="form-control input-sm"
															style="width: 200px;" data-ng-model="estimates.remarks"></textarea>
													</div>
												</div>
											</div>
										</fieldset>
									</div>
									<div class="col-lg-12">
										<fieldset>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Voyage
														Start Date</label>
													<div class="col-md-7">
														<label class="control-label col-md-8">{{estimates.voyCommenceDt}}</label>
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-5 control-label bold">Voyage
														End Date</label>
													<div class="col-md-7">
														<label class="control-label col-md-8">{{estimates.voyCompletionDt}}</label>
													</div>
												</div>
											</div>


											<div class="col-lg-4">
												<div class="form-group" ng-if="!isEdit">
													<label class="col-md-4 control-label bold"
														style="padding-right: 6%">File Upload<span
														style="color: red;"> </span>
													</label>
													<div class="col-md-8" style="margin-left: -4%">
														<div class="input-group">
															<input type="file" class="form-control btn-primary"
																multiple class="form-control input-sm" name="excelfile"
																onchange="angular.element(this).scope().uploadFile(this)" />



															<span class="input-group-btn ">
																<button class="btn btn-info input-sm" type="button"
																	ng-click="adduploadfiles()" data-toggle="tooltip"
																	title="Add File">
																	Add File
																	<!-- <i class="fa fa-plus"></i> -->
																</button>
															</span>
														</div>


													</div>
												</div>
												<div class="form-group" ng-if="!isEdit">
													<label class="col-md-4 control-label"
														style="padding-right: 6%">Files </label>
													<div class="col-md-7" style="margin-left: -4%">
														<div class="form-group">
															<div class=""
																ng-repeat="link in estimates.files  track by $index">
																<a id="tbnewExport2{{$index}}" style="display: none"
																	href="{{filePathdata}}/{{link}}" download="{{link}}"></a>
																<div ng-if="filelist.quotation!=''">
																	{{$index+1}} ) <a
																		ng-click="downloadNewFile('tbnewExport2'+$index)"
																		style="color: green">{{link}}</a>
																	<button class="btn btn-default input-sm" type="button"
																		ng-click="deleteuploadfiles(link)"
																		data-toggle="tooltip" title="Delete file">
																		<i class="fa fa-trash"></i>
																	</button>
																</div>
															</div>
														</div>
													</div>
												</div>


												<div class="form-group" ng-if="isEdit">
													<label class="col-md-4 control-label bold"
														style="padding-right: 6%">File Upload <span
														style="color: red;"> </span></label>
													<div class="col-md-8" style="margin-left: -4%">
														<div class="input-group">
															<input type="file" class="form-control btn-primary"
																multiple class="form-control input-sm" name="excelfile"
																onchange="angular.element(this).scope().uploadFile(this)" />



															<span class="input-group-btn ">
																<button class="btn btn-info input-sm" type="button"
																	ng-click="adduploadfiles1()" data-toggle="tooltip"
																	title="Add File">
																	Add File
																	<!-- <i class="fa fa-plus"></i> -->
																</button>
															</span>
														</div>


														<div class="" ng-if="isEdit"
															ng-repeat="(tIndex, filelist) in estimates.files">
															<a id="tbnewExport{{tIndex}}" style="display: none"
																href="filePath/{{estimates.estimateCode}}/{{filelist.filename}}"
																download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
																ng-click="downloadNewFile('tbnewExport'+tIndex)"
																style="color: green">{{filelist.filename}}</a>
														</div>




													</div>
												</div>
											</div>

										</fieldset>
									</div>
								</div>
								<div class="row">
									<div class="col-lg-9 div-center">
										<div ng-if="charterHireCost > 0">
											<table class="table table-striped b-t b-light toggleBlock-currsor">
												<thead>
													<tr>
														<th class="width_10">Actual Posting 
															<input type="checkbox" ng-model="estimates.chartercostcheckap" ng-disabled="estimates.jvNoCH" ng-if="!estimates.portWiseCharterHireCost || estimates.portWiseCharterHireCost.length === 0"/>
														</th>
														<th class="width_15" class="text-center" ng-click="toggleBlock('charterBlock')">Charter Hire Cost Total ({{charterHireCost | number:3}})</th>
														<th class="width_15" class="text-center" ng-click="toggleBlock('charterBlock')">Approved Estimate</th>
														<th class="width_15">Remarks</th>
														<th class="width_10">Approved Date</th>
														<th class="width_10">Approved JVPR No</th>
													</tr>
												</thead>
											</table>
											<div id="charterBlock">
												<table class="table table-striped b-t b-light">
													<tbody>
														<tr>
															<td class="width_10">Charter Hire Cost</td>
															<td class="width_15">
																<div class="col-xs-15" ng-if="estimates.jvNoCH==null || estimates.jvNoCH==''">
																	<input type="text" class="form-control input-sm text-right" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
																</div>
																<div class="col-xs-15" ng-if="estimates.jvNoCH!=null && estimates.jvNoCH!=''">
																	<label class="form-control input-sm text-right" style="background-color: #eee">{{estimates.charterHireCost | number:3}}</label>
																</div>
															</td>
										
															<td class="width_15">
																<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseCharterHireCost) === null && (estimates.jvNoCH==null || estimates.jvNoCH=='')">
																	<label class="form-control input-sm text-right">-</label>
																</div>
																<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseCharterHireCost) === null && estimates.jvNoCH!=null && estimates.jvNoCH!=''">
																	<label class="form-control input-sm text-right" style="background-color: #eee">{{estimates.charterHireCostApproved | number:3}}</label>
																</div>
																<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseCharterHireCost) !== null">
																	<label class="form-control input-sm text-right" style="background-color:#eee">{{getSumApproved(estimates.portWiseCharterHireCost) | number:3}}</label>
																</div>
															</td>
										
															<td class="width_15">
																<div class="col-xs-20">
																	<textarea class="form-control input-sm" data-ng-model="estimates.charterRemarks" ng-disabled="estimates.jvNoCH != null"></textarea>
																</div>
															</td>
															
															<!-- Updated Approved Date (Comma Separated for port-wise handling) -->
															<td class="width_10">
																<label class="control-label text-nowrap" ng-if="estimates.chApprovedDt && getUniqueValues(estimates.portWiseCharterHireCost, 'approvedDt').length === 0">{{estimates.chApprovedDt}}</label>
																<label class="control-label" style="word-wrap: break-word;" ng-if="getUniqueValues(estimates.portWiseCharterHireCost, 'approvedDt').length > 0">
																	{{getUniqueValues(estimates.portWiseCharterHireCost, 'approvedDt').join(', ')}}
																</label>
															</td>
															
															<!-- Updated JVPR No (Comma Separated Clickable Links & Popup trigger) -->
															<td class="width_10">
																<span ng-if="estimates.jvNoCH && getUniqueValues(estimates.portWiseCharterHireCost, 'journalNo').length === 0">
																	<a style="color: blue; cursor: pointer;" ng-click="printJournalVoucherDiv(estimates.jvNoCH)">
																		<span class="font-blue">{{estimates.jvNoCH}}</span>
																	</a>
																</span>
																<span ng-if="getUniqueValues(estimates.portWiseCharterHireCost, 'journalNo').length > 0">
																	<span ng-repeat="jv in getUniqueValues(estimates.portWiseCharterHireCost, 'journalNo') track by $index">
																		<a style="color: blue; cursor: pointer;" ng-click="printJournalVoucherDiv(jv)">
																			<span class="font-blue">{{jv}}</span>
																		</a>{{$last ? '' : ', '}}
																	</span>
																</span>
																<!-- PORT WISE BUTTON -->
																<button type="button" class="btn btn-xs btn-primary pull-right" ng-click="openPortWiseCharterHirePopup()" title="Port Wise Charter Hire Details" ng-if="estimates.portWiseCharterHireCost && estimates.portWiseCharterHireCost.length > 0">
																	<i class="fa fa-anchor"></i>
																</button>
															</td>
														</tr>
													</tbody>
												</table>
											</div>
										</div>
										
										<!-- REEFER ALLOCATION ALLOWANCE COST -->
										<!-- <div ng-if="reeferAllowanceCost > 0">
											<table
												class="table table-striped b-t b-light toggleBlock-currsor">
												<thead>
													<tr>
														<th class="width_10">Actual Posting <input
															type="checkbox" ng-model="estimates.reeferAllowancecostcheckap"  ng-disabled="estimates.jvNoReefAll"/></th>
														 <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.chartercostcheck"></th>
														<th class="width_10 text-center"></th>
														<th class="width_15" class="text-center"
															ng-click="toggleBlock('reeferAllowanceBlock')">Reefer Allocation Allowance Cost Total ({{reeferAllowanceCost | number:3}})</th>
														<th class="width_10" class="text-center"
															ng-click="toggleBlock('reeferAllowanceBlock')">Approved
															Estimate</th>
														<th class="width_20">Remarks</th>
														<th class="width_10">Approved Date</th>
														<th class="width_10">Approved JVPR No</th>
													</tr>
												</thead>
											</table>
											<div id="reeferAllowanceBlock">
												<table class="table table-striped b-t b-light">
													<tbody>
														<tr>
															<td class="width_10">Reefer Allocation Allowance Cost</td>
															<td class="width_15">
																 <div class="col-xs-6">
				 <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
				</div> -->
																<!-- <div class="col-xs-15"
																	ng-if="estimates.jvNoReefAll==null || estimates.jvNoReefAll==''">
																	<input type="text"
																		class="form-control input-sm text-right"
																		data-ng-model="estimates.reeferAllowanceCost"
																		ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
																</div>
																<div class="col-xs-15"
																	ng-if="estimates.jvNoReefAll!=null && estimates.jvNoReefAll!=''">
																	<label class="form-control input-sm text-right">{{estimates.reeferAllowanceCost | number:3}}</label>
																</div>
															</td>

															<td class="width_10">
																<div class="col-xs-15"
																	ng-if="estimates.jvNoReefAll==null || estimates.jvNoReefAll==''">
																	<label class="form-control input-sm text-right">-</label>
																</div>
																<div class="col-xs-15"
																	ng-if="estimates.jvNoReefAll!=null && estimates.jvNoReefAll!=''">
																	<label class="form-control input-sm text-right">{{estimates.reeferAllowanceCostApproved | number:3}}</label>
																</div>
															</td> -->


															<!-- <td class="width_5">Reefer Allocation Allowance Remarks</td> -->
															<td class="width_5">
																<!-- <div class="col-xs-8">
				 <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
				</div> -->
																<!-- <div class="col-xs-20"
																	ng-if="estimates.jvNoReefAll==null || estimates.jvNoReefAll==''">
																	<textarea type="text" class="form-control input-sm"
																		data-ng-model="estimates.reeferAllowanceRemarks"></textarea>
																</div>
																<div class="col-xs-20"
																	ng-if="estimates.jvNoReefAll!=null && estimates.jvNoReefAll!=''">
																	<label class="col-md-1 control-label text-nowrap">{{estimates.reeferAllowanceRemarks}}</label>
																</div>
															</td>
															<td class="width_10"><label
																class="col-md-1 control-label text-nowrap">{{estimates.reeferAllowanceApprovedDt}}</label>
															</td>
															<td class="width_10"><span><a
																	class="col-md-1 control-label" style="color: blue;"
																	ng-click="printJournalVoucherDiv(estimates.jvNoReefAll)">
																		<span class="tool-tip-span font-blue">{{estimates.jvNoReefAll}}</span>
																</a></span></td>
														</tr>
													</tbody>
												</table>
											</div>
										</div> -->
										
										<div ng-if="bunkerCostTotal > 0">
											<table class="table table-striped b-t b-light toggleBlock-currsor">
												<thead>
													<tr>
														<!-- Removed the Checkbox from Header -->
														<th class="width_10">Actual Posting</th>
														<th class="width_15" class="text-center" ng-click="toggleBlock('bunkerBlock')">Bunker Cost Total ({{bunkerCostTotal | number:3}})</th>
														<th class="width_15" class="text-center" ng-click="toggleBlock('bunkerBlock')">Approved Estimate</th>
														<th class="width_15">Remarks</th>
														<th class="width_10">Approved Date</th>
														<th class="width_10">Approved JVPR No</th>
													</tr>
												</thead>
											</table>
											<div id="bunkerBlock">
												<table class="table table-striped b-t b-light">
													<tbody>
														<!-- FUEL OIL ROW -->
														<tr ng-if="estimates.fuelOilCost > 0">
															<!-- Removed the Checkbox -->
															<td class="width_10">Fuel Oil Cost</td>
															<td class="width_15">
																<div class="col-xs-15" ng-if="estimates.jvNoFO==null || estimates.jvNoFO==''">
																	<input type="text" class="form-control input-sm text-right" data-ng-model="estimates.fuelOilCost" id="fuelOilCost" name="fuelOilCost" validation="numeric|required" ng-keyup="totalCal('','all')" friendly-name="Fuel Oil Cost" ng-disabled="isdisabled" format-number/>
																</div>
																<div class="col-xs-15" ng-if="estimates.jvNoFO!=null && estimates.jvNoFO!=''">
																	<label class="form-control input-sm text-right">{{estimates.fuelOilCost | number:3}}</label>
																</div>
															</td>
															<td class="width_15">
																<div class="col-xs-15" ng-if="estimates.jvNoFO==null || estimates.jvNoFO==''">
																	<label class="form-control input-sm text-right">-</label>
																</div>
																<div class="col-xs-15" ng-if="estimates.jvNoFO!=null && estimates.jvNoFO!=''">
																	<label class="form-control input-sm text-right" style="background-color:#eee">{{estimates.fuelOilCostApproved | number:3}}</label>
																</div>
															</td>
															<td class="width_15">
																<div class="col-xs-20" ng-if="estimates.jvNoFO==null || estimates.jvNoFO==''">
																	<textarea class="form-control input-sm" data-ng-model="estimates.fuelRemarks" ng-disabled="estimates.jvNoFO != null"></textarea>
																</div>
																<div class="col-xs-20" ng-if="estimates.jvNoFO!=null && estimates.jvNoFO!=''">
																	<label class="col-md-1 control-label text-nowrap" style="background-color:#eee">{{estimates.fuelRemarks}}</label>
																</div>
															</td>
															<td class="width_10"><label class="col-md-1 control-label text-nowrap">{{estimates.bukFOApprovedDt}}</label></td>
															<td class="width_10">
																<span><a class="col-md-1 control-label" style="color: blue;" ng-click="printJournalVoucherDiv(estimates.jvNoFO)">
																	<span class="tool-tip-span font-blue">{{estimates.jvNoFO}}</span>
																</a></span>
															</td>
														</tr>
											
														<!-- GAS OIL ROW -->
														<tr ng-if="estimates.gasOilCost > 0">
															<!-- Removed the Checkbox -->
															<td class="width_10">Gas Oil Cost</td>
															<td class="width_15">
																<div class="col-xs-15" ng-if="estimates.jvNoGO==null || estimates.jvNoGO==''">
																	<input type="text" class="form-control input-sm text-right" name='gasOilCost' data-ng-model="estimates.gasOilCost" validation="numeric|required" ng-keyup="totalCal('','all')" friendly-name="Gas Oil Cost" ng-disabled="isdisabled" format-number/>
																</div>
																<div class="col-xs-15" ng-if="estimates.jvNoGO!=null && estimates.jvNoGO!=''">
																	<label class="form-control input-sm text-right">{{estimates.gasOilCost | number:3}}</label>
																</div>
															</td>
															<td class="width_15">
																<div class="col-xs-15" ng-if="estimates.jvNoGO==null || estimates.jvNoGO==''">
																	<label class="form-control input-sm text-right">-</label>
																</div>
																<div class="col-xs-15" ng-if="estimates.jvNoGO!=null && estimates.jvNoGO!=''">
																	<label class="form-control input-sm text-right" style="background-color:#eee">{{estimates.gasOilCostApproved | number:3}}</label>
																</div>
															</td>
															<td class="width_15">
																<div class="col-xs-20" ng-if="estimates.jvNoGO==null || estimates.jvNoGO==''">
																	<textarea class="form-control input-sm" data-ng-model="estimates.gastOilRemarks" ng-disabled="estimates.jvNoFO != null"></textarea>
																</div>
																<div class="col-xs-20" ng-if="estimates.jvNoGO!=null && estimates.jvNoGO!=''">
																	<label class="col-md-1 control-label text-nowrap" style="background-color:#eee">{{estimates.gastOilRemarks}}</label>
																</div>
															</td>
															<td class="width_10"><label class="col-md-1 control-label text-nowrap">{{estimates.bukGOApprovedDt}}</label></td>
															<td class="width_10">
																<span><a class="col-md-1 control-label" style="color: blue;" ng-click="printJournalVoucherDiv(estimates.jvNoGO)">
																	<span class="tool-tip-span font-blue">{{estimates.jvNoGO}}</span>
																</a></span>
															</td>
														</tr>
											
														<!-- VLSFO ROW -->
														<!-- <tr ng-if="estimates.vlsfoCost > 0">
															Removed the Checkbox
															<td class="width_10">VLSFO Cost</td>
															<td class="width_15">
																<div class="col-xs-15" ng-if="estimates.jvNoVLSFO==null || estimates.jvNoVLSFO==''">
																	<input type="text" class="form-control input-sm text-right" data-ng-model="estimates.vlsfoCost" id="vlsfoCost" name="vlsfoCost" validation="numeric|required" ng-keyup="totalCal('','all')" friendly-name="Vlsfo Cost" ng-disabled="isdisabled" format-number/>
																</div>
																<div class="col-xs-15" ng-if="estimates.jvNoVLSFO!=null && estimates.jvNoVLSFO!=''">
																	<label class="form-control input-sm text-right">{{estimates.vlsfoCost | number:3}}</label>
																</div>
															</td>
															<td class="width_15">
																<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseVlsfoList) === null && (estimates.jvNoVLSFO==null || estimates.jvNoVLSFO=='')">
																	<label class="form-control input-sm text-right">-</label>
																</div>
																<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseVlsfoList) === null && estimates.jvNoVLSFO!=null && estimates.jvNoVLSFO!=''">
																	<label class="form-control input-sm text-right">{{estimates.vlsfoCostApproved | number:3}}</label>
																</div>
																
																<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseVlsfoList) !== null">
																	<label class="form-control input-sm text-right" style="background-color:#eee">{{getSumApproved(estimates.portWiseVlsfoList) | number:3}}</label>
																</div>
															</td>
															<td class="width_15">
																<div class="col-xs-20" ng-if="estimates.jvNoVLSFO==null || estimates.jvNoVLSFO==''">
																	<textarea class="form-control input-sm" data-ng-model="estimates.vlsfoRemarks" ng-disabled="estimates.jvNoFO != null"></textarea>
																</div>
																<div class="col-xs-20" ng-if="estimates.jvNoVLSFO!=null && estimates.jvNoVLSFO!=''">
																	<label class="col-md-1 control-label text-nowrap" style="background-color:#eee">{{estimates.vlsfoRemarks}}</label>
																</div>
															</td>
															Updated Approved Date (Comma Separated)
															<td class="width_10">
																<label class="control-label text-nowrap" ng-if="estimates.bukVLSFOApprovedDt && getUniqueValues(estimates.portWiseVlsfoList, 'approvedDt').length === 0">{{estimates.bukVLSFOApprovedDt}}</label>
																<label class="control-label" style="word-wrap: break-word;" ng-if="getUniqueValues(estimates.portWiseVlsfoList, 'approvedDt').length > 0">
																	{{getUniqueValues(estimates.portWiseVlsfoList, 'approvedDt').join(', ')}}
																</label>
															</td>
															Updated JVPR No (Comma Separated Clickable Links)
															<td class="width_10">
																<span ng-if="estimates.jvNoVLSFO && getUniqueValues(estimates.portWiseVlsfoList, 'journalNo').length === 0">
																	<a style="color: blue; cursor: pointer;" ng-click="printJournalVoucherDiv(estimates.jvNoVLSFO)">
																		<span class="font-blue">{{estimates.jvNoVLSFO}}</span>
																	</a>
																</span>
																<span ng-if="getUniqueValues(estimates.portWiseVlsfoList, 'journalNo').length > 0">
																	<span ng-repeat="jv in getUniqueValues(estimates.portWiseVlsfoList, 'journalNo') track by $index">
																		<a style="color: blue; cursor: pointer;" ng-click="printJournalVoucherDiv(jv)">
																			<span class="font-blue">{{jv}}</span>
																		</a>{{$last ? '' : ', '}}
																	</span>
																</span>
																PORT WISE BUTTON
																<button type="button" class="btn btn-xs btn-primary pull-right" ng-click="openPortWiseBunkerPopup('VLSFO')" title="Port Wise VLSFO Details" ng-if="estimates.portWiseVlsfoList && estimates.portWiseVlsfoList.length > 0">
																	<i class="fa fa-anchor"></i>
																</button>
															</td>
														</tr>
											
														LSMGO ROW
														<tr ng-if="estimates.lsmgoCost > 0">
															Removed the Checkbox
															<td class="width_10">LSMGO Cost</td>
															<td class="width_15">
																<div class="col-xs-15" ng-if="estimates.jvNoLSMGO==null || estimates.jvNoLSMGO==''">
																	<input type="text" class="form-control input-sm text-right" name='lsmgoCost' data-ng-model="estimates.lsmgoCost" validation="numeric|required" ng-keyup="totalCal('','all')" friendly-name="Lsmgo Cost" ng-disabled="isdisabled" format-number/>
																</div>
																<div class="col-xs-15" ng-if="estimates.jvNoLSMGO!=null && estimates.jvNoLSMGO!=''">
																	<label class="form-control input-sm text-right">{{estimates.lsmgoCost | number:3}}</label>
																</div>
															</td>
															<td class="width_15">
																<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseLsmgoList) === null && (estimates.jvNoLSMGO==null || estimates.jvNoLSMGO=='')">
																	<label class="form-control input-sm text-right">-</label>
																</div>
																<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseLsmgoList) === null && estimates.jvNoLSMGO!=null && estimates.jvNoLSMGO!=''">
																	<label class="form-control input-sm text-right">{{estimates.lsmgoCostApproved | number:3}}</label>
																</div>
																
																<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseLsmgoList) !== null">
																	<label class="form-control input-sm text-right" style="background-color:#eee">{{getSumApproved(estimates.portWiseLsmgoList) | number:3}}</label>
																</div>
															</td>
															<td class="width_15">
																<div class="col-xs-20" ng-if="estimates.jvNoLSMGO==null || estimates.jvNoLSMGO==''">
																	<textarea class="form-control input-sm" data-ng-model="estimates.lsmgoRemarks" ng-disabled="estimates.jvNoFO != null"></textarea>
																</div>
																<div class="col-xs-20" ng-if="estimates.jvNoLSMGO!=null && estimates.jvNoLSMGO!=''">
																	<label class="col-md-1 control-label text-nowrap" style="background-color:#eee">{{estimates.lsmgoRemarks}}</label>
																</div>
															</td>
															Updated Approved Date (Comma Separated)
															<td class="width_10">
																<label class="control-label text-nowrap" ng-if="estimates.bukLSMGOApprovedDt && getUniqueValues(estimates.portWiseLsmgoList, 'approvedDt').length === 0">{{estimates.bukLSMGOApprovedDt}}</label>
																<label class="control-label" style="word-wrap: break-word;" ng-if="getUniqueValues(estimates.portWiseLsmgoList, 'approvedDt').length > 0">
																	{{getUniqueValues(estimates.portWiseLsmgoList, 'approvedDt').join(', ')}}
																</label>
															</td>
															Updated JVPR No (Comma Separated Clickable Links)
															<td class="width_10">
																<span ng-if="estimates.jvNoLSMGO && getUniqueValues(estimates.portWiseLsmgoList, 'journalNo').length === 0">
																	<a style="color: blue; cursor: pointer;" ng-click="printJournalVoucherDiv(estimates.jvNoLSMGO)">
																		<span class="font-blue">{{estimates.jvNoLSMGO}}</span>
																	</a>
																</span>
																<span ng-if="getUniqueValues(estimates.portWiseLsmgoList, 'journalNo').length > 0">
																	<span ng-repeat="jv in getUniqueValues(estimates.portWiseLsmgoList, 'journalNo') track by $index">
																		<a style="color: blue; cursor: pointer;" ng-click="printJournalVoucherDiv(jv)">
																			<span class="font-blue">{{jv}}</span>
																		</a>{{$last ? '' : ', '}}
																	</span>
																</span>
																PORT WISE BUTTON
																<button type="button" class="btn btn-xs btn-primary pull-right" ng-click="openPortWiseBunkerPopup('LSMGO')" title="Port Wise LSMGO Details" ng-if="estimates.portWiseLsmgoList && estimates.portWiseLsmgoList.length > 0">
																	<i class="fa fa-anchor"></i>
																</button>
															</td>
														</tr> -->
														
														
														<!-- VLSFO ROW -->
<tr ng-if="estimates.vlsfoCost > 0">
	<td class="width_10">VLSFO Cost</td>
	<td class="width_15">
		<div class="col-xs-15" ng-if="estimates.jvNoVLSFO==null || estimates.jvNoVLSFO==''">
			<input type="text" class="form-control input-sm text-right" data-ng-model="estimates.vlsfoCost" id="vlsfoCost" name="vlsfoCost" validation="numeric|required" ng-keyup="totalCal('','all')" friendly-name="Vlsfo Cost" ng-disabled="isdisabled" format-number/>
		</div>
		<div class="col-xs-15" ng-if="estimates.jvNoVLSFO!=null && estimates.jvNoVLSFO!=''">
			<label class="form-control input-sm text-right">{{estimates.vlsfoCost | number:3}}</label>
		</div>
	</td>
	<td class="width_15">
		<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseVlsfoList) === null && (estimates.jvNoVLSFO==null || estimates.jvNoVLSFO=='')">
			<label class="form-control input-sm text-right">-</label>
		</div>
		<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseVlsfoList) === null && estimates.jvNoVLSFO!=null && estimates.jvNoVLSFO!=''">
			<label class="form-control input-sm text-right">{{estimates.vlsfoCostApproved | number:3}}</label>
		</div>
		<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseVlsfoList) !== null">
			<label class="form-control input-sm text-right" style="background-color:#eee">{{getSumApproved(estimates.portWiseVlsfoList) | number:3}}</label>
		</div>
	</td>

	<!-- VLSFO REMARKS (Same structure as Charter Hire Cost) -->
	<td class="width_15">
		<div class="col-xs-20">
			<textarea class="form-control input-sm" data-ng-model="estimates.vlsfoRemarks" ng-disabled="estimates.jvNoVLSFO != null && estimates.jvNoVLSFO != ''"></textarea>
		</div>
	</td>

	<!-- Approved Date (Comma Separated) -->
	<td class="width_10">
		<label class="control-label text-nowrap" ng-if="estimates.bukVLSFOApprovedDt && getUniqueValues(estimates.portWiseVlsfoList, 'approvedDt').length === 0">{{estimates.bukVLSFOApprovedDt}}</label>
		<label class="control-label" style="word-wrap: break-word;" ng-if="getUniqueValues(estimates.portWiseVlsfoList, 'approvedDt').length > 0">
			{{getUniqueValues(estimates.portWiseVlsfoList, 'approvedDt').join(', ')}}
		</label>
	</td>

	<!-- Approved JVPR No (Comma Separated Clickable Links) -->
	<td class="width_10">
		<span ng-if="estimates.jvNoVLSFO && getUniqueValues(estimates.portWiseVlsfoList, 'journalNo').length === 0">
			<a style="color: blue; cursor: pointer;" ng-click="printJournalVoucherDiv(estimates.jvNoVLSFO)">
				<span class="font-blue">{{estimates.jvNoVLSFO}}</span>
			</a>
		</span>
		<span ng-if="getUniqueValues(estimates.portWiseVlsfoList, 'journalNo').length > 0">
			<span ng-repeat="jv in getUniqueValues(estimates.portWiseVlsfoList, 'journalNo') track by $index">
				<a style="color: blue; cursor: pointer;" ng-click="printJournalVoucherDiv(jv)">
					<span class="font-blue">{{jv}}</span>
				</a>{{$last ? '' : ', '}}
			</span>
		</span>
		<!-- PORT WISE BUTTON -->
		<button type="button" class="btn btn-xs btn-primary pull-right" ng-click="openPortWiseBunkerPopup('VLSFO')" title="Port Wise VLSFO Details" ng-if="estimates.portWiseVlsfoList && estimates.portWiseVlsfoList.length > 0">
			<i class="fa fa-anchor"></i>
		</button>
	</td>
</tr>

<!-- LSMGO ROW -->
<tr ng-if="estimates.lsmgoCost > 0">
	<td class="width_10">LSMGO Cost</td>
	<td class="width_15">
		<div class="col-xs-15" ng-if="estimates.jvNoLSMGO==null || estimates.jvNoLSMGO==''">
			<input type="text" class="form-control input-sm text-right" name='lsmgoCost' data-ng-model="estimates.lsmgoCost" validation="numeric|required" ng-keyup="totalCal('','all')" friendly-name="Lsmgo Cost" ng-disabled="isdisabled" format-number/>
		</div>
		<div class="col-xs-15" ng-if="estimates.jvNoLSMGO!=null && estimates.jvNoLSMGO!=''">
			<label class="form-control input-sm text-right">{{estimates.lsmgoCost | number:3}}</label>
		</div>
	</td>
	<td class="width_15">
		<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseLsmgoList) === null && (estimates.jvNoLSMGO==null || estimates.jvNoLSMGO=='')">
			<label class="form-control input-sm text-right">-</label>
		</div>
		<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseLsmgoList) === null && estimates.jvNoLSMGO!=null && estimates.jvNoLSMGO!=''">
			<label class="form-control input-sm text-right">{{estimates.lsmgoCostApproved | number:3}}</label>
		</div>
		<div class="col-xs-15" ng-if="getSumApproved(estimates.portWiseLsmgoList) !== null">
			<label class="form-control input-sm text-right" style="background-color:#eee">{{getSumApproved(estimates.portWiseLsmgoList) | number:3}}</label>
		</div>
	</td>

	<!-- LSMGO REMARKS (Same structure as Charter Hire Cost) -->
	<td class="width_15">
		<div class="col-xs-20">
			<textarea class="form-control input-sm" data-ng-model="estimates.lsmgoRemarks" ng-disabled="estimates.jvNoLSMGO != null && estimates.jvNoLSMGO != ''"></textarea>
		</div>
	</td>

	<!-- Approved Date (Comma Separated) -->
	<td class="width_10">
		<label class="control-label text-nowrap" ng-if="estimates.bukLSMGOApprovedDt && getUniqueValues(estimates.portWiseLsmgoList, 'approvedDt').length === 0">{{estimates.bukLSMGOApprovedDt}}</label>
		<label class="control-label" style="word-wrap: break-word;" ng-if="getUniqueValues(estimates.portWiseLsmgoList, 'approvedDt').length > 0">
			{{getUniqueValues(estimates.portWiseLsmgoList, 'approvedDt').join(', ')}}
		</label>
	</td>

	<!-- Approved JVPR No (Comma Separated Clickable Links) -->
	<td class="width_10">
		<span ng-if="estimates.jvNoLSMGO && getUniqueValues(estimates.portWiseLsmgoList, 'journalNo').length === 0">
			<a style="color: blue; cursor: pointer;" ng-click="printJournalVoucherDiv(estimates.jvNoLSMGO)">
				<span class="font-blue">{{estimates.jvNoLSMGO}}</span>
			</a>
		</span>
		<span ng-if="getUniqueValues(estimates.portWiseLsmgoList, 'journalNo').length > 0">
			<span ng-repeat="jv in getUniqueValues(estimates.portWiseLsmgoList, 'journalNo') track by $index">
				<a style="color: blue; cursor: pointer;" ng-click="printJournalVoucherDiv(jv)">
					<span class="font-blue">{{jv}}</span>
				</a>{{$last ? '' : ', '}}
			</span>
		</span>
		<!-- PORT WISE BUTTON -->
		<button type="button" class="btn btn-xs btn-primary pull-right" ng-click="openPortWiseBunkerPopup('LSMGO')" title="Port Wise LSMGO Details" ng-if="estimates.portWiseLsmgoList && estimates.portWiseLsmgoList.length > 0">
			<i class="fa fa-anchor"></i>
		</button>
	</td>
</tr>
											
													</tbody>
												</table>
											</div>
										</div>
									</div>
									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="portCostTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox" ng-model="estimates.portcostcheckap"
														ng-click="portCostApCheckAll()"></th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.portcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('portBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portBlock')">Port Tariff Total
														({{portCostTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portBlock')">Approved Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="portBlock">
											<table class="table table-striped b-t b-light">
												<tbody ng-repeat="(trIndex, row) in estimates.portCostList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																 <input type="text" class="form-control input-sm" data-ng-model="row.port" />
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>

															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
              </div>
															<div class="col-xs-20"
																ng-if="row.journalNo==null || row.journalNo==''">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
															<div class="col-xs-20"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="col-md-1 control-label text-nowrap">{{row.otherRemarks}}</label>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->
									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="agentCostTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox" ng-model="estimates.agentcostcheckap"
														ng-click="agencyCostApCheckAll()">
													</th>
													 <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('agencyBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('agencyBlock')">Agency Tariff
														Total ({{agentCostTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('agencyBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('agencyBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="agencyBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.agencyCostList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																 <input type="text" class="form-control input-sm" data-ng-model="row.port" />
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
              </div>
															<div class="col-xs-20"
																ng-if="row.journalNo==null || row.journalNo==''">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
															<div class="col-xs-20"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="col-md-1 control-label text-nowrap">{{row.otherRemarks}}</label>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->
									<!-- gokul -->
									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="monitoringCostTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox" ng-model="estimates.monitoringcostcheckap"
														ng-click="monitoringCostApCheckAll()">
													</th>
													 <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.monitoringcostcheck">
             </th>
													<th colspan=1 class="width_10 text-center"
														ng-click="toggleBlock('monitoringBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('monitoringBlock')">Agency
														Monitoring Fee ({{monitoringCostTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('monitoringBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('monitoringBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="monitoringBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.monitoringCostList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																 <input type="text" class="form-control input-sm" data-ng-model="row.port" />
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
              </div>
															<div class="col-xs-20"
																ng-if="row.journalNo==null || row.journalNo==''">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
															<div class="col-xs-20"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="col-md-1 control-label text-nowrap">{{row.otherRemarks}}</label>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->
									<div class="table-responsive clear col-lg-9 div-center" ng-if="insuranceCostTotal > 0">
										<table class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_10">Actual Posting<input type="checkbox" ng-model="estimates.insuranceCheckAllAp" ng-click="insuranceCostApCheckAll()" ng-disabled="allInsuranceApprovedFlag"></th>
													
													<!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.insuranceCheckAllJv" ng-click="insuranceCostJvCheckAll()"></th> -->
													
													<th class="width_15 text-center" ng-click="toggleBlock('insuranceBlock')">Insurance</th>
													<th class="width_15 text-center" ng-click="toggleBlock('insuranceBlock')">Insurance Cost Total ({{insuranceCostTotal | number:3}})</th>
													<th class="width_15 text-center" ng-click="toggleBlock('insuranceBlock')">Approved Estimate</th>
													<th class="width_20 text-center" ng-click="toggleBlock('insuranceBlock')">Remarks</th>
													<th class="width_10 text-center">Approved Date</th>
													<th class="width_15 text-center">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="insuranceBlock">
											<table class="table table-striped b-t b-light">
												<tbody ng-repeat="(trIndex, row) in estimates.insuranceCostList" ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														
														<!-- 1. Actual Posting Checkbox -->
														<td class="width_10 text-center">
															<input type="checkbox" ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo">
														</td>
														
														<!-- JV Posting is commented out in the header, so it MUST be commented out in the body as well to prevent shifting -->
														<!-- <td class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'"><input type="checkbox" ng-model="row.otheraccountcheck"></td> -->
														
														<!-- 2. Cost Type -->
														<td class="width_15">
															<label class="control-label text-nowrap">{{row.costType}}</label>
														</td>
														
														<!-- 3. Bc Amount (Total) -->
														<td class="width_15">
															<div ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')" format-number/>
															</div>
															<div ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right" style="background-color:#eee">{{row.bcAmount | number:3}}</label>
															</div>
														</td>
														
														<!-- 4. Approved Amount -->
														<td class="width_15">
															<div ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right" style="background-color:#eee">{{row.bcAmount | number:3}}</label>
															</div>
														</td>
														
														<!-- 5. Remarks -->
														<td class="width_20">
															<textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks" ng-disabled="row.journalNo != null"></textarea>
														</td>
														
														<!-- 6. Approved Date -->
														<td class="width_10 text-center">
															<label class="control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														
														<!-- 7. JVPR No -->
														<td class="width_15 text-center">
															<span>
																<a class="control-label" style="color: blue;" ng-click="printJournalVoucherDiv(row.journalNo)"> 
																	<span class="tool-tip-span font-blue">{{row.journalNo}}</span>
																</a>
															</span>
														</td>
														
													</tr>
												</tbody>
											</table>
										</div>
									</div>


									<!--     TERMINAL COST -->





									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="termCostTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox" ng-model="estimates.termcalcostcheckap"
														ng-click="termCostApCheckAll()">
													</th>
													  <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.termcalcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('termBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('termBlock')">Terminal
														Stevedore Cost Total ({{termCostTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('termBlock')">Approved Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('termBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="termBlock">
											<table class="table table-striped b-t b-light">
												<tbody ng-repeat="(trIndex, row) in estimates.termCostList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_25">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->




									<!--          TALLY      -->



									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="tallyCostTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox" ng-model="estimates.tallycalcostcheckap"
														ng-click="tallyCostApCheckAll()">
													</th>
													  <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.tallyedicalcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('tallyBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('tallyBlock')">Tally Cost Total
														({{tallyCostTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('tallyBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('tallyBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="tallyBlock">
											<table class="table table-striped b-t b-light">
												<tbody ng-repeat="(trIndex, row) in estimates.tallyCostList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- TALLY EDI -->



									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="tallyEdiCostTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.tallyedicalcostcheckap"
														ng-click="tallyEdiCostApCheckAll()">
													</th>
													  <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.tallycalcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('tallyEdiBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('tallyEdiBlock')">Tally Edi
														Cost Total ({{tallyEdiCostTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('tallyEdiBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('tallyEdiBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="tallyEdiBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.tallyEdiCostList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- ITT CHARGES -->

									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="ittChargesCostTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.ittchargescalcostcheckap"
														ng-click="ittChargesCostApCheckAll()">
													</th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.ittchargescalcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('ittChargesBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('ittChargesBlock')">ITT Charges
														Cost Total ({{ittChargesCostTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('ittChargesBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('ittChargesBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="ittChargesBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.ittChargesCostList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- LASHING/UNLASHING -->

									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="lashingUnlashingTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.lashingunlashingcalcostcheckap"
														ng-click="lashingUnlashingApCheckAll()">
													</th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.lashingunlashingcalcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('lashingUnlashingBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('lashingUnlashingBlock')">Lashing
														Unlashing Total ({{lashingUnlashingTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('lashingUnlashingBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('lashingUnlashingBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="lashingUnlashingBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.lashingUnlashingList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- DARDANELLES -->

									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="dardanellesTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.dardanellescalcostcheckap"
														ng-click="dardanellesApCheckAll()">
													</th>
													 <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.dardanellescalcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('dardanellesBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('dardanellesBlock')">Dardanelles
														Total ({{dardanellesTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('dardanellesBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('dardanellesBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="dardanellesBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.dardanellesList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- PORT CHANGE CHARGE -->

									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="portChangeChargeTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.portchangechargecalcostcheckap"
														ng-click="portChangeChargeApCheckAll()">
													</th>
													 <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.portchangechargecalcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('portChangeChargeBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portChangeChargeBlock')">Port
														Change Charge Total ({{portChangeChargeTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portChangeChargeBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portChangeChargeBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="portChangeChargeBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.portChangeChargeList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- STATE AGENT EMPTY MONITORING -->

									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="stateAgentEmptyMonitoringTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.stateagentemptymonitoringcalcostcheckap"
														ng-click="stateAgentEmptyMonitoringApCheckAll()">
													</th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.stateagentemptymonitoringcalcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('stateAgentEmptyMonitoringBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('stateAgentEmptyMonitoringBlock')">State
														Agent Empty Monitoring Total
														({{stateAgentEmptyMonitoringTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('stateAgentEmptyMonitoringBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('stateAgentEmptyMonitoringBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="stateAgentEmptyMonitoringBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.stateAgentEmptyMonitoringList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->
									
									<!-- ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162) -->
									
									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="tsCostPrivateVendorTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.tsCostPrivateVendorcalcostcheckap"
														ng-click="tsCostPrivateVendorApCheckAll()">
													</th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.stateagentemptymonitoringcalcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('tsCostPrivateVendorBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('tsCostPrivateVendorBlock')">T/S COST FOR PRIVATE VENDOR TOTAL
														({{tsCostPrivateVendorTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('tsCostPrivateVendorBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('tsCostPrivateVendorBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="tsCostPrivateVendorBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.tsCostPrivateVendorList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->
									

									<!-- Freight Tax CHARGE -->

									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="freightTaxChargeTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.freightTaxListChargecheckap"
														ng-click="freightTaxChargeApCheckAll()">
													</th>
													  <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.freightTaxListChargecheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('freightTaxChargeBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('freightTaxChargeBlock')">Freight
														Tax Charge Total ({{freightTaxChargeTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('freightTaxChargeBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('freightTaxChargeBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="freightTaxChargeBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.freightTaxListChargeList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->


									<!-- AQABA Cost CHARGE -->

									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="aqabaCostChargeTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.aqabaPortListChargecheckap"
														ng-click="AQABACostChargeApCheckAll()">
													</th>
													 <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.aqabaPortListChargecheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('AQABACostChargeBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('AQABACostChargeBlock')">AQABA
														Cost Charge Total ({{aqabaCostChargeTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('AQABACostChargeBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('AQABACostChargeBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="AQABACostChargeBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.aqabaPortListChargeList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- SUEZ CANAL TRANSIT CHARGES -->

									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="suezCanalTransitChargesTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.suezcanaltransitchargescalcostcheckap"
														ng-click="suezCanalTransitChargesApCheckAll()">
													</th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.suezcanaltransitchargescalcostcheck"></th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('suezCanalTransitChargesBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('suezCanalTransitChargesBlock')">Suez
														Canal Transit Charges Total
														({{suezCanalTransitChargesTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('suezCanalTransitChargesBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('suezCanalTransitChargesBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="suezCanalTransitChargesBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.suezCanalTransitChargesList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- RESTOW COST BUDGETED START -->

									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="reStowCostBudgetedTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.restowcostbudgetedcalcostcheckap"
														ng-click="reStowCostUnbudgetedApCheckAll()">
													</th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.restowcostbudgetedcalcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('reStowCostBudgetedBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('reStowCostBudgetedBlock')">Re-Stow
														Cost(Budgeted) Total ({{reStowCostBudgetedTotal |
														number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('reStowCostBudgetedBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('reStowCostBudgetedBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="reStowCostBudgetedBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.reStowCostBudgetedList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- RESTOW COST BUDGETED END -->

									<!-- ITT COST BUDGETED START -->

									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="ittCostBudgetedTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.ittcostbudgetedcalcostcheckap"
														ng-click="ittCostUnbudgetedApCheckAll()">
													</th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.ittcostbudgetedcalcostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('ittCostBudgetedBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('ittCostBudgetedBlock')">Itt
														Cost(Budgeted) Total ({{ittCostBudgetedTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('ittCostBudgetedBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('ittCostBudgetedBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="ittCostBudgetedBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.ittCostBudgetedList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- ITT COST BUDGETED END -->

									<!--          AGENCY CRC  -->


									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="agencyCostTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox" ng-model="estimates.agencycostcheckap"
														ng-click="agencycrcCostApCheckAll()">
													</th>
													  <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.agencycostcheck"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('agencycrcBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('agencycrcBlock')">Agency Crc
														Total ({{agencyCostTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('agencycrcBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('agencycrcBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="agencycrcBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.agencycrcCostList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>

															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->
									<!--          LASHING  -->

									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="lashCostTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox" ng-model="estimates.lascalcostcheckap"
														ng-click="lashingCostApCheckAll()">
													</th>
													  <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.lascalcostcheckap"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('lashingBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('lashingBlock')">Lashing
														({{lashCostTotal | number:3}})</th>

													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('lashingBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('lashingBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="lashingBlock">
											<table class="table table-striped b-t b-light">
												<tbody ng-repeat="(trIndex, row) in estimates.lashCostList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->


									<!-- OVERTIME -->


									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="estimates.vesselOperator=='MARSALINER' && overtimeCostTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.overtimecalcostcheckap"
														ng-click="overtimeCostApCheckAll()">
													</th>
													  <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.overtimecalcostcheckap"></th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('overtimeBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('overtimeBlock')">Overtime
														({{overtimeCostTotal | number:3}})</th>

													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('overtimeBlock')">Approved
														Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('overtimeBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="overtimeBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.overtimeCostList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bcAmount > 0">
														<td classs="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bcAmount"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
															</div>
														</td>

														<td class="width_20">

															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- OVERTIME END -->


									<!-- <div class="table-responsive clear col-lg-9 div-center">
										<div ng-if="thcCostTotal > 0">
											<table
												class="table table-striped b-t b-light toggleBlock-currsor">
												<thead>
													<tr>
														<th class="width_5">Actual Posting<input
															type="checkbox" ng-model="estimates.thccostcheckap"
															ng-click="thcCostApCheckAll()">
														</th>
														 <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.portcostcheck"></th>
														<th colspan=1 class="width_8 text-center"
															ng-click="toggleBlock('thcBlock')">Port</th>
														<th colspan=1 class="width_20 text-center"
															ng-click="toggleBlock('thcBlock')">THC Cost Total
															({{thcCostTotal | number:3}})</th>
														<th colspan=1 class="width_20 text-center"
															ng-click="toggleBlock('thcBlock')">Approved Estimate</th>
														<th colspan=1 class="width_20 text-center"
															ng-click="toggleBlock('thcBlock')">Remarks</th>
														<th class="width_15">Approved Date</th>
														<th class="width_15">Approved JVPR No</th>
													</tr>
												</thead>
											</table>
											<div id="thcBlock">
												<table class="table table-striped b-t b-light">
													<tbody ng-repeat="(trIndex, row) in estimates.thcCostList"
														ng-controller="tableCtrl">
														<tr ng-if="row.bcAmount > 0">
															<td classs="width_5"><input type="checkbox"
																ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
															<td class="width_10">
																<div class="col-xs-6">
																	<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
																</div>
															</td>
															<td class="width_20">

																<div class="col-xs-10"
																	ng-if="row.journalNo!=null && row.journalNo!=''">
																	<input type="text"
																		class="form-control input-sm text-right"
																		data-ng-model="row.bcAmount"
																		ng-keyup="totalCal('agent','')" format-number/>
																</div>
																<div class="col-xs-10"
																	ng-if="row.journalNo==null || row.journalNo==''">
																	<input type="text"
																		class="form-control input-sm text-right"
																		data-ng-model="row.bcAmount"
																		ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
																</div>     <div class="col-xs-6" >
                <label class="col-md-1 control-label text-nowrap">{{row.bcAmount}}</label>
               </div>
															</td>

															<td class="width_20">


																<div class="col-xs-10"
																	ng-if="row.journalNo==null && row.journalNo==''">
																	<label class="form-control input-sm text-right">-</label>
																</div>
																<div class="col-xs-10"
																	ng-if="row.journalNo!=null || row.journalNo!=''">
																	<input type="text"
																		class="form-control input-sm text-right"
																		data-ng-model="row.bcAmountApproved"
																		ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
																</div>

															</td>
															<td class="width_20">
																<div class="col-xs-20">
																	<textarea type="text" class="form-control input-sm"
																		data-ng-model="row.otherRemarks"></textarea>
																</div>
															</td>
															<td class="width_15"><label
																class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
															</td>
															<td class="width_15"><span><a
																	class="col-md-1 control-label" style="color: blue;"
																	ng-click="printJournalVoucherDiv(row.journalNo"> <span
																		class="tool-tip-span font-blue">{{row.journalNo}}</span>
																</a></span></td>
														</tr>
													</tbody>
												</table>
											</div>
										</div>
										  IPA STEVEDORING CHARGES
										<div ng-if="ipCostTotal > 0">
											<table
												class="table table-striped b-t b-light toggleBlock-currsor">
												<thead>
													<tr>
														<th class="width_5">Actual Posting<input
															type="checkbox" ng-model="estimates.thciraqcostcheckap"
															ng-click="thciraqCheckAll()">
														</th>
														<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.ipcostcheck"></th>
														<th colspan=1 class="width_8 text-center"
															ng-click="toggleBlock('thciraqBlock')">Port</th>
														<th colspan=1 class="width_20 text-center"
															ng-click="toggleBlock('thciraqBlock')">IPA
															STEVEDORING Cost Total ({{ipCostTotal | number:3}})</th>
														<th colspan=1 class="width_20 text-center"
															ng-click="toggleBlock('thciraqBlock')">Approved
															Estimate</th>
														<th colspan=1 class="width_20 text-center"
															ng-click="toggleBlock('thciraqBlock')">Remarks</th>
														<th class="width_15">Approved Date</th>
														<th class="width_15">Approved JVPR No</th>
													</tr>
												</thead>
											</table>
											<div id="thciraqBlock">
												<table class="table table-striped b-t b-light">
													<tbody
														ng-repeat="(trIndex, row) in estimates.ipastevedoringCostList"
														ng-controller="tableCtrl">
														<tr ng-if="row.bcAmount > 0">
															<td classs="width_5"><input type="checkbox"
																ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
															<td class="width_10">
																<div class="col-xs-6">
																	<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
																</div>
															</td>
															<td class="width_20">

																<div class="col-xs-10"
																	ng-if="row.journalNo!=null && row.journalNo!=''">
																	<input type="text"
																		class="form-control input-sm text-right"
																		data-ng-model="row.bcAmount"
																		ng-keyup="totalCal('agent','')" format-number/>
																</div>
																<div class="col-xs-10"
																	ng-if="row.journalNo==null || row.journalNo==''">
																	<input type="text"
																		class="form-control input-sm text-right"
																		data-ng-model="row.bcAmount"
																		ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
																</div>     <div class="col-xs-6" >
                <label class="col-md-1 control-label text-nowrap">{{row.bcAmount}}</label>
               </div>
															</td>

															<td class="width_20">


																<div class="col-xs-10"
																	ng-if="row.journalNo==null && row.journalNo==''">
																	<label class="form-control input-sm text-right">-</label>
																</div>
																<div class="col-xs-10"
																	ng-if="row.journalNo!=null || row.journalNo!=''">
																	<input type="text"
																		class="form-control input-sm text-right"
																		data-ng-model="row.bcAmountApproved"
																		ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
																</div>

															</td>
															<td class="width_20">
																<div class="col-xs-20">
																	<textarea type="text" class="form-control input-sm"
																		data-ng-model="row.otherRemarks"></textarea>
																</div>
															</td>
															<td class="width_15"><label
																class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
															</td>
															<td class="width_15"><span><a
																	class="col-md-1 control-label" style="color: blue;"
																	ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																		class="tool-tip-span font-blue">{{row.journalNo}}</span>
																</a></span></td>
														</tr>
													</tbody>
												</table>
											</div>
										</div>
										IPA STEVEDORING CHARGES

										gokul
										<div ng-if="miscCostTotal > 0">
											<table
												class="table table-striped b-t b-light toggleBlock-currsor">
												<thead>
													<tr>
														<th class="width_5">Actual Posting<input
															type="checkbox" ng-model="estimates.misccostcheckap"
															ng-click="miscCostApCheckAll()">
														</th>
														<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.misccostcheck">
             </th>
														<th colspan=1 class="width_8 text-center"
															ng-click="toggleBlock('misccostBlock')">Port</th>
														<th colspan=1 class="width_20 text-center"
															ng-click="toggleBlock('misccostBlock')">Misc Cost
															({{miscCostTotal | number:3}})</th>
														<th colspan=1 class="width_20 text-center"
															ng-click="toggleBlock('misccostBlock')">Approved
															Estimate</th>
														<th colspan=1 class="width_20 text-center"
															ng-click="toggleBlock('misccostBlock')">Remarks</th>
														<th class="width_15">Approved Date</th>
														<th class="width_15">Approved JVPR No</th>
													</tr>
												</thead>
											</table>
											<div id="misccostBlock">
												<table class="table table-striped b-t b-light">
													<tbody
														ng-repeat="(trIndex, row) in estimates.miscCostListNew"
														ng-controller="tableCtrl">
														<tr ng-if="row.bcAmount > 0">
															<td classs="width_5"><input type="checkbox"
																ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
															<td class="width_10">
																<div class="col-xs-6">
																	 <input type="text" class="form-control input-sm" data-ng-model="row.port" />
																	<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
																</div>
															</td>
															<td class="width_20">
																<div class="col-xs-10"
																	ng-if="row.journalNo==null || row.journalNo==''">
																	<input type="text"
																		class="form-control input-sm text-right"
																		data-ng-model="row.bcAmount"
																		ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
																</div>
																<div class="col-xs-10"
																	ng-if="row.journalNo!=null && row.journalNo!=''">
																	<label class="form-control input-sm text-right">{{row.bcAmount | number:3}}</label>
																</div>
															</td>

															<td class="width_20">

																<div class="col-xs-10"
																	ng-if="row.journalNo==null || row.journalNo==''">
																	<label class="form-control input-sm text-right">-</label>
																</div>
																<div class="col-xs-10"
																	ng-if="row.journalNo!=null && row.journalNo!=''">
																	<label class="form-control input-sm text-right">{{row.bcAmountApproved | number:3}}</label>
																</div>
															</td>
															<td class="width_20">
																<div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
              </div>
																<div class="col-xs-20"
																	ng-if="row.journalNo==null || row.journalNo==''">
																	<textarea type="text" class="form-control input-sm"
																		data-ng-model="row.otherRemarks"></textarea>
																</div>
																<div class="col-xs-20"
																	ng-if="row.journalNo!=null && row.journalNo!=''">
																	<label class="col-md-1 control-label text-nowrap">{{row.otherRemarks}}</label>
																</div>
															</td>
															<td class="width_15"><label
																class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
															</td>
															<td class="width_15"><span><a
																	class="col-md-1 control-label" style="color: blue;"
																	ng-click="printJournalVoucherDiv(row.journalNo"> <span
																		class="tool-tip-span font-blue">{{row.journalNo}}</span>
																</a></span></td>
														</tr>
													</tbody>
												</table>
											</div>
										</div>
										END
										<div ng-if="miscCalCost > 0">
											<table
												class="table table-striped b-t b-light toggleBlock-currsor">
												<thead>
													<tr>
														<th class="width_5">Actual Posting<input
															type="checkbox" ng-model="estimates.misccalcostcheckap" /></th>
														<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.misccalcostcheck"></th>
														<th class="width_10 text-center"></th>
														<th colspan=1 class="width_30 text-center"
															ng-click="toggleBlock('miscBlock')">Miscellaneous
															Cost Total ({{miscCalCost | number:3}})</th>
														<th colspan=1 class="width_30 text-center"
															ng-click="toggleBlock('miscBlock')">Approved
															Estimate</th>
														<th colspan=1 class="width_30 text-center"
															ng-click="toggleBlock('miscBlock')">Remarks</th>
														<th class="width_15">Approved Date</th>
														<th class="width_15">Approved JVPR No</th>
													</tr>
												</thead>
											</table>
											<div id="miscBlock">
												<table class="table table-striped b-t b-light">
													<tbody>
														<tr ng-if="estimates.miscCalCost > 0">
															<td class="width_20">Miscellaneous Cost</td>
															<td class="width_20">
																 <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>
																<div class="col-xs-10"
																	ng-if="estimates.journalNo==null || estimates.journalNo==''">
																	<input type="text"
																		class="form-control input-sm text-right"
																		data-ng-model="estimates.miscCalCost"
																		ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
																</div>
																<div class="col-xs-10"
																	ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
																	<label class="form-control input-sm text-right">{{estimates.miscCalCost | number:3}}</label>
																</div>
															</td>

															<td class="width_20">
																 <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>

																<div class="col-xs-10"
																	ng-if="estimates.journalNo==null || estimates.journalNo==''">
																	<label class="form-control input-sm text-right">-</label>
																</div>

																<div class="col-xs-10"
																	ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
																	<label class="form-control input-sm text-right">{{estimates.miscCalCostApproved | number:3}}</label>
																</div>
															</td>
															              <td class="width_20">Charter Remarks</td>
															<td class="width_25">
																<div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div>
																<div class="col-xs-10"
																	ng-if="estimates.journalNo==null || estimates.journalNo==''">
																	<textarea type="text" class="form-control input-sm"
																		data-ng-model="estimates.miscCalCostRemarks"></textarea>
																</div>
																<div class="col-xs-10"
																	ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
																	<label class="col-md-1 control-label text-nowrap">{{estimates.miscCalCostRemarks}}</label>
																</div>
															</td>
															<td class="width_15"><label
																class="col-md-1 control-label text-nowrap">{{estimates.miscApprovedDt}}</label>
															</td>
															<td class="width_15"><span><a
																	class="col-md-1 control-label" style="color: blue;"
																	ng-click="printJournalVoucherDiv(estimates.journalNo)">
																		<span class="tool-tip-span font-blue">{{estimates.journalNo}}</span>
																</a></span></td>
														</tr>

														<tr ng-if="estimates.audiCalCost > 0">
															<td class="width_20">Audit Fee</td>
															<td class="width_20">
																 <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>
																<div class="col-xs-10"
																	ng-if="estimates.journalNo==null || estimates.journalNo==''">
																	<input type="text"
																		class="form-control input-sm text-right"
																		data-ng-model="estimates.audiCalCost"
																		ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
																</div>
																<div class="col-xs-10"
																	ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
																	<label class="form-control input-sm text-right">{{estimates.audiCalCost | number:3}}</label>
																</div>
															</td>

															<td class="width_20">

																<div class="col-xs-10"
																	ng-if="estimates.journalNo==null || estimates.journalNo==''">
																	<label class="form-control input-sm text-right">-</label>
																</div>
																<div class="col-xs-10"
																	ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
																	<label class="form-control input-sm text-right">{{estimates.audiCalCostApproved | number:3}}</label>
																</div>
															</td>
															              <td class="width_20">Charter Remarks</td>
															<td class="width_25">
																<div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div>
																<div class="col-xs-10"
																	ng-if="estimates.journalNo==null || estimates.journalNo==''">
																	<textarea type="text" class="form-control input-sm"
																		data-ng-model="estimates.audiCalCostRemarks"></textarea>
																</div>
																<div class="col-xs-10"
																	ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
																	<label class="col-md-1 control-label text-nowrap">{{estimates.audiCalCostRemarks}}</label>
																</div> <div class="col-xs-8">
                <label class="col-md-1 control-label text-nowrap">{{estimates.portSequence}} - {{estimates.port}}</label>
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
															</td>
															<td class="width_15"><label
																class="col-md-1 control-label text-nowrap">{{estimates.audiApprovedDt}}</label>
															</td>
															<td class="width_15"><span><a
																	class="col-md-1 control-label" style="color: blue;"
																	ng-click="printJournalVoucherDiv(estimates.journalNo)">
																		<span class="tool-tip-span font-blue">{{estimates.journalNo}}</span>
																</a></span></td>
														</tr>
														
               <tr>
              <td class="width_20"> TERMINAL STEVE</td>
              <td class="width_30">
                <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>
               <div class="col-xs-6" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="estimates.termCost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" />
               </div>
               <div class="col-xs-6" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.termCost}}</label>
               </div>
              </td>
              <td class="width_20">Charter Remarks</td>
              <td class="width_30">
               <div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div>
               <div class="col-xs-10" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <textarea type="text" class="form-control input-sm" data-ng-model="estimates.termCostRemarks"></textarea>
               </div>
               <div class="col-xs-10" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.termCostRemarks}}</label>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{estimates.termApprovedDt}}</label>
			  </td>
             </tr>
             
             
             
               <tr>
              <td class="width_20"> Tally</td>
              <td class="width_30">
                <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>
               <div class="col-xs-6" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="estimates.tallyCost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" />
               </div>
               <div class="col-xs-6" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.tallyCost}}</label>
               </div>
              </td>
              <td class="width_20">Charter Remarks</td>
              <td class="width_30">
               <div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div>
               <div class="col-xs-10" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <textarea type="text" class="form-control input-sm" data-ng-model="estimates.tallyCostRemarks"></textarea>
               </div>
               <div class="col-xs-10" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.tallyCostRemarks}}</label>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{estimates.tallyApprovedDt}}</label>
			  </td>
             </tr>
             
             
              <tr>
              <td class="width_20"> Agency CRC</td>
              <td class="width_30">
                <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>
               <div class="col-xs-6" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="estimates.agencymCost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" />
               </div>
               <div class="col-xs-6" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.agencymCost}}</label>
               </div>
              </td>
              <td class="width_20">Charter Remarks</td>
              <td class="width_30">
               <div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div>
               <div class="col-xs-10" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <textarea type="text" class="form-control input-sm" data-ng-model="estimates.agencyCostRemarks"></textarea>
               </div>
               <div class="col-xs-10" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.agencyCostRemarks}}</label>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{estimates.agencyApprovedDt}}</label>
			  </td>
             </tr>
														 <tr>
              <td class="width_20">Tally</td>
              <td class="width_30">
                <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>
               <div class="col-xs-6" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="estimates.tallyCalCost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" />
               </div>
               <div class="col-xs-6" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.tallyCalCost}}</label>
               </div>
              </td>
              <td class="width_20">Charter Remarks</td>
              <td class="width_30">
               <div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div>
               <div class="col-xs-10" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <textarea type="text" class="form-control input-sm" data-ng-model="estimates.tallyCalCostRemarks"></textarea>
               </div>
               <div class="col-xs-10" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.tallyCalCostRemarks}}</label>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{estimates.tallyApprovedDt}}</label>
			  </td>
             </tr>
             
             <tr>
              <td class="width_20"> AGENCY CRC</td>
              <td class="width_30">
                <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>
               <div class="col-xs-6" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="estimates.agencycrcCalCost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" />
               </div>
               <div class="col-xs-6" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.agencycrcCalCost}}</label>
               </div>
              </td>
              <td class="width_20">Charter Remarks</td>
              <td class="width_30">
               <div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div>
               <div class="col-xs-10" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <textarea type="text" class="form-control input-sm" data-ng-model="estimates.agencycrcCalCostRemarks"></textarea>
               </div>
               <div class="col-xs-10" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.agencycrcCalCostRemarks}}</label>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{estimates.agencycrcApprovedDt}}</label>
			  </td>
             </tr>
													</tbody>
												</table>
											</div>
										</div>
									</div> -->
									<!-- <div class="table-responsive clear col-lg-11 div-center">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox" ng-model="otherAccountCheckAllAp"
														ng-click="otherCostApCheckAll()"></th>
													<th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="otherAccountCheckAllJv" ng-click="otherCostJvCheckAll()"></th>
													<th class="width_1"></th>
													<th colspan=1 class="width_13 text-center"
														ng-click="toggleBlock('otherBlock')">Dr.Account <span
														style="color: red;">*</span></th>
													<th colspan=1 class="width_13 text-center"
														ng-click="toggleBlock('otherBlock')">Dr.Sub Account</th>
													<th colspan=1 class="width_13 text-center"
														ng-click="toggleBlock('otherBlock')">Cr.Account<span
														style="color: red;">*</span></th>
													<th colspan=1 class="width_13 text-center"
														ng-click="toggleBlock('otherBlock')">Cr.Sub Account</th>
													<th colspan=1 class=" width_8 text-center"
														ng-click="toggleBlock('otherBlock')">Port<span
														style="color: red;">*</span></th>
													<th colspan=1 class="width_10 text-center"
														ng-click="toggleBlock('otherBlock')">Other Cost Total
														({{otherCostTotal | number:2}})</th>
													<th colspan=1 class="width_13 text-center"
														ng-click="toggleBlock('otherBlock')">Other Remarks <span
														style="color: red;">*</span></th>
													<th colspan=1 class="width_13 text-center"
														ng-click="toggleBlock('otherBlock')">Approved Date</th>
													<th colspan=1 class="width_13 text-center"
														ng-click="toggleBlock('otherBlock')">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="otherBlock">
											<table class="table table-striped b-t b-light">
												<tbody ng-repeat="(trIndex, row) in estimates.otherCostList"
													ng-controller="tableCtrl"
													ng-if="row.journalNo!=null && row.journalNo!=''">
													<tr>
														<td classs="width_5"
															style="padding-right: 4% !important; padding-left: 1% !important;"><input
															type="checkbox" ng-model="row.otheraccountcheckap"
															disabled="disabled"></td>
														 <td classs="width_5" style="padding-right: 4% !important; padding-left: 1% !important;" ng-if="estimates.activity!='OWN OPERATING SHIPS'"><input type="checkbox" ng-model="row.otheraccountcheck"
               disabled="disabled"></td>
														<td class="width_1"><label class="i-checks m-b-none">
																<input type="checkbox" ng-model="row.select"
																disabled="disabled"><i></i>
														</label></td>
														<td class="width_16"><label
															class="col-md-1 control-label ">{{row.accountHeadName}}</label></td>
														<td class="width_16"><label
															class="col-md-1 control-label ">{{row.drSubAccountCode}}</label></td>
														<td class="width_16"><label
															class="col-md-1 control-label ">{{row.crAccountHeadName}}</label></td>
														<td class="width_16"><label
															class="col-md-1 control-label ">{{row.crSubAccountCode}}</label></td>
														<td class="width_10">
															<div class="row">
																<div class="col-xs-12">
																	<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
																</div>
															</div>
														</td>
														<td class="width_10">
															<div class="row">
																<div class="col-xs-10">
																	<label class="form-control input-sm text-right"">{{row.bcAmount | number:3}}</label>
																</div>
															</div>
														</td>
														<td class="width_13">
															<div class="row">
																<div class="col-xs-12">
																	<label class="col-md-1 control-label ">{{row.otherRemarks}}</label>
																</div>
															</div>
														</td>
														<td class="width_13">
															<div class="row">
																<div class="col-xs-12">
																	<label class="col-md-1 control-label ">{{row.approvedDt}}</label>
																</div>
															</div>
														</td>
														<td class="width_13">
															<div class="row">
																<div class="col-xs-12">
																	<span><a class="col-md-1 control-label"
																		style="color: blue;"
																		ng-click="printJournalVoucherDiv(row.journalNo"> <span
																			class="tool-tip-span font-blue">{{row.journalNo}}</span>
																	</a></span>
																</div>
															</div>
														</td>
													</tr>
												</tbody>
												<tbody ng-repeat="(trIndex, row) in estimates.otherCostList"
													ng-controller="tableCtrl"
													ng-if="row.journalNo==null || row.journalNo==''">
													<tr>
														<td classs="width_5"
															style="padding-right: 5% !important; padding-left: 1% !important;"><input
															type="checkbox" ng-model="row.otheraccountcheckap"></td>
														<td classs="width_5"
															style="padding-right: 5% !important; padding-left: 1% !important;"
															ng-if="estimates.activity!='OWN OPERATING SHIPS'"><input
															type="checkbox" ng-model="row.otheraccountcheck"></td>
														<td><label class="i-checks m-b-none"> <input
																type="checkbox" ng-model="row.select"><i></i></label></td>
														<td class="width_15"><selectivity list="accountList"
																property="row.accountHeadCode"
																id="accountHeadCode{{trIndex}}" object="account"
																ng-model="row.accountHeadCode"
																name="accountHeadCode{{trIndex}}" validation="required"
																friendly-name="{{ 'Row' + $index + '(Dr Account Head)'}}"
																form-name="estimatesForm"></selectivity></td>
														<td class="width_16">
															<div class="col-xs-12" ng-if="!row.drIsSubAccountCode">
																<selectivity list="row.drSubAccountCodeList"
																	property="row.drSubAccountCode"
																	id="drSubAccountCode{{trIndex}}"
																	ng-model="row.drSubAccountCode"
																	name="txtSubAccountCode{{trIndex}}"
																	friendly-name="{{ 'Row' + $index + '(Dr.Sub Account Code)'}}"
																	form-name="estimatesForm"
																	disabled="!row.drIsSubAccountCode"> </selectivity>
															</div>
															<div class="col-xs-12" ng-if="row.drIsSubAccountCode">
																<selectivity list="row.drSubAccountCodeList"
																	property="row.drSubAccountCode"
																	id="txtSubAccountCode{{trIndex}}"
																	ng-model="row.drSubAccountCode" validation="required"
																	name="txtSubAccountCode{{trIndex}}"
																	friendly-name="{{ 'Row' + $index + '(Dr.Sub Account Code)'}}"
																	form-name="estimatesForm"> </selectivity>
															</div>
														</td>
														<td class="width_16"><selectivity list="accountList"
																property="row.crAccountHeadCode"
																id="crAccountHeadCode{{trIndex}}" object="account"
																ng-model="row.crAccountHeadCode"
																name="crAccountHeadCode{{trIndex}}"
																validation="required"
																friendly-name="{{ 'Row' + $index + '(Cr Account Head)'}}"
																form-name="estimatesForm"></selectivity></td>
														<td class="width_16">
															<div class="col-xs-12" ng-if="!row.crIsSubAccountCode">
																<selectivity list="row.crSubAccountCodeList"
																	property="row.crSubAccountCode"
																	id="crSubAccountCode{{trIndex}}"
																	ng-model="row.crSubAccountCode"
																	name="txtSubAccountCode{{trIndex}}"
																	friendly-name="{{ 'Row' + $index + '(Cr. Sub Account Code)'}}"
																	form-name="estimatesForm"
																	disabled="!row.crIsSubAccountCode"> </selectivity>
															</div>
															<div class="col-xs-12" ng-if="row.crIsSubAccountCode">
																<selectivity list="row.crSubAccountCodeList"
																	property="row.crSubAccountCode"
																	id="txtSubAccountCode{{trIndex}}"
																	ng-model="row.crSubAccountCode" validation="required"
																	name="txtSubAccountCode{{trIndex}}"
																	friendly-name="{{ 'Row' + $index + '(Cr.Sub Account Code)'}}"
																	form-name="estimatesForm"> </selectivity>
															</div>
														</td>
														<td class="width_10">
															<div class="row">
																<div class="col-xs-10">
																	<selectivity list="portList" ng-model="row.port"
																		property="row.port" id="port{{trIndex}}"
																		validation="required"
																		friendly-name="{{ 'Row' + $index + '(port)'}}"
																		name="{{ 'Row' + $index + '(port)'}}"
																		form-name="estimatesForm"></selectivity>
																</div>
															</div>
														</td>
														<td>
                    <div class="row">
                       <div class="col-xs-12">
                         <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
                         validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" readonly>
                          <selectivity list="currencyList" ng-model="row.currency" property="row.currency" id="currency{{trIndex}}" object="currency"
                          validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" name="{{ 'Row' + $index + '(Currency)'}}" form-name = "estimatesForm" ></selectivity>
                    </div>
                   </div>
                  </td>
                  <td> <div class="row">
                       <div class="col-xs-12">
                         <input type="text" class="form-control input-sm" id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"
                         name="exchangeRate{{trIndex}}"  ng-keyup ="calculateExchangeRateOnDtlTbl(row.exchangeRate,trIndex,row)"
                         validation="required" friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}">
                    </div>
                   </div>
                  </td>
														<td> <div class="row">
                       <div class="col-xs-12">
                         <input type="text" class="form-control input-sm" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                         ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)"
                         validation="numeric|required" ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
                    </div>
                   </div>
                  </td>
														<td class="width_11">
															<div class="row">
																<div class="col-xs-10">
																	<input type="text" class="form-control input-sm"
																		id="bcAmount{{trIndex}}" ng-model="row.bcAmount"
																		name="bcAmount{{trIndex}}"
																		validation="numeric|required"
																		ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01"
																		ng-keyup="totalCal('','all')"
																		friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" format-number>
																</div>
															</div>
														</td>
														<td class="width_15">
															<div class="row">
																<div class="col-xs-12">
																	<input type="text" class="form-control input-sm"
																		id="otherRemarks{{trIndex}}"
																		ng-model="row.otherRemarks"
																		name="otherRemarks{{trIndex}}">
																</div>
															</div>
														</td>
														<td class="width_13">
															<div class="row">
																<div class="col-xs-12">
																	<span><a class="col-md-1 control-label"
																		style="color: blue;"
																		ng-click="printJournalVoucherDiv(row.journalNo"> <span
																			class="tool-tip-span font-blue">{{row.journalNo}}</span>
																	</a></span>
																</div>
															</div>
														</td>
													</tr>
												</tbody>
											</table>
											<div class="padding-right-5">
												<div class="col-md-4">
													<button ng-click="addRow(estimates.otherCostList)"
														class="btn btn-sm btn-info" tooltip="Add Row"
														type="button">
														<i class="fa fa-plus"></i>
													</button>
													<button ng-click="removeRow(estimates.otherCostList)"
														class="btn btn-sm btn-danger" type="button"
														tooltip="Delete">
														<i class="fa  fa-trash-o"></i>
													</button>
												</div>
											</div>
										</div>
									</div> -->
								</div>
								
								
								
								
								
								
								
								
								
								
								
								<!-- PORT WISE BUNKER CONSUMPTION VLSFO -->
									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="portWiseVlsfoTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.portWiseVlsfoCheckAp"
														ng-click="portWiseVlsfoApCheckAll()">
													</th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('portWiseVlsfoBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portWiseVlsfoBlock')">Bunker Cost VSLFO Total ({{portWiseVlsfoTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portWiseVlsfoBlock')">Approved Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portWiseVlsfoBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="portWiseVlsfoBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.portWiseVlsfoList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bunker_cost > 0">
														<td class="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo || row.bunkercost_approved"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bunker_cost"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right" style="background-color:#eee">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks" ng-disabled="row.bunkercost_approved"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->

									<!-- PORT WISE BUNKER CONSUMPTION LSMGO -->
									<!-- <div class="table-responsive clear col-lg-9 div-center"
										ng-if="portWiseLsmgoTotal > 0">
										<table
											class="table table-striped b-t b-light toggleBlock-currsor">
											<thead>
												<tr>
													<th class="width_5">Actual Posting<input
														type="checkbox"
														ng-model="estimates.portWiseLsmgoCheckAp"
														ng-click="portWiseLsmgoApCheckAll()">
													</th>
													<th colspan=1 class="width_8 text-center"
														ng-click="toggleBlock('portWiseLsmgoBlock')">Port</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portWiseLsmgoBlock')">Bunker Cost LSMGO Total ({{portWiseLsmgoTotal | number:3}})</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portWiseLsmgoBlock')">Approved Estimate</th>
													<th colspan=1 class="width_20 text-center"
														ng-click="toggleBlock('portWiseLsmgoBlock')">Remarks</th>
													<th class="width_15">Approved Date</th>
													<th class="width_15">Approved JVPR No</th>
												</tr>
											</thead>
										</table>
										<div id="portWiseLsmgoBlock">
											<table class="table table-striped b-t b-light">
												<tbody
													ng-repeat="(trIndex, row) in estimates.portWiseLsmgoList"
													ng-controller="tableCtrl">
													<tr ng-if="row.bunker_cost > 0">
														<td class="width_5"><input type="checkbox"
															ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo || row.bunkercost_approved"></td>
														<td class="width_10">
															<div class="col-xs-6">
																<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10">
																<input type="text"
																	class="form-control input-sm text-right"
																	data-ng-model="row.bunker_cost"
																	ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-10"
																ng-if="row.journalNo==null || row.journalNo==''">
																<label class="form-control input-sm text-right">-</label>
															</div>
															<div class="col-xs-10"
																ng-if="row.journalNo!=null && row.journalNo!=''">
																<label class="form-control input-sm text-right" style="background-color:#eee">{{row.bcAmountApproved | number:3}}</label>
															</div>
														</td>
														<td class="width_20">
															<div class="col-xs-20">
																<textarea type="text" class="form-control input-sm"
																	data-ng-model="row.otherRemarks" ng-disabled="row.bunkercost_approved"></textarea>
															</div>
														</td>
														<td class="width_15"><label
															class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
														</td>
														<td class="width_15"><span><a
																class="col-md-1 control-label" style="color: blue;"
																ng-click="printJournalVoucherDiv(row.journalNo)"> <span
																	class="tool-tip-span font-blue">{{row.journalNo}}</span>
															</a></span></td>
													</tr>
												</tbody>
											</table>
										</div>
									</div> -->
								
								
								
								<div class="padding-right-5 col-md-10 pull-right">
									<div class="form-group">
										<label class="col-md-4 control-label bold">Total</label>
										<div class="col-md-2">
											<input type="text" class="form-control input-sm text-right"
												data-ng-model="estimatesTotal" ng-disabled="isdisabled" format-number/>
										</div>
									</div>
								</div>
						</div>
						<div class="form-actions">
							<span ng-if="voyageClose!='Y'" style="color: red">* Voyage is not closed, but unapproved Port Wise Bunker Cost and Port Wise Charter Hire Cost can be approved .</span>
						</div>
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 text-center">
									
									<button ng-model="approve" class="btn btn-success"
										ng-if="voyageCostingStatus=='Y' && voyageClose=='Y'"
										id="approvebutton"
										ng-click="openDatePopup('Approve','saveapprove')">
										<i class="fa fa-save"></i> Approve
									</button> 

									<!--  <button ng-model="approve" ng-if=" (estimates.status=='PA' || estimates.status=='A') && estimates.activity!='OWN OPERATING SHIPS'" class="btn btn-success" class="btn btn-success"
          ng-click="openDatePopup('Approve','jvpost')">
          <i class="fa fa-save"></i> JV Cost Account Posting
         </button> -->
									<button ng-model="add" class="btn btn-success" ng-if="!isEdit"
										class="btn btn-success" ng-click="openDatePopup('','save')">
										<i class="fa fa-save"></i> Save
									</button>
									<button class="btn btn-success" type="button" ng-if="isEdit"
										ng-click="openDatePopup('','save')">
										<i class="fa fa-save"></i> Update
									</button>
									<button class="btn btn-danger" type="reset"
										class="btn btn-success" ng-click="cancel()">
										<i class="fa fa-close"></i> Cancel
									</button>
								</div>
							</div>
						</div>

						</form>
				</div>
				</article>
		</div>
		</section>
	</div>
</div>
</div>
<script type="text/ng-template" id="estimateacctposting">  
 
<div class="wrapper-md">
  <div class="panel-body float-left padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
     <fieldset>
      <legend>JV Date </legend>
      <div class="form-group">
             <label class="col-md-2 control-label line-height-30">JV Date<span style="color:red;"> *</span></label>
             <div class="col-md-3">
                <div class="input-group input-append date" id="estimate_approve_Date">
                 <input type="text" class="form-control input-sm" name="approvedDt" id="approvedDt"
                 ng-model="estimates.jvDate" placeholder='dd/mm/yyyy' />
                 <span class="input-group-addon add-on">
                   <span class="glyphicon glyphicon-calendar"></span>
                 </span>
              </div>
             </div>
          </div>
        
     </fieldset>
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
      <button class="btn btn-danger" ng-click="closePopup()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="portWiseBunkerPopupTemplate">
	<div class="panel panel-default panel-default-form m-b-none" style="border: none; box-shadow: none;">
		<!-- Popup Header with Dynamic Title and Close Icon -->
		<div class="panel-heading panel-heading-form font-bold" style="display: flex; justify-content: space-between; align-items: center; font-size: 16px; padding: 10px 15px;">
			<span>Bunker Cost - {{currentBunkerType}}</span>
			<i class="fa fa-times text-danger" style="cursor: pointer; font-size: 20px;" ng-click="closeBunkerPopup()" title="Close"></i>
		</div>
		
		<!-- Popup Body (Added scrollbar logic so it doesn't overflow the screen) -->
		<div class="panel-body" style="max-height: 75vh; overflow-y: auto;">
			<div class="row">
				
				<!-- PORT WISE BUNKER CONSUMPTION VLSFO (Only shows if currentBunkerType is VLSFO) -->
				<div class="table-responsive clear col-lg-12" ng-if="currentBunkerType == 'VLSFO' && portWiseVlsfoTotal > 0">
					<table class="table table-striped b-t b-light toggleBlock-currsor">
						<thead>
							<tr>
								<th class="width_5">Actual Posting<input
									type="checkbox"
									ng-model="estimates.portWiseVlsfoCheckAp"
									ng-click="portWiseVlsfoApCheckAll()">
								</th>
								<th colspan=1 class="width_8 text-center"
									ng-click="toggleBlock('portWiseVlsfoBlock')">Port</th>
								<th colspan=1 class="width_20 text-center"
									ng-click="toggleBlock('portWiseVlsfoBlock')">Bunker Cost VSLFO Total ({{portWiseVlsfoTotal | number:3}})</th>
								<th colspan=1 class="width_20 text-center"
									ng-click="toggleBlock('portWiseVlsfoBlock')">Approved Estimate</th>
								<th colspan=1 class="width_20 text-center"
									ng-click="toggleBlock('portWiseVlsfoBlock')">Remarks</th>
								<th class="width_15">Approved Date</th>
								<th class="width_15">Approved JVPR No</th>
							</tr>
						</thead>
					</table>
					<div id="portWiseVlsfoBlock">
						<table class="table table-striped b-t b-light">
							<tbody ng-repeat="(trIndex, row) in estimates.portWiseVlsfoList" ng-controller="tableCtrl">
								<tr ng-if="row.bunker_cost > 0">
									<td class="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo || row.bunkercost_approved"></td>
									<td class="width_10">
										<div class="col-xs-6">
											<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
										</div>
									</td>
									<td class="width_20">
										<div class="col-xs-10">
											<input type="text" class="form-control input-sm text-right" data-ng-model="row.bunker_cost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
										</div>
									</td>
									<td class="width_20">
										<div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
											<label class="form-control input-sm text-right">-</label>
										</div>
										<div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
											<label class="form-control input-sm text-right" style="background-color:#eee">{{row.bcAmountApproved | number:3}}</label>
										</div>
									</td>
									<td class="width_20">
										<div class="col-xs-20">
											<textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks" ng-disabled="row.bunkercost_approved"></textarea>
										</div>
									</td>
									<td class="width_15"><label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label></td>
									<td class="width_15"><span><a class="col-md-1 control-label" style="color: blue;" ng-click="printJournalVoucherDiv(row.journalNo)"> <span class="tool-tip-span font-blue">{{row.journalNo}}</span></a></span></td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>

				<!-- PORT WISE BUNKER CONSUMPTION LSMGO (Only shows if currentBunkerType is LSMGO) -->
				<div class="table-responsive clear col-lg-12" ng-if="currentBunkerType == 'LSMGO' && portWiseLsmgoTotal > 0">
					<table class="table table-striped b-t b-light toggleBlock-currsor">
						<thead>
							<tr>
								<th class="width_5">Actual Posting<input
									type="checkbox"
									ng-model="estimates.portWiseLsmgoCheckAp"
									ng-click="portWiseLsmgoApCheckAll()">
								</th>
								<th colspan=1 class="width_8 text-center" ng-click="toggleBlock('portWiseLsmgoBlock')">Port</th>
								<th colspan=1 class="width_20 text-center" ng-click="toggleBlock('portWiseLsmgoBlock')">Bunker Cost LSMGO Total ({{portWiseLsmgoTotal | number:3}})</th>
								<th colspan=1 class="width_20 text-center" ng-click="toggleBlock('portWiseLsmgoBlock')">Approved Estimate</th>
								<th colspan=1 class="width_20 text-center" ng-click="toggleBlock('portWiseLsmgoBlock')">Remarks</th>
								<th class="width_15">Approved Date</th>
								<th class="width_15">Approved JVPR No</th>
							</tr>
						</thead>
					</table>
					<div id="portWiseLsmgoBlock">
						<table class="table table-striped b-t b-light">
							<tbody ng-repeat="(trIndex, row) in estimates.portWiseLsmgoList" ng-controller="tableCtrl">
								<tr ng-if="row.bunker_cost > 0">
									<td class="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo || row.bunkercost_approved"></td>
									<td class="width_10">
										<div class="col-xs-6">
											<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
										</div>
									</td>
									<td class="width_20">
										<div class="col-xs-10">
											<input type="text" class="form-control input-sm text-right" data-ng-model="row.bunker_cost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
										</div>
									</td>
									<td class="width_20">
										<div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
											<label class="form-control input-sm text-right">-</label>
										</div>
										<div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
											<label class="form-control input-sm text-right" style="background-color:#eee">{{row.bcAmountApproved | number:3}}</label>
										</div>
									</td>
									<td class="width_20">
										<div class="col-xs-20">
											<textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks" ng-disabled="row.bunkercost_approved"></textarea>
										</div>
									</td>
									<td class="width_15"><label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label></td>
									<td class="width_15"><span><a class="col-md-1 control-label" style="color: blue;" ng-click="printJournalVoucherDiv(row.journalNo)"> <span class="tool-tip-span font-blue">{{row.journalNo}}</span></a></span></td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>
			</div>

			<div class="row m-t-sm">
				<div class="col-sm-12 text-center">        
					<button class="btn btn-success" type="button" 
        ng-click="approveBunkerFromPopup()"
        ng-disabled="(currentBunkerType == 'VLSFO' && ((estimates.jvNoVLSFO && getUniqueValues(estimates.portWiseVlsfoList, 'journalNo').length === 0) || !hasUnapprovedPorts(estimates.portWiseVlsfoList))) || 
                     (currentBunkerType == 'LSMGO' && ((estimates.jvNoLSMGO && getUniqueValues(estimates.portWiseLsmgoList, 'journalNo').length === 0) || !hasUnapprovedPorts(estimates.portWiseLsmgoList)))">
    <i class="fa fa-save"></i> Approve
</button>
					<button class="btn btn-danger" type="button" ng-click="closeBunkerPopup()">
						<i class="fa fa-close"></i> Cancel
					</button>           
				</div>
			</div>
		</div>
	</div>
</script>

<script type="text/ng-template" id="portWiseCharterHirePopupTemplate">
	<div class="panel panel-default panel-default-form m-b-none" style="border: none; box-shadow: none;">
		<div class="panel-heading panel-heading-form font-bold" style="display: flex; justify-content: space-between; align-items: center; font-size: 16px; padding: 10px 15px;">
			<span>Port Wise Charter Hire Cost</span>
			<i class="fa fa-times text-danger" style="cursor: pointer; font-size: 20px;" ng-click="closeCharterHirePopup()" title="Close"></i>
		</div>
		
		<div class="panel-body" style="max-height: 75vh; overflow-y: auto;">
			<div class="row">
				<div class="table-responsive clear col-lg-12" ng-if="portWiseCharterHireTotal > 0">
					<table class="table table-striped b-t b-light toggleBlock-currsor">
						<thead>
							<tr>
								<th class="width_5">Actual Posting<input
									type="checkbox"
									ng-model="estimates.portWiseCharterHireCheckAp"
									ng-click="portWiseCharterHireApCheckAll()">
								</th>
								<th colspan="1" class="width_8 text-center">Port</th>
								<th colspan="1" class="width_20 text-center">Charter Hire Cost Total ({{portWiseCharterHireTotal | number:3}})</th>
								<th colspan="1" class="width_20 text-center">Approved Estimate</th>
								<th colspan="1" class="width_20 text-center">Remarks</th>
								<th class="width_15">Approved Date</th>
								<th class="width_15">Approved JVPR No</th>
							</tr>
						</thead>
					</table>
					<div>
						<table class="table table-striped b-t b-light">
							<tbody ng-repeat="(trIndex, row) in estimates.portWiseCharterHireCost" ng-controller="tableCtrl">
								<tr ng-if="row.ch_cost > 0">
									<td class="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap" ng-disabled="row.journalNo"></td>
									<td class="width_10">
										<div class="col-xs-6">
											<label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
										</div>
									</td>
									<td class="width_20">
										<div class="col-xs-10">
											<input type="text" class="form-control input-sm text-right" data-ng-model="row.ch_cost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" format-number/>
										</div>
									</td>
									<td class="width_20">
										<div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
											<label class="form-control input-sm text-right">-</label>
										</div>
										<div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
											<label class="form-control input-sm text-right" style="background-color:#eee">{{row.bcAmountApproved | number:3}}</label>
										</div>
									</td>
									<td class="width_20">
										<div class="col-xs-20">
											<textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks" ng-disabled="row.journalNo"></textarea>
										</div>
									</td>
									<td class="width_15"><label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label></td>
									<td class="width_15"><span><a class="col-md-1 control-label" style="color: blue;" ng-click="printJournalVoucherDiv(row.journalNo)"> <span class="tool-tip-span font-blue">{{row.journalNo}}</span></a></span></td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>
			</div>

			<div class="row m-t-sm">
				<div class="col-sm-12 text-center">        
					<button class="btn btn-success" type="button" 
        ng-click="approveCharterHireFromPopup()"
        ng-disabled="estimates.jvNoCH && getUniqueValues(estimates.portWiseCharterHireCost, 'journalNo').length === 0 || !hasUnapprovedPorts(estimates.portWiseCharterHireCost)">
	<i class="fa fa-save"></i> Approve
</button>
					<button class="btn btn-danger" type="button" ng-click="closeCharterHirePopup()">
						<i class="fa fa-close"></i> Cancel
					</button>           
				</div>
			</div>
		</div>
	</div>
</script>