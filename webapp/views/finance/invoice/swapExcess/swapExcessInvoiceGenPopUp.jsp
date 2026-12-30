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
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Company<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
											name="companyCode" ng-model="generalinv.companyCode"
											id="companyCode"  friendly-name="company Code" readonly/>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5">Invoice
										Date<span style="color: red;">*</span>
									</label>
									<div class="col-md-7" ng-if="!viewFlag">
										<ng-bs3-datepicker data-ng-model="generalinv.invoiceDate"
											id="InvoiceDate" name="InvoiceDate"
											friendly-name="Invoice Date" validation="required" />
									</div>
									<div class="col-md-7" ng-if="viewFlag">
											<input type="text" class="form-control input-sm text-right"
											name="InvoiceDate" ng-model="generalinv.invoiceDate"
											id="InvoiceDate"  friendly-name="Invoice Date" readonly/>
									</div>
								</div>
							</div>
							
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">POL</label>
									<div class="col-md-7">
											<input type="text" class="form-control input-sm text-right"
											name="pol" ng-model="generalinv.pol"
											id="pol"  friendly-name="Pol" readonly/>
									</div>
								</div>
							</div>					 
						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Vessel<span
										style="color: red;"></span></label>
									<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
											name="vesselName" ng-model="generalinv.vessel"
											id="vesselName"  friendly-name="Vessel Name" readonly/>
									</div>
								</div>
							</div>
							<div class="col-md-4"  >
								<div class="form-group">
									<label class="col-md-5 control-label">Voyage<span
										style="color: red;"></span></label>
									<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
											name="voyage" ng-model="generalinv.voyage"
											id="voyage"  friendly-name="Voyage" readonly/>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">POD</label>
									<div class="col-md-7">
											<input type="text" class="form-control input-sm text-right"
											name="pod" ng-model="generalinv.pod"
											id="pod"  friendly-name="Pod" readonly/>
									</div>
								</div>
							</div>


						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Customer<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
									<textarea data-ng-model="generalinv.customerName"
										id="customer" name="customer" style="height: 48px;font-size: unset;"
										class="form-control custom-scroll width_100 textareath"
										rows="2" friendly-name="Customer" readonly>
                                    </textarea>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Payer<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
									<textarea data-ng-model="generalinv.payerName" id="payer"
										name="payer" style="height: 48px;font-size: unset;"
										class="form-control custom-scroll width_100 textareath"
										rows="2" friendly-name="Payer" readonly>
                                    </textarea>
									</div>
								</div>
							</div>
							
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">FPOD</label>
									<div class="col-md-7">
												<input type="text" class="form-control input-sm text-right"
											name="fpod" ng-model="generalinv.fpod"
											id="fpod"  friendly-name="Fpod" readonly/>
									</div>
								</div>
								
						
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Currency<span
										style="color: red;">*</span></label>
										<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
											name="currency" ng-model="generalinv.currency"
											id="currency"  friendly-name="Currency" readonly/>
											</div>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Exchange Rate <span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="exchangerate" ng-model="generalinv.exchangeRate"
											id="exchangerate" 
											friendly-name="Exchange Rate" readonly/>
									</div>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Subject</label>
									<div class="col-md-7">
									<textarea data-ng-model="generalinv.subject" id="subject"
										name="subject" style="height: 48px;font-size: unset;"
										class="form-control custom-scroll width_100 textareath"
										rows="2" friendly-name="Subject" >
                                    </textarea>
									</div>
								</div>
							</div>

						</fieldset>
					</div>





					<div class="col-sm-12">
						<fieldset>
 
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Units</label>
									<div class="col-md-7" ng-if="!viewFlag">
										<div class="row">
											<div class="col-md-6 custom-col-md-6 pull-left ">
												<label class="col-md-3 custom-col-md-3 control-label">20'</label>
												<input type="text" class="col-md-7 input-sm" id="unit20" style="margin-left: 5%;"
													ng-model="generalinv.unit20" />
											</div>
											<div class="col-md-6 custom-col-md-6 pull-left">
												<label class="col-md-3 custom-col-md-3 control-label">40'</label>
												<input type="text" class="col-md-7 input-sm" id="unit40" style="margin-left: 5%;"
													ng-model="generalinv.unit40" />
											</div>
										</div>
									</div>
									<div class="col-md-7" ng-if="viewFlag">
										<div class="row">
											<div class="col-md-6 custom-col-md-6 pull-left ">
												<label class="col-md-3 custom-col-md-3 control-label">20'</label>
												<input type="text" class="col-md-7 input-sm" id="unit20" style="margin-left: 5%;"
													ng-model="generalinv.unit20" readonly/>
											</div>
											<div class="col-md-6 custom-col-md-6 pull-left">
												<label class="col-md-3 custom-col-md-3 control-label">40'</label>
												<input type="text" class="col-md-7 input-sm" id="unit40" style="margin-left: 5%;"
													ng-model="generalinv.unit40" readonly/>
											</div>
										</div>
									</div>
								</div>
							</div>


							<div class="col-md-4">
								<div class="form-group"  >
									<label class="col-md-5 control-label">Service</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											id="service" ng-model="generalinv.service" readonly>
									</div>
								</div>
							</div>
							
							<div class="col-md-4">
							<div class="form-group">							
							<label class="col-md-5 control-label">File Upload </label>
								<div class="col-md-7">
								<div class="input-group">
								  <input type="file" class="form-control btn-primary" name="excelfile" 
								  ng-model="excelfile" validation="required" friendly-name="File Upload" form-name="generalInvoiceForm"
								  onchange="angular.element(this).scope().uploadFile(this)" style="padding-left: 5%;width: 140%;"/>
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"  ng-click="adduploadfiles()" style="margin-left: 135%;" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
						<div class="" ng-repeat="(tIndex, filelist) in generalinv.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.invoiceno!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div>
											
											<div ng-if="filelist.invoiceno==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
							</div>
					 
					 
					 
					 
						</fieldset>
					</div>
				</div>


				<div class="table-responsive">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_2 text-center visible-left">Sl
									No</th>
								<th colspan=1 class="width_13 text-center">Account Head<span
									style="color: red;">*</span></th>
								<th colspan=1 class="width_13 text-center">Sub Accout Code</th>
								<th colspan=1 class="width_13 text-center">Narration<span
									style="color: red;">*</span></th>
								<th colspan=1 class="width_10 text-center">TC Amount<span
									style="color: red;">*</span></th>
								<th colspan=1 class=" width_10 text-center">BC
									Amount({{companyCurrency}})<span style="color: red;">*</span>
								</th>
							</tr>
						</thead>

						<tbody ng-repeat="(trIndex, row) in generalinv.GIDtl" >
							<tr>
								<td class="visible-left"><label ng-model="row.slNo"
									id="slNo{{$index}}" ng-bind="row.slNo"></label></td>
								<td>
								<input type="text" class="form-control input-sm text-right"
											name="{{ 'accountHead' + $index }}" ng-model="row.accountHead"
											id="accountHead{{$index}}"  friendly-name="{{ 'Row' + $index + '(Account Head)'}}" readonly/>
										</td>
								<td>
								<input type="text" class="form-control input-sm text-right"
											name="{{ 'SubAccount' + $index }}"  ng-model="row.subAccountCode"
											id="txtSubAccountCode{{$index}}"  friendly-name="{{ 'Row' + $index + '(Sub Account)'}}" readonly/>
								</td>
								<td><input class="form-control input-sm" type="text"
									ng-model="row.narration" id="narration{{$index}}"
									name="narration{{$index}}" 
									friendly-name="{{ 'Row' + $index + '(Narration)'}}" ></td>

								<td><input class="form-control input-sm text-right"
									type="text" ng-model="row.tcAmount" id="TCamount{{$index}}"
									step="0.01"
									name="TCamount{{$index}}"
									validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
									step="0.01" friendly-name="{{ 'Row' + $index + '(TCamount)'}}" readonly>
								</td>
								<td>
								<input class="form-control input-sm text-right"
									type="text" ng-model="row.bcAmount" id="BCamount{{$index}}"
									step="0.01" ng-if="!viewFlag"
									name="BCamount{{$index}}"
									ng-keyup="calculateBCtoTCAmount()"
									validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
									step="0.01" friendly-name="{{ 'Row' + $index + '(BCamount)'}}">
									
									<input class="form-control input-sm text-right"
									type="text" ng-model="row.bcAmount" id="BCamount{{$index}}"
									step="0.01" ng-if="viewFlag"
									name="BCamount{{$index}}"
									ng-keyup="calculateBCtoTCAmount()"
									validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
									step="0.01" friendly-name="{{ 'Row' + $index + '(BCamount)'}}" readonly>
									
								</td>
							</tr>



							<tr>
								<td colspan="12">
									<div class="col-sm-12">
										<div class="col-sm-4 padding-top-5" >
											<label class="col-md-4 control-label"> Voyage </label>
											<div class="col-md-8">
											<input type="text" class="form-control input-sm text-right"  ng-model="row.voyageCode"
											id="voyageCode{{trIndex}}" readonly/>
											</div>
										</div>
										<div class="col-sm-4 padding-top-5" >
											<label class="col-md-4 control-label"> Vessel </label>
											<div class="col-md-8">
											<input type="text" class="form-control input-sm text-right"  ng-model="row.vesselCode"
											id="vesselCode{{trIndex}}" readonly/>
											</div>
										</div>
										<div class="col-sm-4 padding-top-5" >
											<label class="col-md-4 control-label"> Service </label>
											<div class="col-md-8">
											<input type="text" class="form-control input-sm text-right"  ng-model="row.serviceCode"
											id="serviceCode{{trIndex}}" readonly/>
											</div>
										</div>
										</div>
								</td>
							</tr>
						</tbody>

					</table>

					<div class="">
