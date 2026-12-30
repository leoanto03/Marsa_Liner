<style type="text/css">
input[type=number]::-webkit-inner-spin-button, input[type=number]::-webkit-outer-spin-button
	{
	-webkit-appearance: none;
	margin: 0;
}
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	max-width: 75% !important;
	width: 70% !important;
	bottom: 60px !important;
	margin: 2 auto !important;
}
table {
  font-family: arial, sans-serif;
  border-collapse: collapse;
  width: 100%;
}

td, th {
  border: 1px solid #dddddd;
  text-align: left;
  padding: 8px;
}
th {
  background: #42a5f594;
}

tr:nth-child(even) {
  background-color: #dddddd;
}
.centerAlign {
  margin-left: auto;
  margin-right: auto;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST"
			name="generateGeneralInvSwap" novalidate>
						<div class="row book-widget-row">
							<div class="col-sm-12">
								<div class="col-sm-3">
									<div class="form-group">
										<label class="col-md-4 control-label p-l-0"> Company <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-8">
											<label class="control-label">{{phcinvoiceObj.company}}</label>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-4 control-label">Pol </label>
										<div class="col-md-8">
											<label class="control-label">{{phcinvoiceObj.pol}}</label>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-4 control-label">BL No. </label>
										<div class="col-md-8">
											<label class="control-label">{{phcinvoiceObj.blNo}}</label>
										</div>
									</div>

								</div>
								<div class="col-sm-3">
									<div class="form-group">
										<label class="col-md-4 control-label">Inv Date</label>
										<div class="col-md-8">
											<label class="control-label">{{phcinvoiceObj.invoiceDate}}</label>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-4 control-label">Pot </label>
										<div class="col-md-8">
											<label class="control-label">{{phcinvoiceObj.pot}}</label>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-4 control-label">Currency</label>
										<div class="col-md-8">
											<label class="control-label">{{phcinvoiceObj.currencyCode}}</label>
										</div>
									</div>
								</div>
								<div class="col-sm-3">
									<div class="form-group ">
										<label class="col-md-4 control-label">Vessel <span
											style="color: red;"> *</span></label>
										<div class="col-md-8">
											<label class="control-label">{{phcinvoiceObj.vessel}}</label>
										</div>
									</div>

									<div class="form-group ">
										<label class="col-md-4 control-label">Pod <span
											style="color: red;"> *</span></label>
										<div class="col-md-8">
											<label class="control-label">{{phcinvoiceObj.pod}}</label>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-4 control-label">Ex Rate<span
											style="color: red;"> *</span></label>
										<div class="col-md-8">
											<input type="text" class="form-control input-sm"
												id="exchangeRate" name="exchangeRate" validation="required"
												friendly-name="Exchange Rate"
												data-ng-model="phcinvoiceObj.exchangeRate"
												data-ng-change="exchageratePHChdr(phcinvoiceObj.exchangeRate)" />
										</div>
									</div>

								</div>
								<div class="col-sm-3">
									<div class="form-group ">
										<label class="col-md-4 control-label">Voyage <span
											style="color: red;"> *</span></label>
										<div class="col-md-8">
											<label class="control-label">{{phcinvoiceObj.voyage}}</label>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-4 control-label p-l-0">Customer </label>
										<div class="col-md-8">
											<label class="padding-top-5">{{phcinvoiceObj.customer}}</label>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-4 control-label">Leg </label>
										<div class="col-md-8">
											<label class="control-label">{{phcinvoiceObj.flag}}</label>
										</div>
									</div>
								</div>
							</div>
							<div class="col-sm-12">
								<div class="col-sm-3">
									<div class="form-group ">
										<label class="col-md-4 control-label">Shipment</label>
										<div class="col-md-8">
											<label class="control-label">{{phcinvoiceObj.shipment}}</label>
										</div>
									</div>
								</div>
								<div class="col-sm-3">
									<div class="form-group">
										<label class="col-md-4 control-label">Payer <span
											style="color: red;"> *</span></label>
										<div class="col-md-8">
											<label>{{phcinvoiceObj.acctName}}</label>
										</div>
									</div>
								</div>
							</div>
							</div>
							<div class="">
								<table class="table table-striped b-t b-light">
									<thead>
										<tr>
											<th colspan=1 class="width_1"></th>
											<th colspan=1 class="width_13 text-center">Account Head<span
												style="color: red;"> *</span></th>
<!-- 											<th colspan=1 class="width_10 text-center">Service<span -->
<!-- 												style="color: red;"> *</span></th> -->
											<th colspan=1 class="width_10 text-center">Con. Type<span
												style="color: red;"> *</span></th>
											<th colspan=1 class="width_10 text-center">Rate<span
												style="color: red;"> *</span></th>
											<th colspan=1 class="width_10 text-center">No of Con.<span
												style="color: red;"> *</span></th>
											<th colspan=1 class="width_10 text-center">TC Amt<span
												style="color: red;"> *</span></th>
											<th colspan=1 class=" width_10 text-center">BC
												Amt({{companyCurrency}})<span style="color: red;"> *</span>
											</th>
											<th colspan=1 class="width_1"></th>
										</tr>
									</thead>
									<tbody
										data-ng-repeat="(trIndex, row) in phcinvoiceObj.credittables" >
										<tr>
											<td><label class="i-checks m-b-none"> <input
													type="checkbox" data-ng-model="row.select"
													id="section{{trIndex}}"
													data-ng-click="tcAmountCalculation(row.select,trIndex)"><i></i></label></td>
											<td>
												<div class="row">
													<div class="col-xs-12">															
															<input type="text" class="form-control input-sm" 
															data-ng-model="row.crdtlAccountHead" name="accountHeadCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '((Account Head)'}}" disabled />
													</div>
												</div>
											</td>
<!-- 											<td> -->
<!-- 												<div class="row"> -->
<!-- 													<div class="col-xs-12"> -->
<!-- 														<selectivity list="serviceList" property="row.service" -->
<!-- 															id="service{{trIndex}}" object="service" -->
<!-- 															ng-model="row.service" name="service{{trIndex}}" -->
<!-- 															friendly-name="{{ 'Row' + $index + '(Service)'}}" -->
<!-- 															form-name="phcinvoiceForm" disabled=true></selectivity> -->
<!-- 													</div> -->
<!-- 												</div> -->
<!-- 											</td> -->

											<td>
												<div class="row">
													<div class="col-xs-12">															
															<input type="text" class="form-control input-sm"
															name="conType" data-ng-model="row.conType"
															name="conType{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(ConType)'}}" disabled />
													</div>
												</div>
											</td>
											<td class="width_10">
												<div class="row">
													<div class="col-xs-12">
														<input type="text" class="form-control input-sm"
															name="conRate" data-ng-model="row.conRate"
															name="conRate{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Rate)'}}" disabled />
													</div>
												</div>
											</td>

											<td class="width_10">
												<div class="row">
													<div class="col-xs-12">
														<input type="text" class="form-control input-sm"
															name="noOfCon" data-ng-model="row.noOfCon"
															data-ng-keyup="rateCalculation(row.noOfCon,trIndex,row)"
															name="noOfCon{{trIndex}}"
															data-friendly-name="{{ 'Row' + $index + '(No Of Con)'}}"
															disabled />
													</div>
												</div>
											</td>
											<td>
												<div class="row">
													<div class="col-xs-12">
														<span data-ng-if="row.select !== 'false'"> <input
															type="text" class="form-control input-sm" name="tcamount"
															data-ng-model="row.tcamount"
															data-ng-keyup="bcamountCalculation(row.tcamount,trIndex,row)"
															name="tcAmount{{trIndex}}" validation="numeric|required"
															data-ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01"
															friendly-name="{{ 'Row' + $index + '(TC Amount)'}}"
															disabled />
														</span> <span data-ng-if="row.select === 'false'"><input
															type="text" class="form-control input-sm" name="tcamount"
															data-ng-model="row.tcamount" disabled /></span>
													</div>
												</div>
											</td>
											<td>
												<div class="row">
													<div class="col-xs-12">
														<span data-ng-if="row.select !== 'false'"> <input
															type="text" class="form-control input-sm"
															data-ng-model="row.bcamount"
															data-ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01"
															data-ng-keyup="tcamountCalculation(row.bcamount,trIndex,row)"
															name="bcamount{{trIndex}}" validation="numeric|required"
															data-ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/"
															friendly-name="{{ 'Row' + $index + '(BC Amount)'}}"
															disabled />
														</span> <span data-ng-if="row.select === 'false'"> <input
															type="text" class="form-control input-sm"
															data-ng-model="row.bcamount" name="bcamount{{trIndex}}"
															disabled />
														</span>
													</div>
												</div>
											</td>

										</tr>
									</tbody>
								</table>
							<!-- /table-responsive -->
							<div class="row">
								<div class="col-sm-12">
									<div class="form-group pull-right">

										<label class="col-md-3 control-label">Total TC Amt</label>
										<div class="col-md-3">
											<input type="text" class="form-control input-sm"
												name="totalTCAmount"
												data-ng-model="phcinvoiceObj.totalTCAmount"
												data-ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01"
												disabled />
										</div>

										<label class="col-md-3 control-label">Total BC Amt</label>
										<div class="col-md-3">
											<input type="text" class="form-control input-sm"
												name="totalBCAmount"
												data-ng-model="phcinvoiceObj.totalBCAmount"
												data-ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01"
												disabled />
										</div>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="col-sm-12 col-md-12 col-lg-12">
									<div class="content">
										<div class="form-actions">
											<div class="row">
												<div class="col-md-12">
													<button id="saveInvoice" class="btn btn-success"
														type="button" data-ng-click="save()">
														<i class="fa fa-save"></i> Generate THC
													</button>
													<button class="btn btn-danger"
														data-ng-click="cancelTopendingList()" type="button">
														<i class="fa fa-arrow-left"></i> Cancel
													</button>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						</form>
				</div>
			</div>