<!-- 						<div class="col-md-4"> -->
<!-- 							<button ng-click="addRow(generalinvoice.GIDtl)" -->
<!-- 								class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" -->
<!-- 								type="button"> -->
<!-- 								<i class="fa fa-plus"></i> -->
<!-- 							</button> -->
<!-- 							<button ng-click="removeRow(generalinvoice.GIDtl)" -->
<!-- 								class="btn btn-sm btn-danger" type="button" tooltip="Delete"> -->
<!-- 								<i class="fa  fa-trash-o"></i> -->
<!-- 							</button> -->
<!-- 						</div> -->
						<div class="col-md-12">
							<div class="form-group">
								<label class="col-md-5 control-label" style="margin-left: 25%;">Total</label>
								<div class="col-md-2">
									<input type="text" class="form-control input-sm text-right"
										id="TxtTotalTcAmt" name="totalTcAmt"
										ng-model="generalinv.totalTCamount" readonly>
								</div>
								<div class="col-md-2">
									<input type="text" class="form-control input-sm text-right"
										id="TxtTotalBcAmt" name="totalBcAmt"
										ng-model="generalinv.totalBCamount" readonly>
								</div>
							</div>
						</div>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-if="!approveFlag&&!viewFlag"
								ng-click="onSubmit(generateGeneralInvSwap,generalinv)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" type="button" ng-if="approveFlag"
								ng-click="onSubmitDraft(generateGeneralInvSwap,generalinv)">
								<i class="fa fa-save"></i> Save as Draft
							</button>
							<button class="btn btn-success" type="button" ng-if="viewFlag"
								ng-click="onSubmit(generateGeneralInvSwap,generalinv)">
								<i class="fa fa-save"></i> Approve
							</button>
							<button class="btn btn-success" type="button" ng-if="viewFlag"
								ng-click="rejectGI(generateGeneralInvSwap,generalinv)">
								<i class="fa fa-save"></i> Reject
							</button>
							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
		</form>

	</div>
</div>

